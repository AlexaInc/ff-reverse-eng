package N;

/* loaded from: /home/user/ff_apk/classes.dex */
class h extends N.g {

    /* renamed from: h, reason: collision with root package name */
    private static java.lang.reflect.Method f2701h;

    h(android.graphics.drawable.Drawable drawable) {
        super(drawable);
        g();
    }

    private void g() {
        if (f2701h == null) {
            try {
                f2701h = android.graphics.drawable.Drawable.class.getDeclaredMethod("isProjected", null);
            } catch (java.lang.Exception e9) {
                android.util.Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e9);
            }
        }
    }

    @Override // N.g
    protected boolean c() {
        if (android.os.Build.VERSION.SDK_INT != 21) {
            return false;
        }
        android.graphics.drawable.Drawable drawable = this.f2700f;
        return (drawable instanceof android.graphics.drawable.GradientDrawable) || (drawable instanceof android.graphics.drawable.DrawableContainer) || (drawable instanceof android.graphics.drawable.InsetDrawable) || (drawable instanceof android.graphics.drawable.RippleDrawable);
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.Rect getDirtyBounds() {
        return this.f2700f.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(android.graphics.Outline outline) {
        this.f2700f.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        java.lang.reflect.Method method;
        android.graphics.drawable.Drawable drawable = this.f2700f;
        if (drawable == null || (method = f2701h) == null) {
            return false;
        }
        try {
            return ((java.lang.Boolean) method.invoke(drawable, null)).booleanValue();
        } catch (java.lang.Exception e9) {
            android.util.Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e9);
            return false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f9, float f10) {
        this.f2700f.setHotspot(f9, f10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i9, int i10, int i11, int i12) {
        this.f2700f.setHotspotBounds(i9, i10, i11, i12);
    }

    @Override // N.g, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // N.g, android.graphics.drawable.Drawable
    public void setTint(int i9) {
        if (c()) {
            super.setTint(i9);
        } else {
            this.f2700f.setTint(i9);
        }
    }

    @Override // N.g, android.graphics.drawable.Drawable
    public void setTintList(android.content.res.ColorStateList colorStateList) {
        if (c()) {
            super.setTintList(colorStateList);
        } else {
            this.f2700f.setTintList(colorStateList);
        }
    }

    @Override // N.g, android.graphics.drawable.Drawable
    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        if (c()) {
            super.setTintMode(mode);
        } else {
            this.f2700f.setTintMode(mode);
        }
    }

    h(N.i iVar, android.content.res.Resources resources) {
        super(iVar, resources);
        g();
    }
}
