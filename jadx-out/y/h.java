package y;

/* loaded from: /home/user/ff_apk/classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private int f32842a;

    /* renamed from: b, reason: collision with root package name */
    private final z.C3492c f32843b;

    /* renamed from: c, reason: collision with root package name */
    private final z.C3491b f32844c;

    /* renamed from: d, reason: collision with root package name */
    private int f32845d;

    /* renamed from: e, reason: collision with root package name */
    private int f32846e;

    /* renamed from: f, reason: collision with root package name */
    private int f32847f;

    /* renamed from: g, reason: collision with root package name */
    private int f32848g;

    /* renamed from: h, reason: collision with root package name */
    private int f32849h;

    /* renamed from: i, reason: collision with root package name */
    private int f32850i;

    public h(int i9) {
        this.f32842a = i9;
        if (!(i9 > 0)) {
            z.AbstractC3493d.a("maxSize <= 0");
        }
        this.f32843b = new z.C3492c(0, 0.75f);
        this.f32844c = new z.C3491b();
    }

    private final int f(java.lang.Object obj, java.lang.Object obj2) {
        int g9 = g(obj, obj2);
        if (!(g9 >= 0)) {
            z.AbstractC3493d.b("Negative size: " + obj + '=' + obj2);
        }
        return g9;
    }

    protected java.lang.Object a(java.lang.Object key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    protected void b(boolean z9, java.lang.Object key, java.lang.Object oldValue, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(oldValue, "oldValue");
    }

    public final java.lang.Object c(java.lang.Object key) {
        java.lang.Object d9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f32844c) {
            java.lang.Object a9 = this.f32843b.a(key);
            if (a9 != null) {
                this.f32849h++;
                return a9;
            }
            this.f32850i++;
            java.lang.Object a10 = a(key);
            if (a10 == null) {
                return null;
            }
            synchronized (this.f32844c) {
                try {
                    this.f32847f++;
                    d9 = this.f32843b.d(key, a10);
                    if (d9 != null) {
                        this.f32843b.d(key, d9);
                    } else {
                        this.f32845d += f(key, a10);
                        kotlin.Unit unit = kotlin.Unit.f27331a;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (d9 != null) {
                b(false, key, a10, d9);
                return d9;
            }
            i(this.f32842a);
            return a10;
        }
    }

    public final java.lang.Object d(java.lang.Object key, java.lang.Object value) {
        java.lang.Object d9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.f32844c) {
            try {
                this.f32846e++;
                this.f32845d += f(key, value);
                d9 = this.f32843b.d(key, value);
                if (d9 != null) {
                    this.f32845d -= f(key, d9);
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        if (d9 != null) {
            b(false, key, d9, value);
        }
        i(this.f32842a);
        return d9;
    }

    public final java.lang.Object e(java.lang.Object key) {
        java.lang.Object e9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f32844c) {
            try {
                e9 = this.f32843b.e(key);
                if (e9 != null) {
                    this.f32845d -= f(key, e9);
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        if (e9 != null) {
            b(false, key, e9, null);
        }
        return e9;
    }

    protected int g(java.lang.Object key, java.lang.Object value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        return 1;
    }

    public final java.util.Map h() {
        java.util.LinkedHashMap linkedHashMap;
        synchronized (this.f32844c) {
            linkedHashMap = new java.util.LinkedHashMap(this.f32843b.b().size());
            for (java.util.Map.Entry entry : this.f32843b.b()) {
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
            z.b r0 = r6.f32844c
            monitor-enter(r0)
            int r1 = r6.f32845d     // Catch: java.lang.Throwable -> L15
            r2 = 1
            if (r1 < 0) goto L19
            z.c r1 = r6.f32843b     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L17
            int r1 = r6.f32845d     // Catch: java.lang.Throwable -> L15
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
            z.AbstractC3493d.b(r1)     // Catch: java.lang.Throwable -> L15
        L21:
            int r1 = r6.f32845d     // Catch: java.lang.Throwable -> L15
            if (r1 <= r7) goto L5f
            z.c r1 = r6.f32843b     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L2e
            goto L5f
        L2e:
            z.c r1 = r6.f32843b     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.b()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = kotlin.collections.CollectionsKt.P(r1)     // Catch: java.lang.Throwable -> L15
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L3e
            monitor-exit(r0)
            return
        L3e:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L15
            z.c r4 = r6.f32843b     // Catch: java.lang.Throwable -> L15
            r4.e(r3)     // Catch: java.lang.Throwable -> L15
            int r4 = r6.f32845d     // Catch: java.lang.Throwable -> L15
            int r5 = r6.f(r3, r1)     // Catch: java.lang.Throwable -> L15
            int r4 = r4 - r5
            r6.f32845d = r4     // Catch: java.lang.Throwable -> L15
            int r4 = r6.f32848g     // Catch: java.lang.Throwable -> L15
            int r4 = r4 + r2
            r6.f32848g = r4     // Catch: java.lang.Throwable -> L15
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

    public java.lang.String toString() {
        java.lang.String str;
        synchronized (this.f32844c) {
            try {
                int i9 = this.f32849h;
                int i10 = this.f32850i + i9;
                str = "LruCache[maxSize=" + this.f32842a + ",hits=" + this.f32849h + ",misses=" + this.f32850i + ",hitRate=" + (i10 != 0 ? (i9 * 100) / i10 : 0) + "%]";
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
