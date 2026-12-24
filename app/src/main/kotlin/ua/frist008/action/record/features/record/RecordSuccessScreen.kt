@file:Suppress("UnusedReceiverParameter")

package ua.frist008.action.record.features.record

import android.graphics.Color
import android.view.View
import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize
import com.google.android.libraries.ads.mobile.sdk.banner.AdView
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
import ua.frist008.action.record.BuildConfig
import ua.frist008.action.record.R
import ua.frist008.action.record.core.ui.component.root.DefaultScaffold
import ua.frist008.action.record.core.ui.resource.Icons
import ua.frist008.action.record.core.ui.resource.svg.AdsOff
import ua.frist008.action.record.core.ui.resource.svg.Camcorder
import ua.frist008.action.record.core.ui.resource.svg.Mic
import ua.frist008.action.record.core.ui.resource.svg.Pause
import ua.frist008.action.record.core.ui.resource.svg.Play
import ua.frist008.action.record.core.ui.resource.svg.PlayBold
import ua.frist008.action.record.core.ui.resource.svg.Settings
import ua.frist008.action.record.core.ui.resource.svg.SoundOff
import ua.frist008.action.record.core.ui.resource.svg.SoundOn
import ua.frist008.action.record.core.ui.resource.svg.Stop
import ua.frist008.action.record.core.ui.theme.AppTheme
import ua.frist008.action.record.core.ui.theme.color.PreviewPalette
import ua.frist008.action.record.features.record.entity.EngineState
import ua.frist008.action.record.features.record.entity.ErrorType
import ua.frist008.action.record.features.record.entity.FpsChartState
import ua.frist008.action.record.features.record.entity.LiveState
import ua.frist008.action.record.features.record.entity.RecordButtonsState
import ua.frist008.action.record.features.record.entity.RecordSuccessState
import ua.frist008.action.record.features.record.entity.StorageState

@Composable
fun RecordSuccessScreen(
    state: RecordSuccessState,
    bannerLoadCallback: AdLoadCallback<BannerAd> = object : AdLoadCallback<BannerAd> {},
    onStartClick: () -> Unit = {},
    onResumeClick: () -> Unit = {},
    onPauseClick: () -> Unit = {},
    onStopClick: () -> Unit = {},
    onSoundClick: () -> Unit = {},
    onRemoveAdsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
) {
    DefaultScaffold(
        title = stringResource(
            id = if (state.live.isLive) {
                R.string.record_title_stream
            } else {
                R.string.record_title_record
            },
        ),
        backIcon = null,
        actions = {
            SoundAction(state.isSoundMuted, onSoundClick)

            if (state.isAdsVisible) RemoveAdsAction(onRemoveAdsClick)

            SettingsAction(onSettingsClick)
        },
    ) { innerPadding ->
        // A phone too short for the screen scrolls it, the FPS keeping the height of its number
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .height(IntrinsicSize.Min),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            HeaderInfo(engine = state.engine, live = state.live, storage = state.storage)
            FpsContainer(
                fps = state.fps.toString(),
                isPaused = state.buttonsData.isPaused,
                isRecording = state.buttonsData.isRecording,
                chart = state.fpsChart,
            )
            TimeComponent(
                time = state.time,
                isWebCamVisible = state.isWebCamIndicatorVisible,
                isMicVisible = state.isMicIndicatorVisible,
            )
            FooterActions(
                buttonsState = state.buttonsData,
                onStartClick = onStartClick,
                onResumeClick = onResumeClick,
                onPauseClick = onPauseClick,
                onStopClick = onStopClick,
            )

            if (state.isAdsVisible) Ads(bannerLoadCallback, state.adSize)
        }
    }
}

@Composable
private fun RowScope.SoundAction(isSoundMuted: Boolean, onSoundClick: () -> Unit) {
    IconButton(onClick = onSoundClick) {
        if (isSoundMuted) {
            Icon(
                imageVector = Icons.SoundOff,
                contentDescription = stringResource(R.string.record_sound_off),
            )
        } else {
            Icon(
                imageVector = Icons.SoundOn,
                contentDescription = stringResource(R.string.record_sound_on),
            )
        }
    }
}

@Composable
private fun RowScope.RemoveAdsAction(onRemoveAdsClick: () -> Unit) {
    IconButton(onClick = onRemoveAdsClick) {
        Icon(
            imageVector = Icons.AdsOff,
            contentDescription = stringResource(R.string.record_remove_ads),
        )
    }
}

@Composable
private fun RowScope.SettingsAction(onSettingsClick: () -> Unit) {
    IconButton(onClick = onSettingsClick) {
        Icon(
            imageVector = Icons.Settings,
            contentDescription = stringResource(R.string.settings_title),
        )
    }
}

@Composable
private fun ColumnScope.HeaderInfo(engine: EngineState, live: LiveState, storage: StorageState) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.Top,
    ) {
        EngineComponent(engine)
        LiveComponent(live)
        StorageComponent(storage)
    }
}

@Composable
private fun RowScope.EngineComponent(engine: EngineState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.record_header_engine),
            style = AppTheme.typography.bodyLarge,
            modifier = Modifier.padding(4.dp),
        )
        Text(
            text = engine.name,
            style = AppTheme.typography.titleLarge,
            modifier = Modifier.padding(4.dp),
            color = engine.errorType.getColor(AppTheme.colors),
        )
    }
}

@Composable
private fun RowScope.LiveComponent(live: LiveState) {
    if (live.isLive) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = stringResource(R.string.record_header_live),
                style = AppTheme.typography.bodyLarge,
                modifier = Modifier.padding(4.dp),
            )
            Text(
                text = stringResource(
                    if (live.isOnline) {
                        R.string.record_header_live_on
                    } else {
                        R.string.record_header_live_off
                    },
                ),
                style = AppTheme.typography.titleLarge,
                color = if (live.isOnline) {
                    AppTheme.colors.record
                } else {
                    AppTheme.colors.stop
                },
                modifier = Modifier.padding(4.dp),
            )
        }
    }
}

@Composable
private fun RowScope.StorageComponent(storage: StorageState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        StorageTitleText(PaddingValues(4.dp))
        StorageValueText(
            paddingValues = PaddingValues(4.dp),
            size = storage.freeSpace,
            time = storage.timeRemaining,
            pattern = storage.pattern,
            errorType = storage.errorType,
        )
    }
}

@Composable
fun StorageTitleText(paddingValues: PaddingValues) {
    Text(
        text = stringResource(R.string.record_header_storage),
        style = AppTheme.typography.bodyLarge,
        modifier = Modifier.padding(paddingValues),
    )
}

@Composable
fun ColumnScope.StorageValueText(
    paddingValues: PaddingValues,
    size: Float,
    time: String,
    @StringRes pattern: Int,
    errorType: ErrorType,
) {
    val color = errorType.getColor(AppTheme.colors)

    Text(
        text = stringResource(pattern, size),
        style = AppTheme.typography.titleLarge,
        color = color,
        modifier = Modifier.padding(paddingValues),
    )
    Text(
        text = time,
        style = AppTheme.typography.labelSmall,
        color = color,
    )
}

@Composable
private fun ColumnScope.FpsContainer(
    fps: String,
    isPaused: Boolean,
    isRecording: Boolean,
    chart: FpsChartState?,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .weight(1f)
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        if (chart != null) FpsChart(chart)

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = fps,
                style = AppTheme.typography.displayLarge,
                color = when {
                    isPaused -> AppTheme.colors.pause
                    isRecording -> AppTheme.colors.record
                    else -> AppTheme.colors.fps
                },
                textAlign = TextAlign.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(end = (if (fps.length == 1) 21 else 0).dp),
            )
            FpsSuffix(isPaused, isRecording)
        }
    }
}

/**
 * The FPS of the last seconds as a line over a fill fading down, behind the FPS number: the stream
 * draws it green across the whole width, the recording red across 55 % of it, as the design does.
 */
@Composable
private fun BoxScope.FpsChart(chart: FpsChartState) {
    val isLive = chart.isLive
    val color = if (isLive) AppTheme.colors.fpsChartStream else AppTheme.colors.fpsChartRecord

    Canvas(
        modifier = Modifier
            .fillMaxHeight()
            .fillMaxWidth(if (isLive) 1f else 0.55f)
            .align(Alignment.CenterStart),
    ) {
        val values = chart.values
        val maxFps = maxOf(chart.maxFps, 1)
        val width = size.width
        val height = size.height
        val step = width / (FpsChartState.POINTS - 1)
        val firstX = width - (values.size - 1) * step
        val line = Path()

        // The newest value stands at the right edge, the older ones go left a step a second
        values.forEachIndexed { index, value ->
            val x = firstX + index * step
            val y = height * (1f - value.coerceIn(0, maxFps).toFloat() / maxFps)

            if (index == 0) line.moveTo(x, y) else line.lineTo(x, y)
        }

        val fill = Path().apply {
            addPath(line)
            lineTo(width, height)
            lineTo(firstX, height)
            close()
        }

        drawPath(
            path = fill,
            brush = Brush.verticalGradient(
                colors = listOf(color.copy(alpha = 0.7f), color.copy(alpha = 0f)),
            ),
        )
        drawPath(path = line, color = color, style = Stroke(width = 3.dp.toPx()))
    }
}

@Composable
private fun RowScope.FpsSuffix(isPaused: Boolean, isRecording: Boolean) {
    Text(
        text = stringResource(R.string.record_fps),
        style = AppTheme.typography.displaySmall,
        color = when {
            isPaused -> AppTheme.colors.pause
            isRecording -> AppTheme.colors.record
            else -> AppTheme.colors.fps
        },
        modifier = Modifier
            .padding(start = 8.dp, end = 64.dp)
            .padding(vertical = 12.dp)
            .align(Alignment.Bottom),
    )
}

@Composable
private fun ColumnScope.TimeComponent(
    time: String,
    isWebCamVisible: Boolean,
    isMicVisible: Boolean,
) {
    Row(
        modifier = Modifier.padding(vertical = 22.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.width(47.dp), contentAlignment = Alignment.CenterStart) {
            if (isWebCamVisible) {
                Image(
                    imageVector = Icons.Camcorder,
                    contentDescription = stringResource(R.string.record_indicator_webcam),
                )
            }
        }
        Text(
            text = time,
            style = AppTheme.typography.displaySmall,
            color = AppTheme.colors.onBackground,
        )
        Box(modifier = Modifier.width(47.dp), contentAlignment = Alignment.CenterStart) {
            if (isMicVisible) {
                Image(
                    imageVector = Icons.Mic,
                    contentDescription = stringResource(R.string.record_indicator_mic),
                    modifier = Modifier.padding(start = 27.dp),
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.FooterActions(
    buttonsState: RecordButtonsState,
    onStartClick: () -> Unit,
    onResumeClick: () -> Unit = {},
    onPauseClick: () -> Unit = {},
    onStopClick: () -> Unit,
) {
    Row(modifier = Modifier.padding(start = 20.dp, top = 12.dp, end = 20.dp, bottom = 20.dp)) {
        val circleModifier = Modifier.clip(CircleShape)
        val isRecordingVisible = buttonsState.isRecordingVisible

        AnimatedVisibility(isRecordingVisible) {
            if (buttonsState.isRecording) {
                Icon(
                    imageVector = Icons.Pause,
                    contentDescription = stringResource(R.string.record_action_pause),
                    modifier = circleModifier.clickable(onClick = onPauseClick),
                )
            } else {
                Icon(
                    imageVector = if (buttonsState.isStopVisible) Icons.Play else Icons.PlayBold,
                    contentDescription = stringResource(R.string.record_action_record),
                    modifier = circleModifier.clickable(
                        onClick = if (buttonsState.isStopVisible) {
                            onResumeClick
                        } else {
                            onStartClick
                        },
                    ),
                )
            }
        }

        AnimatedVisibility(buttonsState.isStopVisible) {
            val widthStop = (if (isRecordingVisible) 50 else 0).dp + Icons.Stop.defaultWidth
            Row(modifier = Modifier.width(widthStop), horizontalArrangement = Arrangement.End) {
                Icon(
                    imageVector = Icons.Stop,
                    contentDescription = stringResource(R.string.record_action_stop),
                    modifier = circleModifier.clickable(onClick = onStopClick),
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.Ads(bannerLoadCallback: AdLoadCallback<BannerAd>, adSize: AdSize) {
    val isInEditMode = BuildConfig.DEBUG && LocalView.current.isInEditMode
    // https://developers.google.com/admob/android/next-gen/banner/fixed-size

    // A new size is a new AdView: the Next-Gen SDK takes the size with the request, and the old
    // view is destroyed.
    key(adSize) {
        AndroidView(
            // The record buttons stand farther from the banner, against a tap on it by mistake
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
                .height(if (adSize == AdSize.BANNER) 50.dp else 100.dp),
            factory = { context ->
                if (isInEditMode) {
                    View(context).apply { setBackgroundColor(Color.WHITE) }
                } else {
                    AdView(context).apply {
                        loadAd(
                            buildAdRequest(context.getString(R.string.ad), adSize),
                            bannerLoadCallback,
                        )
                    }
                }
            },
            onRelease = { view -> (view as? AdView)?.destroy() },
        )
    }
}

private fun buildAdRequest(adUnitId: String, adSize: AdSize) = BannerAdRequest.Builder(
    adUnitId,
    adSize,
)
    .addKeyword("game recording")
    .addKeyword("screen capture")
    .addKeyword("streaming")
    .addKeyword("twitch")
    .addKeyword("gameplay")
    .addKeyword("esports")
    .addKeyword("gaming pc")
    .build()

@Preview(
    showBackground = true,
    showSystemUi = true,
    backgroundColor = PreviewPalette.PURPLE_LIGHT_LONG,
)
@Composable
private fun RecordSuccessScreenStopPreview() {
    RecordSuccessScreen(RecordSuccessState.previewStop())
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    backgroundColor = PreviewPalette.PURPLE_LIGHT_LONG,
)
@Composable
private fun RecordSuccessScreenRecordingPreview() {
    RecordSuccessScreen(RecordSuccessState.previewRecording())
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    backgroundColor = PreviewPalette.PURPLE_LIGHT_LONG,
)
@Composable
private fun RecordSuccessScreenPausedPreview() {
    RecordSuccessScreen(RecordSuccessState.previewPaused())
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    backgroundColor = PreviewPalette.PURPLE_LIGHT_LONG,
)
@Composable
private fun RecordSuccessScreenLivePreview() {
    RecordSuccessScreen(RecordSuccessState.previewLive())
}
