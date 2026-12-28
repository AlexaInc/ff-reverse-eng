package com.beetalk.sdk.sns;

import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.networking.model.SimpleResponse;
import com.beetalk.sdk.networking.t;
import com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import s7.p;
import s7.u;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f10844a = new g();

    private g() {
    }

    public static final C1.a a(boolean z5) {
        Map m5 = F.m(new Pair[]{u.a("app_id", t.y()), u.a("access_token", t.x())});
        if (z5) {
            m5.put("force", "1");
        }
        String i5 = com.beetalk.sdk.networking.t.i(com.beetalk.sdk.networking.t.f10446a.a(), A0.R() + "/game/social-profile/info", m5, true, null, false, 24, null);
        if (i5 != null) {
            return (C1.a) f10844a.d(com.beetalk.sdk.networking.b.f10347a.a(i5, C1.a.class));
        }
        throw new W2.b(com.garena.pay.android.l.NETWORK_EXCEPTION, "network request failed");
    }

    public static final SocialMediaProfileResponse b(String str) {
        Intrinsics.checkNotNullParameter(str, "platformToken");
        String x5 = t.x();
        String y5 = t.y();
        Intrinsics.checkNotNullExpressionValue(y5, "obtainAppId(...)");
        int parseInt = Integer.parseInt(y5);
        if (str.length() == 0) {
            throw new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "invalid platform token");
        }
        Map l5 = F.l(new Pair[]{u.a("app_id", Integer.valueOf(parseInt)), u.a("access_token", x5), u.a("link_access_token", str)});
        String p5 = com.beetalk.sdk.networking.t.p(com.beetalk.sdk.networking.t.f10446a.a(), A0.R() + "/game/social-profile:create", null, l5, true, X.L(), null, false, t.c.f10450b, 98, null);
        if (p5 != null) {
            return (SocialMediaProfileResponse) f10844a.d(com.beetalk.sdk.networking.b.f10347a.a(p5, SocialMediaProfileResponse.class));
        }
        throw new W2.b(com.garena.pay.android.l.NETWORK_EXCEPTION, "network request failed");
    }

    public static final int c(int i5) {
        Object b5;
        String x5 = com.beetalk.sdk.helper.t.x();
        try {
            p.a aVar = s7.p.b;
            String y5 = com.beetalk.sdk.helper.t.y();
            Intrinsics.checkNotNullExpressionValue(y5, "obtainAppId(...)");
            b5 = s7.p.b(Integer.valueOf(Integer.parseInt(y5)));
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(s7.q.a(th));
        }
        if (s7.p.d(b5) != null) {
            throw new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "invalid app id");
        }
        Map l5 = F.l(new Pair[]{u.a("app_id", Integer.valueOf(((Number) b5).intValue())), u.a("access_token", x5), u.a("platform", String.valueOf(i5))});
        String p5 = com.beetalk.sdk.networking.t.p(com.beetalk.sdk.networking.t.f10446a.a(), A0.R() + "/game/social-profile:delete", null, l5, true, X.L(), null, false, t.c.f10450b, 98, null);
        if (p5 != null) {
            return ((SimpleResponse) f10844a.d(com.beetalk.sdk.networking.b.f10347a.a(p5, SimpleResponse.class))).a();
        }
        throw new W2.b(com.garena.pay.android.l.NETWORK_EXCEPTION, "network request failed");
    }

    private final Object d(F2.a aVar) {
        if (aVar.h()) {
            return aVar.j();
        }
        throw new W2.b(aVar.d(), aVar.f());
    }
}
