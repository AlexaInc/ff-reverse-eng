package b2;

/* renamed from: b2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0891a {

    /* renamed from: d, reason: collision with root package name */
    public static final b2.C0891a.C0207a f11892d = new b2.C0891a.C0207a(null);

    /* renamed from: a, reason: collision with root package name */
    private int[] f11893a;

    /* renamed from: b, reason: collision with root package name */
    private int f11894b;

    /* renamed from: c, reason: collision with root package name */
    private float[] f11895c;

    /* renamed from: b2.a$a, reason: collision with other inner class name */
    public static final class C0207a {
        public /* synthetic */ C0207a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int[] iArr) {
            if (iArr.length == 0) {
                throw new java.lang.UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i9 = iArr[0];
            kotlin.collections.E it = new kotlin.ranges.IntRange(1, kotlin.collections.AbstractC2701j.A(iArr)).iterator();
            while (it.hasNext()) {
                i9 *= iArr[it.a()];
            }
            return i9;
        }

        private C0207a() {
        }
    }

    public C0891a(int[] shape) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(shape, "shape");
        this.f11893a = shape;
        int b9 = f11892d.b(shape);
        this.f11894b = b9;
        this.f11895c = new float[b9];
    }

    public final float[] a() {
        return this.f11895c;
    }

    public final int b(int i9) {
        return this.f11893a[i9];
    }

    public final int c() {
        return this.f11893a.length;
    }

    public final void d(int[] shape) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(shape, "shape");
        this.f11893a = shape;
        int b9 = f11892d.b(shape);
        float[] fArr = new float[b9];
        java.lang.System.arraycopy(this.f11895c, 0, fArr, 0, java.lang.Math.min(this.f11894b, b9));
        this.f11895c = fArr;
        this.f11894b = b9;
    }
}
