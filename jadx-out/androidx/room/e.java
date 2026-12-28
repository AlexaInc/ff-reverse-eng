package androidx.room;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f11212a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.room.d f11213b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Executor f11214c;

    /* renamed from: d, reason: collision with root package name */
    private final android.content.Context f11215d;

    /* renamed from: e, reason: collision with root package name */
    private int f11216e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.room.d.c f11217f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.room.c f11218g;

    /* renamed from: h, reason: collision with root package name */
    private final androidx.room.b f11219h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f11220i;

    /* renamed from: j, reason: collision with root package name */
    private final android.content.ServiceConnection f11221j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.Runnable f11222k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.Runnable f11223l;

    public static final class a extends androidx.room.d.c {
        a(java.lang.String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.d.c
        public boolean b() {
            return true;
        }

        @Override // androidx.room.d.c
        public void c(java.util.Set tables) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tables, "tables");
            if (androidx.room.e.this.j().get()) {
                return;
            }
            try {
                androidx.room.c h9 = androidx.room.e.this.h();
                if (h9 != null) {
                    h9.q1(androidx.room.e.this.c(), (java.lang.String[]) tables.toArray(new java.lang.String[0]));
                }
            } catch (android.os.RemoteException e9) {
                android.util.Log.w("ROOM", "Cannot broadcast invalidation", e9);
            }
        }
    }

    public static final class b extends androidx.room.b.a {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(androidx.room.e this$0, java.lang.String[] tables) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tables, "$tables");
            this$0.e().k((java.lang.String[]) java.util.Arrays.copyOf(tables, tables.length));
        }

        @Override // androidx.room.b
        public void G(final java.lang.String[] tables) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tables, "tables");
            java.util.concurrent.Executor d9 = androidx.room.e.this.d();
            final androidx.room.e eVar = androidx.room.e.this;
            d9.execute(new java.lang.Runnable() { // from class: C0.p
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.room.e.b.k(androidx.room.e.this, tables);
                }
            });
        }
    }

    public static final class c implements android.content.ServiceConnection {
        c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName name, android.os.IBinder service) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(service, "service");
            androidx.room.e.this.m(androidx.room.c.a.f(service));
            androidx.room.e.this.d().execute(androidx.room.e.this.i());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName name) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            androidx.room.e.this.d().execute(androidx.room.e.this.g());
            androidx.room.e.this.m(null);
        }
    }

    public e(android.content.Context context, java.lang.String name, android.content.Intent serviceIntent, androidx.room.d invalidationTracker, java.util.concurrent.Executor executor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(invalidationTracker, "invalidationTracker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        this.f11212a = name;
        this.f11213b = invalidationTracker;
        this.f11214c = executor;
        android.content.Context applicationContext = context.getApplicationContext();
        this.f11215d = applicationContext;
        this.f11219h = new androidx.room.e.b();
        this.f11220i = new java.util.concurrent.atomic.AtomicBoolean(false);
        androidx.room.e.c cVar = new androidx.room.e.c();
        this.f11221j = cVar;
        this.f11222k = new java.lang.Runnable() { // from class: C0.n
            @Override // java.lang.Runnable
            public final void run() {
                androidx.room.e.n(androidx.room.e.this);
            }
        };
        this.f11223l = new java.lang.Runnable() { // from class: C0.o
            @Override // java.lang.Runnable
            public final void run() {
                androidx.room.e.k(androidx.room.e.this);
            }
        };
        l(new androidx.room.e.a((java.lang.String[]) invalidationTracker.i().keySet().toArray(new java.lang.String[0])));
        applicationContext.bindService(serviceIntent, cVar, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(androidx.room.e this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f11213b.n(this$0.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(androidx.room.e this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            androidx.room.c cVar = this$0.f11218g;
            if (cVar != null) {
                this$0.f11216e = cVar.U(this$0.f11219h, this$0.f11212a);
                this$0.f11213b.c(this$0.f());
            }
        } catch (android.os.RemoteException e9) {
            android.util.Log.w("ROOM", "Cannot register multi-instance invalidation callback", e9);
        }
    }

    public final int c() {
        return this.f11216e;
    }

    public final java.util.concurrent.Executor d() {
        return this.f11214c;
    }

    public final androidx.room.d e() {
        return this.f11213b;
    }

    public final androidx.room.d.c f() {
        androidx.room.d.c cVar = this.f11217f;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.Intrinsics.q("observer");
        return null;
    }

    public final java.lang.Runnable g() {
        return this.f11223l;
    }

    public final androidx.room.c h() {
        return this.f11218g;
    }

    public final java.lang.Runnable i() {
        return this.f11222k;
    }

    public final java.util.concurrent.atomic.AtomicBoolean j() {
        return this.f11220i;
    }

    public final void l(androidx.room.d.c cVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.f11217f = cVar;
    }

    public final void m(androidx.room.c cVar) {
        this.f11218g = cVar;
    }
}
