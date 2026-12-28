package j1;

import com.beetalk.sdk.X;
import com.beetalk.sdk.deviceId.g;
import com.beetalk.sdk.vk.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import p1.C2265b;
import s7.u;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f19395a = new c();

    private c() {
    }

    public static final Map a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str2, "loginScenario");
        return F.l(new Pair[]{u.a("vk_access_token", str), u.a("vk_app_id", h.a()), u.a("login_scenario", str2), u.a("client_id", Integer.valueOf(X.K())), u.a("redirect_uri", C2265b.f22788a.a()), u.a("response_type", "token"), u.a("client_secret", X.L()), u.a("source", X.N()), u.a("device_id", g.f())});
    }
}
