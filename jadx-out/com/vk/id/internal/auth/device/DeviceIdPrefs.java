package com.vk.id.internal.auth.device;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class DeviceIdPrefs implements com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider.DeviceIdStorage {

    @org.jetbrains.annotations.NotNull
    private final android.content.Context context;

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.internal.auth.device.DeviceIdPrefs.Companion Companion = new com.vk.id.internal.auth.device.DeviceIdPrefs.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DeviceIdPrefs(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final android.content.SharedPreferences getPrefs(android.content.Context context) {
        android.content.SharedPreferences a9 = androidx.preference.b.a(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "getDefaultSharedPreferences(...)");
        return a9;
    }

    @Override // com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider.DeviceIdStorage
    @org.jetbrains.annotations.NotNull
    public java.lang.String getDeviceId() {
        java.lang.String string = getPrefs(this.context).getString("__vk_device_id__", "");
        return string == null ? "" : string;
    }

    @Override // com.vk.id.internal.auth.device.InternalVKIDDeviceIdProvider.DeviceIdStorage
    public void setDeviceId(@org.jetbrains.annotations.NotNull java.lang.String deviceId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        getPrefs(this.context).edit().putString("__vk_device_id__", deviceId).apply();
    }
}
