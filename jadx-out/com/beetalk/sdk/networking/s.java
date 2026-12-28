package com.beetalk.sdk.networking;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum s {
    ERR_PARSE(-1, "Failed to parse response"),
    SUCCESS(0, "Success"),
    UNKNOWN(1, "Unknown error"),
    PENDING_TRANSACTION(3, "Pending transaction"),
    ERR_PARAMS(1001, "Error params"),
    ERR_TOKEN(1002, "Error token"),
    ERR_SCOPE(1003, "Error scope"),
    NO_AUTH(1004, "Not Authorize"),
    INVALID_SIGNATURE(1005, "Invalid Signature"),
    ERR_PLATFORM(1101, "Error user platform"),
    ERR_DISPLAY_RESULT(2000, "Error display result (task error)"),
    ERR_SUBS_BINDING(3001, "Error subscription binding"),
    ERR_SUBS_GET_DETAILS(3002, "Error subscription get details failed");


    /* renamed from: y, reason: collision with root package name */
    private static final android.util.SparseArray f13486y = new android.util.SparseArray();

    /* renamed from: a, reason: collision with root package name */
    private final int f13487a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f13488b;

    static {
        for (com.beetalk.sdk.networking.s sVar : values()) {
            f13486y.put(sVar.b(), sVar);
        }
    }

    s(int i9, java.lang.String str) {
        this.f13487a = i9;
        this.f13488b = str;
    }

    public static java.lang.String d(int i9) {
        return ((com.beetalk.sdk.networking.s) f13486y.get(i9, ERR_PARSE)).c();
    }

    public static com.beetalk.sdk.networking.s e(int i9) {
        com.beetalk.sdk.networking.s sVar = (com.beetalk.sdk.networking.s) f13486y.get(i9);
        return sVar == null ? ERR_PARSE : sVar;
    }

    public int b() {
        return this.f13487a;
    }

    public java.lang.String c() {
        return this.f13488b;
    }
}
