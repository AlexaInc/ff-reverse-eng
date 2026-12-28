package x4;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import q0.C2285a;
import q0.C2286b;
import q0.C2287c;

/* renamed from: x4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2500a {

    /* renamed from: a, reason: collision with root package name */
    public static final TimeInterpolator f24009a = new LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    public static final TimeInterpolator f24010b = new C2286b();

    /* renamed from: c, reason: collision with root package name */
    public static final TimeInterpolator f24011c = new C2285a();

    /* renamed from: d, reason: collision with root package name */
    public static final TimeInterpolator f24012d = new C2287c();

    /* renamed from: e, reason: collision with root package name */
    public static final TimeInterpolator f24013e = new DecelerateInterpolator();

    public static float a(float f5, float f6, float f7) {
        return f5 + (f7 * (f6 - f5));
    }

    public static float b(float f5, float f6, float f7, float f8, float f9) {
        return f9 <= f7 ? f5 : f9 >= f8 ? f6 : a(f5, f6, (f9 - f7) / (f8 - f7));
    }

    public static int c(int i5, int i6, float f5) {
        return i5 + Math.round(f5 * (i6 - i5));
    }
}
