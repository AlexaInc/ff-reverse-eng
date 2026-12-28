package o0;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.collections.L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2245c {

    /* renamed from: a, reason: collision with root package name */
    public static final C2245c f22669a = new C2245c();

    /* renamed from: b, reason: collision with root package name */
    private static C0241c f22670b = C0241c.f22681d;

    /* renamed from: o0.c$a */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* renamed from: o0.c$b */
    public interface b {
    }

    /* renamed from: o0.c$c, reason: collision with other inner class name */
    public static final class C0241c {

        /* renamed from: c, reason: collision with root package name */
        public static final a f22680c = new a(null);

        /* renamed from: d, reason: collision with root package name */
        public static final C0241c f22681d = new C0241c(L.e(), null, F.i());

        /* renamed from: a, reason: collision with root package name */
        private final Set f22682a;

        /* renamed from: b, reason: collision with root package name */
        private final Map f22683b;

        /* renamed from: o0.c$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public C0241c(Set set, b bVar, Map map) {
            Intrinsics.checkNotNullParameter(set, "flags");
            Intrinsics.checkNotNullParameter(map, "allowedViolations");
            this.f22682a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f22683b = linkedHashMap;
        }

        public final Set a() {
            return this.f22682a;
        }

        public final b b() {
            return null;
        }

        public final Map c() {
            return this.f22683b;
        }
    }

    private C2245c() {
    }

    private final C0241c b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.b0()) {
                FragmentManager H5 = fragment.H();
                Intrinsics.checkNotNullExpressionValue(H5, "declaringFragment.parentFragmentManager");
                if (H5.y0() != null) {
                    C0241c y02 = H5.y0();
                    Intrinsics.c(y02);
                    return y02;
                }
            }
            fragment = fragment.G();
        }
        return f22670b;
    }

    private final void c(C0241c c0241c, final AbstractC2252j abstractC2252j) {
        Fragment a5 = abstractC2252j.a();
        final String name = a5.getClass().getName();
        if (c0241c.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, abstractC2252j);
        }
        c0241c.b();
        if (c0241c.a().contains(a.PENALTY_DEATH)) {
            l(a5, new Runnable() { // from class: o0.b
                @Override // java.lang.Runnable
                public final void run() {
                    C2245c.d(name, abstractC2252j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, AbstractC2252j abstractC2252j) {
        Intrinsics.checkNotNullParameter(abstractC2252j, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, abstractC2252j);
        throw abstractC2252j;
    }

    private final void e(AbstractC2252j abstractC2252j) {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + abstractC2252j.a().getClass().getName(), abstractC2252j);
        }
    }

    public static final void f(Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(str, "previousFragmentId");
        C2243a c2243a = new C2243a(fragment, str);
        C2245c c2245c = f22669a;
        c2245c.e(c2243a);
        C0241c b5 = c2245c.b(fragment);
        if (b5.a().contains(a.DETECT_FRAGMENT_REUSE) && c2245c.m(b5, fragment.getClass(), c2243a.getClass())) {
            c2245c.c(b5, c2243a);
        }
    }

    public static final void g(Fragment fragment, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2246d c2246d = new C2246d(fragment, viewGroup);
        C2245c c2245c = f22669a;
        c2245c.e(c2246d);
        C0241c b5 = c2245c.b(fragment);
        if (b5.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && c2245c.m(b5, fragment.getClass(), c2246d.getClass())) {
            c2245c.c(b5, c2246d);
        }
    }

    public static final void h(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2247e c2247e = new C2247e(fragment);
        C2245c c2245c = f22669a;
        c2245c.e(c2247e);
        C0241c b5 = c2245c.b(fragment);
        if (b5.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c2245c.m(b5, fragment.getClass(), c2247e.getClass())) {
            c2245c.c(b5, c2247e);
        }
    }

    public static final void i(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2248f c2248f = new C2248f(fragment);
        C2245c c2245c = f22669a;
        c2245c.e(c2248f);
        C0241c b5 = c2245c.b(fragment);
        if (b5.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c2245c.m(b5, fragment.getClass(), c2248f.getClass())) {
            c2245c.c(b5, c2248f);
        }
    }

    public static final void j(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2250h c2250h = new C2250h(fragment);
        C2245c c2245c = f22669a;
        c2245c.e(c2250h);
        C0241c b5 = c2245c.b(fragment);
        if (b5.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c2245c.m(b5, fragment.getClass(), c2250h.getClass())) {
            c2245c.c(b5, c2250h);
        }
    }

    public static final void k(Fragment fragment, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "container");
        C2253k c2253k = new C2253k(fragment, viewGroup);
        C2245c c2245c = f22669a;
        c2245c.e(c2253k);
        C0241c b5 = c2245c.b(fragment);
        if (b5.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && c2245c.m(b5, fragment.getClass(), c2253k.getClass())) {
            c2245c.c(b5, c2253k);
        }
    }

    private final void l(Fragment fragment, Runnable runnable) {
        if (!fragment.b0()) {
            runnable.run();
            return;
        }
        Handler p5 = fragment.H().s0().p();
        Intrinsics.checkNotNullExpressionValue(p5, "fragment.parentFragmentManager.host.handler");
        if (Intrinsics.a(p5.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            p5.post(runnable);
        }
    }

    private final boolean m(C0241c c0241c, Class cls, Class cls2) {
        Set set = (Set) c0241c.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.a(cls2.getSuperclass(), AbstractC2252j.class) || !CollectionsKt.F(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
