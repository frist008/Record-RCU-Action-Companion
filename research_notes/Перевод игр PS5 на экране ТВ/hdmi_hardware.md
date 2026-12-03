# Standalone HDMI-chain / display hardware for real-time captioning & translation (PS5 -> TV), as of December 2026

Evidence levels used: **official** (vendor site/docs), **independent review**, **user reports**, **unverified** (listing/aggregator/marketing only). Research date: 2026-12-03.

## Overall catalogue: what device classes exist?

### Takeaway
As of early December 2026, only one consumer product is built to sit inline between a console and a TV and overlay live AI captions and translation: **XRAI TV**. It is announced and documented ("Coming 2026"), but I found no price, no confirmed shipping, and no independent review. It captions and translates **speech (audio)**, not on-screen text. Everything else is one of five things: a pro or conference appliance (expensive, not built for gaming), PC/phone/TV software fed by a capture card or Remote Play, a DIY single-board computer with HDMI-in and no ready-made firmware, a TV-side app (LG webOS homebrew), or captioning glasses (mostly phone-tethered).

### Cited Findings

| # | Product / class | Type | Status (Dec 2026) | Price | OCR / ASR | Russian | HDCP | 4K/HDR/120Hz passthrough | Added latency | Evidence |
|---|---|---|---|---|---|---|---|---|---|---|
| 1 | XRAI TV (xrai.glass/tv) | Inline HDMI box (HDMI in -> TV), remote, Wi-Fi/Ethernet, USB camera, casting | Announced "Coming 2026", waitlist only. Help docs exist (updated 17 Oct 2026). No preorder or price found | Not published. XRAI app plans are $19.99–$39.99 per month (tier) and $179.99 per year; unclear whether they apply to the box | ASR of speech, with translation and speaker ID. No OCR mentioned | "300+ languages" (marketing). XRAI app lists Russian; not confirmed for the box | Not documented. Docs only say Netflix-type apps "can't be cast" to it | Not documented | Not documented. Translated line appears "a moment after it is spoken" | Official (marketing + docs); no independent review |
| 2 | Bijie / 语像 VT02, VT10 "translation host" | Conference appliance with HDMI IN (4K@60) -> HDMI OUT and bilingual subtitle overlay | Shipping (China, enterprise), article dated 2026-10-29 | Not published (enterprise) | ASR (two audio sources, source type unclear) | Not stated | Not stated | HDMI IN 4K@60. HDR/120Hz not stated | Claimed ≤800 ms recognition, ≤1 s end-to-end (caption delay, not video delay) | Official (vendor blog) |
| 3 | Broadcast caption encoders / open-caption generators (AI-Media LEXI Encoder / Encoder Pro, Link Electronics LEI-590 + HCC-62 HDMI cross-converter) | Pro SDI gear. HDMI only via a converter kit | Shipping | Quote only. AI-Media is hardware-as-a-service with a 12-month minimum; LEXI Voice costs $30/hr per language | Captions come from a separate ASR service (LEXI) or a human | n/a | HDCP-protected sources are generally not usable (not documented here) | SDI-centric | n/a | Official |
| 4 | Caption Companion (Premier Visual Voice) | Tablet captioner with HDMI **output** of captions (no passthrough overlay) | Shipping | Not captured | ASR of room or assistive audio | Not stated | n/a | n/a | n/a | Official/retailer |
| 5 | Capture card + PC/phone software (Interpreter, Subwizard, GTA VI subtitle tools, Smart Translator "HDMI console translation", Playto, GameCap) | PS5 -> capture card with passthrough -> TV; card USB -> PC runs OCR/ASR and translation | Shipping (software). No capture card ships with built-in translation | Card plus software (mostly free or open source) | OCR (most), ASR (GameCap) | Depends on engine; Gemini/DeepL/Google support RU | PS5 HDCP must be turned off in system settings | Depends on the card. HDMI 2.1 cards can pass 4K120 | Nothing added to the TV path; captions shown on a PC/phone | Official repos and docs; user reports |
| 6 | LG webOS TV app "tos-subs" | Software on the TV itself (no extra box) | Homebrew, v0.5.x, "not yet widely tested" | Free + your own Gemini API key | Gemini vision reads and translates the subtitle strip (OCR-like) | Target languages include Russian (24 targets) | Not documented | Native TV | Not documented | Official repo (developer) |
| 7 | RK3588 SBCs with HDMI RX (Orange Pi 5 Plus, Radxa Rock 5B etc.) | DIY HDMI-in -> overlay -> HDMI-out | Hardware exists. HDMI-in works via a device-tree overlay. No ready-made translation firmware found | about $100–200 board (price not verified here) | Whatever you build | Whatever you build | HDMI RX will not accept HDCP-encrypted input (inferred; PS5 HDCP must be off) | 4K60 input max on RK3588 HDMI RX (not verified here) | Real decode -> compose -> encode path adds frames (not measured) | User reports (GitHub/Armbian) |
| 8 | Samsung TV "Live Translate" | Built-in TV feature | Shipping on 2026 Samsung TVs | n/a | Translates broadcast closed captions | (not checked) | n/a | n/a | n/a | Official. **Antenna broadcast only, not HDMI** |
| 9 | Captioning/translation glasses (XRAI AR2, Even Realities G2, Rokid Glasses, Meta Ray-Ban Display, RayNeo, LEION HEY2) | Wearable. ASR of ambient audio, so it can hear TV speakers. Cannot read on-screen text (except camera-based Rokid/Meta, which are not built for this) | Shipping | XRAI AR2 $699; Even G2 $599; Rokid ~$499–739 | ASR | Even G2: RU yes (cloud). Rokid: RU online; offline unclear. XRAI app: RU listed | n/a | n/a | XRAI ~0.5–1 s caption lag (review) | Official + independent reviews |

- XRAI TV is "One small device that sits between any HDMI source and your TV" giving "live captions and real-time translation" in "300+ languages", status "Coming 2026" with waitlist; page lists PlayStation, Xbox, Nintendo Switch as sources; no price/specs — [XRAI TV](https://xrai.glass/tv/)
- No inline HDMI translation box was found on Kickstarter/Indiegogo-type searches. Results were all software — [search: Kickstarter HDMI AI subtitle translator](https://github.com/ahXN00/OwnTV/issues/356) (closest is an open feature-request idea for live AI subtitles in a player app)

### Inferences
- For PS5 players who want on-screen text (OCR) translated into Russian on the TV with no PC or phone, I found **no shipping standalone box** as of Dec 2026. The closest no-PC routes are a TV-side app (tos-subs on LG webOS) or XRAI TV, which handles speech only and has not shipped or been confirmed.
- Every HDMI-intercepting approach has to deal with PS5 HDCP. The only documented workaround is turning HDCP off in PS5 settings, which (from general knowledge, not cited here) also blocks streaming apps on the PS5.

### Gaps
- No found evidence of any AliExpress/Taobao/Makuake consumer "HDMI subtitle translation box" for games. Marketplaces were not searchable directly (only via web search), so niche listings may exist unseen.
- No latency or HDCP measurements exist for any of these inline devices.

## XRAI TV: news, specs, price, launch, reviews, CES 2026

### Takeaway
XRAI TV is real enough to have a ~10-article help centre (updated October 2026) describing remote, Live Pause, PiP, casting, USB camera, speaker ID and translation. The product page still says "Coming 2026" with only a waitlist. There is no public price, no crowdfunding, no CES 2026 presence and no independent hands-on. It captions **speech from the HDMI audio** (or a USB camera mic), not on-screen game text. Nothing is published on HDCP, 4K/HDR/120Hz or latency.

### Cited Findings
- Product page: small HDMI box between source and TV; live captions + translation in 300+ languages; "Coming 2026", waitlist sign-up, no preorder/price/ship date; lists PlayStation, Xbox, Switch, legacy consoles, streaming services, live TV, Twitch/Kick, anime as sources; no HDMI specs, latency, offline/cloud or reviews (official) — [XRAI TV](https://xrai.glass/tv/)
- Help centre has an "XRAI TV" section: "The XRAI TV caption box: starting captions, settings, Live Pause, picture and sound, the remote and casting" (10 articles) (official) — [XRAI Docs](https://docs.xrai.glass/)
- "What is XRAI TV?" (updated 17 October 2026): box sits in the HDMI cable between a cable box, **games console** or laptop and the TV, "passes the picture through and overlays live captions". Can also show a USB camera or a screen cast over Wi-Fi Direct. Speaker ID labels and colours. Remote: Play/Pause starts captions, Menu opens settings. Pairs to an XRAI account via phone app or QR code. Boots straight into XRAI (official) — [What is XRAI TV?](https://docs.xrai.glass/tv/what-is-xrai-tv)
- Picture and sound: sources are HDMI in, USB camera or Cast. Picture-in-picture is supported. "Input" picks which audio is captioned (HDMI In or the USB camera mic). Programme sound can be muted while "Captions carry on". "Speak out" reads subtitles aloud. **No resolution, 4K, HDR, refresh rate, HDCP, latency or game-mode info** (official) — [Picture and sound](https://docs.xrai.glass/tv/xrai-tv-picture-and-sound)
- Troubleshooting: needs internet ("No internet connection" error, fix by Ethernet or Wi-Fi). Captions stop after an hour with no button press. "Netflix and similar apps protect their videos, and these can't be cast to XRAI TV". **HDCP over the HDMI input is not addressed** (official) — [Troubleshooting](https://docs.xrai.glass/tv/xrai-tv-troubleshooting)
- Translation: "can translate the captions into another language as people speak", with each line appearing "a moment after it is spoken". Spoken words only, **no on-screen text translation mentioned**. Language list not given on that page (official) — [Translate captions on XRAI TV](https://docs.xrai.glass/tv/translate-captions-on-xrai-tv)
- XRAI's app (same account ecosystem) lists **Russian** among transcription/translation languages. Listed in-app purchases: Premium $19.99, Premium annual $179.99, Ultimate $39.99, Pro Minute Packs $19.99–$79.99 (official app listing) — [XRAI Glass on App Store](https://apps.apple.com/us/app/-/id6447922836)
- XRAI knowledge base: conversation translation lets you pick "up to 10" spoken languages at once (official) — [What is XRAI?](https://knowledge.xrai.glass/what-is-xrai)
- No XRAI or XRAI TV mention found in CES 2026 roundups (Engadget, Counterpoint, IDC) — [Engadget CES 2026](https://engadget.com/general/everything-announced-at-ces-2026-130124802.html); [Counterpoint CES 2026 XR recap](https://counterpointresearch.com/en/insights/ces-2026-xr-and-smart-glass-announcements-recap)
- A HearingTracker forum thread running Jan–Nov 2026 on XRAI and captioning glasses never mentions XRAI TV (user reports) — [HearingTracker forum](https://forum.hearingtracker.com/t/captioning-glasses-e-g-xrai-state-of-market-as-of-jan-26/110090)
- XRAI AR2 glasses: $699 (official) — [XRAI AR2 store](https://xrai.glass/store/xrai-ar2/). An independent review measured caption lag of mostly 0.5–1 s — [513.toys review](https://513.toys/xrai-ar2/). A user reported XRAI cloud mode costs "a couple dollars an hour" — [HearingTracker forum](https://forum.hearingtracker.com/t/captioning-glasses-e-g-xrai-state-of-market-as-of-jan-26/110090)

### Inferences
- The box is cloud-dependent (an internet-required error exists, and it ties to an XRAI account and plan), so subscription costs likely apply. Box-specific pricing is unconfirmed.
- Because XRAI TV does ASR on audio, it would caption or translate **spoken** game dialogue (cutscenes) into Russian if Russian is a supported target, but not **text-only** dialogue boxes, which are common in JRPGs. This is a key mismatch for PS5 game translation.
- Since the docs say it "passes the picture through", the box probably needs a non-HDCP or HDCP-compliant path. A PS5 with HDCP on may produce a black screen or no captions unless XRAI is an HDCP-licensed repeater. Not documented.
- "Live Pause" suggests the box buffers the video, which implies it decodes and re-composites rather than doing a pure passthrough. That means added input lag and likely no 4K120/VRR passthrough. Unconfirmed.

### Gaps
- Price, ship date, regions, 4K/HDR/120Hz/VRR, HDCP behaviour, added latency, offline mode, whether Russian is a source/target on TV: none published.
- No Kickstarter/crowdfunding page found. No independent hands-on (CES 2026 or otherwise) found.

## Live-captioning HDMI boxes for deaf/hard-of-hearing and pro caption gear: anything consumer-priced that works with consoles?

### Takeaway
No consumer-priced inline "speech-to-text HDMI box for deaf TV viewers" was found apart from XRAI TV (unshipped). The professional equivalents are broadcast caption encoders and open-caption generators sold by quote/subscription and built around SDI. A Chinese conference appliance (Bijie/语像 VT) does real HDMI-in to HDMI-out bilingual subtitle overlay at 4K60 with ≤1 s latency, but it is aimed at meetings and not documented for consoles or Russian.

### Cited Findings
- AI-Media LEXI Encoder (UHD592), successor to Encoder Pro HD492, is an SDI caption encoder sold as hardware-as-a-service with a 12-month minimum, quote only. LEXI Voice costs $30/hr per language. A cheaper "Encoder Core" (EN537) exists (official/aggregator) — [AI-Media broadcast](https://www.ai-media.tv/solutions/broadcast/); [LEXI Voice](https://www.ai-media.tv/our-products/lexi-ai-powered-captioning-tool-kit/lexi-voice/); [SDI encoders](https://www.ai-media.tv/our-products/caption-delivery/sdi-input/)
- Link Electronics LEI-590-HCC-62 kit (open-caption generator + HDMI cross-converter) "allows for open captions to be generated on HDMI video". Price not shown in snippets (retailer) — [Markertek](https://www.markertek.com/product/lei-590-hcc-62/link-lei-590-hcc-62-sd-hd-sdi-open-caption-generator-and-closed-caption-decoder-w-hdmi-cross-converter-to-3ga-hd-sd-sdi); [Lowe's listing](https://www.lowes.com/pd/Unbranded-Link-Electronics-LEI-590-HCC-62-Open-Caption-Generator-and-Closed-Caption-Decoder-with-HDMI-Cross-Converter-to-3GA-HD-and-SD-SDI/5001036231)
- Caption Companion: 8-inch tablet captioner whose HDMI port **outputs captions** to a big screen. No account or internet needed. It is not a video-passthrough overlay (official) — [Premier Visual Voice](https://premiervisualvoice.com/product/caption-companion/)
- Bijie / 语像 VT02 and VT10 translation host: HDMI IN 4K@60. Bilingual subtitles are overlaid automatically on the HDMI input and sent out of HDMI OUT at 1080p, 2K or 4K. Recognition ≤800 ms, end-to-end ≤1 s. Private deployment. Audio source type unclear. Russian not mentioned. No price. Article dated 2026-10-29 (official vendor blog) — [必捷 Bijie blog](https://www.bijienetworks.com/news/technology-blog/bijie-ai-translation-vt-bilingual-subtitle/)
- AI-Media pitched real-time AI translation for professional AV at ISE 2026 (official) — [AI-Media ISE 2026](https://www.ai-media.tv/knowledge-hub/insights/real-time-ai-translation-for-professional-av-environments/)

### Inferences
- Pro caption gear is enterprise-priced, generally HDCP-incompatible and SDI-based, so it is unrealistic for a PS5 living-room setup.
- The Bijie VT is the nearest shipping hardware to the "HDMI box that overlays translated subtitles" concept. Its ASR seems to target meeting microphones, and its HDCP handling is unknown.

### Gaps
- No pricing for any pro device. No evidence that any of these work with PS5 (HDCP) or support Russian.
- Google/Apple accessories: none found. Live Caption features live on phones/TVs, not on HDMI accessories.

## Marketplaces (AliExpress/Taobao/Kickstarter/Indiegogo/Makuake): "HDMI subtitle translator / AI翻译盒 / 游戏翻译 采集卡 / 翻訳 HDMI ボックス"

### Takeaway
Searches in English, Chinese and Japanese found **no** crowdfunded or marketplace HDMI game-translation box. Chinese and Japanese results all point to PC/phone software plus a capture card. Kickstarter-type searches returned only software.

### Cited Findings
- Chinese search ("游戏翻译 采集卡 实时翻译 HDMI 盒子") returned capture cards (UGREEN CM410 1080p60, Elgato HD60 X, AVerMedia GC551) and PC/phone translators (Dango-Translator OCR/hook/voice, PlayTranslate), but no all-in-one box — [Dango-Translator](https://github.com/PantsuDango/Dango-Translator); [PlayTranslate](https://github.com/dominostars/playtranslate); [UGREEN CM410](https://www.lulian.cn/product/861.html)
- Chinese screen translators like 爱译客 Gaminik (overlays translation in-game styled) are software — [Gaminik](https://www.gaminik.cn/); open-source Android overlay-translator supports on-device/cloud OCR and offline LLMs — [overlay-translator](https://github.com/ciddwd/overlay-translator)
- Japanese search found no dedicated HDMI translation device; GameCap (PC tool) captures PC audio, transcribes/translates via cloud APIs, 30+ languages — [korben.info GameCap](https://korben.info/ja/gamecap-realtime-translated-subtitles-for-games.html)
- Kickstarter/Indiegogo-style search returned only software (Immersive Translate, Kodi add-ons, OwnTV feature request for AI live subtitles with delayed playback) — [OwnTV issue #356](https://github.com/ahXN00/OwnTV/issues/356); [Immersive Translate TV](https://immersivetranslate.com/en/video/tv-youtube-video-translator/)
- A Medium post ("Breaking Language Barriers: Towards Real-Time HDMI Translation for Japanese RPGs") describes an HDMI-in -> OCR/translate -> HDMI-out concept prototype (unverified: page returned 403, details only from search snippet) — [Medium/CodeX](https://medium.com/codex/breaking-language-barriers-towards-real-time-hdmi-translation-for-japanese-rpgs-0983af3e0638)
- Hackster "retro video game translation tablet" sends unaltered video to TV and runs OCR on a side tablet (DIY) — [Hackster](https://hackster.io/pjdecarlo/retro-video-game-translation-tablet-with-iot-edge-855244)

### Inferences
- If generic "AI translation HDMI box" listings exist on AliExpress/Taobao, they are most likely rebadged Android boxes that need a phone or cloud. No evidence was found of one marketed for consoles.

### Gaps
- Direct marketplace search (AliExpress/Taobao/Makuake/Indiegogo internal search) was not possible with available tools. Absence in web search is not proof of absence.

## Capture cards / HDMI devices with built-in AI translation (Elgato, AVerMedia, Magewell, Chinese 翻译采集卡)

### Takeaway
No capture card with on-device OCR or translation was found. The established pattern is a passthrough capture card plus software on a PC or phone. The game stays lag-free on the TV, and translations appear on the PC or phone, or overlaid in OBS. PS5 HDCP must be switched off.

### Cited Findings
- Search found no capture card shipping with built-in AI translation/OCR; all solutions are software consuming a capture-card feed (Interpreter offline JA->EN with MeikiOCR + Sugoi V4; Subwizard PS5 -> capture -> OCR -> Gemini overlay; GTA VI subtitle tools; bitiq) — [Interpreter](https://github.com/bquenin/interpreter); [Subwizard](https://github.com/alptuggurler/subwizard); [GTAVISubtitles](https://github.com/GraceLutz/GTAVISubtitles); [bitiq](https://github.com/eraykrkpnr/bitiq)
- Playto guide: the PS5 applies HDCP to game video, so you must switch HDCP off in system settings "before the card will see anything". Use a card with HDMI passthrough: "Play on the TV. Read on the PC." The preview window adds "a few dozen milliseconds", but there is no added lag on the TV path. No 4K/HDR/120Hz or language detail given (vendor guide) — [Playto](https://playto.dev/blog/console-games-real-time-translation/)
- Smart Translator (Steam) shipped an "HDMI console translation" mode (console -> capture card -> Windows PC -> TV) in its 13 Nov 2026 update. Details unverified (SteamDB page returned 403; title only) — [SteamDB patch notes](https://steamdb.info/patchnotes/26652832/)
- Live Translate (Steam, June 2026) is an offline audio and image translator that needs an 8 GB+ VRAM GPU. It is not capture-card specific — [Steam](https://store.steampowered.com/app/3812790/Live_Translate/)
- HDMI 2.0 capture cards top out at about 4K60. HDMI 2.1 models (e.g. Elgato 4K X) allow 4K120 (official) — [Elgato acronyms (JA)](https://www.elgato.com/jp/ja/explorer/products/capture/capture-card-acronyms-what-they-mean-and-why-they-matter/); [Elgato 4K X](https://www.elgato.com/ww/ja/p/game-capture-4k-x)
- Universal Game Translator captures HDMI through a capture card and uses Google Cloud Vision OCR. Local Tesseract performed poorly (developer blog via search) — [codedojo](https://www.codedojo.com/?p=2426)

### Inferences
- "No PC" is not met by this class, but it is the most mature and lowest-risk route, with zero added TV latency. 4K120/HDR passthrough depends on the specific card.

### Gaps
- Magewell / AVerMedia: no AI translation features found (not specifically searched in depth).

## Android TV boxes / mini-PCs / RK3588 boards with HDMI-IN as passthrough + overlay translator

### Takeaway
The hardware exists: Orange Pi 5 Plus and similar RK3588 boards have HDMI RX. Enabling it needs a device-tree overlay, newer ffmpeg, and has audio-capture gaps. No ready-made translation firmware or app was found. The closest no-PC alternatives are TV-side or Android TV apps: tos-subs on LG webOS (supports Russian), and PlayTranslation on Android TV via Remote Play.

### Cited Findings
- Orange Pi 5 Plus HDMI-in needs the `hdmirx` overlay (Armbian/Ubuntu). Then /dev/video nodes appear. ffmpeg needs a recent build. The media stack is "less mature". There is no ALSA card for HDMI-in audio (user reports) — [ubuntu-rockchip #772](https://github.com/Joshua-Riek/ubuntu-rockchip/discussions/772); [#1261](https://github.com/Joshua-Riek/ubuntu-rockchip/discussions/1261); [issue #830 (V4L2/OBS crashes)](https://github.com/Joshua-Riek/ubuntu-rockchip/issues/830?timeline_page=1); [Armbian HDMI-in audio](https://forum.armbian.com/topic/46280-hdmi-in-ok-what-about-hdmi-audio-input/)
- "Unplugged" firmware for RK3588 SBCs has an HDMI-input mode with subtitle track controls. It is a media-player appliance, not a translator — [unplugged-rk3588](https://github.com/spedagadi/unplugged-rk3588)
- tos-subs: LG webOS app that "reads the subtitles from the screen of whatever is connected over HDMI" and runs entirely on the TV. Google Gemini reads and translates the subtitle strip in one request with your own API key. 24 target languages including **Russian**, and a Russian UI. Install needs Developer Mode and sideloading. Tested on two LG models (webOS 5 and webOS 26). "Not yet widely tested". Latency and HDCP not covered (developer repo) — [tos-subs](https://github.com/tolgakurtuluss/tos-subs)
- PlayTranslation targets Android TV/Google TV boxes and supports PS5/Xbox/Switch via Remote Play or a capture card (search snippet; site content not retrievable) (unverified) — [PlayTranslation](https://playtranslation.com/). PS Remote Play on Android TV requires Android TV OS 12+ (official) — [PlayStation support](https://www.playstation.com/en-gb/support/games/remote-play-android-tv/)
- Console Translator (Android, Google Play) is listed for game translation (not verified) — [Google Play](https://play.google.com/store/apps/details?id=com.kyozx.consoletranslator&hl=en_US)

### Inferences
- tos-subs is the closest thing to "no PC, no phone, translation of on-screen PS5 text into Russian on the TV". It is software on the display, not an inline box. It is early-stage, LG-only, and cloud-dependent (Gemini). Because the TV is the HDCP sink, HDCP may not block it, but this is unverified.
- A DIY RK3588 inline box is feasible in principle. Its practical limits: HDCP must be off on the PS5, input is probably capped at 4K60 with no 120Hz/VRR, decoding and re-encoding add latency, and there is no turnkey software.

### Gaps
- Zidoo/Magicsee HDMI-in boxes: no translation software found (not searched in depth). No latency measurements for any HDMI-in SBC overlay pipeline.

## Projectors, monitors and TVs with built-in translation of HDMI input

### Takeaway
No projector or gaming monitor with built-in translation of the HDMI input was found. Samsung's Live Translate explicitly works only on antenna broadcast captions, not HDMI. The only TV-side HDMI translation found is the homebrew LG webOS app (tos-subs).

### Cited Findings
- Samsung Live Translate translates broadcaster closed captions and "works with antenna broadcast only" (2026 M80H, Vision AI page) (official) — [Samsung M80H](https://www.samsung.com/us/tvs/mini-led-tv/75-inch-mini-led-4k-tv-m80h-sku-un75m80hafxza/); [Samsung Vision AI](https://www.samsung.com/us/tvs/vision-ai-tv/)
- Samsung has filed a patent for real-time subtitle translation that doesn't wait for sentence end (filing, not a product) — [Patentlyze](https://patentlyze.com/patent/samsung-real-time-subtitle-translation-tvs/)
- No Dangbei/XGIMI/Hisense projector with HDMI-input AI subtitles found. A 2025 outlook only *predicted* this for 2026 (speculative) — [WeRateTech](https://www.weratetech.com/2025/11/projectors-2026-holograms-ai-and.html)
- XGIMI's CES 2026 AI product was glasses (MEMOMIND), not a translating projector — [Webull/XGIMI news](https://www.webull.com/news/14150891026203648)

### Inferences
- Built-in TV translation is limited to broadcast caption streams (text data). Translating arbitrary HDMI pixels or audio is not offered by major TV, monitor or projector brands as of Dec 2026.

### Gaps
- LG/Samsung smart monitors (Tizen/webOS) not checked individually. tos-subs might run on LG smart monitors running webOS (untested).

## AR glasses for captioning/translating game audio or on-screen text

### Takeaway
Captioning glasses can caption and translate **speech coming from the TV speakers** (TV captioning is mentioned in XRAI reviews), but they are built for conversation. They do not read on-screen game text, and most rely on a phone app plus cloud. Russian is supported on Even G2 (cloud) and Rokid (online). The XRAI app lists Russian. Meta Ray-Ban Display translation supports a limited language set.

### Cited Findings
- Even Realities G2: translation list of 33 languages includes **Russian** (not asterisked, so it displays). Requires internet through the app/cloud. Other Even pages say "31+" or "35+" (official, inconsistent) — [Even Realities translation glasses](https://www.evenrealities.com/translation-glasses). G2 priced around $599 (third-party) — [aiwearableglasses](https://www.aiwearableglasses.com/best-ai-glasses-for-live-subtitles/)
- Rokid Glasses: 89 languages online (ChatGPT/Microsoft engines). 5–8 offline languages, with Russian offline disputed: reseller lists RU, Taiwanese tech site omits it (independent/unverified) — [Notebookcheck](https://www.notebookcheck.net/Rokid-Glasses-are-lightweight-AR-smart-glasses-with-Micro-LED-displays-and-a-499-price-tag.1098756.0.html); [kocpc](https://en.kocpc.com.tw/?p=3421); [freedom251](https://freedom251.com/?p=841331)
- XRAI AR2 ($699) uses a paired smartphone app and cloud AI. Basic mode uses Apple's on-phone speech engine. Reviews say XRAI can caption TV content including live programming without CC. Accuracy degrades with background music and overlapping speakers (official + reviews + user reports) — [XRAI AR2](https://xrai.glass/store/xrai-ar2/); [HearingTracker review](https://www.hearingtracker.com/hearing-glasses/hear-with-your-eyes-five-ar-live-captioning-glasses); [VR Expert review](https://vrx.vr-expert.com/xrai-ar2-smart-glasses-review/); [forum](https://forum.hearingtracker.com/t/captioning-glasses-e-g-xrai-state-of-market-as-of-jan-26/110090)
- Meta Ray-Ban Display: translation help lists 20 languages, and call captions are English only (via search summary; help page content not retrievable) — [Meta help](https://www.meta.com/help/ai-glasses/955732293123641/)
- RayNeo AI glasses: live captioning and translation across 55 languages — [Hearing Review](https://hearingreview.com/hearing-products/amplification/assistive-devices/rayneo-launches-ai-smart-glasses-with-real-time-captioning-and-live-translation-across-55-languages); LEION HEY2: four-mic translation glasses with app — [LEION](https://leion.glass/products/leion-hey-2-smart-ar-glasses)
- Rokid listed at $522 (sale, regular $739) on Dec 2, 2026 (unverified listing price) — [hinty.eu](https://www.hinty.eu/blog/captioning-glasses)

### Inferences
- For PS5 use, glasses only help with **voiced** dialogue (cutscenes), and game music and SFX will hurt ASR accuracy. They do nothing for untranslated menus or text boxes. Nearly all need a phone, so they are not "phone-free".
- Camera-equipped glasses (Rokid, Meta) could in principle do visual text translation of the TV, but no evidence was found that this works continuously for game text.

### Gaps
- Not verified: INMO, Vuzix, and Google Android XR glasses language and Russian support; whether any glasses do on-device (phone-free) ASR for Russian; independent tests of glasses with game audio.
