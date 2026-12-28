package androidx.lifecycle;

import androidx.lifecycle.AbstractC0515k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import u.C2402a;
import u.C2403b;

/* renamed from: androidx.lifecycle.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0523t extends AbstractC0515k {

    /* renamed from: k, reason: collision with root package name */
    public static final a f7350k = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7351b;

    /* renamed from: c, reason: collision with root package name */
    private C2402a f7352c;

    /* renamed from: d, reason: collision with root package name */
    private AbstractC0515k.b f7353d;

    /* renamed from: e, reason: collision with root package name */
    private final WeakReference f7354e;

    /* renamed from: f, reason: collision with root package name */
    private int f7355f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7356g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7357h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f7358i;

    /* renamed from: j, reason: collision with root package name */
    private final R7.r f7359j;

    /* renamed from: androidx.lifecycle.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AbstractC0515k.b a(AbstractC0515k.b bVar, AbstractC0515k.b bVar2) {
            Intrinsics.checkNotNullParameter(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        private a() {
        }
    }

    /* renamed from: androidx.lifecycle.t$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private AbstractC0515k.b f7360a;

        /* renamed from: b, reason: collision with root package name */
        private InterfaceC0519o f7361b;

        public b(InterfaceC0521q interfaceC0521q, AbstractC0515k.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "initialState");
            Intrinsics.c(interfaceC0521q);
            this.f7361b = C0526w.f(interfaceC0521q);
            this.f7360a = bVar;
        }

        public final void a(r rVar, AbstractC0515k.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "event");
            AbstractC0515k.b b5 = aVar.b();
            this.f7360a = C0523t.f7350k.a(this.f7360a, b5);
            InterfaceC0519o interfaceC0519o = this.f7361b;
            Intrinsics.c(rVar);
            interfaceC0519o.d(rVar, aVar);
            this.f7360a = b5;
        }

        public final AbstractC0515k.b b() {
            return this.f7360a;
        }
    }

    private C0523t(r rVar, boolean z5) {
        this.f7351b = z5;
        this.f7352c = new C2402a();
        AbstractC0515k.b bVar = AbstractC0515k.b.INITIALIZED;
        this.f7353d = bVar;
        this.f7358i = new ArrayList();
        this.f7354e = new WeakReference(rVar);
        this.f7359j = R7.x.a(bVar);
    }

    private final void e(r rVar) {
        Iterator b5 = this.f7352c.b();
        Intrinsics.checkNotNullExpressionValue(b5, "observerMap.descendingIterator()");
        while (b5.hasNext() && !this.f7357h) {
            Map.Entry entry = (Map.Entry) b5.next();
            Intrinsics.checkNotNullExpressionValue(entry, "next()");
            InterfaceC0521q interfaceC0521q = (InterfaceC0521q) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f7353d) > 0 && !this.f7357h && this.f7352c.contains(interfaceC0521q)) {
                AbstractC0515k.a a5 = AbstractC0515k.a.Companion.a(bVar.b());
                if (a5 == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                m(a5.b());
                bVar.a(rVar, a5);
                l();
            }
        }
    }

    private final AbstractC0515k.b f(InterfaceC0521q interfaceC0521q) {
        b bVar;
        Map.Entry k5 = this.f7352c.k(interfaceC0521q);
        AbstractC0515k.b bVar2 = null;
        AbstractC0515k.b b5 = (k5 == null || (bVar = (b) k5.getValue()) == null) ? null : bVar.b();
        if (!this.f7358i.isEmpty()) {
            bVar2 = (AbstractC0515k.b) this.f7358i.get(r0.size() - 1);
        }
        a aVar = f7350k;
        return aVar.a(aVar.a(this.f7353d, b5), bVar2);
    }

    private final void g(String str) {
        if (!this.f7351b || AbstractC0524u.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void h(r rVar) {
        C2403b.d e5 = this.f7352c.e();
        Intrinsics.checkNotNullExpressionValue(e5, "observerMap.iteratorWithAdditions()");
        while (e5.hasNext() && !this.f7357h) {
            Map.Entry entry = (Map.Entry) e5.next();
            InterfaceC0521q interfaceC0521q = (InterfaceC0521q) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f7353d) < 0 && !this.f7357h && this.f7352c.contains(interfaceC0521q)) {
                m(bVar.b());
                AbstractC0515k.a b5 = AbstractC0515k.a.Companion.b(bVar.b());
                if (b5 == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(rVar, b5);
                l();
            }
        }
    }

    private final boolean j() {
        if (this.f7352c.size() == 0) {
            return true;
        }
        Map.Entry c5 = this.f7352c.c();
        Intrinsics.c(c5);
        AbstractC0515k.b b5 = ((b) c5.getValue()).b();
        Map.Entry f5 = this.f7352c.f();
        Intrinsics.c(f5);
        AbstractC0515k.b b6 = ((b) f5.getValue()).b();
        return b5 == b6 && this.f7353d == b6;
    }

    private final void k(AbstractC0515k.b bVar) {
        AbstractC0515k.b bVar2 = this.f7353d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == AbstractC0515k.b.INITIALIZED && bVar == AbstractC0515k.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + bVar + ", but was " + this.f7353d + " in component " + this.f7354e.get()).toString());
        }
        this.f7353d = bVar;
        if (this.f7356g || this.f7355f != 0) {
            this.f7357h = true;
            return;
        }
        this.f7356g = true;
        o();
        this.f7356g = false;
        if (this.f7353d == AbstractC0515k.b.DESTROYED) {
            this.f7352c = new C2402a();
        }
    }

    private final void l() {
        this.f7358i.remove(r0.size() - 1);
    }

    private final void m(AbstractC0515k.b bVar) {
        this.f7358i.add(bVar);
    }

    private final void o() {
        r rVar = (r) this.f7354e.get();
        if (rVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.f7357h = false;
            AbstractC0515k.b bVar = this.f7353d;
            Map.Entry c5 = this.f7352c.c();
            Intrinsics.c(c5);
            if (bVar.compareTo(((b) c5.getValue()).b()) < 0) {
                e(rVar);
            }
            Map.Entry f5 = this.f7352c.f();
            if (!this.f7357h && f5 != null && this.f7353d.compareTo(((b) f5.getValue()).b()) > 0) {
                h(rVar);
            }
        }
        this.f7357h = false;
        this.f7359j.setValue(b());
    }

    @Override // androidx.lifecycle.AbstractC0515k
    public void a(InterfaceC0521q interfaceC0521q) {
        r rVar;
        Intrinsics.checkNotNullParameter(interfaceC0521q, "observer");
        g("addObserver");
        AbstractC0515k.b bVar = this.f7353d;
        AbstractC0515k.b bVar2 = AbstractC0515k.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC0515k.b.INITIALIZED;
        }
        b bVar3 = new b(interfaceC0521q, bVar2);
        if (((b) this.f7352c.h(interfaceC0521q, bVar3)) == null && (rVar = (r) this.f7354e.get()) != null) {
            boolean z5 = this.f7355f != 0 || this.f7356g;
            AbstractC0515k.b f5 = f(interfaceC0521q);
            this.f7355f++;
            while (bVar3.b().compareTo(f5) < 0 && this.f7352c.contains(interfaceC0521q)) {
                m(bVar3.b());
                AbstractC0515k.a b5 = AbstractC0515k.a.Companion.b(bVar3.b());
                if (b5 == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(rVar, b5);
                l();
                f5 = f(interfaceC0521q);
            }
            if (!z5) {
                o();
            }
            this.f7355f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0515k
    public AbstractC0515k.b b() {
        return this.f7353d;
    }

    @Override // androidx.lifecycle.AbstractC0515k
    public void d(InterfaceC0521q interfaceC0521q) {
        Intrinsics.checkNotNullParameter(interfaceC0521q, "observer");
        g("removeObserver");
        this.f7352c.j(interfaceC0521q);
    }

    public void i(AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "event");
        g("handleLifecycleEvent");
        k(aVar.b());
    }

    public void n(AbstractC0515k.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "state");
        g("setCurrentState");
        k(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0523t(r rVar) {
        this(rVar, true);
        Intrinsics.checkNotNullParameter(rVar, "provider");
    }
}
