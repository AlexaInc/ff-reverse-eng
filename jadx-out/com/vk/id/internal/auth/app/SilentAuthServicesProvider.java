package com.vk.id.internal.auth.app;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class SilentAuthServicesProvider {

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.app.TrustedProvidersCache cache;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String currentPackageName;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.context.InternalVKIDPackageManager packageManager;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.app.SilentAuthServicesProvider.Companion Companion = new com.vk.id.internal.auth.app.SilentAuthServicesProvider.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SilentAuthServicesProvider(@org.jetbrains.annotations.NotNull com.vk.id.internal.context.InternalVKIDPackageManager packageManager, @org.jetbrains.annotations.NotNull java.lang.String currentPackageName, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.app.TrustedProvidersCache cache) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(currentPackageName, "currentPackageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cache, "cache");
        this.packageManager = packageManager;
        this.currentPackageName = currentPackageName;
        this.cache = cache;
    }

    private final kotlin.sequences.Sequence<com.vk.id.internal.auth.app.VkAuthProviderInfo> excludeCurrentApp(kotlin.sequences.Sequence<com.vk.id.internal.auth.app.VkAuthProviderInfo> sequence) {
        return M7.i.m(sequence, new kotlin.jvm.functions.Function1() { // from class: c7.e
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                boolean excludeCurrentApp$lambda$4;
                excludeCurrentApp$lambda$4 = com.vk.id.internal.auth.app.SilentAuthServicesProvider.excludeCurrentApp$lambda$4(com.vk.id.internal.auth.app.SilentAuthServicesProvider.this, (com.vk.id.internal.auth.app.VkAuthProviderInfo) obj);
                return java.lang.Boolean.valueOf(excludeCurrentApp$lambda$4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean excludeCurrentApp$lambda$4(com.vk.id.internal.auth.app.SilentAuthServicesProvider silentAuthServicesProvider, com.vk.id.internal.auth.app.VkAuthProviderInfo it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return !kotlin.jvm.internal.Intrinsics.a(it.getComponentName().getPackageName(), silentAuthServicesProvider.currentPackageName);
    }

    private final java.util.List<android.content.pm.ResolveInfo> getAppsWithSilentAuthServices() {
        return this.packageManager.queryIntentServices(new android.content.Intent("com.vk.silentauth.action.GET_INFO"), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.vk.id.internal.auth.app.VkAuthProviderInfo getSilentAuthServices$lambda$0(com.vk.id.internal.auth.app.SilentAuthServicesProvider silentAuthServicesProvider, java.util.List list, android.content.pm.ResolveInfo it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        android.content.pm.ServiceInfo serviceInfo = it.serviceInfo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(serviceInfo, "serviceInfo");
        return silentAuthServicesProvider.mapToProviderInfo(serviceInfo, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getSilentAuthServices$lambda$1(com.vk.id.internal.auth.app.SilentAuthServicesProvider silentAuthServicesProvider, com.vk.id.internal.auth.app.VkAuthProviderInfo it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return silentAuthServicesProvider.isAllowedToOpenWebAuth(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.vk.id.internal.auth.app.SilentAuthProviderData getSilentAuthServices$lambda$3(com.vk.id.internal.auth.app.VkAuthProviderInfo it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return new com.vk.id.internal.auth.app.SilentAuthProviderData(it.getComponentName(), it.getWeight());
    }

    private final boolean isAllowedToOpenWebAuth(com.vk.id.internal.auth.app.VkAuthProviderInfo vkAuthProviderInfo) {
        java.lang.String packageName = vkAuthProviderInfo.getComponentName().getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        android.content.pm.ResolveInfo resolveActivity = this.packageManager.resolveActivity(new android.content.Intent("android.intent.action.VIEW", com.vk.id.internal.auth.AuthOptionsKt.basicCodeFlowUri(packageName)), 0);
        android.content.pm.ActivityInfo activityInfo = resolveActivity != null ? resolveActivity.activityInfo : null;
        return activityInfo != null && kotlin.jvm.internal.Intrinsics.a(activityInfo.packageName, vkAuthProviderInfo.getComponentName().getPackageName());
    }

    private final com.vk.id.internal.auth.app.VkAuthProviderInfo mapToProviderInfo(android.content.pm.ServiceInfo serviceInfo, java.util.List<com.vk.id.internal.auth.app.VkAuthSilentAuthProvider> list) {
        java.lang.Object obj;
        com.vk.id.internal.auth.app.SilentAuthInfoUtils silentAuthInfoUtils = com.vk.id.internal.auth.app.SilentAuthInfoUtils.INSTANCE;
        com.vk.id.internal.context.InternalVKIDPackageManager internalVKIDPackageManager = this.packageManager;
        java.lang.String packageName = serviceInfo.packageName;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        java.lang.String calculateDigestHex = silentAuthInfoUtils.calculateDigestHex(internalVKIDPackageManager, packageName);
        java.util.Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            com.vk.id.internal.auth.app.VkAuthSilentAuthProvider vkAuthSilentAuthProvider = (com.vk.id.internal.auth.app.VkAuthSilentAuthProvider) obj;
            if (kotlin.jvm.internal.Intrinsics.a(serviceInfo.packageName, vkAuthSilentAuthProvider.getAppPackage()) && kotlin.jvm.internal.Intrinsics.a(calculateDigestHex, vkAuthSilentAuthProvider.getAppSha())) {
                break;
            }
        }
        com.vk.id.internal.auth.app.VkAuthSilentAuthProvider vkAuthSilentAuthProvider2 = (com.vk.id.internal.auth.app.VkAuthSilentAuthProvider) obj;
        if (vkAuthSilentAuthProvider2 != null) {
            return new com.vk.id.internal.auth.app.VkAuthProviderInfo(new android.content.ComponentName(serviceInfo.packageName, serviceInfo.name), vkAuthSilentAuthProvider2.getWeight());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSilentAuthServices(@org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super java.util.List<com.vk.id.internal.auth.app.SilentAuthProviderData>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.vk.id.internal.auth.app.SilentAuthServicesProvider$getSilentAuthServices$1
            if (r0 == 0) goto L13
            r0 = r5
            com.vk.id.internal.auth.app.SilentAuthServicesProvider$getSilentAuthServices$1 r0 = (com.vk.id.internal.auth.app.SilentAuthServicesProvider$getSilentAuthServices$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.vk.id.internal.auth.app.SilentAuthServicesProvider$getSilentAuthServices$1 r0 = new com.vk.id.internal.auth.app.SilentAuthServicesProvider$getSilentAuthServices$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            com.vk.id.internal.auth.app.SilentAuthServicesProvider r0 = (com.vk.id.internal.auth.app.SilentAuthServicesProvider) r0
            s7.AbstractC3244q.b(r5)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            s7.AbstractC3244q.b(r5)
            com.vk.id.internal.auth.app.TrustedProvidersCache r5 = r4.cache
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.getSilentAuthProviders(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            java.util.List r5 = (java.util.List) r5
            java.util.List r1 = r0.getAppsWithSilentAuthServices()
            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.E(r1)
            c7.b r2 = new c7.b
            r2.<init>()
            kotlin.sequences.Sequence r5 = M7.i.u(r1, r2)
            kotlin.sequences.Sequence r5 = r0.excludeCurrentApp(r5)
            c7.c r1 = new c7.c
            r1.<init>()
            kotlin.sequences.Sequence r5 = M7.i.m(r5, r1)
            com.vk.id.internal.auth.app.SilentAuthServicesProvider$getSilentAuthServices$$inlined$sortedByDescending$1 r0 = new com.vk.id.internal.auth.app.SilentAuthServicesProvider$getSilentAuthServices$$inlined$sortedByDescending$1
            r0.<init>()
            kotlin.sequences.Sequence r5 = M7.i.v(r5, r0)
            c7.d r0 = new c7.d
            r0.<init>()
            kotlin.sequences.Sequence r5 = M7.i.t(r5, r0)
            java.util.List r5 = M7.i.x(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.internal.auth.app.SilentAuthServicesProvider.getSilentAuthServices(v7.c):java.lang.Object");
    }
}
