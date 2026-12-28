package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0794l extends android.widget.ImageButton {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.AppCompatBackgroundHelper f8231a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.widget.C0795m f8232b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8233c;

    public C0794l(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28951z);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8231a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.b();
        }
        androidx.appcompat.widget.C0795m c0795m = this.f8232b;
        if (c0795m != null) {
            c0795m.c();
        }
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8231a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8231a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.d();
        }
        return null;
    }

    public android.content.res.ColorStateList getSupportImageTintList() {
        androidx.appcompat.widget.C0795m c0795m = this.f8232b;
        if (c0795m != null) {
            return c0795m.d();
        }
        return null;
    }

    public android.graphics.PorterDuff.Mode getSupportImageTintMode() {
        androidx.appcompat.widget.C0795m c0795m = this.f8232b;
        if (c0795m != null) {
            return c0795m.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f8232b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8231a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8231a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.g(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(android.graphics.Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        androidx.appcompat.widget.C0795m c0795m = this.f8232b;
        if (c0795m != null) {
            c0795m.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(android.graphics.drawable.Drawable drawable) {
        androidx.appcompat.widget.C0795m c0795m = this.f8232b;
        if (c0795m != null && drawable != null && !this.f8233c) {
            c0795m.h(drawable);
        }
        super.setImageDrawable(drawable);
        androidx.appcompat.widget.C0795m c0795m2 = this.f8232b;
        if (c0795m2 != null) {
            c0795m2.c();
            if (this.f8233c) {
                return;
            }
            this.f8232b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i9) {
        super.setImageLevel(i9);
        this.f8233c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i9) {
        this.f8232b.i(i9);
    }

    @Override // android.widget.ImageView
    public void setImageURI(android.net.Uri uri) {
        super.setImageURI(uri);
        androidx.appcompat.widget.C0795m c0795m = this.f8232b;
        if (c0795m != null) {
            c0795m.c();
        }
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList colorStateList) {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8231a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode mode) {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8231a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.j(mode);
        }
    }

    public void setSupportImageTintList(android.content.res.ColorStateList colorStateList) {
        androidx.appcompat.widget.C0795m c0795m = this.f8232b;
        if (c0795m != null) {
            c0795m.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(android.graphics.PorterDuff.Mode mode) {
        androidx.appcompat.widget.C0795m c0795m = this.f8232b;
        if (c0795m != null) {
            c0795m.k(mode);
        }
    }

    public C0794l(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(androidx.appcompat.widget.T.b(context), attributeSet, i9);
        this.f8233c = false;
        androidx.appcompat.widget.S.a(this, getContext());
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = new androidx.appcompat.widget.AppCompatBackgroundHelper(this);
        this.f8231a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.e(attributeSet, i9);
        androidx.appcompat.widget.C0795m c0795m = new androidx.appcompat.widget.C0795m(this);
        this.f8232b = c0795m;
        c0795m.g(attributeSet, i9);
    }
}
