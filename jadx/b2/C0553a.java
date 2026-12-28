package b2;

import kotlin.collections.E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: b2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0553a {

    /* renamed from: d, reason: collision with root package name */
    public static final C0143a f8926d = new C0143a(null);

    /* renamed from: a, reason: collision with root package name */
    private int[] f8927a;

    /* renamed from: b, reason: collision with root package name */
    private int f8928b;

    /* renamed from: c, reason: collision with root package name */
    private float[] f8929c;

    /* renamed from: b2.a$a, reason: collision with other inner class name */
    public static final class C0143a {
        public /* synthetic */ C0143a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int[] iArr) {
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i5 = iArr[0];
            E e5 = new IntRange(1, kotlin.collections.j.A(iArr)).e();
            while (e5.hasNext()) {
                i5 *= iArr[e5.a()];
            }
            return i5;
        }

        private C0143a() {
        }
    }

    public C0553a(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "shape");
        this.f8927a = iArr;
        int b5 = f8926d.b(iArr);
        this.f8928b = b5;
        this.f8929c = new float[b5];
    }

    public final float[] a() {
        return this.f8929c;
    }

    public final int b(int i5) {
        return this.f8927a[i5];
    }

    public final int c() {
        return this.f8927a.length;
    }

    public final void d(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "shape");
        this.f8927a = iArr;
        int b5 = f8926d.b(iArr);
        float[] fArr = new float[b5];
        System.arraycopy(this.f8929c, 0, fArr, 0, Math.min(this.f8928b, b5));
        this.f8929c = fArr;
        this.f8928b = b5;
    }
}
