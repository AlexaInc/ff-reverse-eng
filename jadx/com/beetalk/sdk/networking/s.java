package com.beetalk.sdk.networking;

import android.util.SparseArray;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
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
    private static final SparseArray f10403y = new SparseArray();

    /* renamed from: a, reason: collision with root package name */
    private final int f10404a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10405b;

    static {
        for (s sVar : values()) {
            f10403y.put(sVar.b(), sVar);
        }
    }

    s(int i5, String str) {
        this.f10404a = i5;
        this.f10405b = str;
    }

    public static String d(int i5) {
        return ((s) f10403y.get(i5, ERR_PARSE)).c();
    }

    public static s e(int i5) {
        s sVar = (s) f10403y.get(i5);
        return sVar == null ? ERR_PARSE : sVar;
    }

    public int b() {
        return this.f10404a;
    }

    public String c() {
        return this.f10405b;
    }
}
