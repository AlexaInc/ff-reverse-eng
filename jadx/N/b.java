package N;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class b extends c {
    protected b(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // N.c
    void c(int i5, int i6, int i7, Rect rect, Rect rect2) {
        Gravity.apply(i5, i6, i7, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        h();
        outline.setRoundRect(this.f1585h, b());
    }
}
