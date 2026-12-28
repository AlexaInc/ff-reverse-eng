package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class LoginResponseResult {
    public final com.garena.android.vodka.model.ErrorCode code;
    public final com.garena.android.vodka.model.LoginResponseData data;
    public final long durationTime;
    public final java.lang.String msg;
    public final int responseCode;

    public LoginResponseResult(com.garena.android.vodka.model.ErrorCode errorCode, java.lang.String str) {
        this(errorCode, str, null);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            com.garena.android.vodka.model.LoginResponseResult loginResponseResult = (com.garena.android.vodka.model.LoginResponseResult) obj;
            if (this.code == loginResponseResult.code && j$.util.Objects.equals(this.msg, loginResponseResult.msg) && j$.util.Objects.equals(this.data, loginResponseResult.data)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return j$.util.Objects.hash(this.code, this.msg, this.data);
    }

    public boolean isSuccess() {
        return this.code == com.garena.android.vodka.model.ErrorCode.SUCCESS;
    }

    public java.lang.String toString() {
        return "LoginResponseResult{code=" + this.code + ", msg='" + this.msg + "', data=" + this.data + ", responseCode=" + this.responseCode + ", durationTime=" + this.durationTime + '}';
    }

    public LoginResponseResult(com.garena.android.vodka.model.ErrorCode errorCode, java.lang.String str, com.garena.android.vodka.model.LoginResponseData loginResponseData) {
        this(errorCode, str, loginResponseData, 0, 0L);
    }

    public LoginResponseResult(com.garena.android.vodka.model.ErrorCode errorCode, java.lang.String str, com.garena.android.vodka.model.LoginResponseData loginResponseData, int i9, long j9) {
        this.code = errorCode;
        this.msg = str;
        this.data = loginResponseData;
        this.responseCode = i9;
        this.durationTime = j9;
    }
}
