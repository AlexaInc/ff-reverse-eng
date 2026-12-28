package L;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.appff.haptic.base.Utils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f1198a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlPullParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    private static TypedValue c() {
        ThreadLocal threadLocal = f1198a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static ColorStateList d(Resources resources, int i5, Resources.Theme theme) {
        try {
            return a(resources, resources.getXml(i5), theme);
        } catch (Exception e5) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e5);
            return null;
        }
    }

    private static ColorStateList e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        Resources resources2 = resources;
        int i5 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArr2 = new int[20];
        int i6 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i5 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray h5 = h(resources2, theme, attributeSet, J.d.f1038b);
                int resourceId = h5.getResourceId(J.d.f1039c, -1);
                if (resourceId == -1 || f(resources2, resourceId)) {
                    color = h5.getColor(J.d.f1039c, -65281);
                } else {
                    try {
                        color = a(resources2, resources2.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = h5.getColor(J.d.f1039c, -65281);
                    }
                }
                float f5 = 1.0f;
                if (h5.hasValue(J.d.f1040d)) {
                    f5 = h5.getFloat(J.d.f1040d, 1.0f);
                } else if (h5.hasValue(J.d.f1042f)) {
                    f5 = h5.getFloat(J.d.f1042f, 1.0f);
                }
                float f6 = (Build.VERSION.SDK_INT < 31 || !h5.hasValue(J.d.f1041e)) ? h5.getFloat(J.d.f1043g, -1.0f) : h5.getFloat(J.d.f1041e, -1.0f);
                h5.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr3 = new int[attributeCount];
                int i7 = 0;
                for (int i8 = 0; i8 < attributeCount; i8++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i8);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != J.a.f969a && attributeNameResource != J.a.f970b) {
                        int i9 = i7 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i8, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr3[i7] = attributeNameResource;
                        i7 = i9;
                    }
                }
                int[] trimStateSet = StateSet.trimStateSet(iArr3, i7);
                iArr2 = g.a(iArr2, i6, g(color, f5, f6));
                iArr = (int[][]) g.b(iArr, i6, trimStateSet);
                i6++;
            }
            i5 = 1;
            resources2 = resources;
        }
        int[] iArr4 = new int[i6];
        int[][] iArr5 = new int[i6][];
        System.arraycopy(iArr2, 0, iArr4, 0, i6);
        System.arraycopy(iArr, 0, iArr5, 0, i6);
        return new ColorStateList(iArr5, iArr4);
    }

    private static boolean f(Resources resources, int i5) {
        TypedValue c5 = c();
        resources.getValue(i5, c5, true);
        int i6 = c5.type;
        return i6 >= 28 && i6 <= 31;
    }

    private static int g(int i5, float f5, float f6) {
        boolean z5 = f6 >= 0.0f && f6 <= 100.0f;
        if (f5 == 1.0f && !z5) {
            return i5;
        }
        int b5 = P.a.b((int) ((Color.alpha(i5) * f5) + 0.5f), 0, Utils.MAX_STRENGTH_VALUE);
        if (z5) {
            a c5 = a.c(i5);
            i5 = a.m(c5.j(), c5.i(), f6);
        }
        return (i5 & 16777215) | (b5 << 24);
    }

    private static TypedArray h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
