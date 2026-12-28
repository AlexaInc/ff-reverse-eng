package androidx.vectordrawable.graphics.drawable;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {

    private static class a implements android.animation.TypeEvaluator {

        /* renamed from: a, reason: collision with root package name */
        private M.d.b[] f11469a;

        a() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public M.d.b[] evaluate(float f9, M.d.b[] bVarArr, M.d.b[] bVarArr2) {
            if (!M.d.b(bVarArr, bVarArr2)) {
                throw new java.lang.IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!M.d.b(this.f11469a, bVarArr)) {
                this.f11469a = M.d.f(bVarArr);
            }
            for (int i9 = 0; i9 < bVarArr.length; i9++) {
                this.f11469a[i9].h(bVarArr[i9], bVarArr2[i9], f9);
            }
            return this.f11469a;
        }
    }

    private static android.animation.Animator a(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, org.xmlpull.v1.XmlPullParser xmlPullParser, float f9) {
        return b(context, resources, theme, xmlPullParser, android.util.Xml.asAttributeSet(xmlPullParser), null, 0, f9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static android.animation.Animator b(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.animation.AnimatorSet animatorSet, int i9, float f9) {
        int i10;
        int depth = xmlPullParser.getDepth();
        android.animation.ValueAnimator valueAnimator = null;
        java.util.ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            i10 = 0;
            if ((next != 3 || xmlPullParser.getDepth() > depth) && next != 1) {
                if (next == 2) {
                    java.lang.String name = xmlPullParser.getName();
                    if (name.equals("objectAnimator")) {
                        valueAnimator = n(context, resources, theme, attributeSet, f9, xmlPullParser);
                    } else if (name.equals("animator")) {
                        valueAnimator = l(context, resources, theme, attributeSet, null, f9, xmlPullParser);
                    } else if (name.equals("set")) {
                        android.animation.AnimatorSet animatorSet2 = new android.animation.AnimatorSet();
                        android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11447h);
                        b(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, L.k.k(s9, xmlPullParser, "ordering", 0, 0), f9);
                        s9.recycle();
                        valueAnimator = animatorSet2;
                    } else {
                        if (!name.equals("propertyValuesHolder")) {
                            throw new java.lang.RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                        }
                        android.animation.PropertyValuesHolder[] p9 = p(context, resources, theme, xmlPullParser, android.util.Xml.asAttributeSet(xmlPullParser));
                        if (p9 != null && (valueAnimator instanceof android.animation.ValueAnimator)) {
                            valueAnimator.setValues(p9);
                        }
                        i10 = 1;
                    }
                    if (animatorSet != null && i10 == 0) {
                        if (arrayList == null) {
                            arrayList = new java.util.ArrayList();
                        }
                        arrayList.add(valueAnimator);
                    }
                }
            }
        }
        if (animatorSet != null && arrayList != null) {
            android.animation.Animator[] animatorArr = new android.animation.Animator[arrayList.size()];
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                java.lang.Object obj = arrayList.get(i11);
                i11++;
                animatorArr[i10] = (android.animation.Animator) obj;
                i10++;
            }
            if (i9 == 0) {
                animatorSet.playTogether(animatorArr);
                return valueAnimator;
            }
            animatorSet.playSequentially(animatorArr);
        }
        return valueAnimator;
    }

    private static android.animation.Keyframe c(android.animation.Keyframe keyframe, float f9) {
        return keyframe.getType() == java.lang.Float.TYPE ? android.animation.Keyframe.ofFloat(f9) : keyframe.getType() == java.lang.Integer.TYPE ? android.animation.Keyframe.ofInt(f9) : android.animation.Keyframe.ofObject(f9);
    }

    private static void d(android.animation.Keyframe[] keyframeArr, float f9, int i9, int i10) {
        float f10 = f9 / ((i10 - i9) + 2);
        while (i9 <= i10) {
            keyframeArr[i9].setFraction(keyframeArr[i9 - 1].getFraction() + f10);
            i9++;
        }
    }

    private static android.animation.PropertyValuesHolder e(android.content.res.TypedArray typedArray, int i9, int i10, int i11, java.lang.String str) {
        android.animation.PropertyValuesHolder ofFloat;
        android.util.TypedValue peekValue = typedArray.peekValue(i10);
        boolean z9 = peekValue != null;
        int i12 = z9 ? peekValue.type : 0;
        android.util.TypedValue peekValue2 = typedArray.peekValue(i11);
        boolean z10 = peekValue2 != null;
        int i13 = z10 ? peekValue2.type : 0;
        if (i9 == 4) {
            i9 = ((z9 && h(i12)) || (z10 && h(i13))) ? 3 : 0;
        }
        boolean z11 = i9 == 0;
        android.animation.PropertyValuesHolder propertyValuesHolder = null;
        if (i9 != 2) {
            androidx.vectordrawable.graphics.drawable.h a9 = i9 == 3 ? androidx.vectordrawable.graphics.drawable.h.a() : null;
            if (z11) {
                if (z9) {
                    float dimension = i12 == 5 ? typedArray.getDimension(i10, 0.0f) : typedArray.getFloat(i10, 0.0f);
                    if (z10) {
                        ofFloat = android.animation.PropertyValuesHolder.ofFloat(str, dimension, i13 == 5 ? typedArray.getDimension(i11, 0.0f) : typedArray.getFloat(i11, 0.0f));
                    } else {
                        ofFloat = android.animation.PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    ofFloat = android.animation.PropertyValuesHolder.ofFloat(str, i13 == 5 ? typedArray.getDimension(i11, 0.0f) : typedArray.getFloat(i11, 0.0f));
                }
                propertyValuesHolder = ofFloat;
            } else if (z9) {
                int dimension2 = i12 == 5 ? (int) typedArray.getDimension(i10, 0.0f) : h(i12) ? typedArray.getColor(i10, 0) : typedArray.getInt(i10, 0);
                if (z10) {
                    propertyValuesHolder = android.animation.PropertyValuesHolder.ofInt(str, dimension2, i13 == 5 ? (int) typedArray.getDimension(i11, 0.0f) : h(i13) ? typedArray.getColor(i11, 0) : typedArray.getInt(i11, 0));
                } else {
                    propertyValuesHolder = android.animation.PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z10) {
                propertyValuesHolder = android.animation.PropertyValuesHolder.ofInt(str, i13 == 5 ? (int) typedArray.getDimension(i11, 0.0f) : h(i13) ? typedArray.getColor(i11, 0) : typedArray.getInt(i11, 0));
            }
            if (propertyValuesHolder != null && a9 != null) {
                propertyValuesHolder.setEvaluator(a9);
            }
            return propertyValuesHolder;
        }
        java.lang.String string = typedArray.getString(i10);
        java.lang.String string2 = typedArray.getString(i11);
        M.d.b[] d9 = M.d.d(string);
        M.d.b[] d10 = M.d.d(string2);
        if (d9 != null || d10 != null) {
            if (d9 != null) {
                androidx.vectordrawable.graphics.drawable.g.a aVar = new androidx.vectordrawable.graphics.drawable.g.a();
                if (d10 == null) {
                    return android.animation.PropertyValuesHolder.ofObject(str, aVar, d9);
                }
                if (M.d.b(d9, d10)) {
                    return android.animation.PropertyValuesHolder.ofObject(str, aVar, d9, d10);
                }
                throw new android.view.InflateException(" Can't morph from " + string + " to " + string2);
            }
            if (d10 != null) {
                return android.animation.PropertyValuesHolder.ofObject(str, new androidx.vectordrawable.graphics.drawable.g.a(), d10);
            }
        }
        return null;
    }

    private static int f(android.content.res.TypedArray typedArray, int i9, int i10) {
        android.util.TypedValue peekValue = typedArray.peekValue(i9);
        boolean z9 = peekValue != null;
        int i11 = z9 ? peekValue.type : 0;
        android.util.TypedValue peekValue2 = typedArray.peekValue(i10);
        boolean z10 = peekValue2 != null;
        int i12 = z10 ? peekValue2.type : 0;
        if (z9 && h(i11)) {
            return 3;
        }
        return (z10 && h(i12)) ? 3 : 0;
    }

    private static int g(android.content.res.Resources resources, android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11449j);
        int i9 = 0;
        android.util.TypedValue t9 = L.k.t(s9, xmlPullParser, "value", 0);
        if (t9 != null && h(t9.type)) {
            i9 = 3;
        }
        s9.recycle();
        return i9;
    }

    private static boolean h(int i9) {
        return i9 >= 28 && i9 <= 31;
    }

    public static android.animation.Animator i(android.content.Context context, int i9) {
        return android.os.Build.VERSION.SDK_INT >= 24 ? android.animation.AnimatorInflater.loadAnimator(context, i9) : j(context, context.getResources(), context.getTheme(), i9);
    }

    public static android.animation.Animator j(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, int i9) {
        return k(context, resources, theme, i9, 1.0f);
    }

    public static android.animation.Animator k(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, int i9, float f9) {
        android.content.res.XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = resources.getAnimation(i9);
                    return a(context, resources, theme, xmlResourceParser, f9);
                } catch (java.io.IOException e9) {
                    android.content.res.Resources.NotFoundException notFoundException = new android.content.res.Resources.NotFoundException("Can't load animation resource ID #0x" + java.lang.Integer.toHexString(i9));
                    notFoundException.initCause(e9);
                    throw notFoundException;
                }
            } catch (org.xmlpull.v1.XmlPullParserException e10) {
                android.content.res.Resources.NotFoundException notFoundException2 = new android.content.res.Resources.NotFoundException("Can't load animation resource ID #0x" + java.lang.Integer.toHexString(i9));
                notFoundException2.initCause(e10);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    private static android.animation.ValueAnimator l(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, android.animation.ValueAnimator valueAnimator, float f9, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11446g);
        android.content.res.TypedArray s10 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11450k);
        if (valueAnimator == null) {
            valueAnimator = new android.animation.ValueAnimator();
        }
        q(valueAnimator, s9, s10, f9, xmlPullParser);
        int l9 = L.k.l(s9, xmlPullParser, "interpolator", 0, 0);
        if (l9 > 0) {
            valueAnimator.setInterpolator(androidx.vectordrawable.graphics.drawable.f.a(context, l9));
        }
        s9.recycle();
        if (s10 != null) {
            s10.recycle();
        }
        return valueAnimator;
    }

    private static android.animation.Keyframe m(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, int i9, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11449j);
        float j9 = L.k.j(s9, xmlPullParser, "fraction", 3, -1.0f);
        android.util.TypedValue t9 = L.k.t(s9, xmlPullParser, "value", 0);
        boolean z9 = t9 != null;
        if (i9 == 4) {
            i9 = (z9 && h(t9.type)) ? 3 : 0;
        }
        android.animation.Keyframe ofInt = z9 ? i9 != 0 ? (i9 == 1 || i9 == 3) ? android.animation.Keyframe.ofInt(j9, L.k.k(s9, xmlPullParser, "value", 0, 0)) : null : android.animation.Keyframe.ofFloat(j9, L.k.j(s9, xmlPullParser, "value", 0, 0.0f)) : i9 == 0 ? android.animation.Keyframe.ofFloat(j9) : android.animation.Keyframe.ofInt(j9);
        int l9 = L.k.l(s9, xmlPullParser, "interpolator", 1, 0);
        if (l9 > 0) {
            ofInt.setInterpolator(androidx.vectordrawable.graphics.drawable.f.a(context, l9));
        }
        s9.recycle();
        return ofInt;
    }

    private static android.animation.ObjectAnimator n(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, float f9, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        android.animation.ObjectAnimator objectAnimator = new android.animation.ObjectAnimator();
        l(context, resources, theme, attributeSet, objectAnimator, f9, xmlPullParser);
        return objectAnimator;
    }

    private static android.animation.PropertyValuesHolder o(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.String str, int i9) {
        int size;
        android.content.Context context2;
        android.content.res.Resources.Theme theme2;
        org.xmlpull.v1.XmlPullParser xmlPullParser2;
        java.util.ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i9 == 4) {
                    i9 = g(resources, theme, android.util.Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                int i10 = i9;
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
                android.animation.Keyframe m9 = m(context2, resources, theme2, android.util.Xml.asAttributeSet(xmlPullParser), i10, xmlPullParser2);
                if (m9 != null) {
                    if (arrayList == null) {
                        arrayList = new java.util.ArrayList();
                    }
                    arrayList.add(m9);
                }
                xmlPullParser2.next();
                i9 = i10;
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
        android.animation.Keyframe keyframe = (android.animation.Keyframe) arrayList.get(0);
        android.animation.Keyframe keyframe2 = (android.animation.Keyframe) arrayList.get(size - 1);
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
        android.animation.Keyframe[] keyframeArr = new android.animation.Keyframe[size];
        arrayList.toArray(keyframeArr);
        for (int i11 = 0; i11 < size; i11++) {
            android.animation.Keyframe keyframe3 = keyframeArr[i11];
            if (keyframe3.getFraction() < 0.0f) {
                if (i11 == 0) {
                    keyframe3.setFraction(0.0f);
                } else {
                    int i12 = size - 1;
                    if (i11 == i12) {
                        keyframe3.setFraction(1.0f);
                    } else {
                        int i13 = i11;
                        for (int i14 = i11 + 1; i14 < i12 && keyframeArr[i14].getFraction() < 0.0f; i14++) {
                            i13 = i14;
                        }
                        d(keyframeArr, keyframeArr[i13 + 1].getFraction() - keyframeArr[i11 - 1].getFraction(), i11, i13);
                    }
                }
            }
        }
        android.animation.PropertyValuesHolder ofKeyframe = android.animation.PropertyValuesHolder.ofKeyframe(str, keyframeArr);
        if (i9 == 3) {
            ofKeyframe.setEvaluator(androidx.vectordrawable.graphics.drawable.h.a());
        }
        return ofKeyframe;
    }

    private static android.animation.PropertyValuesHolder[] p(android.content.Context context, android.content.res.Resources resources, android.content.res.Resources.Theme theme, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet) {
        int i9;
        org.xmlpull.v1.XmlPullParser xmlPullParser2 = xmlPullParser;
        java.util.ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser2.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser2.next();
            } else {
                if (xmlPullParser2.getName().equals("propertyValuesHolder")) {
                    android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11448i);
                    java.lang.String m9 = L.k.m(s9, xmlPullParser2, "propertyName", 3);
                    int k9 = L.k.k(s9, xmlPullParser2, "valueType", 2, 4);
                    android.animation.PropertyValuesHolder o9 = o(context, resources, theme, xmlPullParser2, m9, k9);
                    if (o9 == null) {
                        o9 = e(s9, k9, 0, 1, m9);
                    }
                    if (o9 != null) {
                        if (arrayList == null) {
                            arrayList = new java.util.ArrayList();
                        }
                        arrayList.add(o9);
                    }
                    s9.recycle();
                }
                xmlPullParser.next();
                xmlPullParser2 = xmlPullParser;
            }
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        android.animation.PropertyValuesHolder[] propertyValuesHolderArr = new android.animation.PropertyValuesHolder[size];
        for (i9 = 0; i9 < size; i9++) {
            propertyValuesHolderArr[i9] = (android.animation.PropertyValuesHolder) arrayList.get(i9);
        }
        return propertyValuesHolderArr;
    }

    private static void q(android.animation.ValueAnimator valueAnimator, android.content.res.TypedArray typedArray, android.content.res.TypedArray typedArray2, float f9, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        long k9 = L.k.k(typedArray, xmlPullParser, "duration", 1, 300);
        long k10 = L.k.k(typedArray, xmlPullParser, "startOffset", 2, 0);
        int k11 = L.k.k(typedArray, xmlPullParser, "valueType", 7, 4);
        if (L.k.r(xmlPullParser, "valueFrom") && L.k.r(xmlPullParser, "valueTo")) {
            if (k11 == 4) {
                k11 = f(typedArray, 5, 6);
            }
            android.animation.PropertyValuesHolder e9 = e(typedArray, k11, 5, 6, "");
            if (e9 != null) {
                valueAnimator.setValues(e9);
            }
        }
        valueAnimator.setDuration(k9);
        valueAnimator.setStartDelay(k10);
        valueAnimator.setRepeatCount(L.k.k(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(L.k.k(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            r(valueAnimator, typedArray2, k11, f9, xmlPullParser);
        }
    }

    private static void r(android.animation.ValueAnimator valueAnimator, android.content.res.TypedArray typedArray, int i9, float f9, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        android.animation.ObjectAnimator objectAnimator = (android.animation.ObjectAnimator) valueAnimator;
        java.lang.String m9 = L.k.m(typedArray, xmlPullParser, "pathData", 1);
        if (m9 == null) {
            objectAnimator.setPropertyName(L.k.m(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        java.lang.String m10 = L.k.m(typedArray, xmlPullParser, "propertyXName", 2);
        java.lang.String m11 = L.k.m(typedArray, xmlPullParser, "propertyYName", 3);
        if (i9 != 2) {
        }
        if (m10 != null || m11 != null) {
            s(M.d.e(m9), objectAnimator, f9 * 0.5f, m10, m11);
            return;
        }
        throw new android.view.InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    private static void s(android.graphics.Path path, android.animation.ObjectAnimator objectAnimator, float f9, java.lang.String str, java.lang.String str2) {
        android.graphics.PathMeasure pathMeasure = new android.graphics.PathMeasure(path, false);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        float f10 = 0.0f;
        arrayList.add(java.lang.Float.valueOf(0.0f));
        float f11 = 0.0f;
        do {
            f11 += pathMeasure.getLength();
            arrayList.add(java.lang.Float.valueOf(f11));
        } while (pathMeasure.nextContour());
        android.graphics.PathMeasure pathMeasure2 = new android.graphics.PathMeasure(path, false);
        int min = java.lang.Math.min(100, ((int) (f11 / f9)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f12 = f11 / (min - 1);
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i9 >= min) {
                break;
            }
            pathMeasure2.getPosTan(f10 - ((java.lang.Float) arrayList.get(i10)).floatValue(), fArr3, null);
            fArr[i9] = fArr3[0];
            fArr2[i9] = fArr3[1];
            f10 += f12;
            int i11 = i10 + 1;
            if (i11 < arrayList.size() && f10 > ((java.lang.Float) arrayList.get(i11)).floatValue()) {
                pathMeasure2.nextContour();
                i10 = i11;
            }
            i9++;
        }
        android.animation.PropertyValuesHolder ofFloat = str != null ? android.animation.PropertyValuesHolder.ofFloat(str, fArr) : null;
        android.animation.PropertyValuesHolder ofFloat2 = str2 != null ? android.animation.PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (ofFloat == null) {
            objectAnimator.setValues(ofFloat2);
        } else if (ofFloat2 == null) {
            objectAnimator.setValues(ofFloat);
        } else {
            objectAnimator.setValues(ofFloat, ofFloat2);
        }
    }
}
