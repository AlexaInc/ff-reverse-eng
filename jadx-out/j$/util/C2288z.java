package j$.util;

/* renamed from: j$.util.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2288z {

    /* renamed from: c, reason: collision with root package name */
    public static final j$.util.C2288z f25891c = new j$.util.C2288z();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25892a;

    /* renamed from: b, reason: collision with root package name */
    public final double f25893b;

    public C2288z() {
        this.f25892a = false;
        this.f25893b = Double.NaN;
    }

    public C2288z(double d9) {
        this.f25892a = true;
        this.f25893b = d9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j$.util.C2288z)) {
            return false;
        }
        j$.util.C2288z c2288z = (j$.util.C2288z) obj;
        boolean z9 = this.f25892a;
        return (z9 && c2288z.f25892a) ? java.lang.Double.compare(this.f25893b, c2288z.f25893b) == 0 : z9 == c2288z.f25892a;
    }

    public final int hashCode() {
        if (!this.f25892a) {
            return 0;
        }
        long doubleToLongBits = java.lang.Double.doubleToLongBits(this.f25893b);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final java.lang.String toString() {
        if (this.f25892a) {
            return "OptionalDouble[" + this.f25893b + "]";
        }
        return "OptionalDouble.empty";
    }
}
