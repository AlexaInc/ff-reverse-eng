package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class B {

    /* renamed from: c, reason: collision with root package name */
    public static final j$.util.B f25292c = new j$.util.B();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25293a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25294b;

    public B() {
        this.f25293a = false;
        this.f25294b = 0L;
    }

    public B(long j9) {
        this.f25293a = true;
        this.f25294b = j9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j$.util.B)) {
            return false;
        }
        j$.util.B b9 = (j$.util.B) obj;
        boolean z9 = this.f25293a;
        return (z9 && b9.f25293a) ? this.f25294b == b9.f25294b : z9 == b9.f25293a;
    }

    public final int hashCode() {
        if (!this.f25293a) {
            return 0;
        }
        long j9 = this.f25294b;
        return (int) (j9 ^ (j9 >>> 32));
    }

    public final java.lang.String toString() {
        if (this.f25293a) {
            return "OptionalLong[" + this.f25294b + "]";
        }
        return "OptionalLong.empty";
    }
}
