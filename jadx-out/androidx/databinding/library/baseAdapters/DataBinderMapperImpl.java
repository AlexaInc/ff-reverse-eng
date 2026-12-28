package androidx.databinding.library.baseAdapters;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.e {

    /* renamed from: a, reason: collision with root package name */
    private static final android.util.SparseIntArray f9341a = new android.util.SparseIntArray(0);

    @Override // androidx.databinding.e
    public java.util.List a() {
        return new java.util.ArrayList(0);
    }

    @Override // androidx.databinding.e
    public androidx.databinding.n b(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View view, int i9) {
        if (f9341a.get(i9) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new java.lang.RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.e
    public androidx.databinding.n c(androidx.databinding.DataBindingComponent dataBindingComponent, android.view.View[] viewArr, int i9) {
        if (viewArr == null || viewArr.length == 0 || f9341a.get(i9) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new java.lang.RuntimeException("view must have a tag");
    }
}
