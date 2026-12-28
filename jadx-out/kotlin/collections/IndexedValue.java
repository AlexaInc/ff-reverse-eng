package kotlin.collections;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class IndexedValue<T> {

    /* renamed from: a, reason: collision with root package name */
    private final int f27337a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f27338b;

    public IndexedValue(int i9, java.lang.Object obj) {
        this.f27337a = i9;
        this.f27338b = obj;
    }

    public final int a() {
        return this.f27337a;
    }

    public final java.lang.Object b() {
        return this.f27338b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kotlin.collections.IndexedValue)) {
            return false;
        }
        kotlin.collections.IndexedValue indexedValue = (kotlin.collections.IndexedValue) obj;
        return this.f27337a == indexedValue.f27337a && kotlin.jvm.internal.Intrinsics.a(this.f27338b, indexedValue.f27338b);
    }

    public int hashCode() {
        int i9 = this.f27337a * 31;
        java.lang.Object obj = this.f27338b;
        return i9 + (obj == null ? 0 : obj.hashCode());
    }

    public java.lang.String toString() {
        return "IndexedValue(index=" + this.f27337a + ", value=" + this.f27338b + ')';
    }
}
