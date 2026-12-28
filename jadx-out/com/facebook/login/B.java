package com.facebook.login;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public static final com.facebook.login.B f14280a = new com.facebook.login.B();

    private B() {
    }

    public static final boolean a(java.lang.String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !(kotlin.text.StringsKt.Y(str, ' ', 0, false, 6, null) >= 0);
    }
}
