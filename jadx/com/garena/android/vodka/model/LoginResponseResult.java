package com.garena.android.vodka.model;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class LoginResponseResult {
    public final ErrorCode code;
    public final LoginResponseData data;
    public final long durationTime;
    public final String msg;
    public final int responseCode;

    public LoginResponseResult(ErrorCode errorCode, String str) {
        this(errorCode, str, null);
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            LoginResponseResult loginResponseResult = (LoginResponseResult) obj;
            if (this.code == loginResponseResult.code && Objects.equals(this.msg, loginResponseResult.msg) && Objects.equals(this.data, loginResponseResult.data)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.code, this.msg, this.data});
    }

    public boolean isSuccess() {
        return this.code == ErrorCode.SUCCESS;
    }

    public String toString() {
        return "LoginResponseResult{code=" + this.code + ", msg='" + this.msg + "', data=" + this.data + ", responseCode=" + this.responseCode + ", durationTime=" + this.durationTime + '}';
    }

    public LoginResponseResult(ErrorCode errorCode, String str, LoginResponseData loginResponseData) {
        this(errorCode, str, loginResponseData, 0, 0L);
    }

    public LoginResponseResult(ErrorCode errorCode, String str, LoginResponseData loginResponseData, int i5, long j5) {
        this.code = errorCode;
        this.msg = str;
        this.data = loginResponseData;
        this.responseCode = i5;
        this.durationTime = j5;
    }
}
