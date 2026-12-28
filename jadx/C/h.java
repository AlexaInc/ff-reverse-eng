package C;

import C.d;
import C.f;
import G7.n;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final Function1 f149a = a.f161b;

    /* renamed from: b, reason: collision with root package name */
    private static final A.l f150b = new A.l();

    /* renamed from: c, reason: collision with root package name */
    private static final Object f151c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static f f152d;

    /* renamed from: e, reason: collision with root package name */
    private static int f153e;

    /* renamed from: f, reason: collision with root package name */
    private static final e f154f;

    /* renamed from: g, reason: collision with root package name */
    private static final i f155g;

    /* renamed from: h, reason: collision with root package name */
    private static List f156h;

    /* renamed from: i, reason: collision with root package name */
    private static List f157i;

    /* renamed from: j, reason: collision with root package name */
    private static final AtomicReference f158j;

    /* renamed from: k, reason: collision with root package name */
    private static final d f159k;

    /* renamed from: l, reason: collision with root package name */
    private static A.b f160l;

    static {
        f.a aVar = f.f137e;
        f152d = aVar.a();
        f153e = 2;
        f154f = new e();
        f155g = new i();
        f156h = CollectionsKt.k();
        f157i = CollectionsKt.k();
        int i5 = f153e;
        f153e = i5 + 1;
        C.a aVar2 = new C.a(i5, aVar.a());
        f152d = f152d.j(aVar2.a());
        AtomicReference atomicReference = new AtomicReference(aVar2);
        f158j = atomicReference;
        f159k = (d) atomicReference.get();
        f160l = new A.b(0);
    }

    public static final l c(l lVar) {
        l g5;
        d.a aVar = d.f127d;
        d a5 = aVar.a();
        l g6 = g(lVar, a5.a(), a5.b());
        if (g6 != null) {
            return g6;
        }
        synchronized (e()) {
            d a6 = aVar.a();
            g5 = g(lVar, a6.a(), a6.b());
        }
        if (g5 != null) {
            return g5;
        }
        f();
        throw new s7.e();
    }

    public static final d d() {
        d dVar = (d) f150b.a();
        return dVar == null ? (d) f158j.get() : dVar;
    }

    public static final Object e() {
        return f151c;
    }

    private static final Void f() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    private static final l g(l lVar, int i5, f fVar) {
        l lVar2 = null;
        while (lVar != null) {
            if (k(lVar, i5, fVar) && (lVar2 == null || lVar2.b() < lVar.b())) {
                lVar2 = lVar;
            }
            lVar = lVar.a();
        }
        if (lVar2 != null) {
            return lVar2;
        }
        return null;
    }

    public static final l h(l lVar, j jVar) {
        l g5;
        d.a aVar = d.f127d;
        d a5 = aVar.a();
        Function1 c5 = a5.c();
        if (c5 != null) {
            c5.invoke(jVar);
        }
        l g6 = g(lVar, a5.a(), a5.b());
        if (g6 != null) {
            return g6;
        }
        synchronized (e()) {
            d a6 = aVar.a();
            l i5 = jVar.i();
            Intrinsics.d(i5, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            g5 = g(i5, a6.a(), a6.b());
            if (g5 == null) {
                f();
                throw new s7.e();
            }
        }
        return g5;
    }

    public static final int i(int i5, f fVar) {
        int a5;
        int h5 = fVar.h(i5);
        synchronized (e()) {
            a5 = f154f.a(h5);
        }
        return a5;
    }

    private static final boolean j(int i5, int i6, f fVar) {
        return (i6 == 0 || i6 > i5 || fVar.g(i6)) ? false : true;
    }

    private static final boolean k(l lVar, int i5, f fVar) {
        return j(i5, lVar.b(), fVar);
    }

    static final class a extends n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final a f161b = new a();

        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((f) obj);
            return Unit.a;
        }

        public final void a(f fVar) {
        }
    }
}
