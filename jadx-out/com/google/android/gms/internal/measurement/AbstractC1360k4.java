package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1360k4 {

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.Object f17781g = new java.lang.Object();

    /* renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.gms.internal.measurement.AbstractC1342i4 f17782h;

    /* renamed from: i, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicInteger f17783i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f17784j = 0;

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.internal.measurement.C1333h4 f17785a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.String f17786b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object f17787c;

    /* renamed from: d, reason: collision with root package name */
    private volatile int f17788d = -1;

    /* renamed from: e, reason: collision with root package name */
    private volatile java.lang.Object f17789e;

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f17790f;

    static {
        new java.util.concurrent.atomic.AtomicReference();
        X4.h.i(new java.lang.Object() { // from class: com.google.android.gms.internal.measurement.c4
        }, "BuildInfo must be non-null");
        f17783i = new java.util.concurrent.atomic.AtomicInteger();
    }

    /* synthetic */ AbstractC1360k4(com.google.android.gms.internal.measurement.C1333h4 c1333h4, java.lang.String str, java.lang.Object obj, boolean z9, com.google.android.gms.internal.measurement.AbstractC1351j4 abstractC1351j4) {
        if (c1333h4.f17740a == null) {
            throw new java.lang.IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f17785a = c1333h4;
        this.f17786b = str;
        this.f17787c = obj;
        this.f17790f = false;
    }

    public static void c() {
        f17783i.incrementAndGet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x004c, code lost:
    
        throw r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(final android.content.Context r3) {
        /*
            com.google.android.gms.internal.measurement.i4 r0 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17782h
            if (r0 != 0) goto L4d
            if (r3 != 0) goto L7
            goto L4d
        L7:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17781g
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.i4 r1 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17782h     // Catch: java.lang.Throwable -> L47
            if (r1 != 0) goto L49
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.i4 r1 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17782h     // Catch: java.lang.Throwable -> L21
            android.content.Context r2 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L18
            r3 = r2
        L18:
            if (r1 == 0) goto L23
            android.content.Context r2 = r1.a()     // Catch: java.lang.Throwable -> L21
            if (r2 == r3) goto L43
            goto L23
        L21:
            r3 = move-exception
            goto L45
        L23:
            if (r1 == 0) goto L2e
            com.google.android.gms.internal.measurement.O3.e()     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.C1378m4.d()     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.V3.e()     // Catch: java.lang.Throwable -> L21
        L2e:
            com.google.android.gms.internal.measurement.a4 r1 = new com.google.android.gms.internal.measurement.a4     // Catch: java.lang.Throwable -> L21
            r1.<init>()     // Catch: java.lang.Throwable -> L21
            X4.k r1 = X4.l.a(r1)     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.L3 r2 = new com.google.android.gms.internal.measurement.L3     // Catch: java.lang.Throwable -> L21
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.AbstractC1360k4.f17782h = r2     // Catch: java.lang.Throwable -> L21
            java.util.concurrent.atomic.AtomicInteger r3 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17783i     // Catch: java.lang.Throwable -> L21
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> L21
        L43:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            goto L49
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r3     // Catch: java.lang.Throwable -> L47
        L47:
            r3 = move-exception
            goto L4b
        L49:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r3
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC1360k4.d(android.content.Context):void");
    }

    abstract java.lang.Object a(java.lang.Object obj);

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:16:0x0050, B:18:0x005b, B:20:0x0065, B:22:0x008e, B:24:0x0096, B:27:0x00bd, B:30:0x00c5, B:31:0x00c8, B:32:0x00cc, B:33:0x009f, B:35:0x00a3, B:37:0x00b3, B:39:0x00b9, B:43:0x0079, B:46:0x00d0), top: B:4:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:16:0x0050, B:18:0x005b, B:20:0x0065, B:22:0x008e, B:24:0x0096, B:27:0x00bd, B:30:0x00c5, B:31:0x00c8, B:32:0x00cc, B:33:0x009f, B:35:0x00a3, B:37:0x00b3, B:39:0x00b9, B:43:0x0079, B:46:0x00d0), top: B:4:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:16:0x0050, B:18:0x005b, B:20:0x0065, B:22:0x008e, B:24:0x0096, B:27:0x00bd, B:30:0x00c5, B:31:0x00c8, B:32:0x00cc, B:33:0x009f, B:35:0x00a3, B:37:0x00b3, B:39:0x00b9, B:43:0x0079, B:46:0x00d0), top: B:4:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b() {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17783i
            int r0 = r0.get()
            int r1 = r9.f17788d
            if (r1 >= r0) goto Ld4
            monitor-enter(r9)
            int r1 = r9.f17788d     // Catch: java.lang.Throwable -> L47
            if (r1 >= r0) goto Ld0
            com.google.android.gms.internal.measurement.i4 r1 = com.google.android.gms.internal.measurement.AbstractC1360k4.f17782h     // Catch: java.lang.Throwable -> L47
            X4.g r2 = X4.g.a()     // Catch: java.lang.Throwable -> L47
            r3 = 0
            if (r1 == 0) goto L4a
            X4.k r4 = r1.b()     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L4a
            X4.k r2 = r1.b()     // Catch: java.lang.Throwable -> L47
            java.lang.Object r2 = X4.h.h(r2)     // Catch: java.lang.Throwable -> L47
            X4.k r2 = (X4.k) r2     // Catch: java.lang.Throwable -> L47
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L47
            X4.g r2 = (X4.g) r2     // Catch: java.lang.Throwable -> L47
            boolean r4 = r2.c()     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r2.b()     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.P3 r4 = (com.google.android.gms.internal.measurement.P3) r4     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.h4 r5 = r9.f17785a     // Catch: java.lang.Throwable -> L47
            android.net.Uri r6 = r5.f17740a     // Catch: java.lang.Throwable -> L47
            java.lang.String r5 = r5.f17742c     // Catch: java.lang.Throwable -> L47
            java.lang.String r7 = r9.f17786b     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = r4.a(r6, r3, r5, r7)     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r0 = move-exception
            goto Ld2
        L4a:
            r4 = r3
        L4b:
            if (r1 == 0) goto L4f
            r5 = 1
            goto L50
        L4f:
            r5 = 0
        L50:
            java.lang.String r6 = "Must call PhenotypeFlagInitializer.maybeInit() first"
            X4.h.n(r5, r6)     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.h4 r5 = r9.f17785a     // Catch: java.lang.Throwable -> L47
            android.net.Uri r6 = r5.f17740a     // Catch: java.lang.Throwable -> L47
            if (r6 == 0) goto L79
            android.content.Context r7 = r1.a()     // Catch: java.lang.Throwable -> L47
            boolean r7 = com.google.android.gms.internal.measurement.X3.a(r7, r6)     // Catch: java.lang.Throwable -> L47
            if (r7 == 0) goto L77
            android.content.Context r7 = r1.a()     // Catch: java.lang.Throwable -> L47
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.Z3 r8 = new com.google.android.gms.internal.measurement.Z3     // Catch: java.lang.Throwable -> L47
            r8.<init>()     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.O3 r6 = com.google.android.gms.internal.measurement.O3.b(r7, r6, r8)     // Catch: java.lang.Throwable -> L47
            goto L8c
        L77:
            r6 = r3
            goto L8c
        L79:
            android.content.Context r6 = r1.a()     // Catch: java.lang.Throwable -> L47
            java.lang.Object r7 = X4.h.h(r3)     // Catch: java.lang.Throwable -> L47
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.Z3 r8 = new com.google.android.gms.internal.measurement.Z3     // Catch: java.lang.Throwable -> L47
            r8.<init>()     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.m4 r6 = com.google.android.gms.internal.measurement.C1378m4.b(r6, r7, r8)     // Catch: java.lang.Throwable -> L47
        L8c:
            if (r6 == 0) goto L9b
            java.lang.String r7 = r9.f17786b     // Catch: java.lang.Throwable -> L47
            java.lang.Object r6 = r6.a(r7)     // Catch: java.lang.Throwable -> L47
            if (r6 == 0) goto L9b
            java.lang.Object r6 = r9.a(r6)     // Catch: java.lang.Throwable -> L47
            goto L9c
        L9b:
            r6 = r3
        L9c:
            if (r6 == 0) goto L9f
            goto Lbd
        L9f:
            boolean r5 = r5.f17743d     // Catch: java.lang.Throwable -> L47
            if (r5 != 0) goto Lb7
            android.content.Context r1 = r1.a()     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.V3 r1 = com.google.android.gms.internal.measurement.V3.b(r1)     // Catch: java.lang.Throwable -> L47
            java.lang.String r5 = r9.f17786b     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = r1.a(r5)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto Lb7
            java.lang.Object r3 = r9.a(r1)     // Catch: java.lang.Throwable -> L47
        Lb7:
            if (r3 != 0) goto Lbc
            java.lang.Object r6 = r9.f17787c     // Catch: java.lang.Throwable -> L47
            goto Lbd
        Lbc:
            r6 = r3
        Lbd:
            boolean r1 = r2.c()     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto Lcc
            if (r4 != 0) goto Lc8
            java.lang.Object r6 = r9.f17787c     // Catch: java.lang.Throwable -> L47
            goto Lcc
        Lc8:
            java.lang.Object r6 = r9.a(r4)     // Catch: java.lang.Throwable -> L47
        Lcc:
            r9.f17789e = r6     // Catch: java.lang.Throwable -> L47
            r9.f17788d = r0     // Catch: java.lang.Throwable -> L47
        Ld0:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L47
            goto Ld4
        Ld2:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L47
            throw r0
        Ld4:
            java.lang.Object r0 = r9.f17789e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC1360k4.b():java.lang.Object");
    }
}
