package V;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e implements d {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f2905a;

    /* renamed from: b, reason: collision with root package name */
    private int f2906b;

    public e(int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f2905a = new Object[i5];
    }

    private final boolean c(Object obj) {
        int i5 = this.f2906b;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f2905a[i6] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // V.d
    public boolean a(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "instance");
        if (c(obj)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i5 = this.f2906b;
        Object[] objArr = this.f2905a;
        if (i5 >= objArr.length) {
            return false;
        }
        objArr[i5] = obj;
        this.f2906b = i5 + 1;
        return true;
    }

    @Override // V.d
    public Object b() {
        int i5 = this.f2906b;
        if (i5 <= 0) {
            return null;
        }
        int i6 = i5 - 1;
        Object obj = this.f2905a[i6];
        Intrinsics.d(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f2905a[i6] = null;
        this.f2906b--;
        return obj;
    }
}
