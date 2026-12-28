package androidx.core.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {

    static class a {
        static android.content.res.ColorStateList a(android.widget.ImageView imageView) {
            return imageView.getImageTintList();
        }

        static android.graphics.PorterDuff.Mode b(android.widget.ImageView imageView) {
            return imageView.getImageTintMode();
        }

        static void c(android.widget.ImageView imageView, android.content.res.ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        static void d(android.widget.ImageView imageView, android.graphics.PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    public static android.content.res.ColorStateList a(android.widget.ImageView imageView) {
        return androidx.core.widget.e.a.a(imageView);
    }

    public static android.graphics.PorterDuff.Mode b(android.widget.ImageView imageView) {
        return androidx.core.widget.e.a.b(imageView);
    }

    public static void c(android.widget.ImageView imageView, android.content.res.ColorStateList colorStateList) {
        android.graphics.drawable.Drawable drawable;
        int i9 = android.os.Build.VERSION.SDK_INT;
        androidx.core.widget.e.a.c(imageView, colorStateList);
        if (i9 != 21 || (drawable = imageView.getDrawable()) == null || androidx.core.widget.e.a.a(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }

    public static void d(android.widget.ImageView imageView, android.graphics.PorterDuff.Mode mode) {
        android.graphics.drawable.Drawable drawable;
        int i9 = android.os.Build.VERSION.SDK_INT;
        androidx.core.widget.e.a.d(imageView, mode);
        if (i9 != 21 || (drawable = imageView.getDrawable()) == null || androidx.core.widget.e.a.a(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }
}
