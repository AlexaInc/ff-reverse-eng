package com.twitter.sdk.android.core.internal.oauth;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class GuestAuthToken extends com.twitter.sdk.android.core.internal.oauth.OAuth2Token {

    @com.google.gson.annotations.SerializedName("guest_token")
    private final java.lang.String guestToken;

    @Override // com.twitter.sdk.android.core.internal.oauth.OAuth2Token
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return j$.util.Objects.equals(this.guestToken, ((com.twitter.sdk.android.core.internal.oauth.GuestAuthToken) obj).guestToken);
        }
        return false;
    }

    @Override // com.twitter.sdk.android.core.internal.oauth.OAuth2Token
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        java.lang.String str = this.guestToken;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
