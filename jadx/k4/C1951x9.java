package k4;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import z3.C2543h;

/* renamed from: k4.x9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1951x9 {

    /* renamed from: k, reason: collision with root package name */
    private static AbstractC1767h0 f20604k;

    /* renamed from: l, reason: collision with root package name */
    private static final AbstractC1789j0 f20605l = AbstractC1789j0.e("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a, reason: collision with root package name */
    private final String f20606a;

    /* renamed from: b, reason: collision with root package name */
    private final String f20607b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1842n9 f20608c;

    /* renamed from: d, reason: collision with root package name */
    private final d6.m f20609d;

    /* renamed from: e, reason: collision with root package name */
    private final Task f20610e;

    /* renamed from: f, reason: collision with root package name */
    private final Task f20611f;

    /* renamed from: g, reason: collision with root package name */
    private final String f20612g;

    /* renamed from: h, reason: collision with root package name */
    private final int f20613h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f20614i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private final Map f20615j = new HashMap();

    public C1951x9(Context context, final d6.m mVar, InterfaceC1842n9 interfaceC1842n9, String str) {
        this.f20606a = context.getPackageName();
        this.f20607b = d6.c.a(context);
        this.f20609d = mVar;
        this.f20608c = interfaceC1842n9;
        K9.a();
        this.f20612g = str;
        this.f20610e = d6.g.a().b(new Callable() { // from class: k4.t9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C1951x9.this.b();
            }
        });
        d6.g a5 = d6.g.a();
        Objects.requireNonNull(mVar);
        this.f20611f = a5.b(new Callable() { // from class: k4.u9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mVar.a();
            }
        });
        AbstractC1789j0 abstractC1789j0 = f20605l;
        this.f20613h = abstractC1789j0.containsKey(str) ? DynamiteModule.b(context, (String) abstractC1789j0.get(str)) : -1;
    }

    static long a(List list, double d5) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d5 / 100.0d) * list.size())) - 1, 0))).longValue();
    }

    private static synchronized AbstractC1767h0 i() {
        synchronized (C1951x9.class) {
            try {
                AbstractC1767h0 abstractC1767h0 = f20604k;
                if (abstractC1767h0 != null) {
                    return abstractC1767h0;
                }
                R.i a5 = R.e.a(Resources.getSystem().getConfiguration());
                C1734e0 c1734e0 = new C1734e0();
                for (int i5 = 0; i5 < a5.g(); i5++) {
                    c1734e0.e(d6.c.b(a5.d(i5)));
                }
                AbstractC1767h0 g5 = c1734e0.g();
                f20604k = g5;
                return g5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String j() {
        if (this.f20610e.isSuccessful()) {
            return (String) this.f20610e.getResult();
        }
        return C2543h.a().b(this.f20612g);
    }

    private final boolean k(M6 m6, long j5, long j6) {
        return this.f20614i.get(m6) == null || j5 - ((Long) this.f20614i.get(m6)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    final /* synthetic */ String b() {
        return C2543h.a().b(this.f20612g);
    }

    final /* synthetic */ void c(InterfaceC1831m9 interfaceC1831m9, M6 m6, String str) {
        interfaceC1831m9.d(m6);
        String c5 = interfaceC1831m9.c();
        I8 i8 = new I8();
        i8.b(this.f20606a);
        i8.c(this.f20607b);
        i8.h(i());
        i8.g(Boolean.TRUE);
        i8.l(c5);
        i8.j(str);
        i8.i(this.f20611f.isSuccessful() ? (String) this.f20611f.getResult() : this.f20609d.a());
        i8.d(10);
        i8.k(Integer.valueOf(this.f20613h));
        interfaceC1831m9.a(i8);
        this.f20608c.a(interfaceC1831m9);
    }

    public final void d(InterfaceC1831m9 interfaceC1831m9, M6 m6) {
        e(interfaceC1831m9, m6, j());
    }

    public final void e(final InterfaceC1831m9 interfaceC1831m9, final M6 m6, final String str) {
        d6.g.d().execute(new Runnable() { // from class: k4.r9
            @Override // java.lang.Runnable
            public final void run() {
                C1951x9.this.c(interfaceC1831m9, m6, str);
            }
        });
    }

    public final void f(InterfaceC1940w9 interfaceC1940w9, M6 m6) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (k(m6, elapsedRealtime, 30L)) {
            this.f20614i.put(m6, Long.valueOf(elapsedRealtime));
            e(interfaceC1940w9.zza(), m6, j());
        }
    }

    final /* synthetic */ void g(M6 m6, i6.j jVar) {
        InterfaceC1822m0 interfaceC1822m0 = (InterfaceC1822m0) this.f20615j.get(m6);
        if (interfaceC1822m0 != null) {
            for (Object obj : interfaceC1822m0.i()) {
                ArrayList arrayList = new ArrayList(interfaceC1822m0.b(obj));
                Collections.sort(arrayList);
                C1817l6 c1817l6 = new C1817l6();
                int size = arrayList.size();
                int i5 = 0;
                long j5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    j5 += ((Long) obj2).longValue();
                }
                c1817l6.a(Long.valueOf(j5 / arrayList.size()));
                c1817l6.c(Long.valueOf(a(arrayList, 100.0d)));
                c1817l6.f(Long.valueOf(a(arrayList, 75.0d)));
                c1817l6.d(Long.valueOf(a(arrayList, 50.0d)));
                c1817l6.b(Long.valueOf(a(arrayList, 25.0d)));
                c1817l6.e(Long.valueOf(a(arrayList, 0.0d)));
                e(jVar.a(obj, arrayList.size(), c1817l6.g()), m6, j());
            }
            this.f20615j.remove(m6);
        }
    }

    final /* synthetic */ void h(final M6 m6, Object obj, long j5, final i6.j jVar) {
        if (!this.f20615j.containsKey(m6)) {
            this.f20615j.put(m6, J.p());
        }
        ((InterfaceC1822m0) this.f20615j.get(m6)).a(obj, Long.valueOf(j5));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (k(m6, elapsedRealtime, 30L)) {
            this.f20614i.put(m6, Long.valueOf(elapsedRealtime));
            d6.g.d().execute(new Runnable() { // from class: k4.s9
                @Override // java.lang.Runnable
                public final void run() {
                    C1951x9.this.g(m6, jVar);
                }
            });
        }
    }
}
