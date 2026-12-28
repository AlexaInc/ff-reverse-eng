package V;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e implements V.d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object[] f4986a;

    /* renamed from: b, reason: collision with root package name */
    private int f4987b;

    public e(int i9) {
        if (i9 <= 0) {
            throw new java.lang.IllegalArgumentException("The max pool size must be > 0");
        }
        this.f4986a = new java.lang.Object[i9];
    }

    private final boolean c(java.lang.Object obj) {
        int i9 = this.f4987b;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.f4986a[i10] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // V.d
    public boolean a(java.lang.Object instance) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(instance, "instance");
        if (c(instance)) {
            throw new java.lang.IllegalStateException("Already in the pool!");
        }
        int i9 = this.f4987b;
        java.lang.Object[] objArr = this.f4986a;
        if (i9 >= objArr.length) {
            return false;
        }
        objArr[i9] = instance;
        this.f4987b = i9 + 1;
        return true;
    }

    @Override // V.d
    public java.lang.Object b() {
        int i9 = this.f4987b;
        if (i9 <= 0) {
            return null;
        }
        int i10 = i9 - 1;
        java.lang.Object obj = this.f4986a[i10];
        kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f4986a[i10] = null;
        this.f4987b--;
        return obj;
    }
}
