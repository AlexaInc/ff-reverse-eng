package n2;

import R1.InterfaceC0330e;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.util.Log;
import i.AbstractC1590c;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2224k {

    /* renamed from: e, reason: collision with root package name */
    public static final a f22549e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    public static final Object f22550f = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final Activity f22551a;

    /* renamed from: b, reason: collision with root package name */
    private List f22552b;

    /* renamed from: c, reason: collision with root package name */
    private int f22553c;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC0330e f22554d;

    /* renamed from: n2.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n2.k$b */
    public abstract class b {

        /* renamed from: a, reason: collision with root package name */
        private Object f22555a = AbstractC2224k.f22550f;

        public b() {
        }

        public abstract boolean a(Object obj, boolean z5);

        public abstract C2214a b(Object obj);

        public Object c() {
            return this.f22555a;
        }
    }

    protected AbstractC2224k(Activity activity, int i5) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f22551a = activity;
        this.f22553c = i5;
        this.f22554d = null;
    }

    private final List a() {
        if (this.f22552b == null) {
            this.f22552b = g();
        }
        List list = this.f22552b;
        Intrinsics.d(list, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.internal.FacebookDialogBase.ModeHandler<CONTENT of com.facebook.internal.FacebookDialogBase, RESULT of com.facebook.internal.FacebookDialogBase>>");
        return list;
    }

    private final C2214a d(Object obj, Object obj2) {
        C2214a c2214a;
        boolean z5 = obj2 == f22550f;
        Iterator it = a().iterator();
        while (true) {
            if (!it.hasNext()) {
                c2214a = null;
                break;
            }
            b bVar = (b) it.next();
            if (z5 || W.e(bVar.c(), obj2)) {
                if (bVar.a(obj, true)) {
                    try {
                        c2214a = bVar.b(obj);
                        break;
                    } catch (R1.j e5) {
                        C2214a e6 = e();
                        C2223j.k(e6, e5);
                        c2214a = e6;
                    }
                }
            }
        }
        if (c2214a != null) {
            return c2214a;
        }
        C2214a e7 = e();
        C2223j.g(e7);
        return e7;
    }

    private final void i(InterfaceC0330e interfaceC0330e) {
        InterfaceC0330e interfaceC0330e2 = this.f22554d;
        if (interfaceC0330e2 == null) {
            this.f22554d = interfaceC0330e;
        } else if (interfaceC0330e2 != interfaceC0330e) {
            Log.w("FacebookDialog", "You're registering a callback on a Facebook dialog with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        }
    }

    public boolean b(Object obj) {
        return c(obj, f22550f);
    }

    protected boolean c(Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj2, "mode");
        boolean z5 = obj2 == f22550f;
        for (b bVar : a()) {
            if (z5 || W.e(bVar.c(), obj2)) {
                if (bVar.a(obj, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    protected abstract C2214a e();

    protected final Activity f() {
        Activity activity = this.f22551a;
        if (activity == null) {
            return null;
        }
        return activity;
    }

    protected abstract List g();

    public final int h() {
        return this.f22553c;
    }

    public void j(InterfaceC0330e interfaceC0330e, R1.g gVar) {
        Intrinsics.checkNotNullParameter(interfaceC0330e, "callbackManager");
        Intrinsics.checkNotNullParameter(gVar, "callback");
        if (!(interfaceC0330e instanceof C2218e)) {
            throw new R1.j("Unexpected CallbackManager, please use the provided Factory.");
        }
        i(interfaceC0330e);
        k((C2218e) interfaceC0330e, gVar);
    }

    protected abstract void k(C2218e c2218e, R1.g gVar);

    public void l(Object obj) {
        m(obj, f22550f);
    }

    protected void m(Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj2, "mode");
        C2214a d5 = d(obj, obj2);
        if (d5 == null) {
            Log.e("FacebookDialog", "No code path should ever result in a null appCall");
            if (com.facebook.e.D()) {
                throw new IllegalStateException("No code path should ever result in a null appCall");
            }
        } else {
            if (!(f() instanceof i.d)) {
                Activity activity = this.f22551a;
                if (activity != null) {
                    C2223j.e(d5, activity);
                    return;
                }
                return;
            }
            ComponentCallbacks2 f5 = f();
            Intrinsics.d(f5, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
            AbstractC1590c h5 = ((i.d) f5).h();
            Intrinsics.checkNotNullExpressionValue(h5, "getActivityResultRegistry(...)");
            C2223j.f(d5, h5, this.f22554d);
            d5.f();
        }
    }
}
