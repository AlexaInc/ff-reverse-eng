package N;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class g extends android.graphics.drawable.Drawable implements N.e, N.f, android.graphics.drawable.Drawable.Callback {

    /* renamed from: g, reason: collision with root package name */
    static final android.graphics.PorterDuff.Mode f2694g = android.graphics.PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    private int f2695a;

    /* renamed from: b, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f2696b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2697c;

    /* renamed from: d, reason: collision with root package name */
    N.i f2698d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2699e;

    /* renamed from: f, reason: collision with root package name */
    android.graphics.drawable.Drawable f2700f;

    g(N.i iVar, android.content.res.Resources resources) {
        this.f2698d = iVar;
        e(resources);
    }

    private N.i d() {
        return new N.i(this.f2698d);
    }

    private void e(android.content.res.Resources resources) {
        android.graphics.drawable.Drawable.ConstantState constantState;
        N.i iVar = this.f2698d;
        if (iVar == null || (constantState = iVar.f2703b) == null) {
            return;
        }
        a(constantState.newDrawable(resources));
    }

    private boolean f(int[] iArr) {
        if (!c()) {
            return false;
        }
        N.i iVar = this.f2698d;
        android.content.res.ColorStateList colorStateList = iVar.f2704c;
        android.graphics.PorterDuff.Mode mode = iVar.f2705d;
        if (colorStateList == null || mode == null) {
            this.f2697c = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f2697c || colorForState != this.f2695a || mode != this.f2696b) {
                setColorFilter(colorForState, mode);
                this.f2695a = colorForState;
                this.f2696b = mode;
                this.f2697c = true;
                return true;
            }
        }
        return false;
    }

    @Override // N.f
    public final void a(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2 = this.f2700f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2700f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            N.i iVar = this.f2698d;
            if (iVar != null) {
                iVar.f2703b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // N.f
    public final android.graphics.drawable.Drawable b() {
        return this.f2700f;
    }

    protected abstract boolean c();

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        this.f2700f.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        N.i iVar = this.f2698d;
        return changingConfigurations | (iVar != null ? iVar.getChangingConfigurations() : 0) | this.f2700f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable.ConstantState getConstantState() {
        N.i iVar = this.f2698d;
        if (iVar == null || !iVar.a()) {
            return null;
        }
        this.f2698d.f2702a = getChangingConfigurations();
        return this.f2698d;
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable getCurrent() {
        return this.f2700f.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2700f.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2700f.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return N.a.f(this.f2700f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f2700f.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f2700f.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f2700f.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(android.graphics.Rect rect) {
        return this.f2700f.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f2700f.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.Region getTransparentRegion() {
        return this.f2700f.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(android.graphics.drawable.Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return N.a.h(this.f2700f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        N.i iVar;
        android.content.res.ColorStateList colorStateList = (!c() || (iVar = this.f2698d) == null) ? null : iVar.f2704c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f2700f.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f2700f.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable mutate() {
        if (!this.f2699e && super.mutate() == this) {
            this.f2698d = d();
            android.graphics.drawable.Drawable drawable = this.f2700f;
            if (drawable != null) {
                drawable.mutate();
            }
            N.i iVar = this.f2698d;
            if (iVar != null) {
                android.graphics.drawable.Drawable drawable2 = this.f2700f;
                iVar.f2703b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f2699e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(android.graphics.Rect rect) {
        android.graphics.drawable.Drawable drawable = this.f2700f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i9) {
        return N.a.m(this.f2700f, i9);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i9) {
        return this.f2700f.setLevel(i9);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(android.graphics.drawable.Drawable drawable, java.lang.Runnable runnable, long j9) {
        scheduleSelf(runnable, j9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        this.f2700f.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z9) {
        N.a.j(this.f2700f, z9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i9) {
        this.f2700f.setChangingConfigurations(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        this.f2700f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z9) {
        this.f2700f.setDither(z9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z9) {
        this.f2700f.setFilterBitmap(z9);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return f(iArr) || this.f2700f.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i9) {
        setTintList(android.content.res.ColorStateList.valueOf(i9));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(android.content.res.ColorStateList colorStateList) {
        this.f2698d.f2704c = colorStateList;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f2698d.f2705d = mode;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        return super.setVisible(z9, z10) || this.f2700f.setVisible(z9, z10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(android.graphics.drawable.Drawable drawable, java.lang.Runnable runnable) {
        unscheduleSelf(runnable);
    }

    g(android.graphics.drawable.Drawable drawable) {
        this.f2698d = d();
        a(drawable);
    }
}
