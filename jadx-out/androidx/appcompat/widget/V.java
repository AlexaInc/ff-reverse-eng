package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class V extends androidx.appcompat.widget.N {

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.ref.WeakReference f8118b;

    public V(android.content.Context context, android.content.res.Resources resources) {
        super(resources);
        this.f8118b = new java.lang.ref.WeakReference(context);
    }

    @Override // android.content.res.Resources
    public android.graphics.drawable.Drawable getDrawable(int i9) {
        android.graphics.drawable.Drawable a9 = a(i9);
        android.content.Context context = (android.content.Context) this.f8118b.get();
        if (a9 != null && context != null) {
            androidx.appcompat.widget.M.h().x(context, i9, a9);
        }
        return a9;
    }
}
