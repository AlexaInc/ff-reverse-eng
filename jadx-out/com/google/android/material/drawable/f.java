package com.google.android.material.drawable;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f {

    private static class a {
        static void a(@androidx.annotation.NonNull android.graphics.Outline outline, @androidx.annotation.NonNull android.graphics.Path path) {
            outline.setConvexPath(path);
        }
    }

    private static class b {
        static void a(@androidx.annotation.NonNull android.graphics.Outline outline, @androidx.annotation.NonNull android.graphics.Path path) {
            outline.setPath(path);
        }
    }

    public static android.graphics.drawable.Drawable a(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2) {
        return b(drawable, drawable2, -1, -1);
    }

    public static android.graphics.drawable.Drawable b(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, int i9, int i10) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        boolean z9 = (i9 == -1 || i10 == -1) ? false : true;
        if (i9 == -1) {
            i9 = h(drawable, drawable2);
        }
        if (i10 == -1) {
            i10 = g(drawable, drawable2);
        }
        if (i9 > drawable.getIntrinsicWidth() || i10 > drawable.getIntrinsicHeight()) {
            float f9 = i9 / i10;
            if (f9 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i10 = (int) (intrinsicWidth / f9);
                i9 = intrinsicWidth;
            } else {
                i10 = drawable.getIntrinsicHeight();
                i9 = (int) (f9 * i10);
            }
        }
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            android.graphics.drawable.LayerDrawable layerDrawable = new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{drawable, drawable2});
            layerDrawable.setLayerSize(1, i9, i10);
            layerDrawable.setLayerGravity(1, 17);
            return layerDrawable;
        }
        if (z9) {
            drawable2 = new com.google.android.material.drawable.h(drawable2, i9, i10);
        }
        android.graphics.drawable.LayerDrawable layerDrawable2 = new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{drawable, drawable2});
        int max = java.lang.Math.max((drawable.getIntrinsicWidth() - i9) / 2, 0);
        int max2 = java.lang.Math.max((drawable.getIntrinsicHeight() - i10) / 2, 0);
        layerDrawable2.setLayerInset(1, max, max2, max, max2);
        return layerDrawable2;
    }

    public static android.graphics.drawable.Drawable c(android.graphics.drawable.Drawable drawable, android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode) {
        return d(drawable, colorStateList, mode, android.os.Build.VERSION.SDK_INT < 23);
    }

    private static android.graphics.drawable.Drawable d(android.graphics.drawable.Drawable drawable, android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode, boolean z9) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList == null) {
            if (z9) {
                drawable.mutate();
            }
            return drawable;
        }
        android.graphics.drawable.Drawable mutate = N.a.r(drawable).mutate();
        if (mode != null) {
            N.a.p(mutate, mode);
        }
        return mutate;
    }

    public static int[] e(int[] iArr) {
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = iArr[i9];
            if (i10 == 16842912) {
                return iArr;
            }
            if (i10 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i9] = 16842912;
                return iArr2;
            }
        }
        int[] copyOf = java.util.Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[iArr.length] = 16842912;
        return copyOf;
    }

    public static android.content.res.ColorStateList f(android.graphics.drawable.Drawable drawable) {
        android.content.res.ColorStateList colorStateList;
        if (drawable instanceof android.graphics.drawable.ColorDrawable) {
            return android.content.res.ColorStateList.valueOf(((android.graphics.drawable.ColorDrawable) drawable).getColor());
        }
        if (android.os.Build.VERSION.SDK_INT < 29 || !com.google.android.material.drawable.c.a(drawable)) {
            return null;
        }
        colorStateList = com.google.android.material.drawable.d.a(drawable).getColorStateList();
        return colorStateList;
    }

    private static int g(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2) {
        int intrinsicHeight = drawable2.getIntrinsicHeight();
        return intrinsicHeight != -1 ? intrinsicHeight : drawable.getIntrinsicHeight();
    }

    private static int h(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2) {
        int intrinsicWidth = drawable2.getIntrinsicWidth();
        return intrinsicWidth != -1 ? intrinsicWidth : drawable.getIntrinsicWidth();
    }

    public static void i(android.graphics.Outline outline, android.graphics.Path path) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            com.google.android.material.drawable.f.b.a(outline, path);
            return;
        }
        if (i9 >= 29) {
            try {
                com.google.android.material.drawable.f.a.a(outline, path);
            } catch (java.lang.IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            com.google.android.material.drawable.f.a.a(outline, path);
        }
    }

    public static void j(android.graphics.drawable.Drawable drawable, int i9) {
        boolean z9 = i9 != 0;
        if (android.os.Build.VERSION.SDK_INT == 21) {
            if (z9) {
                drawable.setColorFilter(i9, android.graphics.PorterDuff.Mode.SRC_IN);
                return;
            } else {
                drawable.setColorFilter(null);
                return;
            }
        }
        if (z9) {
            N.a.n(drawable, i9);
        } else {
            N.a.o(drawable, null);
        }
    }

    public static android.graphics.PorterDuffColorFilter k(android.graphics.drawable.Drawable drawable, android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new android.graphics.PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }
}
