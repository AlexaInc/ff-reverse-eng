package kotlin.ranges;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class IntRange extends kotlin.ranges.c {

    /* renamed from: e, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.ranges.IntRange.a f27376e = new kotlin.ranges.IntRange.a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final kotlin.ranges.IntRange f27377f = new kotlin.ranges.IntRange(1, 0);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final kotlin.ranges.IntRange a() {
            return kotlin.ranges.IntRange.f27377f;
        }

        private a() {
        }
    }

    public IntRange(int i9, int i10) {
        super(i9, i10, 1);
    }

    @Override // kotlin.ranges.c
    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof kotlin.ranges.IntRange)) {
            return false;
        }
        if (isEmpty() && ((kotlin.ranges.IntRange) obj).isEmpty()) {
            return true;
        }
        kotlin.ranges.IntRange intRange = (kotlin.ranges.IntRange) obj;
        return b() == intRange.b() && c() == intRange.c();
    }

    public java.lang.Integer g() {
        return java.lang.Integer.valueOf(c());
    }

    public java.lang.Integer h() {
        return java.lang.Integer.valueOf(b());
    }

    @Override // kotlin.ranges.c
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (b() * 31) + c();
    }

    @Override // kotlin.ranges.c
    public boolean isEmpty() {
        return b() > c();
    }

    @Override // kotlin.ranges.c
    public java.lang.String toString() {
        return b() + ".." + c();
    }
}
