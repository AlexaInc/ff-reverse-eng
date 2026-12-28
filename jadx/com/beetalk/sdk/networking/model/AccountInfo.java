package com.beetalk.sdk.networking.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AccountInfo {

    @SerializedName("email")
    @NotNull
    private final String email;

    @SerializedName("gender")
    private final int gender;

    @SerializedName("icon")
    @NotNull
    private final String icon;

    @SerializedName("nickname")
    @NotNull
    private final String nickName;

    public AccountInfo(int i5, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "nickName");
        Intrinsics.checkNotNullParameter(str2, "email");
        Intrinsics.checkNotNullParameter(str3, "icon");
        this.gender = i5;
        this.nickName = str;
        this.email = str2;
        this.icon = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountInfo)) {
            return false;
        }
        AccountInfo accountInfo = (AccountInfo) obj;
        return this.gender == accountInfo.gender && Intrinsics.a(this.nickName, accountInfo.nickName) && Intrinsics.a(this.email, accountInfo.email) && Intrinsics.a(this.icon, accountInfo.icon);
    }

    public int hashCode() {
        return (((((this.gender * 31) + this.nickName.hashCode()) * 31) + this.email.hashCode()) * 31) + this.icon.hashCode();
    }

    public String toString() {
        return "AccountInfo(gender=" + this.gender + ", nickName=" + this.nickName + ", email=" + this.email + ", icon=" + this.icon + ")";
    }
}
