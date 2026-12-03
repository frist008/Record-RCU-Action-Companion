# Asian-market TVs (China / Japan / Korea) with AI real-time subtitles/translation — do they work on HDMI (PS5)?

State as of 2026-12-03. Research budget: ~17 tool calls, so coverage is uneven. Searches in Chinese, Japanese and Korean. Evidence levels used: **[OFFICIAL]** = manufacturer page/spec/support doc; **[REVIEW]** = independent press/review; **[USER]** = user reports/forums/app-store reviews; **[UNVERIFIED]** = aggregator/SEO or unconfirmed.

## 1. Which Asian-market TV feature is confirmed to work on HDMI input?

### Takeaway
The only feature found with an official statement that it works on HDMI input is LG Korea's "AI 자막" (AI Subtitles) for 2025+ LG TVs. It does ASR on the audio and translates it in real time, but it needs a companion smartphone app ("LG AI 자막"). LG's Korean product pages say outright that it works "on antenna and HDMI input content". Its listed languages are Korean, English, German, French, Portuguese, Italian and Spanish, so **Russian and Chinese are not supported**. Nothing found confirms use with a game console specifically. Samsung Korea's "실시간 번역" (Live Translate) is officially **broadcast-only** (external inputs and apps are excluded) and only translates subtitles the broadcaster sends.

### Cited Findings
**LG (Korea): "AI 자막" / LG AI Subtitle app**
- [OFFICIAL] LG Korea product page (55UA7500ENA, a 2025-05 model) describes the feature as "실시간 AI 자막으로 콘텐츠 시청을 더 편리하게" ("real-time AI subtitles make watching content easier"). It says: "자막을 지원하지 않는 콘텐츠의 음성을 인식해 외국어를 실시간으로 번역할 수 있습니다", meaning it recognises the speech of content without subtitles and translates the foreign language in real time. — [LG Korea product page](https://www.lge.co.kr/product/care-solutions/tvs/55ua7500ena-stand)
- [OFFICIAL] Supported inputs: "안테나 및 HDMI 입력 콘텐츠 시청 시 사용 가능한 기능입니다" ("available when watching antenna and HDMI-input content"). — [LG Korea product page](https://www.lge.co.kr/product/care-solutions/tvs/55ua7500ena-stand). The same wording appears on the QNED page: [LG QNED AI 86QNED65ABA](https://www.lge.co.kr/product/care-solutions/tvs/86qned65aba-wall)
- [OFFICIAL] Languages: "한국어, 영어, 독일어, 프랑스어, 포르투갈어, 이탈리아어, 스페인어를 지원합니다. 다만, 한국어를 타 언어로의 번역은 지원하지 않습니다." (Korean, English, German, French, Portuguese, Italian and Spanish are supported, but Korean cannot be translated into other languages.) Russian, Chinese and Japanese are not listed. — [LG Korea product page](https://www.lge.co.kr/product/care-solutions/tvs/55ua7500ena-stand)
- [OFFICIAL] Requirements: install the "LG AI 자막" app on a phone on the same network as the TV. The feature may stop if the app goes to the background. Supported phones are iOS 17+ (iPhone 14+ recommended) or Galaxy S23+. Performance "may differ by input data and language", and the feature can be changed or ended without notice. — [LG Korea product page](https://www.lge.co.kr/product/care-solutions/tvs/55ua7500ena-stand)
- [OFFICIAL/USER] App Store (KR) listing for "LG AI 자막" by LG Electronics. The developer told a G5 owner: "현재 HDMI로 연결된 외부 기기와 TV 채널 시청(실시간 방송)에서 자막을 지원하고 있습니다" ("subtitles currently work with HDMI-connected external devices and live TV channels"). Streaming apps such as YouTube, Netflix and LG Channels show "unsupported app". The developer says support starts with 2025 model-year TVs (a 2023 TV is not supported). On first connection the app downloads a speech model, which takes about 3 min. Version history: 1.0.0 on 2025-04-21, Italian added in 1.0.1 (2025-05-14), and 2.0.1 (dated "April 20", year not shown, presumably 2026) added Korean subtitles, an auto setting and a TV subtitle display setting. No reviews mention game consoles. — [App Store KR](https://apps.apple.com/kr/app/lg-ai-%EC%9E%90%EB%A7%89/id6743421947)
- [OFFICIAL] An Android version exists on Google Play (package com.lg.aisubtitle). — [Google Play](https://play.google.com/store/apps/details?id=com.lg.aisubtitle&hl=en_US)
- [UNVERIFIED] AppAdvice gives the release date as April 20, 2025, which conflicts slightly with the App Store's 1.0.0 date of April 21, 2025. — [AppAdvice](https://appadvice.com/app/lg-ai-ec-9e-90-eb-a7-89/6743421947)
- Not to be confused with LG U+'s IPTV set-top box "AI 자막" (a carrier service with subtitles generated within about 10 minutes of broadcast, not real time and not HDMI-in). — [Hankyung](https://www.hankyung.com/article/202409034241i)

**Samsung (Korea): "실시간 번역" / Live Translate**
- [OFFICIAL] Samsung Korea service page (2025): "온디바이스 AI가 콘텐츠 속 자막을 감지하고 원하는 언어의 자막으로 즉시 번역하여 보여줍니다" (on-device AI detects the subtitles in the content and translates them instantly into the chosen language). It also says: "입력 신호가 TV일때만 지원되며, 셋톱박스 등 외부입력 및 앱에서는 동작하지 않습니다" (only supported when the input is TV; it does not work on external inputs such as set-top boxes, or in apps). It translates only subtitles "방송사에서 전송하는" (sent by the broadcaster). TV Plus and data broadcasts are supported from August. Accuracy is not guaranteed. — [Samsung Service KR](https://www.samsungsvc.co.kr/solution/4001135)
- [REVIEW] Korean press (2025-03) reported Samsung TV "클릭 투 서치·자막 실시간 번역" (Click to Search and real-time subtitle translation). — [Daum/news](https://v.daum.net/v/20250311083740824)
- [REVIEW] Nikkei xTECH notes Samsung's real-time conversion of foreign-language subtitles into Korean. — [Nikkei xTECH](https://xtech.nikkei.com/atcl/nxt/column/18/03031/012000036/)
- Note: one search-engine summary claimed Samsung's feature works "in specific console games". The official page I fetched does not say that, and it explicitly excludes external inputs. Treat that claim as a summariser error.

### Inferences
- How LG's feature most likely works: the TV sends audio (whatever the current source is, including HDMI) to the phone app, the phone runs ASR and translation (the app downloads a ~3-min speech model to the phone), and the result is sent back to the TV for display. Two things point to this: the phone requirements (iPhone 14+/Galaxy S23+) and the speech-model download. LG has not documented this architecture. Because the feature works on audio rather than OCR, on-screen game text (UI, menus, unvoiced dialogue) would **not** be translated. Only voiced dialogue would.
- For the stated proof of concept (English→Russian or English→Chinese), **no Korean-market TV qualifies**: LG has no Russian or Chinese, and Samsung excludes HDMI.
- Samsung's design translates broadcast caption streams (text) and needs no ASR, which is why it cannot work on HDMI.

### Gaps
- No independent review or user report found of LG AI 자막 with a PS5 or any game console, and no latency figures.
- Unclear whether "LG AI 자막" is available or functional outside Korea, or whether the same feature appears in other countries' webOS 2025/2026 lineups under another name. The listing found is on the KR App Store.
- Unclear which languages are source versus target. The page lists 7 languages and says only Korean→others is unsupported. Whether English→Korean is the main path, or English→German etc. also works, is not specified.
- I did not check whether Samsung's 2026 Korean models extended Live Translate to HDMI or added an ASR mode.

## 2. Chinese brands (Huawei, Xiaomi, Hisense, TCL, Skyworth/Coocaa, Changhong, Konka, Honor): AI字幕 on HDMI?

### Takeaway
Huawei Vision / 智慧屏 does have built-in "AI字幕" (ASR subtitles from any playing audio), but Huawei's official support page states that it is **unavailable when an HDMI set-top box is connected**. It supports only Chinese and English, and it **does not translate**. For Xiaomi, Hisense, TCL and other Chinese TV brands, I found no official or independent evidence of a TV-side real-time subtitle or translation feature that works on HDMI. Their AI subtitle features found so far are on phones (Xiaomi HyperOS, Huawei HarmonyOS) or are LLM voice assistants (Hisense 星海, TCL 小T/Gemini).

### Cited Findings
**Huawei Vision / 智慧屏**
- [OFFICIAL] Huawei support doc "华为智慧屏如何设置智慧屏AI字幕". It applies to many Vision/智慧屏 models (S6 Pro, Vision 6, D, S5 Pro, V6, B7 series, etc.) on HarmonyOS 2.1/3.0/3.1/4.0/4.2/4.3. Use case: "当您在智慧屏上观看无字幕视频、直播或收听音频时，可开启AI字幕功能" (turn on AI字幕 when watching unsubtitled video or live streams, or listening to audio). Languages: "仅支持中文和英文" (Chinese and English only). No Chinese-English translation: subtitles are only displayed in sync. **"HDMI连接机顶盒时，AI字幕功能不可用。"** (AI字幕 is unavailable when a set-top box is connected over HDMI.) Enable it at Settings > 智慧助手 > 智慧语音 > AI字幕, or with the voice command "打开AI字幕". — [Huawei support](https://consumer.huawei.com/cn/support/content/zh-cn15907486/)
- [OFFICIAL] The Huawei Vision 智慧屏 3 product page lists AI camera features but no AI字幕 translation. — [Huawei Vision 3](https://consumer.huawei.com/cn/huawei-vision/3/)
- [USER/UNVERIFIED] An open-source project, "大字幕" (dazimu), works around the limit for HDMI set-top boxes. It feeds the set-top box's HDMI into a USB capture card and the 智慧屏 app enlarges the burned-in subtitles. The author notes that the TV only sees a plain HDMI video signal, so the TV's own subtitle settings do not apply. — [GitHub yinguobing/dazimu](https://github.com/yinguobing/dazimu)
- [REVIEW, older 2021] HarmonyOS "AI字幕" with Japanese→Chinese translation was popular, but on phones and tablets, not on smart screens. — [Zhihu 2021](https://zhuanlan.zhihu.com/p/379929196); [CSDN 2021](https://blog.csdn.net/weixin_39622399/article/details/117381068)

**Xiaomi**
- [OFFICIAL] Xiaomi "AI subtitles" FAQs cover phones (e.g. Xiaomi 14T Pro): real-time captions and translation during video and video calls, in multiple languages. Nothing found for Xiaomi TVs. — [Mi FAQ (14T Pro languages)](https://www.mi.com/sa-en/support/faq/details/KA-536505/); [Mi TW FAQ](https://www.mi.com/tw/support/faq/details/KA-504735/)
- [REVIEW, 2023] A review of the HyperOS upgrade on the Xiaomi TV S Pro Mini LED covers device interconnection and casting, not subtitles. — [ifeng](https://i.ifeng.com/c/8VuChvKKg8Q)

**Hisense**
- [REVIEW] The 星海 (Xinghai) LLM (March 2024) and its DeepSeek integration (February 2025) are documented for voice dialogue, content creation and search. No real-time subtitle or translation feature was found. — [GeekPark](https://www.geekpark.net/news/332380); [Tencent News 2025-02](https://news.qq.com/rain/a/20250212A04UF400)

**TCL**
- [REVIEW] At CES 2025, TCL announced that Google Gemini would come to its overseas flagship TVs. No translation feature was confirmed. The domestic "小T" assistant has no subtitle translation in reports found. — [Yicai](https://www.yicai.com/news/102430350.html); [36Kr](https://eu.36kr.com/zh/p/3076954041922178)

**Skyworth/Coocaa, Changhong, Konka, Honor, projectors (Xiaomi, XGIMI, Dangbei, Hisense/Vidda)**
- [REVIEW] Chinese 2025–2026 projector buying guides list HDMI ports, AI picture processing and voice assistants. None mentions AI subtitles on HDMI sources. — [Sina CES 2025 projectors](https://finance.sina.com.cn/tech/roll/2025-01-11/doc-ineeqwqx4423006.shtml); [Zhihu 2026 projector guide](https://zhuanlan.zhihu.com/p/283488688)

**Third-party HDMI workarounds surfaced in Chinese searches (not TV features)**
- [UNVERIFIED, vendor claims] XRAI TV is a box between the HDMI source and the TV that claims AI captions and translation for PlayStation/Xbox/Switch. — [XRAI TV](https://xrai.glass/tv/)
- [UNVERIFIED, vendor claims] PlayTranslation uses a capture card plus OCR to translate PS/Switch on-screen text. — [PlayTranslation](https://playtranslation.com/)
- [UNVERIFIED, vendor claims] "Smart Translator" (Steam) advertises HDMI console translation via a capture card. — [Steam news](https://store.steampowered.com/news/app/4987360/view/714543833176605525)

### Inferences
- The Huawei restriction likely comes from Android/HarmonyOS TV architecture. HDMI audio is routed through the TV SoC's hardware path (TIF/HDMI passthrough), not the app audio mixer that system-level ASR taps. This is probably why phone-style "AI字幕" features rarely reach HDMI inputs on Chinese TVs, and it is consistent with the dazimu author's note. This is my inference, not an official explanation.
- Even where Huawei's feature works (built-in apps), it offers no translation and no Russian, so it is irrelevant for English→Russian.

### Gaps
- No Chinese-forum (知乎, 贴吧, smzdm, Bilibili) user reports found of any Chinese TV doing AI subtitles on an HDMI or console input. Searches returned nothing relevant, which is weak negative evidence, not proof of absence.
- Not checked: HarmonyOS 5.x/NEXT smart screens (2025–2026). The support doc lists up to HarmonyOS 4.3, so it is unclear whether newer Vision models changed the HDMI restriction or added translation.
- Not verified: whether 2025–2026 Xiaomi TVs (HyperOS 2/3) or Hisense/TCL 2026 domestic models added "AI字幕" or "AI实时翻译". No official page found.

## 3. Japan: REGZA, Sharp AQUOS, Sony, Panasonic

### Takeaway
No Japanese-market TV from 2023–2026 was found with real-time subtitle translation, on HDMI or elsewhere. REGZA's generative AI is a voice navigator and content-discovery feature, and Sharp's 2026 "AQUOS AI" is a conversational help and assistant service. Neither translates subtitles.

### Cited Findings
- [REVIEW] TVS REGZA's generative AI ("生成AIボイスナビゲーター") is for natural-language TV operation and content search. Nikkei xTECH mentions subtitle translation only as Samsung's feature, not REGZA's. — [Nikkei xTECH](https://xtech.nikkei.com/atcl/nxt/column/18/03031/012000036/)
- [OFFICIAL] REGZA's official account shows a trick for mapping the "My.Choice" button to toggle subtitles: on/off for broadcast captions, not translation. — [REGZA on X](https://x.com/regza_official/status/2008037274660000007)
- [OFFICIAL] Sharp's 2026 AQUOS lineup introduces "AQUOS AI": conversation with the TV and a "使い方ヘルプ" (how-to help) service that started 2026-05-23. No translated subtitles. — [Sharp blog 2026-06-19](https://blog.jp.sharp/2026/06/19/57887/)
- [USER] On REGZA, saying "字幕出して" through REGZA AI Voice turns on broadcast captions (Yahoo!知恵袋, 55Z770R). This is display, not translation. — [Yahoo!知恵袋](https://detail.chiebukuro.yahoo.co.jp/qa/question_detail/q13316746963)

### Inferences
- The Japanese domestic TV market appears to lag Korea on translation features. Its AI features centre on voice operation, recommendations and picture quality.

### Gaps
- Not directly checked: Sony BRAVIA Japan 2025–2026 and Panasonic VIERA 2025–2026 (Fire TV OS) translation features. I did not search AV Watch, PHILE WEB or kakaku.com due to budget.

## 4. Mechanism, latency and Russian support for any HDMI-capable solution

### Takeaway
LG AI 자막 is the only confirmed HDMI-capable Asian TV feature. It works on audio (ASR plus translation), likely processed on the companion phone, and it supports no Russian or Chinese. Latency is undocumented. No Asian-market TV found offers OCR of on-screen game text.

### Cited Findings
- [OFFICIAL] The LG feature is described as recognising speech ("음성을 인식해") and translating it. — [LG Korea](https://www.lge.co.kr/product/care-solutions/tvs/55ua7500ena-stand)
- [OFFICIAL] The app downloads a speech model on first TV connection, and phones from iPhone 14 / Galaxy S23 up are required. — [App Store KR](https://apps.apple.com/kr/app/lg-ai-%EC%9E%90%EB%A7%89/id6743421947); [LG Korea](https://www.lge.co.kr/product/care-solutions/tvs/55ua7500ena-stand)
- [OFFICIAL] Samsung's Live Translate is text-based: it translates broadcaster-sent subtitles and excludes HDMI. — [Samsung Service KR](https://www.samsungsvc.co.kr/solution/4001135)
- [OFFICIAL] Huawei's AI字幕 is ASR-based, Chinese/English only, has no translation, and is blocked on an HDMI set-top box. — [Huawei support](https://consumer.huawei.com/cn/support/content/zh-cn15907486/)

### Inferences
- For a PS5 user who wants English→Russian, none of the Asian-market TVs found is a solution as of Dec 2026. The closest is LG AI 자막 (English→Korean/German/French/Spanish/Italian/Portuguese, HDMI audio only). The practical path remains external capture-card or HDMI-box solutions (XRAI TV, PlayTranslation, Smart Translator), which are outside this scope and unverified.

### Gaps
- No latency measurements found for any of these features.
- No evidence found of any Asian-market TV doing OCR-based translation of on-screen text on HDMI input.
