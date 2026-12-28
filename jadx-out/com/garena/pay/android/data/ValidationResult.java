package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ValidationResult {
    public java.lang.String errorMessage;
    public com.garena.pay.android.data.ValidationResult.ResultCode resultCode;

    public enum ResultCode {
        SUCCESS,
        ERROR
    }

    public static com.garena.pay.android.data.ValidationResult a(java.lang.String str) {
        com.garena.pay.android.data.ValidationResult validationResult = new com.garena.pay.android.data.ValidationResult();
        validationResult.errorMessage = str;
        validationResult.resultCode = com.garena.pay.android.data.ValidationResult.ResultCode.ERROR;
        return validationResult;
    }
}
