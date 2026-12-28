package com.vk.id.network.http.captcha;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class HitmanChallengeHandlingInterceptor implements com.vk.id.network.http.Interceptor {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor.Companion Companion = new com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor.Companion(null);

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

    public HitmanChallengeHandlingInterceptor(@org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> domains) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(domains, "domains");
        this.domains = domains;
    }

    private final java.lang.String getDomain(com.vk.id.network.http.HttpRequest httpRequest) {
        java.net.URL url = new java.net.URL(httpRequest.getUrl());
        java.lang.String url2 = new java.net.URL(url.getProtocol(), url.getHost(), url.getPort(), "").toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(url2, "toString(...)");
        return url2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object passCaptchaAndGetToken(java.lang.String r5, java.lang.String r6, v7.InterfaceC3351c<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$passCaptchaAndGetToken$1
            if (r0 == 0) goto L13
            r0 = r7
            com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$passCaptchaAndGetToken$1 r0 = (com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$passCaptchaAndGetToken$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$passCaptchaAndGetToken$1 r0 = new com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$passCaptchaAndGetToken$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s7.AbstractC3244q.b(r7)
            goto L4e
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            s7.AbstractC3244q.b(r7)
            com.vk.id.captcha.api.VKCaptcha r7 = com.vk.id.captcha.api.VKCaptcha.INSTANCE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r0.label = r3
            java.lang.Object r7 = com.vk.id.network.http.captcha.VKCaptchaExtensionsKt.openCaptchaSuspended(r7, r5, r6, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            com.vk.id.captcha.api.data.VKCaptchaResult r7 = (com.vk.id.captcha.api.data.VKCaptchaResult) r7
            java.lang.Object r5 = com.vk.id.network.http.captcha.VKCaptchaExtensionsKt.toResult(r7)
            s7.AbstractC3244q.b(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor.passCaptchaAndGetToken(java.lang.String, java.lang.String, v7.c):java.lang.Object");
    }

    private final boolean shouldSkipCaptcha(com.vk.id.network.http.HttpResponse httpResponse, java.lang.String str) {
        if (!this.domains.contains(str) && !this.domains.isEmpty()) {
            return true;
        }
        java.util.List<java.lang.String> headerValues = httpResponse.headerValues("X-Challenge");
        if (g.x.a(headerValues) && headerValues.isEmpty()) {
            return true;
        }
        java.util.Iterator<T> it = headerValues.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.Intrinsics.a((java.lang.String) it.next(), "required")) {
                return false;
            }
        }
        return true;
    }

    private final com.vk.id.network.http.HttpRequest withChallengeSolution(com.vk.id.network.http.HttpRequest httpRequest, java.lang.String str) {
        return httpRequest.newBuilder().header("X-Challenge-Solution", str).build();
    }

    private final com.vk.id.network.http.HttpRequest withSavedChallengeSolution(com.vk.id.network.http.HttpRequest httpRequest) {
        java.net.URL url = new java.net.URL(httpRequest.getUrl());
        java.lang.String token = com.vk.id.captcha.api.VKCaptcha.INSTANCE.getToken(url.getProtocol() + "://" + url.getHost());
        return (httpRequest.header("X-Challenge-Solution") != null || token == null) ? httpRequest : httpRequest.newBuilder().header("X-Challenge-Solution", token).build();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.vk.id.network.http.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object intercept(@org.jetbrains.annotations.NotNull com.vk.id.network.http.Interceptor.Chain r9, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$intercept$1
            if (r0 == 0) goto L13
            r0 = r10
            com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$intercept$1 r0 = (com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$intercept$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$intercept$1 r0 = new com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor$intercept$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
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
            s7.AbstractC3244q.b(r10)
            return r10
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Object r9 = r0.L$1
            com.vk.id.network.http.Interceptor$Chain r9 = (com.vk.id.network.http.Interceptor.Chain) r9
            java.lang.Object r2 = r0.L$0
            com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor r2 = (com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor) r2
            s7.AbstractC3244q.b(r10)
            goto La4
        L44:
            java.lang.Object r9 = r0.L$2
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r2 = r0.L$1
            com.vk.id.network.http.Interceptor$Chain r2 = (com.vk.id.network.http.Interceptor.Chain) r2
            java.lang.Object r5 = r0.L$0
            com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor r5 = (com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor) r5
            s7.AbstractC3244q.b(r10)
            goto L7b
        L54:
            s7.AbstractC3244q.b(r10)
            com.vk.id.network.http.HttpRequest r10 = r9.request()
            java.lang.String r10 = r8.getDomain(r10)
            com.vk.id.network.http.HttpRequest r2 = r9.request()
            com.vk.id.network.http.HttpRequest r2 = r8.withSavedChallengeSolution(r2)
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.label = r5
            java.lang.Object r2 = r9.proceed(r2, r0)
            if (r2 != r1) goto L76
            goto Lba
        L76:
            r5 = r2
            r2 = r9
            r9 = r10
            r10 = r5
            r5 = r8
        L7b:
            com.vk.id.network.http.HttpResponse r10 = (com.vk.id.network.http.HttpResponse) r10
            boolean r7 = r5.shouldSkipCaptcha(r10, r9)
            if (r7 == 0) goto L84
            return r10
        L84:
            java.lang.String r7 = "X-Challenge-Url"
            java.util.List r7 = r10.headerValues(r7)
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L93
            return r10
        L93:
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r6
            r0.label = r4
            java.lang.Object r10 = r5.passCaptchaAndGetToken(r9, r7, r0)
            if (r10 != r1) goto La2
            goto Lba
        La2:
            r9 = r2
            r2 = r5
        La4:
            java.lang.String r10 = (java.lang.String) r10
            com.vk.id.network.http.HttpRequest r4 = r9.request()
            com.vk.id.network.http.HttpRequest r10 = r2.withChallengeSolution(r4, r10)
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r9 = r9.proceed(r10, r0)
            if (r9 != r1) goto Lbb
        Lba:
            return r1
        Lbb:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.http.captcha.HitmanChallengeHandlingInterceptor.intercept(com.vk.id.network.http.Interceptor$Chain, v7.c):java.lang.Object");
    }

    public /* synthetic */ HitmanChallengeHandlingInterceptor(java.util.Set set, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? kotlin.collections.L.e() : set);
    }
}
