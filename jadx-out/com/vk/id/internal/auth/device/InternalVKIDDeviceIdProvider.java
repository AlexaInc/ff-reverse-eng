package com.vk.id.internal.auth.device;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class InternalVKIDDeviceIdProvider {

    @org.jetbrains.annotations.NotNull
    private final android.content.Context context;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider.DeviceIdStorage deviceIdStorage;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger logger;

    @org.jetbrains.annotations.NotNull
    private final java.util.concurrent.locks.ReentrantLock mutex;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider.Companion Companion = new com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @android.annotation.SuppressLint({"HardwareIds"})
        public final java.lang.String findDeviceIdByAndroidId(android.content.Context context) {
            return android.provider.Settings.Secure.getString(context.getContentResolver(), "android_id");
        }

        private Companion() {
        }
    }

    @kotlin.Metadata
    public interface DeviceIdStorage {
        @org.jetbrains.annotations.NotNull
        java.lang.String getDeviceId();

        void setDeviceId(@org.jetbrains.annotations.NotNull java.lang.String str);
    }

    public InternalVKIDDeviceIdProvider(@org.jetbrains.annotations.NotNull android.content.Context context, @org.jetbrains.annotations.NotNull com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider.DeviceIdStorage deviceIdStorage) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceIdStorage, "deviceIdStorage");
        this.context = context;
        this.deviceIdStorage = deviceIdStorage;
        this.mutex = new java.util.concurrent.locks.ReentrantLock();
        com.vk.id.logger.InternalVKIDLog internalVKIDLog = com.vk.id.logger.InternalVKIDLog.INSTANCE;
        java.lang.String simpleName = com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider.class.getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logger = internalVKIDLog.createLoggerForTag(simpleName);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDeviceId$vkid_release() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.mutex;
        reentrantLock.lock();
        try {
            java.lang.String deviceId = this.deviceIdStorage.getDeviceId();
            if (android.text.TextUtils.isEmpty(deviceId)) {
                this.logger.debug("nextDeviceId is null or empty: " + deviceId);
                java.lang.String findDeviceIdByAndroidId = Companion.findDeviceIdByAndroidId(this.context);
                java.util.ArrayList arrayList = new java.util.ArrayList();
                if (android.text.TextUtils.isEmpty(findDeviceIdByAndroidId)) {
                    findDeviceIdByAndroidId = "default";
                }
                arrayList.add(findDeviceIdByAndroidId);
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    sb.append((java.lang.String) arrayList.get(i9));
                    if (i9 < arrayList.size() - 1) {
                        sb.append(":");
                    }
                }
                deviceId = sb.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(deviceId, "toString(...)");
                this.logger.debug("new nextDeviceId: " + deviceId);
                this.deviceIdStorage.setDeviceId(deviceId);
            }
            reentrantLock.unlock();
            return deviceId;
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void setDeviceId$vkid_release(@org.jetbrains.annotations.NotNull java.lang.String deviceId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.deviceIdStorage.setDeviceId(deviceId);
    }
}
