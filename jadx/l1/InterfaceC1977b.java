package l1;

import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.t;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import s7.u;

@Metadata
/* renamed from: l1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC1977b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f20656a = a.f20657a;

    @Metadata
    /* renamed from: l1.b$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f20657a = new a();

        private a() {
        }

        public final c a() {
            F2.a a5;
            Map l5 = F.l(new Pair[]{u.a("app_id", Integer.valueOf(X.K())), u.a("data", new C1976a(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null))});
            String p5 = t.p(t.f10446a.a(), A0.I() + "/device/api/v1/android/device-id:generate", null, l5, true, X.L(), null, true, t.c.f10450b, 34, null);
            if (p5 != null && (a5 = com.beetalk.sdk.networking.b.f10347a.a(p5, c.class)) != null) {
                if (!a5.h()) {
                    a5 = null;
                }
                if (a5 != null) {
                    return (c) a5.j();
                }
            }
            return null;
        }

        public final c b(String str) {
            F2.a a5;
            Intrinsics.checkNotNullParameter(str, "deviceId");
            Map l5 = F.l(new Pair[]{u.a("device_id", str), u.a("app_id", Integer.valueOf(X.K())), u.a("data", new C1976a(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null))});
            String p5 = t.p(t.f10446a.a(), A0.I() + "/device/api/v1/android/device-id:refresh", null, l5, true, X.L(), null, true, t.c.f10450b, 34, null);
            if (p5 != null && (a5 = com.beetalk.sdk.networking.b.f10347a.a(p5, c.class)) != null) {
                if (!a5.h()) {
                    a5 = null;
                }
                if (a5 != null) {
                    return (c) a5.j();
                }
            }
            return null;
        }
    }
}
