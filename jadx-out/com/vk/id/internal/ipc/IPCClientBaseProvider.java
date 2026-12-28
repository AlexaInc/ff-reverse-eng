package com.vk.id.internal.ipc;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class IPCClientBaseProvider<T> {

    @org.jetbrains.annotations.NotNull
    private final java.util.Comparator<android.content.ComponentName> componentComparator;

    @org.jetbrains.annotations.NotNull
    private final j$.util.concurrent.ConcurrentHashMap<android.content.ComponentName, java.lang.Object> connectionsMap;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger logger;

    @org.jetbrains.annotations.NotNull
    private final java.util.Comparator<java.lang.String> providerComparator;

    public IPCClientBaseProvider() {
        com.vk.id.logger.InternalVKIDLog internalVKIDLog = com.vk.id.logger.InternalVKIDLog.INSTANCE;
        java.lang.String simpleName = com.vk.id.internal.ipc.IPCClientBaseProvider.class.getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logger = internalVKIDLog.createLoggerForTag(simpleName);
        this.providerComparator = new java.util.Comparator() { // from class: d7.a
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                int providerComparator$lambda$0;
                providerComparator$lambda$0 = com.vk.id.internal.ipc.IPCClientBaseProvider.providerComparator$lambda$0((java.lang.String) obj, (java.lang.String) obj2);
                return providerComparator$lambda$0;
            }
        };
        this.componentComparator = new java.util.Comparator() { // from class: d7.b
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                int componentComparator$lambda$1;
                componentComparator$lambda$1 = com.vk.id.internal.ipc.IPCClientBaseProvider.componentComparator$lambda$1(com.vk.id.internal.ipc.IPCClientBaseProvider.this, (android.content.ComponentName) obj, (android.content.ComponentName) obj2);
                return componentComparator$lambda$1;
            }
        };
        this.connectionsMap = new j$.util.concurrent.ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int componentComparator$lambda$1(com.vk.id.internal.ipc.IPCClientBaseProvider iPCClientBaseProvider, android.content.ComponentName componentName, android.content.ComponentName componentName2) {
        return iPCClientBaseProvider.providerComparator.compare(componentName != null ? componentName.getPackageName() : null, componentName2 != null ? componentName2.getPackageName() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int providerComparator$lambda$0(java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.c(str2);
        return str.compareTo(str2);
    }
}
