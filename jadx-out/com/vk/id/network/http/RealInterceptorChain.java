package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RealInterceptorChain implements com.vk.id.network.http.Interceptor.Chain {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.network.http.RealInterceptorChain.Companion Companion = new com.vk.id.network.http.RealInterceptorChain.Companion(null);

    @org.jetbrains.annotations.NotNull
    private final java.util.concurrent.atomic.AtomicInteger calls;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.network.http.HttpClient httpClient;
    private final int index;

    @org.jetbrains.annotations.NotNull
    private final java.util.List<com.vk.id.network.http.Interceptor> interceptors;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.network.http.HttpRequest request;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RealInterceptorChain(@org.jetbrains.annotations.NotNull java.util.List<? extends com.vk.id.network.http.Interceptor> interceptors, int i9, @org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpRequest request, @org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpClient httpClient) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.interceptors = interceptors;
        this.index = i9;
        this.request = request;
        this.httpClient = httpClient;
        this.calls = new java.util.concurrent.atomic.AtomicInteger();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeRequest$network_release(@org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpRequest r12, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> r13) throws java.io.IOException {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.vk.id.network.http.RealInterceptorChain$executeRequest$1
            if (r0 == 0) goto L13
            r0 = r13
            com.vk.id.network.http.RealInterceptorChain$executeRequest$1 r0 = (com.vk.id.network.http.RealInterceptorChain$executeRequest$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.network.http.RealInterceptorChain$executeRequest$1 r0 = new com.vk.id.network.http.RealInterceptorChain$executeRequest$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r12 = r0.L$0
            com.vk.id.network.http.HttpRequest r12 = (com.vk.id.network.http.HttpRequest) r12
            s7.AbstractC3244q.b(r13)
        L2c:
            r5 = r12
            goto L55
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            s7.AbstractC3244q.b(r13)
            kotlin.coroutines.CoroutineContext r13 = r0.getContext()
            O7.v0.g(r13)
            O7.E r13 = O7.X.b()
            com.vk.id.network.http.RealInterceptorChain$executeRequest$httpResponse$1 r2 = new com.vk.id.network.http.RealInterceptorChain$executeRequest$httpResponse$1
            r4 = 0
            r2.<init>(r11, r12, r4)
            r0.L$0 = r12
            r0.label = r3
            java.lang.Object r13 = O7.AbstractC0528g.g(r13, r2, r0)
            if (r13 != r1) goto L2c
            return r1
        L55:
            com.vk.id.network.http.HttpResponse r13 = (com.vk.id.network.http.HttpResponse) r13
            com.vk.id.network.http.HttpResponse r4 = new com.vk.id.network.http.HttpResponse
            int r6 = r13.getCode()
            java.lang.String r7 = r13.getMessage()
            java.lang.String r8 = r13.getBody()
            java.util.Map r9 = r13.getHeaders()
            int r12 = r13.getCode()
            r13 = 200(0xc8, float:2.8E-43)
            r0 = 0
            if (r13 > r12) goto L78
            r13 = 300(0x12c, float:4.2E-43)
            if (r12 >= r13) goto L78
            r10 = 1
            goto L79
        L78:
            r10 = 0
        L79:
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.http.RealInterceptorChain.executeRequest$network_release(com.vk.id.network.http.HttpRequest, v7.c):java.lang.Object");
    }

    @Override // com.vk.id.network.http.Interceptor.Chain
    public java.lang.Object proceed(@org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpRequest httpRequest, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> interfaceC3351c) {
        if (this.calls.get() >= 100) {
            throw new java.io.IOException("Interceptor chain calls limit (100) exceeded");
        }
        this.calls.incrementAndGet();
        return this.index < this.interceptors.size() ? this.interceptors.get(this.index).intercept(new com.vk.id.network.http.RealInterceptorChain(this.interceptors, this.index + 1, httpRequest, this.httpClient), interfaceC3351c) : executeRequest$network_release(httpRequest, interfaceC3351c);
    }

    @Override // com.vk.id.network.http.Interceptor.Chain
    @org.jetbrains.annotations.NotNull
    public com.vk.id.network.http.HttpRequest request() {
        return this.request;
    }
}
