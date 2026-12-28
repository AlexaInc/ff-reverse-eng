package x4;

/* renamed from: x4.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3447d {

    /* renamed from: a, reason: collision with root package name */
    private long f32281a;

    /* renamed from: b, reason: collision with root package name */
    private long f32282b;

    /* renamed from: c, reason: collision with root package name */
    private android.animation.TimeInterpolator f32283c;

    /* renamed from: d, reason: collision with root package name */
    private int f32284d;

    /* renamed from: e, reason: collision with root package name */
    private int f32285e;

    public C3447d(long j9, long j10) {
        this.f32283c = null;
        this.f32284d = 0;
        this.f32285e = 1;
        this.f32281a = j9;
        this.f32282b = j10;
    }

    static x4.C3447d a(android.animation.ValueAnimator valueAnimator) {
        x4.C3447d c3447d = new x4.C3447d(valueAnimator.getStartDelay(), valueAnimator.getDuration(), e(valueAnimator));
        c3447d.f32284d = valueAnimator.getRepeatCount();
        c3447d.f32285e = valueAnimator.getRepeatMode();
        return c3447d;
    }

    private static android.animation.TimeInterpolator e(android.animation.ValueAnimator valueAnimator) {
        android.animation.TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof android.view.animation.AccelerateDecelerateInterpolator) || interpolator == null) ? x4.AbstractC3444a.f32275b : interpolator instanceof android.view.animation.AccelerateInterpolator ? x4.AbstractC3444a.f32276c : interpolator instanceof android.view.animation.DecelerateInterpolator ? x4.AbstractC3444a.f32277d : interpolator;
    }

    public long b() {
        return this.f32281a;
    }

    public long c() {
        return this.f32282b;
    }

    public android.animation.TimeInterpolator d() {
        android.animation.TimeInterpolator timeInterpolator = this.f32283c;
        return timeInterpolator != null ? timeInterpolator : x4.AbstractC3444a.f32275b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4.C3447d)) {
            return false;
        }
        x4.C3447d c3447d = (x4.C3447d) obj;
        if (b() == c3447d.b() && c() == c3447d.c() && f() == c3447d.f() && g() == c3447d.g()) {
            return d().getClass().equals(c3447d.d().getClass());
        }
        return false;
    }

    public int f() {
        return this.f32284d;
    }

    public int g() {
        return this.f32285e;
    }

    public int hashCode() {
        return (((((((((int) (b() ^ (b() >>> 32))) * 31) + ((int) (c() ^ (c() >>> 32)))) * 31) + d().getClass().hashCode()) * 31) + f()) * 31) + g();
    }

    public java.lang.String toString() {
        return '\n' + getClass().getName() + '{' + java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)) + " delay: " + b() + " duration: " + c() + " interpolator: " + d().getClass() + " repeatCount: " + f() + " repeatMode: " + g() + "}\n";
    }

    public C3447d(long j9, long j10, android.animation.TimeInterpolator timeInterpolator) {
        this.f32284d = 0;
        this.f32285e = 1;
        this.f32281a = j9;
        this.f32282b = j10;
        this.f32283c = timeInterpolator;
    }
}
