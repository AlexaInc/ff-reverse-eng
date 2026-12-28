package kotlin.ranges;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b extends kotlin.ranges.a {

    /* renamed from: e, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.ranges.b.a f27382e = new kotlin.ranges.b.a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final kotlin.ranges.b f27383f = new kotlin.ranges.b(1, 0);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(char c9, char c10) {
        super(c9, c10, 1);
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof kotlin.ranges.b)) {
            return false;
        }
        if (isEmpty() && ((kotlin.ranges.b) obj).isEmpty()) {
            return true;
        }
        kotlin.ranges.b bVar = (kotlin.ranges.b) obj;
        return b() == bVar.b() && c() == bVar.c();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (b() * 31) + c();
    }

    public boolean isEmpty() {
        return kotlin.jvm.internal.Intrinsics.f(b(), c()) > 0;
    }

    public java.lang.String toString() {
        return b() + ".." + c();
    }
}
