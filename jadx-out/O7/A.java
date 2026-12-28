package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Object f3069a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3070b;

    public A(java.lang.Object obj, kotlin.jvm.functions.Function1 function1) {
        this.f3069a = obj;
        this.f3070b = function1;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O7.A)) {
            return false;
        }
        O7.A a9 = (O7.A) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f3069a, a9.f3069a) && kotlin.jvm.internal.Intrinsics.a(this.f3070b, a9.f3070b);
    }

    public int hashCode() {
        java.lang.Object obj = this.f3069a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f3070b.hashCode();
    }

    public java.lang.String toString() {
        return "CompletedWithCancellation(result=" + this.f3069a + ", onCancellation=" + this.f3070b + ')';
    }
}
