package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class A {

    /* renamed from: c, reason: collision with root package name */
    public static final j$.util.A f25289c = new j$.util.A();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25290a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25291b;

    public A() {
        this.f25290a = false;
        this.f25291b = 0;
    }

    public A(int i9) {
        this.f25290a = true;
        this.f25291b = i9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j$.util.A)) {
            return false;
        }
        j$.util.A a9 = (j$.util.A) obj;
        boolean z9 = this.f25290a;
        return (z9 && a9.f25290a) ? this.f25291b == a9.f25291b : z9 == a9.f25290a;
    }

    public final int hashCode() {
        if (this.f25290a) {
            return this.f25291b;
        }
        return 0;
    }

    public final java.lang.String toString() {
        if (this.f25290a) {
            return "OptionalInt[" + this.f25291b + "]";
        }
        return "OptionalInt.empty";
    }
}
