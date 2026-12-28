package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class ServiceCredentials {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String clientID;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String clientSecret;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String redirectUri;

    public ServiceCredentials(@org.jetbrains.annotations.NotNull java.lang.String clientID, @org.jetbrains.annotations.NotNull java.lang.String clientSecret, @org.jetbrains.annotations.NotNull java.lang.String redirectUri) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientID, "clientID");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        this.clientID = clientID;
        this.clientSecret = clientSecret;
        this.redirectUri = redirectUri;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.internal.auth.ServiceCredentials)) {
            return false;
        }
        com.vk.id.internal.auth.ServiceCredentials serviceCredentials = (com.vk.id.internal.auth.ServiceCredentials) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.clientID, serviceCredentials.clientID) && kotlin.jvm.internal.Intrinsics.a(this.clientSecret, serviceCredentials.clientSecret) && kotlin.jvm.internal.Intrinsics.a(this.redirectUri, serviceCredentials.redirectUri);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getClientID() {
        return this.clientID;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getClientSecret() {
        return this.clientSecret;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRedirectUri() {
        return this.redirectUri;
    }

    public int hashCode() {
        return (((this.clientID.hashCode() * 31) + this.clientSecret.hashCode()) * 31) + this.redirectUri.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "ServiceCredentials(clientID=" + this.clientID + ", clientSecret=" + this.clientSecret + ", redirectUri=" + this.redirectUri + ")";
    }
}
