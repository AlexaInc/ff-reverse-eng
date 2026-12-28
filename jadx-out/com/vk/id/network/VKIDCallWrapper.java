package com.vk.id.network;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
final class VKIDCallWrapper<T> implements com.vk.id.network.InternalVKIDCall<T> {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> delegate;

    @org.jetbrains.annotations.NotNull
    private final kotlin.jvm.functions.Function1<com.vk.id.network.http.HttpResponse, T> responseMapping;

    /* JADX WARN: Multi-variable type inference failed */
    public VKIDCallWrapper(@org.jetbrains.annotations.NotNull com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> delegate, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.vk.id.network.http.HttpResponse, ? extends T> responseMapping) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responseMapping, "responseMapping");
        this.delegate = delegate;
        this.responseMapping = responseMapping;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.vk.id.network.InternalVKIDCall
    /* renamed from: execute-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo5executeIoAF18A(@org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super s7.C3243p> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.vk.id.network.VKIDCallWrapper$execute$1
            if (r0 == 0) goto L13
            r0 = r5
            com.vk.id.network.VKIDCallWrapper$execute$1 r0 = (com.vk.id.network.VKIDCallWrapper$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.network.VKIDCallWrapper$execute$1 r0 = new com.vk.id.network.VKIDCallWrapper$execute$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r0 = r0.L$0
            com.vk.id.network.VKIDCallWrapper r0 = (com.vk.id.network.VKIDCallWrapper) r0
            s7.AbstractC3244q.b(r5)
            s7.p r5 = (s7.C3243p) r5
            java.lang.Object r5 = r5.i()
            goto L4c
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L3b:
            s7.AbstractC3244q.b(r5)
            com.vk.id.network.InternalVKIDCall<com.vk.id.network.http.HttpResponse> r5 = r4.delegate
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.mo5executeIoAF18A(r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r0 = r4
        L4c:
            boolean r1 = s7.C3243p.g(r5)
            if (r1 == 0) goto L6b
            com.vk.id.network.http.HttpResponse r5 = (com.vk.id.network.http.HttpResponse) r5     // Catch: java.lang.Throwable -> L5f
            kotlin.jvm.functions.Function1<com.vk.id.network.http.HttpResponse, T> r0 = r0.responseMapping     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r5 = r0.invoke(r5)     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r5 = s7.C3243p.b(r5)     // Catch: java.lang.Throwable -> L5f
            goto L6a
        L5f:
            r5 = move-exception
            s7.p$a r0 = s7.C3243p.f30730b
            java.lang.Object r5 = s7.AbstractC3244q.a(r5)
            java.lang.Object r5 = s7.C3243p.b(r5)
        L6a:
            return r5
        L6b:
            java.lang.Object r5 = s7.C3243p.b(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.VKIDCallWrapper.mo5executeIoAF18A(v7.c):java.lang.Object");
    }
}
