package com.vk.id.network.http.captcha;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Error14HandlingInterceptor implements com.vk.id.network.http.Interceptor {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.network.http.captcha.Error14HandlingInterceptor.Companion Companion = new com.vk.id.network.http.captcha.Error14HandlingInterceptor.Companion(null);

    @org.jetbrains.annotations.NotNull
    private final java.util.concurrent.atomic.AtomicReference<java.lang.String> cookie;

    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.lang.String> domains;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public Error14HandlingInterceptor(@org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> domains) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(domains, "domains");
        this.domains = domains;
        this.cookie = new java.util.concurrent.atomic.AtomicReference<>(null);
    }

    private final java.lang.String getRedirectUri(com.vk.id.network.http.HttpResponse httpResponse) {
        try {
            com.vk.id.network.http.ResponseBody peekBody = httpResponse.peekBody(Long.MAX_VALUE);
            if (peekBody != null) {
                java.lang.String string = peekBody.getString();
                if (string != null) {
                    org.json.JSONObject jSONObject = new org.json.JSONObject(string);
                    if (!jSONObject.has("error")) {
                        return null;
                    }
                    org.json.JSONObject jSONObject2 = jSONObject.getJSONObject("error");
                    if (jSONObject2.getInt("error_code") == 14) {
                        return jSONObject2.getString("redirect_uri");
                    }
                }
            }
        } catch (org.json.JSONException unused) {
        }
        return null;
    }

    private final void parseCookie(com.vk.id.network.http.HttpResponse httpResponse) {
        java.lang.Object obj;
        java.util.Iterator<T> it = httpResponse.headerValues(co.datadome.sdk.o.HTTP_HEADER_SET_COOKIE).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            java.lang.Object next = it.next();
            if (kotlin.text.StringsKt.P((java.lang.String) next, "remixstlid", false, 2, null)) {
                obj = next;
                break;
            }
        }
        java.lang.String str = (java.lang.String) obj;
        if (str != null) {
            this.cookie.set(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object passCaptchaAndGetToken(java.lang.String r6, v7.InterfaceC3351c<? super java.lang.String> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.vk.id.network.http.captcha.Error14HandlingInterceptor$passCaptchaAndGetToken$1
            if (r0 == 0) goto L13
            r0 = r7
            com.vk.id.network.http.captcha.Error14HandlingInterceptor$passCaptchaAndGetToken$1 r0 = (com.vk.id.network.http.captcha.Error14HandlingInterceptor$passCaptchaAndGetToken$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.network.http.captcha.Error14HandlingInterceptor$passCaptchaAndGetToken$1 r0 = new com.vk.id.network.http.captcha.Error14HandlingInterceptor$passCaptchaAndGetToken$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s7.AbstractC3244q.b(r7)
            goto L60
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            s7.AbstractC3244q.b(r7)
            java.net.URL r7 = new java.net.URL
            r7.<init>(r6)
            java.lang.String r2 = r7.getProtocol()
            java.lang.String r7 = r7.getHost()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r2 = "://"
            r4.append(r2)
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            com.vk.id.captcha.api.VKCaptcha r2 = com.vk.id.captcha.api.VKCaptcha.INSTANCE
            r0.label = r3
            java.lang.Object r7 = com.vk.id.network.http.captcha.VKCaptchaExtensionsKt.openCaptchaSuspended(r2, r7, r6, r0)
            if (r7 != r1) goto L60
            return r1
        L60:
            com.vk.id.captcha.api.data.VKCaptchaResult r7 = (com.vk.id.captcha.api.data.VKCaptchaResult) r7
            java.lang.Object r6 = com.vk.id.network.http.captcha.VKCaptchaExtensionsKt.toResult(r7)
            s7.AbstractC3244q.b(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.http.captcha.Error14HandlingInterceptor.passCaptchaAndGetToken(java.lang.String, v7.c):java.lang.Object");
    }

    private final boolean shouldSkipCaptcha(com.vk.id.network.http.HttpRequest httpRequest) {
        return (this.domains.contains(new java.net.URL(httpRequest.getUrl()).getHost()) || this.domains.isEmpty()) ? false : true;
    }

    private final com.vk.id.network.http.HttpRequest withCookie(com.vk.id.network.http.HttpRequest httpRequest) {
        com.vk.id.network.http.HttpRequest.Builder newBuilder = httpRequest.newBuilder();
        java.lang.String str = this.cookie.get();
        if (str != null) {
            newBuilder.header(co.datadome.sdk.o.HTTP_HEADER_COOKIE, str);
        }
        return newBuilder.build();
    }

    private final com.vk.id.network.http.HttpRequest withSuccessToken(com.vk.id.network.http.HttpRequest httpRequest, java.lang.String str) {
        return httpRequest.newBuilder().url(httpRequest.urlBuilder().addQueryParameter("success_token", str).build()).build();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.vk.id.network.http.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object intercept(@org.jetbrains.annotations.NotNull com.vk.id.network.http.Interceptor.Chain r8, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.vk.id.network.http.captcha.Error14HandlingInterceptor$intercept$1
            if (r0 == 0) goto L13
            r0 = r9
            com.vk.id.network.http.captcha.Error14HandlingInterceptor$intercept$1 r0 = (com.vk.id.network.http.captcha.Error14HandlingInterceptor$intercept$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.network.http.captcha.Error14HandlingInterceptor$intercept$1 r0 = new com.vk.id.network.http.captcha.Error14HandlingInterceptor$intercept$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L54
            if (r2 == r5) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            s7.AbstractC3244q.b(r9)
            return r9
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.Object r8 = r0.L$1
            com.vk.id.network.http.Interceptor$Chain r8 = (com.vk.id.network.http.Interceptor.Chain) r8
            java.lang.Object r2 = r0.L$0
            com.vk.id.network.http.captcha.Error14HandlingInterceptor r2 = (com.vk.id.network.http.captcha.Error14HandlingInterceptor) r2
            s7.AbstractC3244q.b(r9)
            goto L97
        L44:
            java.lang.Object r8 = r0.L$2
            com.vk.id.network.http.HttpRequest r8 = (com.vk.id.network.http.HttpRequest) r8
            java.lang.Object r2 = r0.L$1
            com.vk.id.network.http.Interceptor$Chain r2 = (com.vk.id.network.http.Interceptor.Chain) r2
            java.lang.Object r5 = r0.L$0
            com.vk.id.network.http.captcha.Error14HandlingInterceptor r5 = (com.vk.id.network.http.captcha.Error14HandlingInterceptor) r5
            s7.AbstractC3244q.b(r9)
            goto L73
        L54:
            s7.AbstractC3244q.b(r9)
            com.vk.id.network.http.HttpRequest r9 = r8.request()
            com.vk.id.network.http.HttpRequest r9 = r7.withCookie(r9)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r5
            java.lang.Object r2 = r8.proceed(r9, r0)
            if (r2 != r1) goto L6e
            goto Lb1
        L6e:
            r5 = r2
            r2 = r8
            r8 = r9
            r9 = r5
            r5 = r7
        L73:
            com.vk.id.network.http.HttpResponse r9 = (com.vk.id.network.http.HttpResponse) r9
            r5.parseCookie(r9)
            boolean r8 = r5.shouldSkipCaptcha(r8)
            if (r8 == 0) goto L7f
            goto L85
        L7f:
            java.lang.String r8 = r5.getRedirectUri(r9)
            if (r8 != 0) goto L86
        L85:
            return r9
        L86:
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r6
            r0.label = r4
            java.lang.Object r9 = r5.passCaptchaAndGetToken(r8, r0)
            if (r9 != r1) goto L95
            goto Lb1
        L95:
            r8 = r2
            r2 = r5
        L97:
            java.lang.String r9 = (java.lang.String) r9
            com.vk.id.network.http.HttpRequest r4 = r8.request()
            com.vk.id.network.http.HttpRequest r4 = r2.withCookie(r4)
            com.vk.id.network.http.HttpRequest r9 = r2.withSuccessToken(r4, r9)
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r8 = r8.proceed(r9, r0)
            if (r8 != r1) goto Lb2
        Lb1:
            return r1
        Lb2:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.http.captcha.Error14HandlingInterceptor.intercept(com.vk.id.network.http.Interceptor$Chain, v7.c):java.lang.Object");
    }

    public /* synthetic */ Error14HandlingInterceptor(java.util.Set set, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? kotlin.collections.L.e() : set);
    }
}
