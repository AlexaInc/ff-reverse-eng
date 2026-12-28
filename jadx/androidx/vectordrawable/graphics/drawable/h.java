package androidx.vectordrawable.graphics.drawable;

import android.animation.TypeEvaluator;
import com.appff.haptic.base.Utils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    private static final h f8504a = new h();

    public static h a() {
        return f8504a;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f5, Object obj, Object obj2) {
        int intValue = ((Integer) obj).intValue();
        float f6 = ((intValue >> 24) & Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float f7 = ((intValue >> 16) & Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float f8 = ((intValue >> 8) & Utils.MAX_STRENGTH_VALUE) / 255.0f;
        int intValue2 = ((Integer) obj2).intValue();
        float f9 = ((intValue2 >> 24) & Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float f10 = ((intValue2 >> 16) & Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float f11 = ((intValue2 >> 8) & Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float pow = (float) Math.pow(f7, 2.2d);
        float pow2 = (float) Math.pow(f8, 2.2d);
        float pow3 = (float) Math.pow((intValue & Utils.MAX_STRENGTH_VALUE) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(f10, 2.2d);
        float f12 = f6 + ((f9 - f6) * f5);
        float pow5 = pow2 + ((((float) Math.pow(f11, 2.2d)) - pow2) * f5);
        float pow6 = pow3 + (f5 * (((float) Math.pow((intValue2 & Utils.MAX_STRENGTH_VALUE) / 255.0f, 2.2d)) - pow3));
        return Integer.valueOf((Math.round(((float) Math.pow(pow + ((pow4 - pow) * f5), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round(f12 * 255.0f) << 24) | (Math.round(((float) Math.pow(pow5, 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(pow6, 0.45454545454545453d)) * 255.0f));
    }
}
