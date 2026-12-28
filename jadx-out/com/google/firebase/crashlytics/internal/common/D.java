package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum D {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* renamed from: a, reason: collision with root package name */
    private final int f22012a;

    D(int i9) {
        this.f22012a = i9;
    }

    public static com.google.firebase.crashlytics.internal.common.D b(java.lang.String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public int c() {
        return this.f22012a;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return java.lang.Integer.toString(this.f22012a);
    }
}
