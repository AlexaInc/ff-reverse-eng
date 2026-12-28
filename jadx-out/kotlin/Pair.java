package kotlin;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Pair<A, B> implements java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f27329a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f27330b;

    public Pair(java.lang.Object obj, java.lang.Object obj2) {
        this.f27329a = obj;
        this.f27330b = obj2;
    }

    public final java.lang.Object a() {
        return this.f27329a;
    }

    public final java.lang.Object b() {
        return this.f27330b;
    }

    public final java.lang.Object c() {
        return this.f27329a;
    }

    public final java.lang.Object d() {
        return this.f27330b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kotlin.Pair)) {
            return false;
        }
        kotlin.Pair pair = (kotlin.Pair) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f27329a, pair.f27329a) && kotlin.jvm.internal.Intrinsics.a(this.f27330b, pair.f27330b);
    }

    public int hashCode() {
        java.lang.Object obj = this.f27329a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        java.lang.Object obj2 = this.f27330b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public java.lang.String toString() {
        return '(' + this.f27329a + ", " + this.f27330b + ')';
    }
}
