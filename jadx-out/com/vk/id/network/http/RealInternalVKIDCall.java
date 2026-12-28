package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RealInternalVKIDCall<T> implements com.vk.id.network.InternalVKIDCall<T> {

    @org.jetbrains.annotations.NotNull
    private java.util.concurrent.atomic.AtomicBoolean _cancelled;

    @org.jetbrains.annotations.NotNull
    private java.util.concurrent.atomic.AtomicBoolean _executed;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.network.http.HttpClient httpClient;
    private O7.InterfaceC0550r0 jobExecution;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger logger;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.network.http.HttpRequest request;

    @org.jetbrains.annotations.NotNull
    private final kotlin.jvm.functions.Function1<com.vk.id.network.http.HttpResponse, T> responseMapper;

    /* JADX WARN: Multi-variable type inference failed */
    public RealInternalVKIDCall(@org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpClient httpClient, @org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpRequest request, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.vk.id.network.http.HttpResponse, ? extends T> responseMapper) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responseMapper, "responseMapper");
        this.httpClient = httpClient;
        this.request = request;
        this.responseMapper = responseMapper;
        this._executed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this._cancelled = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.logger = com.vk.id.logger.InternalVKIDLog.INSTANCE.createLoggerForTag("RealInternalVKIDCall");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.vk.id.network.InternalVKIDCall
    /* renamed from: execute-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo5executeIoAF18A(@org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super s7.C3243p> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.vk.id.network.http.RealInternalVKIDCall$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            com.vk.id.network.http.RealInternalVKIDCall$execute$1 r0 = (com.vk.id.network.http.RealInternalVKIDCall$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.network.http.RealInternalVKIDCall$execute$1 r0 = new com.vk.id.network.http.RealInternalVKIDCall$execute$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s7.AbstractC3244q.b(r6)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            s7.AbstractC3244q.b(r6)
            kotlin.coroutines.CoroutineContext r6 = r0.getContext()
            com.vk.id.network.http.RealInternalVKIDCall$execute$2 r2 = new com.vk.id.network.http.RealInternalVKIDCall$execute$2
            r4 = 0
            r2.<init>(r5, r4)
            r0.label = r3
            java.lang.Object r6 = O7.AbstractC0528g.g(r6, r2, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            s7.p r6 = (s7.C3243p) r6
            java.lang.Object r6 = r6.i()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.http.RealInternalVKIDCall.mo5executeIoAF18A(v7.c):java.lang.Object");
    }
}
