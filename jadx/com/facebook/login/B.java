package com.facebook.login;

import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public static final B f11197a = new B();

    private B() {
    }

    public static final boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !(StringsKt.Y(str, ' ', 0, false, 6, (Object) null) >= 0);
    }
}
