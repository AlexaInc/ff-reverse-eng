package W;

/* renamed from: W.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0707y {

    /* renamed from: W.y$a */
    static class a {
        static android.view.MenuItem a(android.view.MenuItem menuItem, char c9, int i9) {
            return menuItem.setAlphabeticShortcut(c9, i9);
        }

        static android.view.MenuItem b(android.view.MenuItem menuItem, java.lang.CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        static android.view.MenuItem c(android.view.MenuItem menuItem, android.content.res.ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        static android.view.MenuItem d(android.view.MenuItem menuItem, android.graphics.PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        static android.view.MenuItem e(android.view.MenuItem menuItem, char c9, int i9) {
            return menuItem.setNumericShortcut(c9, i9);
        }

        static android.view.MenuItem f(android.view.MenuItem menuItem, java.lang.CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    public static android.view.MenuItem a(android.view.MenuItem menuItem, W.AbstractC0662b abstractC0662b) {
        if (menuItem instanceof O.b) {
            return ((O.b) menuItem).b(abstractC0662b);
        }
        android.util.Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    public static void b(android.view.MenuItem menuItem, char c9, int i9) {
        if (menuItem instanceof O.b) {
            ((O.b) menuItem).setAlphabeticShortcut(c9, i9);
        } else if (android.os.Build.VERSION.SDK_INT >= 26) {
            W.AbstractC0707y.a.a(menuItem, c9, i9);
        }
    }

    public static void c(android.view.MenuItem menuItem, java.lang.CharSequence charSequence) {
        if (menuItem instanceof O.b) {
            ((O.b) menuItem).setContentDescription(charSequence);
        } else if (android.os.Build.VERSION.SDK_INT >= 26) {
            W.AbstractC0707y.a.b(menuItem, charSequence);
        }
    }

    public static void d(android.view.MenuItem menuItem, android.content.res.ColorStateList colorStateList) {
        if (menuItem instanceof O.b) {
            ((O.b) menuItem).setIconTintList(colorStateList);
        } else if (android.os.Build.VERSION.SDK_INT >= 26) {
            W.AbstractC0707y.a.c(menuItem, colorStateList);
        }
    }

    public static void e(android.view.MenuItem menuItem, android.graphics.PorterDuff.Mode mode) {
        if (menuItem instanceof O.b) {
            ((O.b) menuItem).setIconTintMode(mode);
        } else if (android.os.Build.VERSION.SDK_INT >= 26) {
            W.AbstractC0707y.a.d(menuItem, mode);
        }
    }

    public static void f(android.view.MenuItem menuItem, char c9, int i9) {
        if (menuItem instanceof O.b) {
            ((O.b) menuItem).setNumericShortcut(c9, i9);
        } else if (android.os.Build.VERSION.SDK_INT >= 26) {
            W.AbstractC0707y.a.e(menuItem, c9, i9);
        }
    }

    public static void g(android.view.MenuItem menuItem, java.lang.CharSequence charSequence) {
        if (menuItem instanceof O.b) {
            ((O.b) menuItem).setTooltipText(charSequence);
        } else if (android.os.Build.VERSION.SDK_INT >= 26) {
            W.AbstractC0707y.a.f(menuItem, charSequence);
        }
    }
}
