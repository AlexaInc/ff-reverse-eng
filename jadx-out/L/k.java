package L;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class k {
    public static int a(android.content.Context context, int i9, int i10) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        context.getTheme().resolveAttribute(i9, typedValue, true);
        return typedValue.resourceId != 0 ? i9 : i10;
    }

    public static boolean b(android.content.res.TypedArray typedArray, int i9, int i10, boolean z9) {
        return typedArray.getBoolean(i9, typedArray.getBoolean(i10, z9));
    }

    public static android.graphics.drawable.Drawable c(android.content.res.TypedArray typedArray, int i9, int i10) {
        android.graphics.drawable.Drawable drawable = typedArray.getDrawable(i9);
        return drawable == null ? typedArray.getDrawable(i10) : drawable;
    }

    public static int d(android.content.res.TypedArray typedArray, int i9, int i10, int i11) {
        return typedArray.getInt(i9, typedArray.getInt(i10, i11));
    }

    public static boolean e(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str, int i9, boolean z9) {
        return !r(xmlPullParser, str) ? z9 : typedArray.getBoolean(i9, z9);
    }

    public static int f(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str, int i9, int i10) {
        return !r(xmlPullParser, str) ? i10 : typedArray.getColor(i9, i10);
    }

    public static android.content.res.ColorStateList g(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources.Theme theme, java.lang.String str, int i9) {
        if (!r(xmlPullParser, str)) {
            return null;
        }
        android.util.TypedValue typedValue = new android.util.TypedValue();
        typedArray.getValue(i9, typedValue);
        int i10 = typedValue.type;
        if (i10 != 2) {
            return (i10 < 28 || i10 > 31) ? L.c.d(typedArray.getResources(), typedArray.getResourceId(i9, 0), theme) : h(typedValue);
        }
        throw new java.lang.UnsupportedOperationException("Failed to resolve attribute at index " + i9 + ": " + typedValue);
    }

    private static android.content.res.ColorStateList h(android.util.TypedValue typedValue) {
        return android.content.res.ColorStateList.valueOf(typedValue.data);
    }

    public static L.d i(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources.Theme theme, java.lang.String str, int i9, int i10) {
        if (r(xmlPullParser, str)) {
            android.util.TypedValue typedValue = new android.util.TypedValue();
            typedArray.getValue(i9, typedValue);
            int i11 = typedValue.type;
            if (i11 >= 28 && i11 <= 31) {
                return L.d.b(typedValue.data);
            }
            L.d g9 = L.d.g(typedArray.getResources(), typedArray.getResourceId(i9, 0), theme);
            if (g9 != null) {
                return g9;
            }
        }
        return L.d.b(i10);
    }

    public static float j(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str, int i9, float f9) {
        return !r(xmlPullParser, str) ? f9 : typedArray.getFloat(i9, f9);
    }

    public static int k(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str, int i9, int i10) {
        return !r(xmlPullParser, str) ? i10 : typedArray.getInt(i9, i10);
    }

    public static int l(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str, int i9, int i10) {
        return !r(xmlPullParser, str) ? i10 : typedArray.getResourceId(i9, i10);
    }

    public static java.lang.String m(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str, int i9) {
        if (r(xmlPullParser, str)) {
            return typedArray.getString(i9);
        }
        return null;
    }

    public static int n(android.content.res.TypedArray typedArray, int i9, int i10, int i11) {
        return typedArray.getResourceId(i9, typedArray.getResourceId(i10, i11));
    }

    public static java.lang.String o(android.content.res.TypedArray typedArray, int i9, int i10) {
        java.lang.String string = typedArray.getString(i9);
        return string == null ? typedArray.getString(i10) : string;
    }

    public static java.lang.CharSequence p(android.content.res.TypedArray typedArray, int i9, int i10) {
        java.lang.CharSequence text = typedArray.getText(i9);
        return text == null ? typedArray.getText(i10) : text;
    }

    public static java.lang.CharSequence[] q(android.content.res.TypedArray typedArray, int i9, int i10) {
        java.lang.CharSequence[] textArray = typedArray.getTextArray(i9);
        return textArray == null ? typedArray.getTextArray(i10) : textArray;
    }

    public static boolean r(org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static android.content.res.TypedArray s(android.content.res.Resources resources, android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static android.util.TypedValue t(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str, int i9) {
        if (r(xmlPullParser, str)) {
            return typedArray.peekValue(i9);
        }
        return null;
    }
}
