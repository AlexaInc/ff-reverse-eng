package h8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public static final h8.m.a f24762c = new h8.m.a(null);

    /* renamed from: a, reason: collision with root package name */
    private int f24763a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f24764b = new int[10];

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final int a(int i9) {
        return this.f24764b[i9];
    }

    public final int b() {
        if ((this.f24763a & 2) != 0) {
            return this.f24764b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.f24763a & 128) != 0) {
            return this.f24764b[7];
        }
        return 65535;
    }

    public final int d() {
        return (this.f24763a & 16) != 0 ? this.f24764b[4] : com.google.protobuf.Reader.READ_DONE;
    }

    public final int e(int i9) {
        return (this.f24763a & 32) != 0 ? this.f24764b[5] : i9;
    }

    public final boolean f(int i9) {
        return ((1 << i9) & this.f24763a) != 0;
    }

    public final void g(h8.m other) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        for (int i9 = 0; i9 < 10; i9++) {
            if (other.f(i9)) {
                h(i9, other.a(i9));
            }
        }
    }

    public final h8.m h(int i9, int i10) {
        if (i9 >= 0) {
            int[] iArr = this.f24764b;
            if (i9 < iArr.length) {
                this.f24763a = (1 << i9) | this.f24763a;
                iArr[i9] = i10;
            }
        }
        return this;
    }

    public final int i() {
        return java.lang.Integer.bitCount(this.f24763a);
    }
}
