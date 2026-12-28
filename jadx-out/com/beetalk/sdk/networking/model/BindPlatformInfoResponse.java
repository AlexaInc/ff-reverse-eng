package com.beetalk.sdk.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class BindPlatformInfoResponse {

    @com.google.gson.annotations.SerializedName("available_platforms")
    @org.jetbrains.annotations.NotNull
    private final java.util.List<java.lang.Integer> availablePlatforms;

    @com.google.gson.annotations.SerializedName("bounded_accounts")
    @org.jetbrains.annotations.NotNull
    private final java.util.List<com.beetalk.sdk.networking.model.BoundedAccount> boundedAccounts;

    @com.google.gson.annotations.SerializedName("error")
    private final java.lang.String error;

    public BindPlatformInfoResponse(@org.jetbrains.annotations.NotNull java.util.List<com.beetalk.sdk.networking.model.BoundedAccount> boundedAccounts, @org.jetbrains.annotations.NotNull java.util.List<java.lang.Integer> availablePlatforms, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(boundedAccounts, "boundedAccounts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(availablePlatforms, "availablePlatforms");
        this.boundedAccounts = boundedAccounts;
        this.availablePlatforms = availablePlatforms;
        this.error = str;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.beetalk.sdk.networking.model.BindPlatformInfoResponse)) {
            return false;
        }
        com.beetalk.sdk.networking.model.BindPlatformInfoResponse bindPlatformInfoResponse = (com.beetalk.sdk.networking.model.BindPlatformInfoResponse) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.boundedAccounts, bindPlatformInfoResponse.boundedAccounts) && kotlin.jvm.internal.Intrinsics.a(this.availablePlatforms, bindPlatformInfoResponse.availablePlatforms) && kotlin.jvm.internal.Intrinsics.a(this.error, bindPlatformInfoResponse.error);
    }

    public int hashCode() {
        int hashCode = ((this.boundedAccounts.hashCode() * 31) + this.availablePlatforms.hashCode()) * 31;
        java.lang.String str = this.error;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public java.lang.String toString() {
        return "BindPlatformInfoResponse(boundedAccounts=" + this.boundedAccounts + ", availablePlatforms=" + this.availablePlatforms + ", error=" + this.error + ")";
    }
}
