package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import n.AbstractC2194i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    private static Configuration f4376f;

    /* renamed from: a, reason: collision with root package name */
    private int f4377a;

    /* renamed from: b, reason: collision with root package name */
    private Resources.Theme f4378b;

    /* renamed from: c, reason: collision with root package name */
    private LayoutInflater f4379c;

    /* renamed from: d, reason: collision with root package name */
    private Configuration f4380d;

    /* renamed from: e, reason: collision with root package name */
    private Resources f4381e;

    public d(Context context, int i5) {
        super(context);
        this.f4377a = i5;
    }

    private Resources b() {
        if (this.f4381e == null) {
            Configuration configuration = this.f4380d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) {
                this.f4381e = super.getResources();
            } else {
                this.f4381e = createConfigurationContext(this.f4380d).getResources();
            }
        }
        return this.f4381e;
    }

    private void d() {
        boolean z5 = this.f4378b == null;
        if (z5) {
            this.f4378b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f4378b.setTo(theme);
            }
        }
        f(this.f4378b, this.f4377a, z5);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f4376f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f4376f = configuration2;
        }
        return configuration.equals(f4376f);
    }

    public void a(Configuration configuration) {
        if (this.f4381e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f4380d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f4380d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f4377a;
    }

    protected void f(Resources.Theme theme, int i5, boolean z5) {
        theme.applyStyle(i5, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f4379c == null) {
            this.f4379c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f4379c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f4378b;
        if (theme != null) {
            return theme;
        }
        if (this.f4377a == 0) {
            this.f4377a = AbstractC2194i.f22090d;
        }
        d();
        return this.f4378b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i5) {
        if (this.f4377a != i5) {
            this.f4377a = i5;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f4378b = theme;
    }
}
