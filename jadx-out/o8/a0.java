package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class a0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o8.a0.b f29932d = new o8.a0.b(null);

    /* renamed from: e, reason: collision with root package name */
    public static final o8.a0 f29933e = new o8.a0.a();

    /* renamed from: a, reason: collision with root package name */
    private boolean f29934a;

    /* renamed from: b, reason: collision with root package name */
    private long f29935b;

    /* renamed from: c, reason: collision with root package name */
    private long f29936c;

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public o8.a0 a() {
        this.f29934a = false;
        return this;
    }

    public o8.a0 b() {
        this.f29936c = 0L;
        return this;
    }

    public long c() {
        if (this.f29934a) {
            return this.f29935b;
        }
        throw new java.lang.IllegalStateException("No deadline");
    }

    public o8.a0 d(long j9) {
        this.f29934a = true;
        this.f29935b = j9;
        return this;
    }

    public boolean e() {
        return this.f29934a;
    }

    public void f() {
        if (java.lang.Thread.currentThread().isInterrupted()) {
            throw new java.io.InterruptedIOException("interrupted");
        }
        if (this.f29934a && this.f29935b - java.lang.System.nanoTime() <= 0) {
            throw new java.io.InterruptedIOException("deadline reached");
        }
    }

    public o8.a0 g(long j9, java.util.concurrent.TimeUnit unit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(unit, "unit");
        if (j9 >= 0) {
            this.f29936c = unit.toNanos(j9);
            return this;
        }
        throw new java.lang.IllegalArgumentException(("timeout < 0: " + j9).toString());
    }

    public long h() {
        return this.f29936c;
    }

    public static final class a extends o8.a0 {
        a() {
        }

        @Override // o8.a0
        public o8.a0 g(long j9, java.util.concurrent.TimeUnit unit) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(unit, "unit");
            return this;
        }

        @Override // o8.a0
        public void f() {
        }

        @Override // o8.a0
        public o8.a0 d(long j9) {
            return this;
        }
    }
}
