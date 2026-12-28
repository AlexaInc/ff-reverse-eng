package x1;

import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.networking.t;
import com.garena.pay.android.l;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* renamed from: x1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2452a {

    /* renamed from: a, reason: collision with root package name */
    public static final C2452a f23868a = new C2452a();

    private C2452a() {
    }

    public final void a(String str, Integer num, Integer num2, int i5) {
        Intrinsics.checkNotNullParameter(str, "region");
        String x5 = t.x();
        Map c5 = F.c();
        c5.put("app_id", Integer.valueOf(t.f(X.M())));
        Intrinsics.c(x5);
        c5.put("access_token", x5);
        c5.put("verification_status", Integer.valueOf(i5));
        c5.put("source", 2);
        if (num != null) {
            c5.put("age_lower", Integer.valueOf(num.intValue()));
        }
        if (num2 != null) {
            c5.put("age_upper", Integer.valueOf(num2.intValue()));
        }
        Map b5 = F.b(c5);
        com.beetalk.sdk.networking.t a5 = com.beetalk.sdk.networking.t.f10446a.a();
        String R5 = A0.R();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String p5 = com.beetalk.sdk.networking.t.p(a5, R5 + "/api/v1/id-verification/" + lowerCase + "/user:update-age-group", null, b5, true, X.L(), null, false, t.c.f10450b, 98, null);
        if (p5 == null || p5.length() == 0) {
            throw new W2.b(l.NETWORK_RESPONSE_PARSE_FAIL);
        }
        F2.a b6 = com.beetalk.sdk.networking.b.f10347a.b(p5);
        if (b6.g()) {
            throw new W2.b(b6.d(), b6.f());
        }
    }
}
