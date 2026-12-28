package com.beetalk.sdk.networking.service;

import com.beetalk.sdk.C0693d;
import j1.C1607a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f10428a = new k();

    private k() {
    }

    public static final C0693d.e a(int i5, String str) {
        if (str == null || str.length() == 0) {
            Integer b5 = com.garena.pay.android.l.NETWORK_EXCEPTION.b();
            Intrinsics.checkNotNullExpressionValue(b5, "getCode(...)");
            C0693d.e a5 = C0693d.e.a(b5.intValue());
            Intrinsics.checkNotNullExpressionValue(a5, "createErrorResult(...)");
            return a5;
        }
        F2.a a6 = com.beetalk.sdk.networking.b.f10347a.a(str, C1607a.class);
        if (!a6.g()) {
            C0693d.e d5 = C0693d.e.d(((C1607a) a6.j()).f(i5));
            Intrinsics.checkNotNullExpressionValue(d5, "createTokenResult(...)");
            return d5;
        }
        Integer b6 = a6.d().b();
        Intrinsics.checkNotNullExpressionValue(b6, "getCode(...)");
        C0693d.e a7 = C0693d.e.a(b6.intValue());
        Intrinsics.checkNotNullExpressionValue(a7, "createErrorResult(...)");
        return a7;
    }
}
