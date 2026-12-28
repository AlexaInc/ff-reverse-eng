package com.garena.android.vodka.model;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class LoginResponseData {
    public final VodkaNetConfigs netConfigs;
    public final String signalingIP;
    public final int signalingPort;
    public final String token;

    public LoginResponseData(String str, int i5, String str2, VodkaNetConfigs vodkaNetConfigs) {
        this.signalingIP = str;
        this.signalingPort = i5;
        this.token = str2;
        this.netConfigs = vodkaNetConfigs == null ? new VodkaNetConfigs() : vodkaNetConfigs;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            LoginResponseData loginResponseData = (LoginResponseData) obj;
            if (this.signalingPort == loginResponseData.signalingPort && Objects.equals(this.signalingIP, loginResponseData.signalingIP) && Objects.equals(this.token, loginResponseData.token) && Objects.equals(this.netConfigs, loginResponseData.netConfigs)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.signalingIP, Integer.valueOf(this.signalingPort), this.token, this.netConfigs});
    }

    public String toString() {
        return "LoginResponseData{signalingIP='" + this.signalingIP + "', signalingPort=" + this.signalingPort + ", token='" + this.token + "', netConfigs=" + this.netConfigs + '}';
    }
}
