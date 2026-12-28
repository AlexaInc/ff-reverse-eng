package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class I0 implements k4.N0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f26403a;

    /* renamed from: b, reason: collision with root package name */
    private final k4.M0 f26404b;

    I0(int i9, k4.M0 m02) {
        this.f26403a = i9;
        this.f26404b = m02;
    }

    @Override // java.lang.annotation.Annotation
    public final java.lang.Class annotationType() {
        return k4.N0.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4.N0)) {
            return false;
        }
        k4.N0 n02 = (k4.N0) obj;
        return this.f26403a == n02.zza() && this.f26404b.equals(n02.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f26403a ^ 14552422) + (this.f26404b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final java.lang.String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f26403a + "intEncoding=" + this.f26404b + ')';
    }

    @Override // k4.N0
    public final int zza() {
        return this.f26403a;
    }

    @Override // k4.N0
    public final k4.M0 zzb() {
        return this.f26404b;
    }
}
