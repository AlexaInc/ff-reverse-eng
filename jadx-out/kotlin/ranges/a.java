package kotlin.ranges;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a implements java.lang.Iterable, H7.a {

    /* renamed from: d, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.ranges.a.C0345a f27378d = new kotlin.ranges.a.C0345a(null);

    /* renamed from: a, reason: collision with root package name */
    private final char f27379a;

    /* renamed from: b, reason: collision with root package name */
    private final char f27380b;

    /* renamed from: c, reason: collision with root package name */
    private final int f27381c;

    /* renamed from: kotlin.ranges.a$a, reason: collision with other inner class name */
    public static final class C0345a {
        public /* synthetic */ C0345a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0345a() {
        }
    }

    public a(char c9, char c10, int i9) {
        if (i9 == 0) {
            throw new java.lang.IllegalArgumentException("Step must be non-zero.");
        }
        if (i9 == Integer.MIN_VALUE) {
            throw new java.lang.IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f27379a = c9;
        this.f27380b = (char) z7.AbstractC3528c.b(c9, c10, i9);
        this.f27381c = i9;
    }

    public final char b() {
        return this.f27379a;
    }

    public final char c() {
        return this.f27380b;
    }

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public kotlin.collections.p iterator() {
        return new K7.a(this.f27379a, this.f27380b, this.f27381c);
    }
}
