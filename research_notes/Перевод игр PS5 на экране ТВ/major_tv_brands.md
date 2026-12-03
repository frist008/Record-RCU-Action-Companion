# Built-in AI translation and captions on major-brand TVs: do they work on HDMI sources (PS5)? (state as of Dec 2026)

Evidence levels used below: **[OFFICIAL]** = manufacturer manual, product page or support page; **[INDEPENDENT]** = third-party review, test or project with a documented test; **[USER]** = user or forum report; **[UNVERIFIED]** = secondary or aggregator claim that could not be traced to a primary source.

Bottom line across all brands: no built-in feature from Samsung, Sony/Google TV, TCL/Hisense (Google TV), Amazon Fire TV, Philips/Titan OS, Panasonic or Roku was found that translates on-screen game text or spoken dialogue from an HDMI console. The one official exception is **LG's "AI 자막" (AI Subtitles)**, which is limited to Korea. It works on HDMI input, but it needs a companion phone app, works only on 2025+ LG TVs and does not support Russian. It translates speech, not on-screen text. Unofficial webOS homebrew (tos-subs / TranslateOS) does real OCR and translation of PS5 subtitles over HDMI on LG TVs.

## Samsung Live Translate (2025/2026 TVs): HDMI, game consoles, languages, workarounds

### Takeaway
Samsung's own user guide is explicit **[OFFICIAL]**. Live Translate only translates **subtitle or caption text sent by the broadcaster**, and it only works when the input is TV (tuner) or Samsung TV Plus. It "is not compatible with all other external inputs or apps." So it cannot work on a PS5 over HDMI. It does not listen to audio or read pixels. No firmware update extending it to HDMI was found, and no source confirms Russian.

### Cited Findings
- **[OFFICIAL]** The Samsung TV user guide (covers 2025 and 2026 models; its codec tables are titled "2026 models" and "2025 models"; PDF generated 2026-05-29), section "Using Live Translate", says: "This feature automatically translates subtitles broadcast by broadcasters. It does not work if the broadcaster does not provide a subtitling service." It also says: "To use this function, the input signal must be TV or Samsung TV Plus. This function is not compatible with all other external inputs or apps." And: "This feature is supported only when the input source is TV. It does not work when external input or an app is in use." Further: "you are logged in to your Samsung account, and set a service provider." And: "Translation accuracy and reliability is not guaranteed. The feature may be changed, suspended, or terminated at any time." — [Samsung User Guide PDF](https://linqcdn.avbportal.com/documents/ffe72dad-dd5f-49f4-8914-1a116fb21f0c.pdf)
- **[OFFICIAL]** Settings in the same guide: Broadcast Language (auto-detect source), Translation Language ("Certain languages may need to be downloaded"), font size, position, and background. No languages are listed. — [Samsung User Guide PDF](https://linqcdn.avbportal.com/documents/ffe72dad-dd5f-49f4-8914-1a116fb21f0c.pdf)
- **[OFFICIAL]** The Samsung US Vision AI page, footnote 5, says: "Works with antenna broadcast only." It adds: "Available languages vary and may require download. Translation accuracy not guaranteed." It lists no languages. — [Samsung US – Samsung Vision AI](https://www.samsung.com/us/tvs/smart-tv/samsung-vision-ai)
- **[OFFICIAL]** The Samsung US Vision AI TV page says: "Feature available when watching a broadcast with closed captioning, provided by antenna input." — [Samsung US Vision AI TVs](https://www.samsung.com/us/tvs/vision-ai-tv/) (via search snippet)
- **[OFFICIAL, secondary snippet]** Samsung France's 2024→2025 UI guide reportedly limits it to terrestrial TV (TNT) and Samsung TV Plus. — [Samsung FR guide](https://www.samsung.com/fr/support/tv-audio-video/nouvelles-fonctionnalites-tv-samsung-2025/) (seen only via search summary; not fetched)
- **[UNVERIFIED]** CES 2025 coverage said the TV feature would support 7 languages, without naming them. Later sources say 8 or 10. — [NewsBytes](https://www.newsbytesapp.com/news/science/ces-samsung-introduces-live-translate-feature-to-2025-tv-lineup/story); [CEO Today](https://www.ceotodaymagazine.com/2025/01/samsung-introduces-live-translation-for-tvs-at-ces-2025/); [GSMArena](https://www.gsmarena.com/the_vision_ai_companion_on_2025_samsung_tvs_can_answer_questions_and_translate_dialog-news-70243.php)
- **[UNVERIFIED]** One French blog claims it works on "live streams including HDMI." This contradicts every official Samsung source above and should be treated as wrong. — [LeBigData](https://www.lebigdata.fr/ces-2025-live-translate-debarque-sur-les-smart-tv-de-samsung)
- Russian: Samsung's **phone** Live Translate language list includes Russian. No TV source was found listing Russian. — [Samsung AU phone Live Translate](https://www.samsung.com/au/support/mobile-devices/how-to-use-live-translate-for-phone-calls-on-the-galaxy-s24/) (phone only, not TV)

### Inferences
- Live Translate is architecturally a **caption-text translator**. It translates CC or subtitle data multiplexed into the broadcast stream (and Samsung TV Plus streams). HDMI from a PS5 carries no separate caption text track (game subtitles are burned into the video). So even a firmware "unlock" for HDMI would have nothing to translate without adding OCR or ASR. This is an inference from the manual wording "translates subtitles broadcast by broadcasters."
- Workarounds via HDMI-CEC, Samsung Gaming Hub or Smart View: none would help. Gaming Hub is cloud streaming (an app), and the manual excludes "apps." Smart View or screen mirroring is also an app or external input. No user report of any of these working was found.

### Gaps
- No Reddit, AVSForum or AVForums thread was found in which a user explicitly tests Live Translate with a console. Search engines surfaced none. The official exclusion is strong enough that such tests are moot.
- The exact Live Translate TV language list (and whether Russian is included) could not be found in any official source.
- No evidence of a 2026 firmware update changing source restrictions.

## Samsung Vision AI Companion ("translate dialog") and Click to Search: what works on HDMI sources

### Takeaway
The "translate dialog" claim in Vision AI Companion coverage is Live Translate under a new name, with the same broadcast-only limits. The manual says the content-aware parts of Vision AI Companion ("While Viewing" recommendations, Click to Search) are **not supported on external inputs or apps**, except Live TV through a set-top box or receiver. **[OFFICIAL]** No reviewer was found showing it working on a console.

### Cited Findings
- **[OFFICIAL]** "Using Vision AI Companion While Viewing: When watching Live TV or Samsung TV Plus… This feature is supported when watching Live TV using an antenna, cable TV receiver / set-top box, or satellite receiver / set-top box, and is not supported by other external inputs or apps." — [Samsung User Guide PDF](https://linqcdn.avbportal.com/documents/ffe72dad-dd5f-49f4-8914-1a116fb21f0c.pdf)
- **[OFFICIAL]** "Using Click to Search… This feature is supported in Live TV and Samsung TV Plus only… not supported by other external inputs or apps." Sub-features are Watch Next, Who's On, Search and Recommendation, and Conversational AI Chatbot. None are translation features. — [Samsung User Guide PDF](https://linqcdn.avbportal.com/documents/ffe72dad-dd5f-49f4-8914-1a116fb21f0c.pdf)
- **[OFFICIAL]** On other sources, the AI button only opens the general Vision AI Companion chatbot ("explore various AI features"), which is not screen-aware. — [Samsung User Guide PDF](https://linqcdn.avbportal.com/documents/ffe72dad-dd5f-49f4-8914-1a116fb21f0c.pdf)
- **[UNVERIFIED/press]** GSMArena: "The Vision AI Companion on 2025 Samsung TVs can answer questions and translate dialog." This is a rewrite of the press release and contains no hands-on test. — [GSMArena](https://www.gsmarena.com/the_vision_ai_companion_on_2025_samsung_tvs_can_answer_questions_and_translate_dialog-news-70243.php)
- **[UNVERIFIED]** Several windowsforum.com posts about Vision AI Companion appear AI-generated and add no testing. Ignore them. — [windowsforum example](https://windowsforum.com/threads/samsung-vision-ai-companion-multi-agent-ai-on-2025-tvs.389020/)

### Inferences
- An HDMI set-top box counts as "Live TV" only because Samsung matches it to a service-provider program guide (the "set a service provider" requirement). A PS5 on HDMI has no such program-guide match, so it falls under "other external inputs."

### Gaps
- No FlatpanelsHD, RTINGS, Tom's Guide or The Verge hands-on was found that explicitly tested Vision AI features on an HDMI game console.

## LG webOS 25/26: AI features that read HDMI content, and LG "AI 자막" real-time translation

### Takeaway
LG is the only major brand with an **official** feature that works on HDMI: **"LG AI 자막" (AI Subtitles)**, launched April 2025. It translates or captions **speech** from antenna and HDMI sources, using a companion phone app. It is Korea-only, works on 2025+ TVs, and supports Korean, English, German, French, Portuguese, Italian and Spanish (no Russian; Korean as a source is not translated). Separately, **unofficial** webOS homebrew (tos-subs, forked from TranslateOS) does real OCR and Gemini translation of PS5 subtitles over HDMI on LG TVs, with about 1.3 s latency and Russian as a target. Nothing was found showing AI Concierge, AI Search, Copilot or Voice ID reading HDMI content for translation.

### Cited Findings
- **[OFFICIAL]** An LG Korea product page (QNED AI 2025, 75QNED65ABA) says AI 자막 "recognizes speech of content without subtitles and translates foreign languages in real time." It also says: "안테나 및 HDMI 입력 콘텐츠 시청 시 사용 가능한 기능입니다" (available when viewing antenna and HDMI input content). Requirements: the LG AI 자막 phone app, with the phone and TV on the same network. The feature may stop if the app goes to the background. Supported phones: iOS 17+ (iPhone 14+ recommended) or Galaxy S23+. Languages: Korean, English, German, French, Portuguese, Italian, Spanish. "한국어를 타 언어로의 번역은 지원하지 않습니다" (Korean into other languages not supported). The feature may be changed or discontinued without notice. — [LG Korea product page](https://www.lge.co.kr/product/care-solutions/tvs/75qned65aba-stand)
- **[OFFICIAL – developer replies in store]** In App Store replies, the developer says: "현재 HDMI로 연결된 외부 기기와 TV 채널 시청(실시간 방송)에서 자막을 지원" (currently supports external HDMI devices and live TV channels). In another reply: "현재 25년형부터 지원이 가능합니다" (2025 model-year TVs onward). Streaming apps such as Netflix are not yet supported. Version history: 1.0.0 on 21 Apr 2025, 1.0.1 (Italian) in May 2025, 1.0.2 in Aug 2025, and 2.0.1 on 20 April (2026 presumed; adds Auto mode, Korean subtitles and TV subtitle display settings). Rating is 3.3/5 from 9 ratings. One user reports the app stalling after the speech model loads. The first connection downloads the subtitle model (about 3 min). — [App Store KR – LG AI 자막](https://apps.apple.com/kr/app/lg-ai-%EC%9E%90%EB%A7%89/id6743421947); [Google Play – LG AI 자막](https://play.google.com/store/apps/details?id=com.lg.aisubtitle&hl=en) (updated 14 Apr 2026 per search snippet)
- **[INDEPENDENT – open-source project with documented test]** **tos-subs** (GitHub, AGPL-3.0, © 2026, v0.5.0, forked from TranslateOS) describes itself as "Real-time game subtitle translation on your LG webOS TV. No PC, camera or capture card needed — everything runs on the TV over HDMI (PS4/PS5, Xbox, Switch, PC)." It sends a crop of the subtitle strip to Google Gemini (with the user's own API key), and the model "both reads and translates." Targets cover 24 languages, **including Russian**. It requires Developer Mode and Key Server, and is installed via the webOS CLI (no root mentioned). Tested on LG 55QNED7EB3C (webOS 26 / 11.2.0) "Working" and LG 50UN73006LA (webOS 5.6.2) "Working". Limitations: "Quality depends on Gemini"; needs fonts for the target script; not widely tested; 0 stars. — [GitHub tos-subs](https://github.com/tolgakurtuluss/tos-subs)
- **[INDEPENDENT – documented test]** The upstream **TranslateOS** (Turkish) samples the screen at about 2–3 fps and translates English to Turkish only. Turkish appears "about 1–1.5 s after the subtitle", with a median of 1.3 s. Tested with GTA V on PS5 on an LG QNED TV: a 10-minute session, 570 frames, 47 subtitles, all translated with 0 errors. HDCP/HDR/DRM behaviour is not documented. — [GitHub TranslateOS](https://github.com/emrah-aydin/TranslateOS)
- **[OFFICIAL / press]** LG's 2026 webOS 26 marketing highlights Voice ID and AI Concierge. Translation is not listed. — [CSI Magazine – LG 2026 AI TV range](https://csimagazine.com/csi/LG-unveils-2026-AI-TV-range.php)
- **[press]** Korean press in Jan 2025 framed the market as "real-time translation Samsung vs voice recognition LG." — [Seoul Shinmun](https://www.seoul.co.kr/news/economy/IT/2025/01/07/20250107013003)

### Inferences
- That tos-subs and TranslateOS work in Developer Mode without root implies webOS exposes a screen-capture path for HDMI video to dev-mode apps. This is the key technical enabler missing on other platforms. The exact Luna API was not documented on the pages read. The PS5's HDCP is apparently not blocking capture on the tested setup (TranslateOS's PS5 test succeeded), but this is untested for HDR or other configurations.
- LG AI 자막 almost certainly takes TV audio (ASR on the phone, with the model downloaded to the phone) rather than OCR. So it would translate **spoken dialogue** from a PS5, not on-screen text. Target language appears to be Korean-market oriented. Russian is unsupported either way.
- AI 자막 is not marketed outside Korea. Availability on non-Korean LG TVs or app stores is unconfirmed.

### Gaps
- No user reports were found (Korean blogs or forums) specifically testing LG AI 자막 with a game console.
- No official LG announcement was found of a global real-time translation or subtitle feature for 2026–2027.
- Copilot on LG and AI Concierge: no evidence either way about reading HDMI frames. Nothing suggests they are screen-aware on HDMI.

## Google TV / Gemini for TV (Sony Bravia, TCL, Hisense): screen-context or translation on HDMI inputs

### Takeaway
As of Google's current help page, Gemini for Google TV has **no screen-context ("ask about what's on screen"), translation or caption feature** for any source, HDMI included. Its features are content discovery, Connected Apps, Deep dives, Briefs, image and video generation, Photos, and picture and sound settings control on select TCL models. **[OFFICIAL]** No Circle-to-Search equivalent exists on TVs.

### Cited Findings
- **[OFFICIAL]** Google TV Help, "Do more with Gemini on Google TV": the page lists natural-language search, Connected Apps (Photos, Home, Spotify, YouTube Music, Netflix), Deep dives, Briefs, Nano Banana/Veo generation (TCL only, US), Photos search, and voice control of picture and sound (US; TCL QM9K, X11L, QM9L, QM8L, RM9L). It does not mention screen context, translation, captions or HDMI. New-experience devices: Chromecast with Google TV 4K, Google TV Streamer, Sony BRAVIA 4K Google TVs, TCL 4K QLED/QD-Mini LED, and Walmart onn. — [Google TV Help](https://support.google.com/googletv/answer/16522213?hl=en)
- **[press]** At CES 2026, Google announced Gemini settings control ("dialogue is lost," "screen too dim"), Nano Banana/Veo and Photos slideshows. None of these involve translation. — [Tom's Guide](https://www.tomsguide.com/tvs/google-tv-just-got-even-better-with-some-big-upgrades-through-gemini); [9to5Google, June 2026](https://9to5google.com/2026/06/11/google-tv-gemini-settings-controls/)
- **[USER]** A Google TV community thread reports that Gemini on TV says it switched inputs, but nothing happens. A responder says the feature is not available. This shows weak HDMI or input integration. — [Google TV Community](https://support.google.com/googletv/thread/367261299/gemini-won-t-change-input-source?hl=en)
- **[press]** Sony Bravia (Android TV 14) received Gemini early in Oct 2025. — [Android Authority](https://www.androidauthority.com/gemini-for-tv-sony-bravia-3608500/); [AndroidHeadlines](https://www.androidheadlines.com/2025/10/google-gemini-ai-android-google-tv-rollout-sony-bravia.html)

### Inferences
- On Android TV and Google TV, HDMI is a hardware video plane (TV Input Framework / tunneled playback). Third-party apps cannot read its frames, and HDCP content is protected. So no Play Store app can OCR a PS5 on these TVs. This is general platform knowledge, not sourced in this session; treat it as background.
- Sony Bravia 2025/2026 has no translation feature beyond Gemini and Google Assistant. No Sony-specific caption or translation feature was found.

### Gaps
- No user report of any Google TV translation of HDMI content was found, which is consistent with the feature not existing.

## Other brands: Amazon Fire TV (Alexa+ screen context; Panasonic Fire TV), Philips/Titan OS, Roku

### Takeaway
No evidence was found of any HDMI-content translation or captioning feature on Fire TV (including Alexa+), Philips/Titan OS, Panasonic or Roku. Fire TV's HDMI-IN (Cube) lets Alexa overlays appear over HDMI. That does not show Alexa+ can "see" HDMI content.

### Cited Findings
- **[INDEPENDENT, older (Fire TV Cube 3)]** AFTVnews says that with the HDMI IN device being viewed, "you still have full access to Alexa and all of the voice assistant's usual Fire TV overlays." That is overlay only; screen understanding is not claimed. — [AFTVnews](https://www.aftvnews.com/everything-there-is-to-know-about-the-hdmi-in-port-on-the-fire-tv-cube-3/)

### Inferences
- Alexa+ "what's on screen" questions most likely rely on metadata from Fire TV's own playback (what title is playing) rather than pixel analysis, so they would not cover a PS5 on HDMI. This is unverified.

### Gaps
- No official or user source was found on Alexa+ screen-context behaviour with HDMI inputs.
- Philips (Titan OS / Google TV), Panasonic (Fire TV / My Home Screen) and Roku: searches surfaced nothing about AI translation or captions of HDMI content. No evidence that such features exist.

## Workarounds people use to translate console games on these TVs

### Takeaway
Real-world approaches are: (1) a **phone camera translator** (Google Translate or Lens camera mode) pointed at the TV, which is simple but clunky; (2) a **capture card + PC OCR translator** with overlay (PS5 needs HDCP off); (3) **PS Remote Play to a PC or phone + screen OCR** (e.g., the commercial PlayTranslation, Interpreter); (4) on LG only, the **webOS dev-mode homebrew tos-subs / TranslateOS**, which runs on the TV itself; (5) in Korea on 2025+ LG, the official **AI 자막** app for speech.

### Cited Findings
- **[USER]** PSNProfiles: users translate Japanese PS5 games with the Google Translate phone app's camera mode. Another user says pointing a phone is "not very efficient." — [PSNProfiles forum](https://forum.psnprofiles.com/topic/162632-how-to-translate-japanese-games-on-ps5/)
- **[USER]** RetroGameTalk thread on using Google Lens for games. — [RetroGameTalk](https://retrogametalk.com/threads/using-google-lens-to-translate-games.6958/). On ResetEra, a player says Lens is "definitely a hassle… sometimes it takes a couple tries." Another reports a capture card with a Cloud Vision tool "worked." — [ResetEra](https://www.resetera.com/threads/interpreter-offline-screen-translator-for-japanese-retro-games-just-released-github.1396267/)
- **[INDEPENDENT/vendor guide]** Playto guide: the console goes to a capture card and then to the PC, and a screen translator reads the OBS preview window. "PS5 needs HDCP off." No modding needed. — [Playto](https://playto.dev/blog/console-games-real-time-translation/)
- **[VENDOR claim]** PlayTranslation reads subtitle text via OCR "in real-time (under 150ms)" through Remote Play or a USB HDMI capture card. Not independently verified. — [PlayTranslation](https://playtranslation.com/)
- **[INDEPENDENT/open source]** Interpreter (bquenin) does window capture, OCR, translation and an overlay. Its owocr backend can use Google Lens, at about 1–2 s per frame. — [GitHub Interpreter](https://github.com/bquenin/interpreter)
- **[INDEPENDENT]** tos-subs / TranslateOS on LG webOS: on-TV, no PC; Russian is among tos-subs targets; about 1.3 s latency in the PS5 GTA V test. — [tos-subs](https://github.com/tolgakurtuluss/tos-subs); [TranslateOS](https://github.com/emrah-aydin/TranslateOS)

### Inferences
- For a Russian speaker with a PS5 in Dec 2026, the only routes that put a translation **on the TV itself** are: LG webOS homebrew (tos-subs, Russian supported, dev mode plus a Gemini API key), or a PC/capture-card or Remote Play overlay sent back to the TV. No Samsung, Sony, TCL, Hisense, Philips, Panasonic or Fire TV built-in feature does it.
- Any product that wants to do this on Samsung or Google TV must sit outside the TV (capture card, Remote Play, or a camera). LG webOS is the only major platform where third-party on-TV HDMI capture has been demonstrated, and it is unofficial.

### Gaps
- No Russian-language (4PDA, Habr, iXBT) user reports were surfaced in the searches run. Coverage of Russian forums is therefore missing.
- How long the tos-subs approach keeps working on future webOS firmware, and whether LG might block the capture path, is unknown.
