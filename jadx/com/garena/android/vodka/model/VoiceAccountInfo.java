package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class VoiceAccountInfo {
    private final String accountId;
    private final String platform;

    public VoiceAccountInfo(String str, String str2) {
        this.accountId = str;
        this.platform = str2;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getPlatform() {
        return this.platform;
    }
}
