package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RetryInterceptor implements com.vk.id.network.http.Interceptor {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger logger;
    private final int maxRetries;

    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.lang.Integer> retryableStatusCodes;

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.network.http.RetryInterceptor.Companion Companion = new com.vk.id.network.http.RetryInterceptor.Companion(null);

    @org.jetbrains.annotations.NotNull
    private static final java.util.Set<java.lang.String> IDEMPOTENT_METHODS = kotlin.collections.L.i("GET", "HEAD", "OPTIONS", "PUT", "DELETE");

    @org.jetbrains.annotations.NotNull
    private static final java.util.Set<java.lang.Integer> DEFAULT_RETRYABLE_STATUSES = kotlin.collections.L.i(408, 429, 500, 502, 503, 504);

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public RetryInterceptor(int i9, @org.jetbrains.annotations.NotNull java.util.Set<java.lang.Integer> retryableStatusCodes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(retryableStatusCodes, "retryableStatusCodes");
        this.maxRetries = i9;
        this.retryableStatusCodes = retryableStatusCodes;
        this.logger = com.vk.id.logger.InternalVKIDLog.INSTANCE.createLoggerForTag("RetryInterceptor");
    }

    private final boolean isIdempotent(java.lang.String str) {
        java.util.Set<java.lang.String> set = IDEMPOTENT_METHODS;
        java.lang.String upperCase = str.toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return set.contains(upperCase);
    }

    private final boolean isRetryableError(java.lang.Throwable th) {
        java.lang.String message;
        if ((th instanceof java.net.SocketTimeoutException) || (th instanceof java.net.UnknownHostException)) {
            return true;
        }
        if ((th instanceof java.io.IOException) && (message = th.getMessage()) != null) {
            java.lang.String lowerCase = message.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                return kotlin.text.StringsKt.P(lowerCase, "connection reset", false, 2, null) || kotlin.text.StringsKt.P(lowerCase, "connection refused", false, 2, null) || kotlin.text.StringsKt.P(lowerCase, "network is unreachable", false, 2, null) || kotlin.text.StringsKt.P(lowerCase, "broken pipe", false, 2, null);
            }
        }
        return false;
    }

    private final boolean shouldRetryByStatusCode(int i9) {
        return this.retryableStatusCodes.contains(java.lang.Integer.valueOf(i9));
    }

    public final long getRetryDelay(int i9) {
        return kotlin.ranges.d.e((kotlin.random.c.f27373a.e(1, 500) + 1000) * (1 << i9), 5000L);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:22|23|24|25) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0116, code lost:
    
        if (O7.S.a(r11, r2) == r3) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0121, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0122, code lost:
    
        r15 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014a, code lost:
    
        r6.logger.debug("Retry attempt " + r13 + " for " + r15.request().getUrl() + " due to error: " + r14.getMessage());
        r11 = r6.getRetryDelay(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x017e, code lost:
    
        if (r11 > r16) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0180, code lost:
    
        r2.L$0 = r6;
        r2.L$1 = r15;
        r2.L$2 = r14;
        r2.I$0 = r13;
        r2.I$1 = r4;
        r2.label = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0191, code lost:
    
        if (O7.S.a(r11, r2) == r3) goto L62;
     */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x006e: MOVE (r15 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:111), block:B:76:0x006e */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x008b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x019f -> B:11:0x009e). Please report as a decompilation issue!!! */
    @Override // com.vk.id.network.http.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object intercept(@org.jetbrains.annotations.NotNull com.vk.id.network.http.Interceptor.Chain r21, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> r22) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.http.RetryInterceptor.intercept(com.vk.id.network.http.Interceptor$Chain, v7.c):java.lang.Object");
    }

    public /* synthetic */ RetryInterceptor(int i9, java.util.Set set, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 3 : i9, (i10 & 2) != 0 ? DEFAULT_RETRYABLE_STATUSES : set);
    }
}
