package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AppCompatImageView extends android.widget.ImageView {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.AppCompatBackgroundHelper f7710a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.widget.C0795m f7711b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7712c;

    public AppCompatImageView(android.content.Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7710a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.b();
        }
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null) {
            c0795m.c();
        }
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7710a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7710a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.d();
        }
        return null;
    }

    public android.content.res.ColorStateList getSupportImageTintList() {
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null) {
            return c0795m.d();
        }
        return null;
    }

    public android.graphics.PorterDuff.Mode getSupportImageTintMode() {
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null) {
            return c0795m.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f7711b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7710a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7710a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.g(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(android.graphics.Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null) {
            c0795m.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(android.graphics.drawable.Drawable drawable) {
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null && drawable != null && !this.f7712c) {
            c0795m.h(drawable);
        }
        super.setImageDrawable(drawable);
        androidx.appcompat.widget.C0795m c0795m2 = this.f7711b;
        if (c0795m2 != null) {
            c0795m2.c();
            if (this.f7712c) {
                return;
            }
            this.f7711b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i9) {
        super.setImageLevel(i9);
        this.f7712c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i9) {
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null) {
            c0795m.i(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(android.net.Uri uri) {
        super.setImageURI(uri);
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null) {
            c0795m.c();
        }
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList colorStateList) {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7710a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode mode) {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7710a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.j(mode);
        }
    }

    public void setSupportImageTintList(android.content.res.ColorStateList colorStateList) {
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null) {
            c0795m.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(android.graphics.PorterDuff.Mode mode) {
        androidx.appcompat.widget.C0795m c0795m = this.f7711b;
        if (c0795m != null) {
            c0795m.k(mode);
        }
    }

    public AppCompatImageView(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(androidx.appcompat.widget.T.b(context), attributeSet, i9);
        this.f7712c = false;
        androidx.appcompat.widget.S.a(this, getContext());
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = new androidx.appcompat.widget.AppCompatBackgroundHelper(this);
        this.f7710a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.e(attributeSet, i9);
        androidx.appcompat.widget.C0795m c0795m = new androidx.appcompat.widget.C0795m(this);
        this.f7711b = c0795m;
        c0795m.g(attributeSet, i9);
    }
}
