package com.vk.id.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AuthCodeData {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String code;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String deviceId;

    public AuthCodeData(@org.jetbrains.annotations.NotNull java.lang.String code, @org.jetbrains.annotations.NotNull java.lang.String deviceId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.code = code;
        this.deviceId = deviceId;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.a(com.vk.id.auth.AuthCodeData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type com.vk.id.auth.AuthCodeData");
        com.vk.id.auth.AuthCodeData authCodeData = (com.vk.id.auth.AuthCodeData) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.code, authCodeData.code) && kotlin.jvm.internal.Intrinsics.a(this.deviceId, authCodeData.deviceId);
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + this.deviceId.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "AuthCodeData(code='" + this.code + "', deviceId='" + this.deviceId + "')";
    }
}
