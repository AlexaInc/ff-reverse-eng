package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0784b extends android.graphics.drawable.Drawable {

    /* renamed from: a, reason: collision with root package name */
    final androidx.appcompat.widget.ActionBarContainer f8162a;

    /* renamed from: androidx.appcompat.widget.b$a */
    private static class a {
        public static void a(android.graphics.drawable.Drawable drawable, android.graphics.Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public C0784b(androidx.appcompat.widget.ActionBarContainer actionBarContainer) {
        this.f8162a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        androidx.appcompat.widget.ActionBarContainer actionBarContainer = this.f8162a;
        if (actionBarContainer.f7594h) {
            android.graphics.drawable.Drawable drawable = actionBarContainer.f7593g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        android.graphics.drawable.Drawable drawable2 = actionBarContainer.f7591e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        androidx.appcompat.widget.ActionBarContainer actionBarContainer2 = this.f8162a;
        android.graphics.drawable.Drawable drawable3 = actionBarContainer2.f7592f;
        if (drawable3 == null || !actionBarContainer2.f7595i) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(android.graphics.Outline outline) {
        androidx.appcompat.widget.ActionBarContainer actionBarContainer = this.f8162a;
        if (actionBarContainer.f7594h) {
            if (actionBarContainer.f7593g != null) {
                androidx.appcompat.widget.C0784b.a.a(actionBarContainer.f7591e, outline);
            }
        } else {
            android.graphics.drawable.Drawable drawable = actionBarContainer.f7591e;
            if (drawable != null) {
                androidx.appcompat.widget.C0784b.a.a(drawable, outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
    }
}
