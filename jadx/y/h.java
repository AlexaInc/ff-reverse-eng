package y;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC2520d;
import z.C2518b;
import z.C2519c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private int f24045a;

    /* renamed from: b, reason: collision with root package name */
    private final C2519c f24046b;

    /* renamed from: c, reason: collision with root package name */
    private final C2518b f24047c;

    /* renamed from: d, reason: collision with root package name */
    private int f24048d;

    /* renamed from: e, reason: collision with root package name */
    private int f24049e;

    /* renamed from: f, reason: collision with root package name */
    private int f24050f;

    /* renamed from: g, reason: collision with root package name */
    private int f24051g;

    /* renamed from: h, reason: collision with root package name */
    private int f24052h;

    /* renamed from: i, reason: collision with root package name */
    private int f24053i;

    public h(int i5) {
        this.f24045a = i5;
        if (!(i5 > 0)) {
            AbstractC2520d.a("maxSize <= 0");
        }
        this.f24046b = new C2519c(0, 0.75f);
        this.f24047c = new C2518b();
    }

    private final int f(Object obj, Object obj2) {
        int g5 = g(obj, obj2);
        if (!(g5 >= 0)) {
            AbstractC2520d.b("Negative size: " + obj + '=' + obj2);
        }
        return g5;
    }

    protected Object a(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "key");
        return null;
    }

    protected void b(boolean z5, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter(obj, "key");
        Intrinsics.checkNotNullParameter(obj2, "oldValue");
    }

    public final Object c(Object obj) {
        Object d5;
        Intrinsics.checkNotNullParameter(obj, "key");
        synchronized (this.f24047c) {
            Object a5 = this.f24046b.a(obj);
            if (a5 != null) {
                this.f24052h++;
                return a5;
            }
            this.f24053i++;
            Object a6 = a(obj);
            if (a6 == null) {
                return null;
            }
            synchronized (this.f24047c) {
                try {
                    this.f24050f++;
                    d5 = this.f24046b.d(obj, a6);
                    if (d5 != null) {
                        this.f24046b.d(obj, d5);
                    } else {
                        this.f24048d += f(obj, a6);
                        Unit unit = Unit.a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (d5 != null) {
                b(false, obj, a6, d5);
                return d5;
            }
            i(this.f24045a);
            return a6;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object d5;
        Intrinsics.checkNotNullParameter(obj, "key");
        Intrinsics.checkNotNullParameter(obj2, "value");
        synchronized (this.f24047c) {
            try {
                this.f24049e++;
                this.f24048d += f(obj, obj2);
                d5 = this.f24046b.d(obj, obj2);
                if (d5 != null) {
                    this.f24048d -= f(obj, d5);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d5 != null) {
            b(false, obj, d5, obj2);
        }
        i(this.f24045a);
        return d5;
    }

    public final Object e(Object obj) {
        Object e5;
        Intrinsics.checkNotNullParameter(obj, "key");
        synchronized (this.f24047c) {
            try {
                e5 = this.f24046b.e(obj);
                if (e5 != null) {
                    this.f24048d -= f(obj, e5);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (e5 != null) {
            b(false, obj, e5, null);
        }
        return e5;
    }

    protected int g(Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "key");
        Intrinsics.checkNotNullParameter(obj2, "value");
        return 1;
    }

    public final Map h() {
        LinkedHashMap linkedHashMap;
        synchronized (this.f24047c) {
            linkedHashMap = new LinkedHashMap(this.f24046b.b().size());
            for (Map.Entry entry : this.f24046b.b()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001c A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x0010, B:13:0x001c, B:14:0x0021, B:16:0x0025, B:18:0x002e, B:20:0x003e), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e A[Catch: all -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x0010, B:13:0x001c, B:14:0x0021, B:16:0x0025, B:18:0x002e, B:20:0x003e), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(int r7) {
        /*
            r6 = this;
        L0:
            z.b r0 = r6.f24047c
            monitor-enter(r0)
            int r1 = r6.f24048d     // Catch: java.lang.Throwable -> L15
            r2 = 1
            if (r1 < 0) goto L19
            z.c r1 = r6.f24046b     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L17
            int r1 = r6.f24048d     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L19
            goto L17
        L15:
            r7 = move-exception
            goto L61
        L17:
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            if (r1 != 0) goto L21
            java.lang.String r1 = "LruCache.sizeOf() is reporting inconsistent results!"
            z.AbstractC2520d.b(r1)     // Catch: java.lang.Throwable -> L15
        L21:
            int r1 = r6.f24048d     // Catch: java.lang.Throwable -> L15
            if (r1 <= r7) goto L5f
            z.c r1 = r6.f24046b     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L2e
            goto L5f
        L2e:
            z.c r1 = r6.f24046b     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.b()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = kotlin.collections.CollectionsKt.P(r1)     // Catch: java.lang.Throwable -> L15
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L3e
            monitor-exit(r0)
            return
        L3e:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L15
            z.c r4 = r6.f24046b     // Catch: java.lang.Throwable -> L15
            r4.e(r3)     // Catch: java.lang.Throwable -> L15
            int r4 = r6.f24048d     // Catch: java.lang.Throwable -> L15
            int r5 = r6.f(r3, r1)     // Catch: java.lang.Throwable -> L15
            int r4 = r4 - r5
            r6.f24048d = r4     // Catch: java.lang.Throwable -> L15
            int r4 = r6.f24051g     // Catch: java.lang.Throwable -> L15
            int r4 = r4 + r2
            r6.f24051g = r4     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            r0 = 0
            r6.b(r2, r3, r1, r0)
            goto L0
        L5f:
            monitor-exit(r0)
            return
        L61:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y.h.i(int):void");
    }

    public String toString() {
        String str;
        synchronized (this.f24047c) {
            try {
                int i5 = this.f24052h;
                int i6 = this.f24053i + i5;
                str = "LruCache[maxSize=" + this.f24045a + ",hits=" + this.f24052h + ",misses=" + this.f24053i + ",hitRate=" + (i6 != 0 ? (i5 * 100) / i6 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
