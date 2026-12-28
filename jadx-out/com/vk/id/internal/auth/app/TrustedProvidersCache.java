package com.vk.id.internal.auth.app;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class TrustedProvidersCache {
    public static final int $stable;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.app.TrustedProvidersCache.Companion Companion;

    @org.jetbrains.annotations.NotNull
    private static final java.util.List<com.vk.id.internal.auth.app.VkAuthSilentAuthProvider> DEFAULT_TRUSTED_PROVIDERS;

    @org.jetbrains.annotations.NotNull
    private final s7.InterfaceC3236i api;
    private java.util.List<com.vk.id.internal.auth.app.VkAuthSilentAuthProvider> cachedTrustedProviders;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String clientId;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String clientSecret;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final java.util.List<com.vk.id.internal.auth.app.VkAuthSilentAuthProvider> createBaseProviders(java.lang.String str, int i9) {
            return kotlin.collections.CollectionsKt.n(new com.vk.id.internal.auth.app.VkAuthSilentAuthProvider(str, "48761eef50ee53afc4cc9c5f10e6bde7f8f5b82f", i9), new com.vk.id.internal.auth.app.VkAuthSilentAuthProvider(str, "86259288a43f6c409a922bc3ce40ba08085bbadb", i9));
        }

        private Companion() {
        }
    }

    static {
        com.vk.id.internal.auth.app.TrustedProvidersCache.Companion companion = new com.vk.id.internal.auth.app.TrustedProvidersCache.Companion(null);
        Companion = companion;
        $stable = 8;
        DEFAULT_TRUSTED_PROVIDERS = kotlin.collections.CollectionsKt.w(kotlin.collections.CollectionsKt.n(companion.createBaseProviders("com.vkontakte.android", 3), companion.createBaseProviders("com.vk.im", 2), companion.createBaseProviders("com.vk.calls", 1)));
    }

    public TrustedProvidersCache(@org.jetbrains.annotations.NotNull s7.InterfaceC3236i api, @org.jetbrains.annotations.NotNull java.lang.String clientId, @org.jetbrains.annotations.NotNull java.lang.String clientSecret, @org.jetbrains.annotations.NotNull com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers dispatchers) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(api, "api");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientId, "clientId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.api = api;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.dispatchers = dispatchers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchSilentAuthProvidersSync(v7.InterfaceC3351c<? super java.util.List<com.vk.id.internal.auth.app.VkAuthSilentAuthProvider>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1
            if (r0 == 0) goto L13
            r0 = r6
            com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1 r0 = (com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1 r0 = new com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r0 = r0.L$0
            com.vk.id.internal.auth.app.TrustedProvidersCache r0 = (com.vk.id.internal.auth.app.TrustedProvidersCache) r0
            s7.AbstractC3244q.b(r6)
            goto L50
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            s7.AbstractC3244q.b(r6)
            com.vk.id.internal.concurrent.VKIDCoroutinesDispatchers r6 = r5.dispatchers
            O7.E r6 = r6.getIo()
            com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$2 r2 = new com.vk.id.internal.auth.app.TrustedProvidersCache$fetchSilentAuthProvidersSync$2
            r2.<init>(r5, r3)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = O7.AbstractC0528g.g(r6, r2, r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r0 = r5
        L50:
            s7.p r6 = (s7.C3243p) r6
            java.lang.Object r6 = r6.i()
            boolean r1 = s7.C3243p.f(r6)
            if (r1 == 0) goto L5d
            goto L5e
        L5d:
            r3 = r6
        L5e:
            java.util.List r3 = (java.util.List) r3
            if (r3 != 0) goto L66
            java.util.List r3 = kotlin.collections.CollectionsKt.k()
        L66:
            java.util.List<com.vk.id.internal.auth.app.VkAuthSilentAuthProvider> r6 = com.vk.id.internal.auth.app.TrustedProvidersCache.DEFAULT_TRUSTED_PROVIDERS
            java.util.List r6 = kotlin.collections.CollectionsKt.a0(r3, r6)
            r0.cachedTrustedProviders = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.internal.auth.app.TrustedProvidersCache.fetchSilentAuthProvidersSync(v7.c):java.lang.Object");
    }

    public final java.lang.Object getSilentAuthProviders(@org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super java.util.List<com.vk.id.internal.auth.app.VkAuthSilentAuthProvider>> interfaceC3351c) {
        java.util.List<com.vk.id.internal.auth.app.VkAuthSilentAuthProvider> list = this.cachedTrustedProviders;
        return list == null ? fetchSilentAuthProvidersSync(interfaceC3351c) : list;
    }
}
