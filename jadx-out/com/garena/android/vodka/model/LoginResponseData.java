package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class LoginResponseData {
    public final com.garena.android.vodka.model.VodkaNetConfigs netConfigs;
    public final java.lang.String signalingIP;
    public final int signalingPort;
    public final java.lang.String token;

    public LoginResponseData(java.lang.String str, int i9, java.lang.String str2, com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs) {
        this.signalingIP = str;
        this.signalingPort = i9;
        this.token = str2;
        this.netConfigs = vodkaNetConfigs == null ? new com.garena.android.vodka.model.VodkaNetConfigs() : vodkaNetConfigs;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            com.garena.android.vodka.model.LoginResponseData loginResponseData = (com.garena.android.vodka.model.LoginResponseData) obj;
            if (this.signalingPort == loginResponseData.signalingPort && j$.util.Objects.equals(this.signalingIP, loginResponseData.signalingIP) && j$.util.Objects.equals(this.token, loginResponseData.token) && j$.util.Objects.equals(this.netConfigs, loginResponseData.netConfigs)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return j$.util.Objects.hash(this.signalingIP, java.lang.Integer.valueOf(this.signalingPort), this.token, this.netConfigs);
    }

    public java.lang.String toString() {
        return "LoginResponseData{signalingIP='" + this.signalingIP + "', signalingPort=" + this.signalingPort + ", token='" + this.token + "', netConfigs=" + this.netConfigs + '}';
    }
}
