package kotlin.ranges;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c implements java.lang.Iterable, H7.a {

    /* renamed from: d, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.ranges.c.a f27384d = new kotlin.ranges.c.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f27385a;

    /* renamed from: b, reason: collision with root package name */
    private final int f27386b;

    /* renamed from: c, reason: collision with root package name */
    private final int f27387c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final kotlin.ranges.c a(int i9, int i10, int i11) {
            return new kotlin.ranges.c(i9, i10, i11);
        }

        private a() {
        }
    }

    public c(int i9, int i10, int i11) {
        if (i11 == 0) {
            throw new java.lang.IllegalArgumentException("Step must be non-zero.");
        }
        if (i11 == Integer.MIN_VALUE) {
            throw new java.lang.IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f27385a = i9;
        this.f27386b = z7.AbstractC3528c.b(i9, i10, i11);
        this.f27387c = i11;
    }

    public final int b() {
        return this.f27385a;
    }

    public final int c() {
        return this.f27386b;
    }

    public final int d() {
        return this.f27387c;
    }

    @Override // java.lang.Iterable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public kotlin.collections.E iterator() {
        return new K7.b(this.f27385a, this.f27386b, this.f27387c);
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof kotlin.ranges.c)) {
            return false;
        }
        if (isEmpty() && ((kotlin.ranges.c) obj).isEmpty()) {
            return true;
        }
        kotlin.ranges.c cVar = (kotlin.ranges.c) obj;
        return this.f27385a == cVar.f27385a && this.f27386b == cVar.f27386b && this.f27387c == cVar.f27387c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f27385a * 31) + this.f27386b) * 31) + this.f27387c;
    }

    public boolean isEmpty() {
        return this.f27387c > 0 ? this.f27385a > this.f27386b : this.f27385a < this.f27386b;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb;
        int i9;
        if (this.f27387c > 0) {
            sb = new java.lang.StringBuilder();
            sb.append(this.f27385a);
            sb.append("..");
            sb.append(this.f27386b);
            sb.append(" step ");
            i9 = this.f27387c;
        } else {
            sb = new java.lang.StringBuilder();
            sb.append(this.f27385a);
            sb.append(" downTo ");
            sb.append(this.f27386b);
            sb.append(" step ");
            i9 = -this.f27387c;
        }
        sb.append(i9);
        return sb.toString();
    }
}
