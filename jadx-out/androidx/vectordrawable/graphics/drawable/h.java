package androidx.vectordrawable.graphics.drawable;

/* loaded from: /home/user/ff_apk/classes.dex */
public class h implements android.animation.TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.vectordrawable.graphics.drawable.h f11470a = new androidx.vectordrawable.graphics.drawable.h();

    public static androidx.vectordrawable.graphics.drawable.h a() {
        return f11470a;
    }

    @Override // android.animation.TypeEvaluator
    public java.lang.Object evaluate(float f9, java.lang.Object obj, java.lang.Object obj2) {
        int intValue = ((java.lang.Integer) obj).intValue();
        float f10 = ((intValue >> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float f11 = ((intValue >> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float f12 = ((intValue >> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) / 255.0f;
        int intValue2 = ((java.lang.Integer) obj2).intValue();
        float f13 = ((intValue2 >> 24) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float f14 = ((intValue2 >> 16) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float f15 = ((intValue2 >> 8) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) / 255.0f;
        float pow = (float) java.lang.Math.pow(f11, 2.2d);
        float pow2 = (float) java.lang.Math.pow(f12, 2.2d);
        float pow3 = (float) java.lang.Math.pow((intValue & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) / 255.0f, 2.2d);
        float pow4 = (float) java.lang.Math.pow(f14, 2.2d);
        float f16 = f10 + ((f13 - f10) * f9);
        float pow5 = pow2 + ((((float) java.lang.Math.pow(f15, 2.2d)) - pow2) * f9);
        float pow6 = pow3 + (f9 * (((float) java.lang.Math.pow((intValue2 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) / 255.0f, 2.2d)) - pow3));
        return java.lang.Integer.valueOf((java.lang.Math.round(((float) java.lang.Math.pow(pow + ((pow4 - pow) * f9), 0.45454545454545453d)) * 255.0f) << 16) | (java.lang.Math.round(f16 * 255.0f) << 24) | (java.lang.Math.round(((float) java.lang.Math.pow(pow5, 0.45454545454545453d)) * 255.0f) << 8) | java.lang.Math.round(((float) java.lang.Math.pow(pow6, 0.45454545454545453d)) * 255.0f));
    }
}
