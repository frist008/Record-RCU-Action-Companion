# DIY/community solutions and platform features for real-time translation of PS5 games on a TV (as of December 2026)

Evidence levels used: **[official]** = vendor/platform docs or announcements; **[independent]** = independent test or measurement; **[user]** = user/forum reports or project READMEs (self-description, not verified); **[unverified]** = low-quality or unconfirmed sources. Research date: 2026-12-03. Note: many project READMEs found carry only a "(c) 2026" footer and no visible commit dates; their exact recency could not be verified.

## (A1) Standalone hardware builds: SBC (Raspberry Pi 5 / RK3588 / Jetson) + HDMI capture + OCR/ASR + translation + HDMI overlay output

### Takeaway
No published, working end-to-end build (HDMI in -> OCR/ASR -> translation -> HDMI out with overlay) on a Pi 5, RK3588 or Jetson was found. The pieces exist separately: Pi 5 HDMI capture with HDMI overlay output (subtitles from SRT files, not OCR), Whisper on RK3588, and HDMI-in on some RK3588 boards. The full-chain community projects run on Windows/macOS PCs.

### Cited Findings
- **farre/subtitler** (GitHub): a headless Raspberry Pi 5 app that captures HDMI through a V4L2 device, overlays synchronized **SRT** subtitles in real time, and outputs straight to the display via KMS/DRM (`kmssink`, with a zero-copy `pisp` mode on Pi 5). The capture device must deliver 1080p60 YUY2. Audio is passed through to the Pi's HDMI out. A web UI on port 8080 offers preview and subtitle upload. An auto-sync matcher uses "whisper-style transcript windows" (whisper.cpp is part of the build). There is **no OCR and no translation**, and no latency figures are given. Version 0.1.0, (c) 2026. **[user]** — [farre/subtitler](https://github.com/farre/subtitler)
- This project is the closest public example of the "Pi 5 as HDMI passthrough with overlay" half of the architecture. **[user]** — [farre/subtitler](https://github.com/farre/subtitler)
- **HDMI-to-CSI on Pi 5:** Geekworm's C790/X1300 (Toshiba TC358743) modules are rated for 1080p60 HDMI input on Pi 5/CM4 (4 CSI lanes); Pi 4B is limited to 1080p50. **[official, vendor]** — [Geekworm X1300 wiki](https://wiki.geekworm.com/X1300); [CNX Software on C790](https://www.cnx-software.com/2024/05/08/c790-hdmi-to-mipi-csi-adapter-hdmi-and-audio-input-raspberry-pi-sbc/)
- The Waveshare HDMI-to-CSI adapter is 1080p30 and its wiki says it does not support Raspberry Pi 5. **[official, vendor]** — [Waveshare wiki](https://www.waveshare.com/wiki/HDMI_to_CSI_Adapter)
- **Measured latency:** one user measured about **250 ms** full-loop latency on a Pi 5 with a C790 (about 166 ms attributed to the C790 module), counting frames with a 60 fps camera. This is a single informal test. **[user, informal measurement]** — [Geekworm forum: C790 high latency on Pi 5](https://geekworm.com/community/forum/topic/143212/c790-hdmitocsi2-module-high-latency-on-pi-5-)
- A blog series covers getting HDMI-to-CSI working on Pi 5 (the older Pi 4 GStreamer approach no longer works). **[user]** — [zwodev: HDMI-to-CSI & Raspberry Pi 5](https://zwodev.writeas.com/hdmi-to-csi-and-raspberry-pi-5)
- **RK3588:** some boards expose HDMI RX 2.0 (up to 4Kp60, HDCP 2.3) natively. whisper.cpp runs Tiny through Medium models on RK3588 (Turing RK1), with Tiny/Base fastest. RKLLama exposes Whisper-based STT on the Rockchip NPU, but its `/v1/audio/translations` endpoint translates only to English. **[user/vendor]** — [Turing Pi: whisper.cpp on RK3588](https://turingpi.com/whisper-cpp-piper-tts-arm64-turing-pi-rk3588/); [rkllama](https://github.com/NotPunchnox/rkllama); [Seeed reComputer RK3588 (May 2026)](https://www.seeedstudio.com/blog/2026/05/26/introducing-recomputer-rk3576-rk3588-open-source-rockchip-ai-boxes-for-real-world-ai-development/)
- A crowdfunded RK3588S "AI in a box" device (2023) did near-real-time speech translation with split-screen captions (original + MT). This is speech/mic based, not HDMI game capture. **[user, older info 2023]** — [CNX Software](https://www.cnx-software.com/2023/09/21/ai-in-a-box-offline-llm-solution-rockchip-rk3588s-npu/)
- TC358743 1080p60 capture on Jetson has known driver regressions (works on JetPack 5.1.2 but not 6.1 on one custom carrier). **[user]** — [NVIDIA forum](https://forums.developer.nvidia.com/t/1080p60-capture-works-on-5-1-2-but-not-6-1-tc358743-custom-carrier/324220)
- A 2021 Raspberry Pi project overlaid subtitles as closed captions (news coverage). It is older and not game OCR. **[user, older info 2021]** — [Game News 24](https://game-news24.com/2021/12/20/raspberry-pi-project-overlays-subtitles-as-closed-captions/)
- Capturing PS5 video requires turning off HDCP on the PS5. PS-Remote-Sub documents this for its USB capture-card mode (tested with an MS2130-type card). **[user]** — [PS-Remote-Sub](https://github.com/PS-Remote-Sub/PS-Remote-Sub)

### Inferences
- A Pi 5 or RK3588 "inline box" (PS5 -> box -> TV) is technically plausible by combining subtitler-style capture and KMS overlay with an OCR engine (e.g., RapidOCR/PaddleOCR) and a local or cloud translator. However, the inline path adds capture latency to the game image itself (about 250 ms in the one Pi 5 + C790 measurement), which hurts input feel. A **splitter/loop-out topology** avoids this: the PS5 goes to the TV directly, and the box only reads a copy of the signal. That topology cannot draw on the TV picture by itself, though. The overlay then has to come from an Android TV app (see A3) or a second screen.
- RK3588 boards with native HDMI RX likely give lower capture latency than USB UVC or TC358743 on Pi 5, but no measurement was found.

### Gaps
- No end-to-end SBC build with OCR+translation latency figures was found (searched GitHub, general web, Hackaday/LocalLLaMA via search engine). Habr and Reddit (r/raspberry_pi, r/LocalLLaMA, r/PS5) were not directly searchable with these tools, so community posts there may exist but were not found.
- No benchmark of PaddleOCR/RapidOCR on Pi 5 or RK3588 NPU for game-subtitle frames was found.

## (A2) Android / Android TV apps with their own PS Remote Play client (chiaki / chiaki-ng family) and OCR overlay

### Takeaway
chiaki-ng itself has no official Android build. **Momiji** (F-Droid, AGPL-3.0, based on Chiaki/chiaki-ng) is an actively maintained Android and Android TV Remote Play client (v1.1.5 added 2026-12-02), but it has no OCR or translation. Commercial Android apps (Console Translator, GlossaSub, Lensor, HermesSub) translate PS5 subtitles through Remote Play. No open-source chiaki fork with built-in OCR/translation was found.

### Cited Findings
- **Momiji** streams from PS5/PS4 to an Android phone, tablet, **TV box** or Samsung DeX. It is based on Chiaki and chiaki-ng (AGPL-3.0) and supports TV remotes/controllers and launching consoles from the Android TV home screen. Latest version 1.1.5 (build 27) was added Dec 02, 2026. No OCR or translation is mentioned. The UI is in English and Arabic. **[official listing]** — [F-Droid: Momiji](https://f-droid.org/en/packages/io.github.yazanj082.momiji/)
- chiaki-ng describes itself as the next generation of Chiaki, since the original Chiaki is in maintenance mode. The original Chiaki had Android builds (Google Play, F-Droid, Sourcehut APK). No official chiaki-ng Android release was found. **[user]** — [chiaki-ng mirror](https://github.com/seanwhsu/chiaki-ng); [original Chiaki README](https://github.com/CyberCowboy/chiaki)
- Other Android Remote Play clients include **Asobi** (independent client on Google Play) and the older **Chiaki-TV** fork. **[user]** — [Asobi on Google Play](https://play.google.com/store/apps/details?id=com.asobi.droid); [Chiaki-TV](https://github.com/505e06b2/Chiaki-TV)
- Third-party Android apps translating PS5 subtitles via Sony Remote Play: **Console Translator**, **GlossaSub** (uses Claude and Gemini for translation), **Lensor** (sends only subtitle text, not frames, to its server), and **HermesSub** (subtitles plus AI dubbing). Each states it is not affiliated with Sony. **[user, store listings]** — [Console Translator](https://play.google.com/store/apps/details?id=online.consoletranslator.phone&hl=en_US); [GlossaSub](https://play.google.com/store/apps/details?id=com.volkancoban.glossasub&hl=en); [Lensor](https://apps.apple.com/us/app/lensor-live-translate/id6791117025); [HermesSub](https://hermessub.com/en/)
- **GameTranslator** (sefflex) Android phone app: described as a "standalone console translator" that can connect to PS5 and Xbox without a computer. Its PS5 Remote Play path is "headless" with about 38 ms latency (vendor claim) and uses a **second PSN account** so the main DualSense stays connected to the TV. **[user, README]** — [GameTranslator README](https://gitlab.com/sefflex/GameTranslator/-/raw/main/README.md)

### Inferences
- An Android TV app that embeds a Remote Play client (e.g., forked from Momiji or chiaki-ng's lib) would have decoded frames in its own process, so OCR (ML Kit / PaddleOCR-lite) is possible **without** any HDMI capture. The trade-off is that the user would play through the Remote Play stream (adds latency and compression) instead of the PS5's direct HDMI. The alternative is GameTranslator's approach: a headless Remote Play session with a second PSN account, used only for OCR, while the user plays on direct HDMI. This is the most realistic "no phone/PC" architecture for an Android TV box, but it was found only as a README claim and is not independently verified.
- AGPL-3.0 licensing of Chiaki/chiaki-ng/Momiji means a derived app must publish its source.

### Gaps
- Could not verify whether Sony's terms allow a second concurrent Remote Play session, or how stable the headless approach is. Not found: performance of on-device OCR on typical Android TV SoCs (e.g., Amlogic S905X4) while decoding a Remote Play stream.
- chiaki-ng's GitHub/Discord status for Android in 2026 was not directly confirmed (search returned no official Android release).

## (A3) Open-source game translators that support console via capture

### Takeaway
Several 2026 open-source projects target PS5 specifically, but almost all do OCR+translation on a **Windows/macOS PC** (or phone). They use **Android TV only as an overlay display**: a TV app receives translated text over the LAN and draws a transparent subtitle layer over the HDMI input. None of the found Android TV apps captures or OCRs the HDMI picture itself. None explicitly lists Russian.

### Cited Findings
- **GameTranslator** (gitlab.com/sefflex/GameTranslator, AGPL-3.0, Turkish-focused): Windows (WPF/.NET 10, DirectML + Windows Media OCR), macOS (SwiftUI, Apple Vision OCR), Android mobile (Flutter/Kotlin), an **Android TV app** (Java, `gametranslator-androidtv_1.0.6.apk`), LG webOS and Samsung Tizen apps, and an Xbox streaming bridge (beta). The Android TV app shows subtitles as a **transparent overlay over the HDMI game picture**. Per the README it does not translate by itself: text comes from the PC/phone. Translation engines: Apple local (offline), MarianMT via DirectML (offline), Gemini 2.5 Flash, DeepL, plus "ready-made patches." It has Turkish TTS but no ASR. Video path to the TV is direct HDMI ("0 ms"). Current PC release v1.6.6. Russian is not mentioned. **[user, README]** — [GameTranslator README](https://gitlab.com/sefflex/GameTranslator/-/raw/main/README.md); [GitLab project page (66 commits, 25 releases)](https://gitlab.com/sefflex/GameTranslator)
- **playtranslate** (MIT): a Windows laptop captures the PS Remote Play window (`mss`), runs Windows OCR with RapidOCR fallback (about 20 ms per line), and translates via corrections -> SQLite cache -> DeepL -> optional offline Argos. The **Android TV `tv-app`** shows Arabic text over the HDMI input. Text only is sent over WebSocket with UDP discovery. The PS5 is connected directly to the TV, so there is no added input lag. No end-to-end latency figure is given. **[user, README]** — [playtranslate](https://github.com/abboodd229-netizen/playtranslate)
- **PS-Remote-Sub** (MIT): Windows/macOS app capturing the PS Remote Play window or a USB capture card (HDCP off). It uses Windows OCR (EN/JA/ZH/KO) and translates via Google Translate (unofficial endpoints) or Claude/OpenAI/Gemini/Ollama/custom OpenAI-compatible endpoints. Companion **"PSRS TV Overlay" Android TV app** draws subtitles over the game. Timing: OCR about every 300 ms, two matching reads before translation, minimum 3 s per line. TV subtitles appear slightly later than in-game text. Default target is Thai; Russian is not mentioned. **[user, README]** — [PS-Remote-Sub](https://github.com/PS-Remote-Sub/PS-Remote-Sub)
- **SubWizard** (v0.1, in development): Windows app using a capture card (PS5) or screen -> OCR (or Gemini "Vision mode") -> Gemini/Google translation -> transparent PC overlay or a LAN web page (phone/OBS). Built for English -> Turkish, languages configurable. No latency figures. **[user, README]** — [subwizard](https://github.com/alptuggurler/subwizard)
- **OBS LocalVocal** (royshil/obs-localvocal, v0.5.3, needs OBS 30.2+): an audio filter doing local Whisper speech-to-text, with translation via Whisper built-in or NMT models through CTranslate2. Output goes to a text source or RTMP captions. Users report 3-8 s caption lag and model download problems. It requires a PC running OBS. **[user, forum]** — [OBS forum: LocalVocal](https://obsproject.com/forum/resources/localvocal-local-live-captions-translation-on-the-go.1769/)
- Other tools in the space (PC-based): bquenin/interpreter (screen OCR translator), Playto (blog on capture-card console translation), PlayTranslation (commercial, supports HDMI capture cards). **[user/vendor]** — [interpreter](https://github.com/bquenin/interpreter); [Playto blog](https://playto.dev/blog/console-games-real-time-translation/); [PlayTranslation](https://playtranslation.com/)
- TranslaCat, RSTGameTranslation, Translumo and LunaTranslator were not researched in depth here. They are known as PC screen translators, and no console/Android TV-specific findings surfaced in searches. — (no source found in this pass)

### Inferences
- The recurring 2026 community pattern is: **PS5 -> TV over direct HDMI (zero added lag); the frame source for OCR is Remote Play or a capture card on a PC/phone; translated text is sent over the LAN to an Android TV overlay app.** This independently confirms (across three projects) that Android TV apps can draw overlays on top of the HDMI input on at least some TVs, but cannot read that input.
- For the "no phone/PC" goal, the missing piece is moving the OCR+translation step onto the Android TV device itself, fed by an embedded headless Remote Play client (A2). This would be a new combination; no public project does it.
- Granting overlay permission (SYSTEM_ALERT_WINDOW) on Android TV often needs adb/appops, because many TV builds hide the "display over other apps" setting. This is inferred from the projects' adb-based install flows; not directly verified.

### Gaps
- Not found: which TV brands/models block third-party overlays during HDMI input.
- Not found: Russian-target support in any of these projects (all are configurable LLM/MT pipelines, so en->ru is likely possible but not documented).

## (A4) Feasibility: can an Android TV app read HDMI input frames?

### Takeaway
No, not with public APIs. HDMI inputs in the TV Input Framework (TIF) are provided only by the TV manufacturer as system TV inputs. The HAL frame-capture and sideband-stream interfaces are OEM-level, not app APIs. The exceptions are OEM/system-signed apps, or Android boxes with their own HDMI-in hardware and vendor apps (e.g., Zidoo).

### Cited Findings
- AOSP TIF docs: only system TV Inputs can access the TV Input HAL through TV Input Manager. The TV App cannot talk directly to TV Inputs. HDMI and built-in tuner inputs can be provided only by the manufacturer because they talk directly to hardware. **[official]** — [AOSP: TV Input Framework](https://source.android.com/docs/devices/tv)
- The HAL header `tv_input.h` defines a capture request returning a buffer with the captured image and a sideband stream handle. These are OEM HAL interfaces, not SDK APIs. **[official]** — [AOSP tv_input.h](https://android.googlesource.com/platform/hardware/libhardware/+/07cc032/include/hardware/tv_input.h)
- Android developer docs on building TV input services (TIF for apps) were supported for API 21-25 and point third-party apps to home-screen channel APIs instead. **[official]** — [developer.android.com: TV input service](https://developer.android.com/training/tv/tif?hl=zh-cn)
- Exceptions: Android set-top boxes with HDMI input (e.g., Zidoo) have community apps that stream/record the HDMI input via vendor APIs/ffmpeg (ZidooRecorder, ZidoStreamer). Hackaday covered such a box in 2016. **[user, older info]** — [ZidooRecorder](https://github.com/Fabian-Schmidt/ZidooRecorder); [ZidoStreamer](https://github.com/yeahman45/ZidoStreamer); [Hackaday 2016](https://hackaday.com/2016/01/06/android-set-top-box-lets-you-stream-and-record-via-hdmi-input); [c3voc Android HDMI grabber](https://c3voc.de/wiki/hardware:android-hdmi-in)
- Khadas Edge boards have HDMI-in capture discussed on their forum (RK3399-based). **[user]** — [Khadas forum](https://forum.khadas.com/t/using-an-edge-to-hdmi-capture-an-edge-v/8582)
- A USB UVC capture card attached to an Android device is usable as a camera (e.g., GameTranslator README / Playto mention USB-camera-class capture cards on Android tablets). **[user]** — [Playto blog](https://playto.dev/blog/console-games-real-time-translation/)

### Inferences
- Realistic options for an Android developer: (1) USB UVC HDMI capture dongle + Android TV box with USB host and UVC support (PS5 HDCP off; signal split with an HDMI splitter so the TV still gets direct video); (2) a headless Remote Play client inside the app (no extra hardware); (3) an Android box with native HDMI-in and a vendor API (Zidoo-class). Screen capture (MediaProjection) on a smart TV generally will not include protected/sideband HDMI video layers. That is inferred from the sideband/HAL architecture; no explicit test was found.

### Gaps
- No documentation found of Amlogic/MediaTek TV-SoC vendor APIs exposing HDMI-in frames to apps, nor tests of rooted Android TV screen capture of HDMI input.

## (B1) PlayStation 5: built-in captions/accessibility and Sony translation work

### Takeaway
PS5 offers system **Chat Transcription** (voice chat -> text, text -> speech) and per-game subtitles. **There is no system-level translation of game dialogue or chat**, and no official announcement of one as of December 2026. Sony has only patents: chat translation, NPC lip-sync for localization, sign-language translation, and (Sept 2026) automatic on-screen text detection/OCR in gameplay video.

### Cited Findings
- Sony support: Settings > Accessibility > Chat Transcription converts other players' voices to text in parties and supported games, and reads typed text aloud. **[official]** — [PlayStation support: PS5 accessibility settings](https://www.playstation.com/en-us/support/hardware/ps5-accessibility-settings/)
- Unofficial 2026 coverage describes summer 2026 firmware as small refinements with continued accessibility expansion, but names no translation feature. One unofficial changelog cites "audio focus" (v25.03) for hearing quiet sounds/voice chat. **[unverified]** — [ps-gaming.com summer 2026 update](https://www.ps-gaming.com/news-ps5-system-update-summer-2026); [kytyps5emu firmware history](https://www.kytyps5emu.com/ps5-firmware/)
- **Sony patent US 2026/0279086 A1** (Sony Interactive Entertainment, filed Mar 12, 2026, published Sep 17, 2026, inventor Simon Andrew St. John Brislin): finds and reads on-screen text in video without prior location hints. It samples every nth frame, checks typical text regions, filters by expected text colors, and runs full OCR only after text persists across frames. Coverage suggests accessibility (screen readers), moderation and search uses. Translation is **not** claimed; that is only the writer's speculation. **[official patent, via coverage]** — [Patentlyze](https://patentlyze.com/patent/sony-ocr-text-recognition-video-games/)
- Sony patent (filed Oct 2024, published May 2025): ML translation of voice and text chat in real time with regional/cultural adaptation (e.g., feet -> meters). **[patent coverage]** — [yaylance summary](https://yaylance.pages.dev/posts/sony-wants-to-make-it-easier-for-gamers-to-communicate-with-players-in-other-regions)
- Sony patent "Translation Language Evaluation Device": evaluates and adjusts NPC lip movement and translated speech timing for localization. **[patent coverage]** — [Tech4Gamers](https://tech4gamers.com/sony-patents-next-gen-lip-sync/)
- Sony patent "Translation of Sign Language in a Virtual Environment": real-time sign language translation in in-game conversations. **[patent coverage]** — [Tech4Gamers](https://tech4gamers.com/sony-patents-real-time-language-translator/); [Game8](https://game8.co/articles/latest/sony-patents-in-game-sign-language-translator)
- Sony patent on silent lip-movement control includes real-time translation of a player's speech for other players. **[patent coverage]** — [Tech4Gamers](https://tech4gamers.com/sony-patents-next-gen-lip-sync-control/)
- Coverage stresses that the patents are not product announcements and may never ship. **[patent coverage]** — [Tech4Gamers](https://tech4gamers.com/sony-patents-real-time-language-translator/)
- No official Sony announcement of built-in real-time subtitle/dialogue translation for PlayStation in 2026 was found. Only third-party Remote Play apps exist. **[absence of evidence]** — [search results incl. Patentlyze and third-party apps](https://patentlyze.com/patent/sony-ocr-text-recognition-video-games/)

### Inferences
- The Sept 2026 OCR patent shows Sony researching exactly the "detect game text -> OCR" front half of a translation pipeline at the system level. That makes a future first-party feature plausible, but it is not announced.

### Gaps
- Language list for PS5 Chat Transcription (including Russian) was not found. Official PS5 2025-2026 release notes were not retrieved directly. Not verified whether PS5 Pro adds any captioning/translation features (no evidence found).

## (B2) Xbox and Windows: captions, speech-to-text, Copilot, translation

### Takeaway
Xbox has had game/party chat speech-to-text and text-to-speech since 2017-2021, but no system-wide translation. Gaming Copilot (beta on PC, mobile, ROG Xbox Ally) was announced at GDC 2026 for current consoles "later this year", with no translation feature announced. Windows 11 Live Captions can translate system audio (including from Remote Play / Xbox Cloud on PC), but only **into English** (40+ languages) or Simplified Chinese (27), and only on Copilot+ PCs. That is useless for English -> Russian.

### Cited Findings
- Game chat transcription debuted in Halo Wars 2 (2017): other players' voices -> on-screen text, and typed chat read aloud. **[official, older info 2017]** — [Microsoft Accessibility Blog](https://blogs.microsoft.com/accessibility/game-chat-transcription-feature-available-today-in-halo-wars-2-for-xbox-one-and-windows-10-pcs/)
- Party Chat speech transcription and synthesis on Xbox (2021): adjustable overlay with speaker attribution, under Ease of Access settings. **[official, older info 2021]** — [Xbox Wire](https://news.xbox.com/en-us/?p=153862); [Windows Central](https://www.windowscentral.com/xbox-party-chat-gain-speech-transcription-and-synthesis)
- At GDC 2026 Xbox said "later this year, we will bring Gaming Copilot to the current-generation consoles". No date, markets or translation features were given. **[official statement via press]** — [TechPowerUp](https://www.techpowerup.com/347372/microsoft-will-add-gaming-copilot-to-xbox-series-consoles-in-2026); [VideoCardz](https://videocardz.com/newz/xbox-gaming-copilot-set-for-current-generation-consoles-later-this-year); [Windows Central](https://www.windowscentral.com/gaming/xbox/microsofts-xbox-ai-assistant-gaming-copilot-is-coming-to-consoles-this-year-and-not-stopping-there)
- Gaming Copilot beta exists on Windows Game Bar, the Xbox mobile app and ROG Xbox Ally (18+). One report says it screenshots gameplay and extracts text via OCR, sending data to Azure. **[official page + user report]** — [Xbox: Gaming Copilot](https://www.xbox.com/en-US/gaming-copilot); [Xbox Wire](https://news.xbox.com/en-us/?p=211721); [WindowsForum](https://windowsforum.com/threads/xbox-gaming-copilot-arrives-on-consoles-in-2026.405198/)
- Whether Gaming Copilot actually shipped on Xbox Series X|S by December 2026 was not confirmed. **[gap]** — [Winbuzzer Mar 2026](https://winbuzzer.com/2026/03/16/microsoft-gaming-copilot-ai-xbox-consoles-2026-xcxwbn/)
- Windows Live Captions translation: Copilot+ PCs on Windows 11 24H2+. It translates 40+ languages into English and 27 into Simplified Chinese. Russian is a **source** language. On AMD/Intel Copilot+ PCs it originally required English as the primary system language. **[official]** — [Microsoft Support: Live captions](https://support.microsoft.com/accessibility/windows/use-live-captions-to-better-understand-audio); [Windows Insider blog, Dec 2024](https://blogs.windows.com/windows-insider/2024/12/18/releasing-real-time-translation-in-live-captions-to-more-copilot-pcs-in-the-dev-channel/)

### Inferences
- Live Captions works on any PC audio, including the PS Remote Play app, so it could caption/translate **Russian or Japanese speech into English**. It cannot produce Russian output, and it requires a PC (out of scope for "no PC").

### Gaps
- Whether the 2026 Live Captions target-language list grew beyond English/Chinese was not confirmed (newest sources were 2024-2025).

## (B3) Nintendo Switch 2 GameChat captions (comparison)

### Takeaway
Switch 2 GameChat has speech-to-text captions (a transcript box at the side of the screen) and text-to-speech, recognizing only the language set in GameChat settings. **Russian is listed** on Nintendo's regional pages. It transcribes chat only; it does not translate and does not cover game dialogue.

### Cited Findings
- Speech-to-text shows a transcribed log of everyone's speech at the side of the screen. It recognizes only the language set in GameChat settings, which defaults to the system language. **[official]** — [Nintendo support (Americas)](https://en-americas-support.nintendo.com/app/answers/detail/a_id/68395/p/1095/c/904); [GameChat FAQ](https://en-americas-support.nintendo.com/app/answers/detail/a_id/68390)
- Supported STT/TTS languages listed include UK/US English, German, French, Spanish, Italian, Korean, Dutch, **Russian**, Japanese, Canadian French and Latin American Spanish. Regional pages conflict (e.g., Portuguese STT-only, Dutch TTS-only on some pages). **[official, inconsistent across regions]** — [Nintendo UK accessibility guide](https://www.nintendo.com/en-gb/Support/Nintendo-Switch-2/Guide-to-Accessibility-Features-on-Nintendo-Switch-2-2843775.html); [Nintendo ZA guide](https://www.nintendo.com/en-za/Support/Troubleshooting/Guide-to-Accessibility-Features-on-Nintendo-Switch-2-2843775.html)
- Press coverage of the announcement. **[press]** — [VGC](https://www.videogameschronicle.com/news/nintendo-confirms-switch-2-will-include-much-requested-accessibility-feature); [TechRadar](https://www.techradar.com/gaming/nintendo-switch-2s-gamechat-will-support-more-accessibility-features-like-text-to-speech-and-live-subtitles)

### Inferences
- Across all three platform holders, system-level features are limited to chat transcription. None translates game dialogue, so third-party pipelines remain the only route as of Dec 2026.

### Gaps
- Not found: any first-party (Sony, Microsoft, Nintendo) announcement of real-time translation of game dialogue or on-screen text as of December 2026.
