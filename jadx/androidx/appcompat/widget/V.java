package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class V extends N {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f5175b;

    public V(Context context, Resources resources) {
        super(resources);
        this.f5175b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i5) {
        Drawable a5 = a(i5);
        Context context = (Context) this.f5175b.get();
        if (a5 != null && context != null) {
            M.h().x(context, i5, a5);
        }
        return a5;
    }
}
