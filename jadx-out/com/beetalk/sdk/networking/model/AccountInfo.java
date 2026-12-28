package com.beetalk.sdk.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AccountInfo {

    @com.google.gson.annotations.SerializedName("email")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String email;

    @com.google.gson.annotations.SerializedName("gender")
    private final int gender;

    @com.google.gson.annotations.SerializedName("icon")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String icon;

    @com.google.gson.annotations.SerializedName("nickname")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String nickName;

    public AccountInfo(int i9, @org.jetbrains.annotations.NotNull java.lang.String nickName, @org.jetbrains.annotations.NotNull java.lang.String email, @org.jetbrains.annotations.NotNull java.lang.String icon) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nickName, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(email, "email");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(icon, "icon");
        this.gender = i9;
        this.nickName = nickName;
        this.email = email;
        this.icon = icon;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.beetalk.sdk.networking.model.AccountInfo)) {
            return false;
        }
        com.beetalk.sdk.networking.model.AccountInfo accountInfo = (com.beetalk.sdk.networking.model.AccountInfo) obj;
        return this.gender == accountInfo.gender && kotlin.jvm.internal.Intrinsics.a(this.nickName, accountInfo.nickName) && kotlin.jvm.internal.Intrinsics.a(this.email, accountInfo.email) && kotlin.jvm.internal.Intrinsics.a(this.icon, accountInfo.icon);
    }

    public int hashCode() {
        return (((((this.gender * 31) + this.nickName.hashCode()) * 31) + this.email.hashCode()) * 31) + this.icon.hashCode();
    }

    public java.lang.String toString() {
        return "AccountInfo(gender=" + this.gender + ", nickName=" + this.nickName + ", email=" + this.email + ", icon=" + this.icon + ")";
    }
}
