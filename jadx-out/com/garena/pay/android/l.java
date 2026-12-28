package com.garena.pay.android;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum l {
    SUCCESS(0, "No Error"),
    APP_NOT_INSTALLED(2000, "Application is not installed"),
    UNSUPPORTED_API(2001, "Unsupported operation"),
    USER_CANCELLED(2002, "User cancelled the request"),
    USER_DENIED_REQUEST(2003, "User denied the request"),
    LOGIN_FAILED(2004, "Login failed"),
    REFRESH_TOKEN_SUCCESS(2005, "Token refreshed successfully"),
    REFRESH_TOKEN_FAILED(2006, "Token refreshed failed"),
    ACCESS_TOKEN_EXPIRED(2007, "Access token expired"),
    NETWORK_EXCEPTION(2008, "Network error."),
    ACCESS_TOKEN_EXCHANGE_FAILED(2009, "Access token exchanged failed"),
    NETWORK_CONNECTION_EXCEPTION(2010, "Server cannot be reached. Check your network connection"),
    CANNOT_GET_RESULT(2011, "Unable to retrieve result"),
    ERROR_IN_PARAMS(2012, "Error in parameters"),
    CANNOT_START_ACTIVITY(2013, "Cannot start activity"),
    REQUEST_ID_MISMATCH(2014, "Request ID mismatch"),
    ACCESS_TOKEN_INSPECTION_FAILED(2015, "Token inspection failed"),
    SESSION_NOT_INITIALIZED(2016, "Session not initialized"),
    BATCH_SIZE_EXCEEDED(2102, "Batch size exceeded for the request"),
    BIND_FAILED(2201, "Bind failed but login success"),
    GUEST_ACCOUNT_INVALID(2202, "Fail to grant guest token"),
    GOP_ERROR_SERVER(2300, "Server error"),
    GOP_ERROR_TOKEN(2302, "Invalid token"),
    GOP_ERROR_SCOPE(2303, "Invalid scope"),
    REDEEM_NOT_AVAILABLE(2304, "Redeem not available"),
    ALREADY_REDEEMED(2305, "Already redeemed"),
    REDEEM_LIMIT_REACHED(2306, "Redeem limit reached"),
    ERROR_TOKEN_SESSION(2307, "Error token session"),
    NETWORK_RESPONSE_PARSE_FAIL(2308, "Network response parse failed"),
    NETWORK_REQUEST_TIME_OUT(2309, "Network request timeout"),
    GOP_RESTRICTED_CURRENCY(2310, "Invalid currency in current region"),
    GOP_TOPUP_EXCEEDED(2311, "Daily Topup Amount Exceeded"),
    JAVASCRIPT_ERROR(2312, "Javascript execution error"),
    TOO_MANY_REQUESTS(2313, "Too Many Requests"),
    NO_AUTH(2314, "No Auth"),
    INVALID_SIGNATURE(2315, "Invalid Signature"),
    UNSUPPORTED_REGION(2316, "Region is not supported for the policy"),
    PROFILE_ALREADY_LINKED(2404, "error profile linked"),
    PLATFORM_ALREADY_LINKED(2405, "error platform linked"),
    INVALID_LOGIN_STATUS(2204, "error unauthenticated"),
    ERROR(2999, "General error"),
    BINDING_INFO_NOT_FOUND(3000, "No binding info found for the user"),
    REQUEST_EXCEEDS_LIMIT(3001, "The number of requests exceeds the rate limit"),
    INVALID_REGION(3002, "The region is not found or is in an invalid format"),
    INVALID_MOBILE_NUMBER(3003, "The mobile number is invalid with the region"),
    SEND_OTP_FAILED(3004, "Failed to send OTP"),
    VERIFY_OTP_FAILED(3005, "Failed to verify OTP"),
    USER_BOUND(3006, "The user has already bound"),
    INVALID_VERIFIER_TOKEN(3007, "The verifier token is invalid"),
    INVALID_IDENTITY_TOKEN(3008, "The identity token is invalid"),
    MOBILE_OR_EMAIL_USED(3009, "The mobile number or email has been used"),
    UNMATCHED_PASSWORD(3010, "The password does not match the existing user's"),
    UNMATCHED_MOBILE_OR_EMAIL(3011, "The mobile number or email does not match with the existing user's"),
    APP_NOT_CONFIGURED(3012, "App has not been configured for this API"),
    ONGOING_REQUEST_EXISTS(3013, "There is an ongoing bind request"),
    CREATE_REQUEST_FAILED(3014, "Error when creating request"),
    DELETE_REQUEST_FAILED(3015, "Error when deleting request"),
    ACCOUNT_SECURITY_NOT_SWAPPED(3016, "Account not swapped"),
    ACCOUNT_SECURITY_ALREADY_SWAPPED(3017, "Account swapped"),
    ERROR_LOGIN_FAIL_LIMIT(3018, "Excessive failed password attempts"),
    NOT_ELIGIBLE(4007, "Not Eligible"),
    PAYMENT_NO_ERROR(7000, "No payment error"),
    PAYMENT_CANNOT_START_ACTIVITY(7001, "Cannot start payment activity"),
    PAYMENT_REQUEST_ID_MISMATCH(7002, "Request ID mismatch"),
    PAYMENT_USER_CANCELLED(7003, "User cancelled payment"),
    PAYMENT_INVALID_SERVER_RESPONSE(7004, "Payment recd. Invalid response from server"),
    PAYMENT_NETWORK_CONNECTION_EXCEPTION(7005, "Network connection exception with the server"),
    PAYMENT_BUNDLE_RESULT_INVALID(7006, "Bundle result cannot be read, did you call onActivityResult?"),
    PAYMENT_ERROR_IN_PARAMS(7007, "Invalid parameters"),
    PAYMENT_ERROR_IN_SCOPE(7008, "Scope does not authorize payment"),
    PAYMENT_ERROR_IN_TOKEN(7009, "Error in access token used for payment"),
    PAYMENT_ERROR_SUBSCRIPTION_BINDING(7010, "Error when server binding subscription"),
    PAYMENT_ERROR_PENDING_TRANSACTION(7011, "Pending transaction"),
    PAYMENT_GENERAL_ERROR(7999, "General payment error"),
    UNKNOWN_ERROR(-1, "Unknown error occurred"),
    ACCESS_TOKEN_INVALID_GRANT(2017, "Access token invalid grant"),
    ERROR_USER_BANNED(2018, "User banned"),
    ERROR_GUEST_LOGIN(2019, "Error guest login"),
    DECODE_IMAGE_FAILED(20000, "Failed to decode image");


    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15207a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Integer f15208b;

    l(java.lang.Integer num, java.lang.String str) {
        this.f15207a = str;
        this.f15208b = num;
    }

    public static com.garena.pay.android.l c(int i9) {
        for (com.garena.pay.android.l lVar : values()) {
            if (i9 == lVar.b().intValue()) {
                return lVar;
            }
        }
        return UNKNOWN_ERROR;
    }

    public static boolean e(int i9) {
        return i9 == ACCESS_TOKEN_EXCHANGE_FAILED.b().intValue() || i9 == ACCESS_TOKEN_EXPIRED.b().intValue() || i9 == REFRESH_TOKEN_FAILED.b().intValue();
    }

    public java.lang.Integer b() {
        return this.f15208b;
    }

    public java.lang.String d() {
        return this.f15207a;
    }
}
