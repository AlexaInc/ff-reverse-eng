package com.beetalk.sdk.networking.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BindPlatformInfoResponse {

    @SerializedName("available_platforms")
    @NotNull
    private final List<Integer> availablePlatforms;

    @SerializedName("bounded_accounts")
    @NotNull
    private final List<BoundedAccount> boundedAccounts;

    @SerializedName("error")
    private final String error;

    public BindPlatformInfoResponse(@NotNull List<BoundedAccount> list, @NotNull List<Integer> list2, String str) {
        Intrinsics.checkNotNullParameter(list, "boundedAccounts");
        Intrinsics.checkNotNullParameter(list2, "availablePlatforms");
        this.boundedAccounts = list;
        this.availablePlatforms = list2;
        this.error = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BindPlatformInfoResponse)) {
            return false;
        }
        BindPlatformInfoResponse bindPlatformInfoResponse = (BindPlatformInfoResponse) obj;
        return Intrinsics.a(this.boundedAccounts, bindPlatformInfoResponse.boundedAccounts) && Intrinsics.a(this.availablePlatforms, bindPlatformInfoResponse.availablePlatforms) && Intrinsics.a(this.error, bindPlatformInfoResponse.error);
    }

    public int hashCode() {
        int hashCode = ((this.boundedAccounts.hashCode() * 31) + this.availablePlatforms.hashCode()) * 31;
        String str = this.error;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BindPlatformInfoResponse(boundedAccounts=" + this.boundedAccounts + ", availablePlatforms=" + this.availablePlatforms + ", error=" + this.error + ")";
    }
}
