package M;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f1273a = new ThreadLocal();

    static class a {
        static boolean a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    public static boolean a(Paint paint, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.a(paint, str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText("\udfffd");
        float measureText2 = paint.measureText("m");
        float measureText3 = paint.measureText(str);
        float f5 = 0.0f;
        if (measureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i5 = 0;
            while (i5 < length) {
                int charCount = Character.charCount(str.codePointAt(i5)) + i5;
                f5 += paint.measureText(str, i5, charCount);
                i5 = charCount;
            }
            if (measureText3 >= f5) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        V.c b5 = b();
        paint.getTextBounds("\udfffd", 0, 2, (Rect) b5.f2903a);
        paint.getTextBounds(str, 0, length, (Rect) b5.f2904b);
        return !((Rect) b5.f2903a).equals(b5.f2904b);
    }

    private static V.c b() {
        ThreadLocal threadLocal = f1273a;
        V.c cVar = (V.c) threadLocal.get();
        if (cVar == null) {
            V.c cVar2 = new V.c(new Rect(), new Rect());
            threadLocal.set(cVar2);
            return cVar2;
        }
        ((Rect) cVar.f2903a).setEmpty();
        ((Rect) cVar.f2904b).setEmpty();
        return cVar;
    }
}
