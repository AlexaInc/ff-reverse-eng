package g2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f24062a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f24063b = new java.util.ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f24064c = g2.c.f24054d.e();

    /* renamed from: d, reason: collision with root package name */
    private java.util.concurrent.ScheduledFuture f24065d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f24066e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f24067f;

    private final void b() {
        java.util.concurrent.ScheduledFuture scheduledFuture = this.f24065d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
        this.f24065d = null;
    }

    private final void e(java.util.List list) {
        java.util.Iterator it = list.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private final void f() {
        if (this.f24067f) {
            throw new java.lang.IllegalStateException("Object already closed");
        }
    }

    public final void a() {
        synchronized (this.f24062a) {
            f();
            if (this.f24066e) {
                return;
            }
            b();
            this.f24066e = true;
            java.util.ArrayList arrayList = new java.util.ArrayList(this.f24063b);
            kotlin.Unit unit = kotlin.Unit.f27331a;
            e(arrayList);
        }
    }

    public final g2.d c() {
        g2.d dVar;
        synchronized (this.f24062a) {
            f();
            dVar = new g2.d(this);
        }
        return dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f24062a) {
            if (this.f24067f) {
                return;
            }
            b();
            java.util.Iterator it = this.f24063b.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
            this.f24063b.clear();
            this.f24067f = true;
            kotlin.Unit unit = kotlin.Unit.f27331a;
        }
    }

    public final boolean d() {
        boolean z9;
        synchronized (this.f24062a) {
            f();
            z9 = this.f24066e;
        }
        return z9;
    }

    public java.lang.String toString() {
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format(java.util.Locale.US, "%s@%s[cancellationRequested=%s]", java.util.Arrays.copyOf(new java.lang.Object[]{g2.e.class.getName(), java.lang.Integer.toHexString(hashCode()), java.lang.Boolean.toString(d())}, 3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }
}
