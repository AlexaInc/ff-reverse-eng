package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AppCompatImageView extends ImageView {

    /* renamed from: a, reason: collision with root package name */
    private final AppCompatBackgroundHelper f4767a;

    /* renamed from: b, reason: collision with root package name */
    private final C0457m f4768b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4769c;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f4767a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.b();
        }
        C0457m c0457m = this.f4768b;
        if (c0457m != null) {
            c0457m.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f4767a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f4767a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0457m c0457m = this.f4768b;
        if (c0457m != null) {
            return c0457m.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0457m c0457m = this.f4768b;
        if (c0457m != null) {
            return c0457m.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f4768b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f4767a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f4767a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.g(i5);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0457m c0457m = this.f4768b;
        if (c0457m != null) {
            c0457m.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0457m c0457m = this.f4768b;
        if (c0457m != null && drawable != null && !this.f4769c) {
            c0457m.h(drawable);
        }
        super.setImageDrawable(drawable);
        C0457m c0457m2 = this.f4768b;
        if (c0457m2 != null) {
            c0457m2.c();
            if (this.f4769c) {
                return;
            }
            this.f4768b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i5) {
        super.setImageLevel(i5);
        this.f4769c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i5) {
        C0457m c0457m = this.f4768b;
        if (c0457m != null) {
            c0457m.i(i5);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0457m c0457m = this.f4768b;
        if (c0457m != null) {
            c0457m.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f4767a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f4767a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0457m c0457m = this.f4768b;
        if (c0457m != null) {
            c0457m.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0457m c0457m = this.f4768b;
        if (c0457m != null) {
            c0457m.k(mode);
        }
    }

    public AppCompatImageView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i5) {
        super(T.b(context), attributeSet, i5);
        this.f4769c = false;
        S.a(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f4767a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.e(attributeSet, i5);
        C0457m c0457m = new C0457m(this);
        this.f4768b = c0457m;
        c0457m.g(attributeSet, i5);
    }
}
