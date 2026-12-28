package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class T extends ContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f5112c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static ArrayList f5113d;

    /* renamed from: a, reason: collision with root package name */
    private final Resources f5114a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources.Theme f5115b;

    private T(Context context) {
        super(context);
        if (!g0.c()) {
            this.f5114a = new V(this, context.getResources());
            this.f5115b = null;
            return;
        }
        g0 g0Var = new g0(this, context.getResources());
        this.f5114a = g0Var;
        Resources.Theme newTheme = g0Var.newTheme();
        this.f5115b = newTheme;
        newTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        return ((context instanceof T) || (context.getResources() instanceof V) || (context.getResources() instanceof g0) || !g0.c()) ? false : true;
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f5112c) {
            try {
                ArrayList arrayList = f5113d;
                if (arrayList == null) {
                    f5113d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f5113d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f5113d.remove(size);
                        }
                    }
                    for (int size2 = f5113d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f5113d.get(size2);
                        T t5 = weakReference2 != null ? (T) weakReference2.get() : null;
                        if (t5 != null && t5.getBaseContext() == context) {
                            return t5;
                        }
                    }
                }
                T t6 = new T(context);
                f5113d.add(new WeakReference(t6));
                return t6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f5114a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f5114a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f5115b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i5) {
        Resources.Theme theme = this.f5115b;
        if (theme == null) {
            super.setTheme(i5);
        } else {
            theme.applyStyle(i5, true);
        }
    }
}
