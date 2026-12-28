package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {
    public static Interpolator a(Context context, int i5) {
        return AnimationUtils.loadInterpolator(context, i5);
    }
}
