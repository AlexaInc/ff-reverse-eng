package androidx.vectordrawable.graphics.drawable;

import L.k;
import M.d;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class g {

    private static class a implements TypeEvaluator {

        /* renamed from: a, reason: collision with root package name */
        private d.b[] f8503a;

        a() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d.b[] evaluate(float f5, d.b[] bVarArr, d.b[] bVarArr2) {
            if (!M.d.b(bVarArr, bVarArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!M.d.b(this.f8503a, bVarArr)) {
                this.f8503a = M.d.f(bVarArr);
            }
            for (int i5 = 0; i5 < bVarArr.length; i5++) {
                this.f8503a[i5].h(bVarArr[i5], bVarArr2[i5], f5);
            }
            return this.f8503a;
        }
    }

    private static Animator a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f5) {
        return b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Animator b(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i5, float f5) {
        int i6;
        int depth = xmlPullParser.getDepth();
        ValueAnimator valueAnimator = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            i6 = 0;
            if ((next != 3 || xmlPullParser.getDepth() > depth) && next != 1) {
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if (name.equals("objectAnimator")) {
                        valueAnimator = n(context, resources, theme, attributeSet, f5, xmlPullParser);
                    } else if (name.equals("animator")) {
                        valueAnimator = l(context, resources, theme, attributeSet, null, f5, xmlPullParser);
                    } else if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8481h);
                        b(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, k.k(s5, xmlPullParser, "ordering", 0, 0), f5);
                        s5.recycle();
                        valueAnimator = animatorSet2;
                    } else {
                        if (!name.equals("propertyValuesHolder")) {
                            throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                        }
                        PropertyValuesHolder[] p5 = p(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser));
                        if (p5 != null && (valueAnimator instanceof ValueAnimator)) {
                            valueAnimator.setValues(p5);
                        }
                        i6 = 1;
                    }
                    if (animatorSet != null && i6 == 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(valueAnimator);
                    }
                }
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                animatorArr[i6] = (Animator) obj;
                i6++;
            }
            if (i5 == 0) {
                animatorSet.playTogether(animatorArr);
                return valueAnimator;
            }
            animatorSet.playSequentially(animatorArr);
        }
        return valueAnimator;
    }

    private static Keyframe c(Keyframe keyframe, float f5) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f5) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f5) : Keyframe.ofObject(f5);
    }

    private static void d(Keyframe[] keyframeArr, float f5, int i5, int i6) {
        float f6 = f5 / ((i6 - i5) + 2);
        while (i5 <= i6) {
            keyframeArr[i5].setFraction(keyframeArr[i5 - 1].getFraction() + f6);
            i5++;
        }
    }

    private static PropertyValuesHolder e(TypedArray typedArray, int i5, int i6, int i7, String str) {
        PropertyValuesHolder ofFloat;
        TypedValue peekValue = typedArray.peekValue(i6);
        boolean z5 = peekValue != null;
        int i8 = z5 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i7);
        boolean z6 = peekValue2 != null;
        int i9 = z6 ? peekValue2.type : 0;
        if (i5 == 4) {
            i5 = ((z5 && h(i8)) || (z6 && h(i9))) ? 3 : 0;
        }
        boolean z7 = i5 == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i5 != 2) {
            h a5 = i5 == 3 ? h.a() : null;
            if (z7) {
                if (z5) {
                    float dimension = i8 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f);
                    if (z6) {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension, i9 == 5 ? typedArray.getDimension(i7, 0.0f) : typedArray.getFloat(i7, 0.0f));
                    } else {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    ofFloat = PropertyValuesHolder.ofFloat(str, i9 == 5 ? typedArray.getDimension(i7, 0.0f) : typedArray.getFloat(i7, 0.0f));
                }
                propertyValuesHolder = ofFloat;
            } else if (z5) {
                int dimension2 = i8 == 5 ? (int) typedArray.getDimension(i6, 0.0f) : h(i8) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0);
                if (z6) {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2, i9 == 5 ? (int) typedArray.getDimension(i7, 0.0f) : h(i9) ? typedArray.getColor(i7, 0) : typedArray.getInt(i7, 0));
                } else {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z6) {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i9 == 5 ? (int) typedArray.getDimension(i7, 0.0f) : h(i9) ? typedArray.getColor(i7, 0) : typedArray.getInt(i7, 0));
            }
            if (propertyValuesHolder != null && a5 != null) {
                propertyValuesHolder.setEvaluator(a5);
            }
            return propertyValuesHolder;
        }
        String string = typedArray.getString(i6);
        String string2 = typedArray.getString(i7);
        d.b[] d5 = M.d.d(string);
        d.b[] d6 = M.d.d(string2);
        if (d5 != null || d6 != null) {
            if (d5 != null) {
                a aVar = new a();
                if (d6 == null) {
                    return PropertyValuesHolder.ofObject(str, aVar, d5);
                }
                if (M.d.b(d5, d6)) {
                    return PropertyValuesHolder.ofObject(str, aVar, d5, d6);
                }
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            if (d6 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), d6);
            }
        }
        return null;
    }

    private static int f(TypedArray typedArray, int i5, int i6) {
        TypedValue peekValue = typedArray.peekValue(i5);
        boolean z5 = peekValue != null;
        int i7 = z5 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i6);
        boolean z6 = peekValue2 != null;
        int i8 = z6 ? peekValue2.type : 0;
        if (z5 && h(i7)) {
            return 3;
        }
        return (z6 && h(i8)) ? 3 : 0;
    }

    private static int g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8483j);
        int i5 = 0;
        TypedValue t5 = k.t(s5, xmlPullParser, "value", 0);
        if (t5 != null && h(t5.type)) {
            i5 = 3;
        }
        s5.recycle();
        return i5;
    }

    private static boolean h(int i5) {
        return i5 >= 28 && i5 <= 31;
    }

    public static Animator i(Context context, int i5) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i5) : j(context, context.getResources(), context.getTheme(), i5);
    }

    public static Animator j(Context context, Resources resources, Resources.Theme theme, int i5) {
        return k(context, resources, theme, i5, 1.0f);
    }

    public static Animator k(Context context, Resources resources, Resources.Theme theme, int i5, float f5) {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = resources.getAnimation(i5);
                    return a(context, resources, theme, xmlResourceParser, f5);
                } catch (IOException e5) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i5));
                    notFoundException.initCause(e5);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e6) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i5));
                notFoundException2.initCause(e6);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    private static ValueAnimator l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f5, XmlPullParser xmlPullParser) {
        TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8480g);
        TypedArray s6 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8484k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        q(valueAnimator, s5, s6, f5, xmlPullParser);
        int l5 = k.l(s5, xmlPullParser, "interpolator", 0, 0);
        if (l5 > 0) {
            valueAnimator.setInterpolator(f.a(context, l5));
        }
        s5.recycle();
        if (s6 != null) {
            s6.recycle();
        }
        return valueAnimator;
    }

    private static Keyframe m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i5, XmlPullParser xmlPullParser) {
        TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8483j);
        float j5 = k.j(s5, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue t5 = k.t(s5, xmlPullParser, "value", 0);
        boolean z5 = t5 != null;
        if (i5 == 4) {
            i5 = (z5 && h(t5.type)) ? 3 : 0;
        }
        Keyframe ofInt = z5 ? i5 != 0 ? (i5 == 1 || i5 == 3) ? Keyframe.ofInt(j5, k.k(s5, xmlPullParser, "value", 0, 0)) : null : Keyframe.ofFloat(j5, k.j(s5, xmlPullParser, "value", 0, 0.0f)) : i5 == 0 ? Keyframe.ofFloat(j5) : Keyframe.ofInt(j5);
        int l5 = k.l(s5, xmlPullParser, "interpolator", 1, 0);
        if (l5 > 0) {
            ofInt.setInterpolator(f.a(context, l5));
        }
        s5.recycle();
        return ofInt;
    }

    private static ObjectAnimator n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f5, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        l(context, resources, theme, attributeSet, objectAnimator, f5, xmlPullParser);
        return objectAnimator;
    }

    private static PropertyValuesHolder o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i5) {
        int size;
        Context context2;
        Resources.Theme theme2;
        XmlPullParser xmlPullParser2;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i5 == 4) {
                    i5 = g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                int i6 = i5;
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
                Keyframe m5 = m(context2, resources, theme2, Xml.asAttributeSet(xmlPullParser), i6, xmlPullParser2);
                if (m5 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m5);
                }
                xmlPullParser2.next();
                i5 = i6;
            } else {
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
            }
            context = context2;
            theme = theme2;
            xmlPullParser = xmlPullParser2;
        }
        if (arrayList == null || (size = arrayList.size()) <= 0) {
            return null;
        }
        Keyframe keyframe = (Keyframe) arrayList.get(0);
        Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
        float fraction = keyframe2.getFraction();
        if (fraction < 1.0f) {
            if (fraction < 0.0f) {
                keyframe2.setFraction(1.0f);
            } else {
                arrayList.add(arrayList.size(), c(keyframe2, 1.0f));
                size++;
            }
        }
        float fraction2 = keyframe.getFraction();
        if (fraction2 != 0.0f) {
            if (fraction2 < 0.0f) {
                keyframe.setFraction(0.0f);
            } else {
                arrayList.add(0, c(keyframe, 0.0f));
                size++;
            }
        }
        Keyframe[] keyframeArr = new Keyframe[size];
        arrayList.toArray(keyframeArr);
        for (int i7 = 0; i7 < size; i7++) {
            Keyframe keyframe3 = keyframeArr[i7];
            if (keyframe3.getFraction() < 0.0f) {
                if (i7 == 0) {
                    keyframe3.setFraction(0.0f);
                } else {
                    int i8 = size - 1;
                    if (i7 == i8) {
                        keyframe3.setFraction(1.0f);
                    } else {
                        int i9 = i7;
                        for (int i10 = i7 + 1; i10 < i8 && keyframeArr[i10].getFraction() < 0.0f; i10++) {
                            i9 = i10;
                        }
                        d(keyframeArr, keyframeArr[i9 + 1].getFraction() - keyframeArr[i7 - 1].getFraction(), i7, i9);
                    }
                }
            }
        }
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
        if (i5 == 3) {
            ofKeyframe.setEvaluator(h.a());
        }
        return ofKeyframe;
    }

    private static PropertyValuesHolder[] p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        int i5;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser2.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser2.next();
            } else {
                if (xmlPullParser2.getName().equals("propertyValuesHolder")) {
                    TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8482i);
                    String m5 = k.m(s5, xmlPullParser2, "propertyName", 3);
                    int k5 = k.k(s5, xmlPullParser2, "valueType", 2, 4);
                    PropertyValuesHolder o5 = o(context, resources, theme, xmlPullParser2, m5, k5);
                    if (o5 == null) {
                        o5 = e(s5, k5, 0, 1, m5);
                    }
                    if (o5 != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(o5);
                    }
                    s5.recycle();
                }
                xmlPullParser.next();
                xmlPullParser2 = xmlPullParser;
            }
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[size];
        for (i5 = 0; i5 < size; i5++) {
            propertyValuesHolderArr[i5] = (PropertyValuesHolder) arrayList.get(i5);
        }
        return propertyValuesHolderArr;
    }

    private static void q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f5, XmlPullParser xmlPullParser) {
        long k5 = k.k(typedArray, xmlPullParser, "duration", 1, 300);
        long k6 = k.k(typedArray, xmlPullParser, "startOffset", 2, 0);
        int k7 = k.k(typedArray, xmlPullParser, "valueType", 7, 4);
        if (k.r(xmlPullParser, "valueFrom") && k.r(xmlPullParser, "valueTo")) {
            if (k7 == 4) {
                k7 = f(typedArray, 5, 6);
            }
            PropertyValuesHolder e5 = e(typedArray, k7, 5, 6, "");
            if (e5 != null) {
                valueAnimator.setValues(e5);
            }
        }
        valueAnimator.setDuration(k5);
        valueAnimator.setStartDelay(k6);
        valueAnimator.setRepeatCount(k.k(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(k.k(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            r(valueAnimator, typedArray2, k7, f5, xmlPullParser);
        }
    }

    private static void r(ValueAnimator valueAnimator, TypedArray typedArray, int i5, float f5, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String m5 = k.m(typedArray, xmlPullParser, "pathData", 1);
        if (m5 == null) {
            objectAnimator.setPropertyName(k.m(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String m6 = k.m(typedArray, xmlPullParser, "propertyXName", 2);
        String m7 = k.m(typedArray, xmlPullParser, "propertyYName", 3);
        if (i5 != 2) {
        }
        if (m6 != null || m7 != null) {
            s(M.d.e(m5), objectAnimator, f5 * 0.5f, m6, m7);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    private static void s(Path path, ObjectAnimator objectAnimator, float f5, String str, String str2) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f6 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float f7 = 0.0f;
        do {
            f7 += pathMeasure.getLength();
            arrayList.add(Float.valueOf(f7));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int min = Math.min(100, ((int) (f7 / f5)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f8 = f7 / (min - 1);
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= min) {
                break;
            }
            pathMeasure2.getPosTan(f6 - ((Float) arrayList.get(i6)).floatValue(), fArr3, null);
            fArr[i5] = fArr3[0];
            fArr2[i5] = fArr3[1];
            f6 += f8;
            int i7 = i6 + 1;
            if (i7 < arrayList.size() && f6 > ((Float) arrayList.get(i7)).floatValue()) {
                pathMeasure2.nextContour();
                i6 = i7;
            }
            i5++;
        }
        PropertyValuesHolder ofFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder ofFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (ofFloat == null) {
            objectAnimator.setValues(ofFloat2);
        } else if (ofFloat2 == null) {
            objectAnimator.setValues(ofFloat);
        } else {
            objectAnimator.setValues(ofFloat, ofFloat2);
        }
    }
}
