package Y1;

import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {

    /* renamed from: h, reason: collision with root package name */
    private static l f3574h;

    /* renamed from: a, reason: collision with root package name */
    private final Class f3576a;

    /* renamed from: b, reason: collision with root package name */
    private final Class f3577b;

    /* renamed from: c, reason: collision with root package name */
    private final Method f3578c;

    /* renamed from: d, reason: collision with root package name */
    private final Method f3579d;

    /* renamed from: e, reason: collision with root package name */
    private final Method f3580e;

    /* renamed from: f, reason: collision with root package name */
    private final Method f3581f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f3573g = new a(null);

    /* renamed from: i, reason: collision with root package name */
    private static final AtomicBoolean f3575i = new AtomicBoolean(false);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a() {
            Class a5 = m.a("com.android.billingclient.api.SkuDetailsParams");
            Class a6 = m.a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (a5 == null || a6 == null) {
                return;
            }
            Method d5 = m.d(a5, "newBuilder", new Class[0]);
            Method d6 = m.d(a6, "setType", String.class);
            Method d7 = m.d(a6, "setSkusList", List.class);
            Method d8 = m.d(a6, "build", new Class[0]);
            if (d5 == null || d6 == null || d7 == null || d8 == null) {
                return;
            }
            l.f3574h = new l(a5, a6, d5, d6, d7, d8);
        }

        public final l b() {
            if (l.f3575i.get()) {
                return l.f3574h;
            }
            a();
            l.f3575i.set(true);
            return l.f3574h;
        }

        private a() {
        }
    }

    public l(Class cls, Class cls2, Method method, Method method2, Method method3, Method method4) {
        Intrinsics.checkNotNullParameter(cls, "skuDetailsParamsClazz");
        Intrinsics.checkNotNullParameter(cls2, "builderClazz");
        Intrinsics.checkNotNullParameter(method, "newBuilderMethod");
        Intrinsics.checkNotNullParameter(method2, "setTypeMethod");
        Intrinsics.checkNotNullParameter(method3, "setSkusListMethod");
        Intrinsics.checkNotNullParameter(method4, "buildMethod");
        this.f3576a = cls;
        this.f3577b = cls2;
        this.f3578c = method;
        this.f3579d = method2;
        this.f3580e = method3;
        this.f3581f = method4;
    }

    public final Object d(String str, List list) {
        Object e5;
        Object e6;
        Object e7 = m.e(this.f3576a, this.f3578c, null, new Object[0]);
        if (e7 == null || (e5 = m.e(this.f3577b, this.f3579d, e7, str)) == null || (e6 = m.e(this.f3577b, this.f3580e, e5, list)) == null) {
            return null;
        }
        return m.e(this.f3577b, this.f3581f, e6, new Object[0]);
    }

    public final Class e() {
        return this.f3576a;
    }
}
