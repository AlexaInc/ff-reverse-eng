package com.vk.id.captcha.web;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class e {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.captcha.web.e.a Companion = new com.vk.id.captcha.web.e.a(null);

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final android.os.Handler f23130a;

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private kotlin.jvm.functions.Function0<kotlin.Unit> f23131b;

    /* renamed from: c, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final kotlin.jvm.functions.Function1<java.util.List<? extends com.vk.id.captcha.c.a.a>, kotlin.Unit> f23132c;

    /* renamed from: d, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final com.vk.id.captcha.c.e f23133d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f23134e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f23135f;

    @kotlin.Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @kotlin.Metadata
    static final class b extends G7.n implements kotlin.jvm.functions.Function1<java.util.List<? extends com.vk.id.captcha.c.a.a>, kotlin.Unit> {
        b() {
            super(1);
        }

        public final void a(@org.jetbrains.annotations.NotNull java.util.List<? extends com.vk.id.captcha.c.a.a> list) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "");
            com.vk.id.captcha.web.e.this.f23132c.invoke(list);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a((java.util.List) obj);
            return kotlin.Unit.f27331a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@org.jetbrains.annotations.NotNull android.os.Handler handler, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> function0, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.util.List<? extends com.vk.id.captcha.c.a.a>, kotlin.Unit> function1, @org.jetbrains.annotations.NotNull com.vk.id.captcha.c.e eVar, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(eVar, "");
        this.f23130a = handler;
        this.f23131b = function0;
        this.f23132c = function1;
        this.f23133d = eVar;
        this.f23134e = str;
        this.f23135f = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(org.json.JSONObject jSONObject, com.vk.id.captcha.web.e eVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(eVar, "");
        com.vk.id.captcha.api.VKCaptcha vKCaptcha = com.vk.id.captcha.api.VKCaptcha.INSTANCE;
        java.lang.String string = jSONObject.getString("token");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "");
        vKCaptcha.setResult$captcha_release(string, eVar.f23134e);
    }

    @android.webkit.JavascriptInterface
    public final void VKCaptchaCloseCaptcha(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        if (this.f23135f) {
            com.vk.id.captcha.api.VKCaptcha.INSTANCE.closeCaptcha();
        }
        this.f23131b.invoke();
    }

    @android.webkit.JavascriptInterface
    public final void VKCaptchaGetResult(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        try {
            final org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            this.f23135f = false;
            this.f23130a.post(new java.lang.Runnable() { // from class: Y6.f
                @Override // java.lang.Runnable
                public final void run() {
                    com.vk.id.captcha.web.e.a(jSONObject, this);
                }
            });
            this.f23133d.a();
        } catch (org.json.JSONException e9) {
            android.util.Log.e("VKCaptchaWebView", "Error when parsing json\n Error:" + e9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0087 A[Catch: JSONException -> 0x005a, TryCatch #0 {JSONException -> 0x005a, blocks: (B:3:0x0007, B:5:0x001b, B:7:0x002f, B:14:0x0070, B:16:0x0087, B:18:0x008a, B:20:0x004e, B:23:0x0057, B:24:0x005c, B:27:0x0065, B:28:0x0068, B:30:0x0083, B:32:0x008d, B:35:0x0096, B:36:0x009d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008a A[SYNTHETIC] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void VKCaptchaListenSensorsStart(@org.jetbrains.annotations.NotNull java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = "VKCaptchaWebView"
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5a
            r2.<init>(r11)     // Catch: org.json.JSONException -> L5a
            java.lang.String r11 = "period"
            r3 = -1
            int r11 = r2.optInt(r11, r3)     // Catch: org.json.JSONException -> L5a
            java.lang.String r4 = "bridge_sensors_list"
            org.json.JSONArray r2 = r2.getJSONArray(r4)     // Catch: org.json.JSONException -> L5a
            if (r11 == r3) goto L96
            com.vk.id.captcha.c.e r3 = r10.f23133d     // Catch: org.json.JSONException -> L5a
            kotlin.jvm.internal.Intrinsics.c(r2)     // Catch: org.json.JSONException -> L5a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)     // Catch: org.json.JSONException -> L5a
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: org.json.JSONException -> L5a
            r4.<init>()     // Catch: org.json.JSONException -> L5a
            int r5 = r2.length()     // Catch: org.json.JSONException -> L5a
            r6 = 0
        L2d:
            if (r6 >= r5) goto L8d
            java.lang.Object r7 = r2.get(r6)     // Catch: org.json.JSONException -> L5a
            java.lang.String r7 = r7.toString()     // Catch: org.json.JSONException -> L5a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)     // Catch: org.json.JSONException -> L5a
            int r8 = r7.hashCode()     // Catch: org.json.JSONException -> L5a
            r9 = -1068318794(0xffffffffc052bfb6, float:-3.292951)
            if (r8 == r9) goto L68
            r9 = 325741829(0x136a6d05, float:2.9588703E-27)
            if (r8 == r9) goto L5c
            r9 = 697872463(0x2998b04f, float:6.7807407E-14)
            if (r8 == r9) goto L4e
            goto L70
        L4e:
            java.lang.String r8 = "accelerometer"
            boolean r8 = r7.equals(r8)     // Catch: org.json.JSONException -> L5a
            if (r8 != 0) goto L57
            goto L70
        L57:
            com.vk.id.captcha.c.a.b r7 = com.vk.id.captcha.c.a.b.f23071a     // Catch: org.json.JSONException -> L5a
            goto L85
        L5a:
            r11 = move-exception
            goto L9e
        L5c:
            java.lang.String r8 = "gyroscope"
            boolean r8 = r7.equals(r8)     // Catch: org.json.JSONException -> L5a
            if (r8 != 0) goto L65
            goto L70
        L65:
            com.vk.id.captcha.c.a.b r7 = com.vk.id.captcha.c.a.b.f23072b     // Catch: org.json.JSONException -> L5a
            goto L85
        L68:
            java.lang.String r8 = "motion"
            boolean r8 = r7.equals(r8)     // Catch: org.json.JSONException -> L5a
            if (r8 != 0) goto L83
        L70:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L5a
            java.lang.String r9 = "Incorrect or unsupported sensor type\n Sensor: "
            r8.<init>(r9)     // Catch: org.json.JSONException -> L5a
            r8.append(r7)     // Catch: org.json.JSONException -> L5a
            java.lang.String r7 = r8.toString()     // Catch: org.json.JSONException -> L5a
            android.util.Log.e(r0, r7)     // Catch: org.json.JSONException -> L5a
            r7 = 0
            goto L85
        L83:
            com.vk.id.captcha.c.a.b r7 = com.vk.id.captcha.c.a.b.f23073c     // Catch: org.json.JSONException -> L5a
        L85:
            if (r7 == 0) goto L8a
            r4.add(r7)     // Catch: org.json.JSONException -> L5a
        L8a:
            int r6 = r6 + 1
            goto L2d
        L8d:
            com.vk.id.captcha.web.e$b r1 = new com.vk.id.captcha.web.e$b     // Catch: org.json.JSONException -> L5a
            r1.<init>()     // Catch: org.json.JSONException -> L5a
            r3.a(r4, r11, r1)     // Catch: org.json.JSONException -> L5a
            return
        L96:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: org.json.JSONException -> L5a
            java.lang.String r1 = "No period value was provided from WebView"
            r11.<init>(r1)     // Catch: org.json.JSONException -> L5a
            throw r11     // Catch: org.json.JSONException -> L5a
        L9e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error when parsing json\n Error:"
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            android.util.Log.e(r0, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.captcha.web.e.VKCaptchaListenSensorsStart(java.lang.String):void");
    }

    @android.webkit.JavascriptInterface
    public final void VKCaptchaListenSensorsStop(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.f23133d.a();
    }
}
