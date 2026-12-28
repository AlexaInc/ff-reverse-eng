package N;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class g extends Drawable implements e, f, Drawable.Callback {

    /* renamed from: g, reason: collision with root package name */
    static final PorterDuff.Mode f1591g = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    private int f1592a;

    /* renamed from: b, reason: collision with root package name */
    private PorterDuff.Mode f1593b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1594c;

    /* renamed from: d, reason: collision with root package name */
    i f1595d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1596e;

    /* renamed from: f, reason: collision with root package name */
    Drawable f1597f;

    g(i iVar, Resources resources) {
        this.f1595d = iVar;
        e(resources);
    }

    private i d() {
        return new i(this.f1595d);
    }

    private void e(Resources resources) {
        Drawable.ConstantState constantState;
        i iVar = this.f1595d;
        if (iVar == null || (constantState = iVar.f1600b) == null) {
            return;
        }
        a(constantState.newDrawable(resources));
    }

    private boolean f(int[] iArr) {
        if (!c()) {
            return false;
        }
        i iVar = this.f1595d;
        ColorStateList colorStateList = iVar.f1601c;
        PorterDuff.Mode mode = iVar.f1602d;
        if (colorStateList == null || mode == null) {
            this.f1594c = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f1594c || colorForState != this.f1592a || mode != this.f1593b) {
                setColorFilter(colorForState, mode);
                this.f1592a = colorForState;
                this.f1593b = mode;
                this.f1594c = true;
                return true;
            }
        }
        return false;
    }

    @Override // N.f
    public final void a(Drawable drawable) {
        Drawable drawable2 = this.f1597f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1597f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            i iVar = this.f1595d;
            if (iVar != null) {
                iVar.f1600b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // N.f
    public final Drawable b() {
        return this.f1597f;
    }

    protected abstract boolean c();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f1597f.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        i iVar = this.f1595d;
        return changingConfigurations | (iVar != null ? iVar.getChangingConfigurations() : 0) | this.f1597f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        i iVar = this.f1595d;
        if (iVar == null || !iVar.a()) {
            return null;
        }
        this.f1595d.f1599a = getChangingConfigurations();
        return this.f1595d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f1597f.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f1597f.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f1597f.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return a.f(this.f1597f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f1597f.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f1597f.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f1597f.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f1597f.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f1597f.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f1597f.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return a.h(this.f1597f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        i iVar;
        ColorStateList colorStateList = (!c() || (iVar = this.f1595d) == null) ? null : iVar.f1601c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f1597f.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f1597f.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f1596e && super.mutate() == this) {
            this.f1595d = d();
            Drawable drawable = this.f1597f;
            if (drawable != null) {
                drawable.mutate();
            }
            i iVar = this.f1595d;
            if (iVar != null) {
                Drawable drawable2 = this.f1597f;
                iVar.f1600b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f1596e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1597f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i5) {
        return a.m(this.f1597f, i5);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i5) {
        return this.f1597f.setLevel(i5);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        scheduleSelf(runnable, j5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        this.f1597f.setAlpha(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        a.j(this.f1597f, z5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i5) {
        this.f1597f.setChangingConfigurations(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1597f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z5) {
        this.f1597f.setDither(z5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z5) {
        this.f1597f.setFilterBitmap(z5);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return f(iArr) || this.f1597f.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i5) {
        setTintList(ColorStateList.valueOf(i5));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1595d.f1601c = colorStateList;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1595d.f1602d = mode;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        return super.setVisible(z5, z6) || this.f1597f.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    g(Drawable drawable) {
        this.f1595d = d();
        a(drawable);
    }
}
