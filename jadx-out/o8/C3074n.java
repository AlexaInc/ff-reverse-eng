package o8;

/* renamed from: o8.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3074n extends o8.a0 {

    /* renamed from: f, reason: collision with root package name */
    private o8.a0 f29997f;

    public C3074n(o8.a0 delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f29997f = delegate;
    }

    @Override // o8.a0
    public o8.a0 a() {
        return this.f29997f.a();
    }

    @Override // o8.a0
    public o8.a0 b() {
        return this.f29997f.b();
    }

    @Override // o8.a0
    public long c() {
        return this.f29997f.c();
    }

    @Override // o8.a0
    public o8.a0 d(long j9) {
        return this.f29997f.d(j9);
    }

    @Override // o8.a0
    public boolean e() {
        return this.f29997f.e();
    }

    @Override // o8.a0
    public void f() {
        this.f29997f.f();
    }

    @Override // o8.a0
    public o8.a0 g(long j9, java.util.concurrent.TimeUnit unit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(unit, "unit");
        return this.f29997f.g(j9, unit);
    }

    public final o8.a0 i() {
        return this.f29997f;
    }

    public final o8.C3074n j(o8.a0 delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f29997f = delegate;
        return this;
    }
}
