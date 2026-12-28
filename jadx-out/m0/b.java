package m0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b extends android.text.Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f28760a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile android.text.Editable.Factory f28761b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.Class f28762c;

    private b() {
        try {
            f28762c = java.lang.Class.forName("android.text.DynamicLayout$ChangeWatcher", false, m0.b.class.getClassLoader());
        } catch (java.lang.Throwable unused) {
        }
    }

    public static android.text.Editable.Factory getInstance() {
        if (f28761b == null) {
            synchronized (f28760a) {
                try {
                    if (f28761b == null) {
                        f28761b = new m0.b();
                    }
                } finally {
                }
            }
        }
        return f28761b;
    }

    @Override // android.text.Editable.Factory
    public android.text.Editable newEditable(java.lang.CharSequence charSequence) {
        java.lang.Class cls = f28762c;
        return cls != null ? androidx.emoji2.text.o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
