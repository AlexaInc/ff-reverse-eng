package androidx.appcompat.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d extends android.content.ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    private static android.content.res.Configuration f7319f;

    /* renamed from: a, reason: collision with root package name */
    private int f7320a;

    /* renamed from: b, reason: collision with root package name */
    private android.content.res.Resources.Theme f7321b;

    /* renamed from: c, reason: collision with root package name */
    private android.view.LayoutInflater f7322c;

    /* renamed from: d, reason: collision with root package name */
    private android.content.res.Configuration f7323d;

    /* renamed from: e, reason: collision with root package name */
    private android.content.res.Resources f7324e;

    public d(android.content.Context context, int i9) {
        super(context);
        this.f7320a = i9;
    }

    private android.content.res.Resources b() {
        if (this.f7324e == null) {
            android.content.res.Configuration configuration = this.f7323d;
            if (configuration == null || (android.os.Build.VERSION.SDK_INT >= 26 && e(configuration))) {
                this.f7324e = super.getResources();
            } else {
                this.f7324e = createConfigurationContext(this.f7323d).getResources();
            }
        }
        return this.f7324e;
    }

    private void d() {
        boolean z9 = this.f7321b == null;
        if (z9) {
            this.f7321b = getResources().newTheme();
            android.content.res.Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f7321b.setTo(theme);
            }
        }
        f(this.f7321b, this.f7320a, z9);
    }

    private static boolean e(android.content.res.Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f7319f == null) {
            android.content.res.Configuration configuration2 = new android.content.res.Configuration();
            configuration2.fontScale = 0.0f;
            f7319f = configuration2;
        }
        return configuration.equals(f7319f);
    }

    public void a(android.content.res.Configuration configuration) {
        if (this.f7324e != null) {
            throw new java.lang.IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f7323d != null) {
            throw new java.lang.IllegalStateException("Override configuration has already been set");
        }
        this.f7323d = new android.content.res.Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(android.content.Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f7320a;
    }

    protected void f(android.content.res.Resources.Theme theme, int i9, boolean z9) {
        theme.applyStyle(i9, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.res.AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.res.Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public java.lang.Object getSystemService(java.lang.String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f7322c == null) {
            this.f7322c = android.view.LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f7322c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.res.Resources.Theme getTheme() {
        android.content.res.Resources.Theme theme = this.f7321b;
        if (theme != null) {
            return theme;
        }
        if (this.f7320a == 0) {
            this.f7320a = n.AbstractC2968i.f29098d;
        }
        d();
        return this.f7321b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i9) {
        if (this.f7320a != i9) {
            this.f7320a = i9;
            d();
        }
    }

    public d(android.content.Context context, android.content.res.Resources.Theme theme) {
        super(context);
        this.f7321b = theme;
    }
}
