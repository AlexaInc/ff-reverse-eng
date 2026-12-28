package a2;

import R1.B;
import S1.p;
import android.content.Context;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import n2.C2207H;
import n2.C2215b;
import n2.W;
import org.json.JSONObject;
import s7.u;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f3754a = new h();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f3755b = F.k(new Pair[]{u.a(a.f3756a, "MOBILE_APP_INSTALL"), u.a(a.f3757b, "CUSTOM_APP_EVENTS")});

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3756a = new a("MOBILE_INSTALL_EVENT", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final a f3757b = new a("CUSTOM_APP_EVENTS", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ a[] f3758c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.a f3759d;

        static {
            a[] a5 = a();
            f3758c = a5;
            f3759d = y7.b.a(a5);
        }

        private a(String str, int i5) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f3756a, f3757b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f3758c.clone();
        }
    }

    private h() {
    }

    public static final JSONObject a(a aVar, C2215b c2215b, String str, boolean z5, Context context) {
        Intrinsics.checkNotNullParameter(aVar, "activityType");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", f3755b.get(aVar));
        String f5 = p.f2439b.f();
        if (f5 != null) {
            jSONObject.put("app_user_id", f5);
        }
        W.F0(jSONObject, c2215b, str, z5, context);
        try {
            W.G0(jSONObject, context);
        } catch (Exception e5) {
            C2207H.f22397e.c(B.f2210e, "AppEvents", "Fetching extended device info parameters failed: '%s'", e5.toString());
        }
        JSONObject C5 = W.C();
        if (C5 != null) {
            Iterator<String> keys = C5.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, C5.get(next));
            }
        }
        jSONObject.put("application_package_name", context.getPackageName());
        return jSONObject;
    }
}
