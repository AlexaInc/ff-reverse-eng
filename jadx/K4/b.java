package K4;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import androidx.annotation.NonNull;
import com.appff.haptic.base.Utils;
import w4.AbstractC2443a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f1173a = true;

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f1174b = {R.attr.state_pressed};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f1175c = {R.attr.state_hovered, R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f1176d = {R.attr.state_focused};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f1177e = {R.attr.state_hovered};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f1178f = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: g, reason: collision with root package name */
    private static final int[] f1179g = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};

    /* renamed from: h, reason: collision with root package name */
    private static final int[] f1180h = {R.attr.state_selected, R.attr.state_focused};

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f1181i = {R.attr.state_selected, R.attr.state_hovered};

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f1182j = {R.attr.state_selected};

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f1183k = {R.attr.state_enabled, R.attr.state_pressed};

    /* renamed from: l, reason: collision with root package name */
    static final String f1184l = b.class.getSimpleName();

    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static Drawable b(@NonNull Context context, int i5) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(C4.a.g(context, AbstractC2443a.f23310g, ColorStateList.valueOf(0)), null, new InsetDrawable((Drawable) gradientDrawable, i5, i5, i5, i5));
        }
    }

    public static ColorStateList a(ColorStateList colorStateList) {
        if (f1173a) {
            int[] iArr = f1176d;
            return new ColorStateList(new int[][]{f1182j, iArr, StateSet.NOTHING}, new int[]{d(colorStateList, f1178f), d(colorStateList, iArr), d(colorStateList, f1174b)});
        }
        int[] iArr2 = f1178f;
        int[] iArr3 = f1179g;
        int[] iArr4 = f1180h;
        int[] iArr5 = f1181i;
        int[] iArr6 = f1174b;
        int[] iArr7 = f1175c;
        int[] iArr8 = f1176d;
        int[] iArr9 = f1177e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f1182j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{d(colorStateList, iArr2), d(colorStateList, iArr3), d(colorStateList, iArr4), d(colorStateList, iArr5), 0, d(colorStateList, iArr6), d(colorStateList, iArr7), d(colorStateList, iArr8), d(colorStateList, iArr9), 0});
    }

    public static Drawable b(Context context, int i5) {
        return a.b(context, i5);
    }

    private static int c(int i5) {
        return M.a.k(i5, Math.min(Color.alpha(i5) * 2, Utils.MAX_STRENGTH_VALUE));
    }

    private static int d(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f1173a ? c(colorForState) : colorForState;
    }

    public static ColorStateList e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 22 && i5 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f1183k, 0)) != 0) {
            Log.w(f1184l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    public static boolean f(int[] iArr) {
        boolean z5 = false;
        boolean z6 = false;
        for (int i5 : iArr) {
            if (i5 == 16842910) {
                z5 = true;
            } else if (i5 == 16842908 || i5 == 16842919 || i5 == 16843623) {
                z6 = true;
            }
        }
        return z5 && z6;
    }
}
