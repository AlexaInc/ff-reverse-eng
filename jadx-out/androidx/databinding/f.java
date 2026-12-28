package androidx.databinding;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static androidx.databinding.e f9338a = new androidx.databinding.DataBinderMapperImpl();

    /* renamed from: b, reason: collision with root package name */
    private static androidx.databinding.DataBindingComponent f9339b = null;

    static androidx.databinding.n a(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View view, int i9) {
        return f9338a.b(dataBindingComponent, view, i9);
    }

    static androidx.databinding.n b(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View[] viewArr, int i9) {
        return f9338a.c(dataBindingComponent, viewArr, i9);
    }

    private static androidx.databinding.n c(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.ViewGroup viewGroup, int i9, int i10) {
        int childCount = viewGroup.getChildCount();
        int i11 = childCount - i9;
        if (i11 == 1) {
            return a(dataBindingComponent, viewGroup.getChildAt(childCount - 1), i10);
        }
        android.view.View[] viewArr = new android.view.View[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            viewArr[i12] = viewGroup.getChildAt(i12 + i9);
        }
        return b(dataBindingComponent, viewArr, i10);
    }

    public static androidx.databinding.DataBindingComponent d() {
        return f9339b;
    }

    public static androidx.databinding.n e(android.view.LayoutInflater layoutInflater, int i9, android.view.ViewGroup viewGroup, boolean z9, androidx.databinding.DataBindingComponent dataBindingComponent) {
        boolean z10 = viewGroup != null && z9;
        return z10 ? c(dataBindingComponent, viewGroup, z10 ? viewGroup.getChildCount() : 0, i9) : a(dataBindingComponent, layoutInflater.inflate(i9, viewGroup, z9), i9);
    }
}
