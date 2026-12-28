package x4;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: x4.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2503d {

    /* renamed from: a, reason: collision with root package name */
    private long f24016a;

    /* renamed from: b, reason: collision with root package name */
    private long f24017b;

    /* renamed from: c, reason: collision with root package name */
    private TimeInterpolator f24018c;

    /* renamed from: d, reason: collision with root package name */
    private int f24019d;

    /* renamed from: e, reason: collision with root package name */
    private int f24020e;

    public C2503d(long j5, long j6) {
        this.f24018c = null;
        this.f24019d = 0;
        this.f24020e = 1;
        this.f24016a = j5;
        this.f24017b = j6;
    }

    static C2503d a(ValueAnimator valueAnimator) {
        C2503d c2503d = new C2503d(valueAnimator.getStartDelay(), valueAnimator.getDuration(), e(valueAnimator));
        c2503d.f24019d = valueAnimator.getRepeatCount();
        c2503d.f24020e = valueAnimator.getRepeatMode();
        return c2503d;
    }

    private static TimeInterpolator e(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? AbstractC2500a.f24010b : interpolator instanceof AccelerateInterpolator ? AbstractC2500a.f24011c : interpolator instanceof DecelerateInterpolator ? AbstractC2500a.f24012d : interpolator;
    }

    public long b() {
        return this.f24016a;
    }

    public long c() {
        return this.f24017b;
    }

    public TimeInterpolator d() {
        TimeInterpolator timeInterpolator = this.f24018c;
        return timeInterpolator != null ? timeInterpolator : AbstractC2500a.f24010b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2503d)) {
            return false;
        }
        C2503d c2503d = (C2503d) obj;
        if (b() == c2503d.b() && c() == c2503d.c() && f() == c2503d.f() && g() == c2503d.g()) {
            return d().getClass().equals(c2503d.d().getClass());
        }
        return false;
    }

    public int f() {
        return this.f24019d;
    }

    public int g() {
        return this.f24020e;
    }

    public int hashCode() {
        return (((((((((int) (b() ^ (b() >>> 32))) * 31) + ((int) (c() ^ (c() >>> 32)))) * 31) + d().getClass().hashCode()) * 31) + f()) * 31) + g();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + b() + " duration: " + c() + " interpolator: " + d().getClass() + " repeatCount: " + f() + " repeatMode: " + g() + "}\n";
    }

    public C2503d(long j5, long j6, TimeInterpolator timeInterpolator) {
        this.f24019d = 0;
        this.f24020e = 1;
        this.f24016a = j5;
        this.f24017b = j6;
        this.f24018c = timeInterpolator;
    }
}
