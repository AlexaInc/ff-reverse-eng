package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class T extends android.content.ContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f8055c = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    private static java.util.ArrayList f8056d;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.res.Resources f8057a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.res.Resources.Theme f8058b;

    private T(android.content.Context context) {
        super(context);
        if (!androidx.appcompat.widget.g0.c()) {
            this.f8057a = new androidx.appcompat.widget.V(this, context.getResources());
            this.f8058b = null;
            return;
        }
        androidx.appcompat.widget.g0 g0Var = new androidx.appcompat.widget.g0(this, context.getResources());
        this.f8057a = g0Var;
        android.content.res.Resources.Theme newTheme = g0Var.newTheme();
        this.f8058b = newTheme;
        newTheme.setTo(context.getTheme());
    }

    private static boolean a(android.content.Context context) {
        return ((context instanceof androidx.appcompat.widget.T) || (context.getResources() instanceof androidx.appcompat.widget.V) || (context.getResources() instanceof androidx.appcompat.widget.g0) || !androidx.appcompat.widget.g0.c()) ? false : true;
    }

    public static android.content.Context b(android.content.Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f8055c) {
            try {
                java.util.ArrayList arrayList = f8056d;
                if (arrayList == null) {
                    f8056d = new java.util.ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) f8056d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f8056d.remove(size);
                        }
                    }
                    for (int size2 = f8056d.size() - 1; size2 >= 0; size2--) {
                        java.lang.ref.WeakReference weakReference2 = (java.lang.ref.WeakReference) f8056d.get(size2);
                        androidx.appcompat.widget.T t9 = weakReference2 != null ? (androidx.appcompat.widget.T) weakReference2.get() : null;
                        if (t9 != null && t9.getBaseContext() == context) {
                            return t9;
                        }
                    }
                }
                androidx.appcompat.widget.T t10 = new androidx.appcompat.widget.T(context);
                f8056d.add(new java.lang.ref.WeakReference(t10));
                return t10;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.res.AssetManager getAssets() {
        return this.f8057a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.res.Resources getResources() {
        return this.f8057a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.res.Resources.Theme getTheme() {
        android.content.res.Resources.Theme theme = this.f8058b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i9) {
        android.content.res.Resources.Theme theme = this.f8058b;
        if (theme == null) {
            super.setTheme(i9);
        } else {
            theme.applyStyle(i9, true);
        }
    }
}
