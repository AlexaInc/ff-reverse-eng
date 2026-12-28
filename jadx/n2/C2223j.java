package n2;

import R1.InterfaceC0330e;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.activity.result.ActivityResultLauncher;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookActivity;
import i.AbstractC1590c;
import i.InterfaceC1588a;
import j.AbstractC1600a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n2.C2210K;
import n2.C2235w;

/* renamed from: n2.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2223j {

    /* renamed from: a, reason: collision with root package name */
    public static final C2223j f22548a = new C2223j();

    /* renamed from: n2.j$a */
    public interface a {
        Bundle a();

        Bundle b();
    }

    /* renamed from: n2.j$b */
    public static final class b extends AbstractC1600a {
        b() {
        }

        @Override // j.AbstractC1600a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "input");
            return intent;
        }

        @Override // j.AbstractC1600a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Pair c(int i5, Intent intent) {
            Pair create = Pair.create(Integer.valueOf(i5), intent);
            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
            return create;
        }
    }

    private C2223j() {
    }

    public static final boolean b(InterfaceC2221h interfaceC2221h) {
        Intrinsics.checkNotNullParameter(interfaceC2221h, "feature");
        return c(interfaceC2221h).d() != -1;
    }

    public static final C2210K.f c(InterfaceC2221h interfaceC2221h) {
        Intrinsics.checkNotNullParameter(interfaceC2221h, "feature");
        String m5 = com.facebook.e.m();
        String b5 = interfaceC2221h.b();
        return C2210K.u(b5, f22548a.d(m5, b5, interfaceC2221h));
    }

    private final int[] d(String str, String str2, InterfaceC2221h interfaceC2221h) {
        int[] c5;
        C2235w.b a5 = C2235w.f22630v.a(str, str2, interfaceC2221h.name());
        return (a5 == null || (c5 = a5.c()) == null) ? new int[]{interfaceC2221h.a()} : c5;
    }

    public static final void e(C2214a c2214a, Activity activity) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.startActivityForResult(c2214a.e(), c2214a.d());
        c2214a.f();
    }

    public static final void f(C2214a c2214a, AbstractC1590c abstractC1590c, InterfaceC0330e interfaceC0330e) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        Intrinsics.checkNotNullParameter(abstractC1590c, "registry");
        Intent e5 = c2214a.e();
        if (e5 == null) {
            return;
        }
        m(abstractC1590c, interfaceC0330e, e5, c2214a.d());
        c2214a.f();
    }

    public static final void g(C2214a c2214a) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        k(c2214a, new R1.j("Unable to show the provided content via the web or the installed version of the Facebook app. Some dialogs are only supported starting API 14."));
    }

    public static final void h(C2214a c2214a, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        X.e(com.facebook.e.l(), C2220g.b());
        X.h(com.facebook.e.l());
        Intent intent = new Intent(com.facebook.e.l(), (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f11006d, str);
        intent.putExtra(CustomTabMainActivity.f11007e, bundle);
        intent.putExtra(CustomTabMainActivity.f11008f, C2220g.a());
        C2210K.D(intent, c2214a.c().toString(), str, C2210K.x(), null);
        c2214a.g(intent);
    }

    public static final void i(C2214a c2214a, R1.j jVar) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        if (jVar == null) {
            return;
        }
        X.f(com.facebook.e.l());
        Intent intent = new Intent();
        intent.setClass(com.facebook.e.l(), FacebookActivity.class);
        intent.setAction("PassThrough");
        C2210K.D(intent, c2214a.c().toString(), null, C2210K.x(), C2210K.i(jVar));
        c2214a.g(intent);
    }

    public static final void j(C2214a c2214a, a aVar, InterfaceC2221h interfaceC2221h) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        Intrinsics.checkNotNullParameter(aVar, "parameterProvider");
        Intrinsics.checkNotNullParameter(interfaceC2221h, "feature");
        Context l5 = com.facebook.e.l();
        String b5 = interfaceC2221h.b();
        C2210K.f c5 = c(interfaceC2221h);
        int d5 = c5.d();
        if (d5 == -1) {
            throw new R1.j("Cannot present this dialog. This likely means that the Facebook app is not installed.");
        }
        Bundle a5 = C2210K.C(d5) ? aVar.a() : aVar.b();
        if (a5 == null) {
            a5 = new Bundle();
        }
        Intent l6 = C2210K.l(l5, c2214a.c().toString(), b5, c5, a5);
        if (l6 == null) {
            throw new R1.j("Unable to create Intent; this likely means theFacebook app is not installed.");
        }
        c2214a.g(l6);
    }

    public static final void k(C2214a c2214a, R1.j jVar) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        i(c2214a, jVar);
    }

    public static final void l(C2214a c2214a, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(c2214a, "appCall");
        X.f(com.facebook.e.l());
        X.h(com.facebook.e.l());
        Bundle bundle2 = new Bundle();
        bundle2.putString("action", str);
        bundle2.putBundle("params", bundle);
        Intent intent = new Intent();
        C2210K.D(intent, c2214a.c().toString(), str, C2210K.x(), bundle2);
        intent.setClass(com.facebook.e.l(), FacebookActivity.class);
        intent.setAction("FacebookDialogFragment");
        c2214a.g(intent);
    }

    public static final void m(AbstractC1590c abstractC1590c, final InterfaceC0330e interfaceC0330e, Intent intent, final int i5) {
        Intrinsics.checkNotNullParameter(abstractC1590c, "registry");
        Intrinsics.checkNotNullParameter(intent, "intent");
        final G7.C c5 = new G7.C();
        ActivityResultLauncher m5 = abstractC1590c.m("facebook-dialog-request-" + i5, new b(), new InterfaceC1588a() { // from class: n2.i
            @Override // i.InterfaceC1588a
            public final void a(Object obj) {
                C2223j.n(InterfaceC0330e.this, i5, c5, (Pair) obj);
            }
        });
        c5.a = m5;
        if (m5 != null) {
            m5.a(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(InterfaceC0330e interfaceC0330e, int i5, G7.C c5, Pair pair) {
        Intrinsics.checkNotNullParameter(c5, "$launcher");
        if (interfaceC0330e == null) {
            interfaceC0330e = new C2218e();
        }
        Object obj = pair.first;
        Intrinsics.checkNotNullExpressionValue(obj, "first");
        interfaceC0330e.a(i5, ((Number) obj).intValue(), (Intent) pair.second);
        ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) c5.a;
        if (activityResultLauncher != null) {
            synchronized (activityResultLauncher) {
                activityResultLauncher.c();
                c5.a = null;
                Unit unit = Unit.a;
            }
        }
    }
}
