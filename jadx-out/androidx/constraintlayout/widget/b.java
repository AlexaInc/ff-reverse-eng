package androidx.constraintlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    java.lang.String f8523a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.constraintlayout.widget.b.EnumC0154b f8524b;

    /* renamed from: c, reason: collision with root package name */
    private int f8525c;

    /* renamed from: d, reason: collision with root package name */
    private float f8526d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.String f8527e;

    /* renamed from: f, reason: collision with root package name */
    boolean f8528f;

    /* renamed from: g, reason: collision with root package name */
    private int f8529g;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8530a;

        static {
            int[] iArr = new int[androidx.constraintlayout.widget.b.EnumC0154b.values().length];
            f8530a = iArr;
            try {
                iArr[androidx.constraintlayout.widget.b.EnumC0154b.COLOR_TYPE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f8530a[androidx.constraintlayout.widget.b.EnumC0154b.COLOR_DRAWABLE_TYPE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f8530a[androidx.constraintlayout.widget.b.EnumC0154b.INT_TYPE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f8530a[androidx.constraintlayout.widget.b.EnumC0154b.FLOAT_TYPE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f8530a[androidx.constraintlayout.widget.b.EnumC0154b.STRING_TYPE.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f8530a[androidx.constraintlayout.widget.b.EnumC0154b.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f8530a[androidx.constraintlayout.widget.b.EnumC0154b.DIMENSION_TYPE.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public enum EnumC0154b {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE
    }

    public b(java.lang.String str, androidx.constraintlayout.widget.b.EnumC0154b enumC0154b, java.lang.Object obj) {
        this.f8523a = str;
        this.f8524b = enumC0154b;
        d(obj);
    }

    public static java.util.HashMap a(java.util.HashMap hashMap, android.view.View view) {
        java.util.HashMap hashMap2 = new java.util.HashMap();
        java.lang.Class<?> cls = view.getClass();
        for (java.lang.String str : hashMap.keySet()) {
            androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) hashMap.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    hashMap2.put(str, new androidx.constraintlayout.widget.b(bVar, java.lang.Integer.valueOf(((android.graphics.drawable.ColorDrawable) view.getBackground()).getColor())));
                } else {
                    hashMap2.put(str, new androidx.constraintlayout.widget.b(bVar, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (java.lang.IllegalAccessException e9) {
                e9.printStackTrace();
            } catch (java.lang.NoSuchMethodException e10) {
                e10.printStackTrace();
            } catch (java.lang.reflect.InvocationTargetException e11) {
                e11.printStackTrace();
            }
        }
        return hashMap2;
    }

    public static void b(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser, java.util.HashMap hashMap) {
        androidx.constraintlayout.widget.b.EnumC0154b enumC0154b;
        java.lang.Object string;
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(android.util.Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.i.f8750O2);
        int indexCount = obtainStyledAttributes.getIndexCount();
        java.lang.String str = null;
        java.lang.Object obj = null;
        androidx.constraintlayout.widget.b.EnumC0154b enumC0154b2 = null;
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = obtainStyledAttributes.getIndex(i9);
            if (index == androidx.constraintlayout.widget.i.f8756P2) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = java.lang.Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == androidx.constraintlayout.widget.i.f8762Q2) {
                obj = java.lang.Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                enumC0154b2 = androidx.constraintlayout.widget.b.EnumC0154b.BOOLEAN_TYPE;
            } else {
                if (index == androidx.constraintlayout.widget.i.f8774S2) {
                    enumC0154b = androidx.constraintlayout.widget.b.EnumC0154b.COLOR_TYPE;
                    string = java.lang.Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else if (index == androidx.constraintlayout.widget.i.f8768R2) {
                    enumC0154b = androidx.constraintlayout.widget.b.EnumC0154b.COLOR_DRAWABLE_TYPE;
                    string = java.lang.Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else if (index == androidx.constraintlayout.widget.i.f8798W2) {
                    enumC0154b = androidx.constraintlayout.widget.b.EnumC0154b.DIMENSION_TYPE;
                    string = java.lang.Float.valueOf(android.util.TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == androidx.constraintlayout.widget.i.f8780T2) {
                    enumC0154b = androidx.constraintlayout.widget.b.EnumC0154b.DIMENSION_TYPE;
                    string = java.lang.Float.valueOf(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == androidx.constraintlayout.widget.i.f8786U2) {
                    enumC0154b = androidx.constraintlayout.widget.b.EnumC0154b.FLOAT_TYPE;
                    string = java.lang.Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == androidx.constraintlayout.widget.i.f8792V2) {
                    enumC0154b = androidx.constraintlayout.widget.b.EnumC0154b.INT_TYPE;
                    string = java.lang.Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                } else if (index == androidx.constraintlayout.widget.i.f8804X2) {
                    enumC0154b = androidx.constraintlayout.widget.b.EnumC0154b.STRING_TYPE;
                    string = obtainStyledAttributes.getString(index);
                }
                java.lang.Object obj2 = string;
                enumC0154b2 = enumC0154b;
                obj = obj2;
            }
        }
        if (str != null && obj != null) {
            hashMap.put(str, new androidx.constraintlayout.widget.b(str, enumC0154b2, obj));
        }
        obtainStyledAttributes.recycle();
    }

    public static void c(android.view.View view, java.util.HashMap hashMap) {
        java.lang.Class<?> cls = view.getClass();
        for (java.lang.String str : hashMap.keySet()) {
            androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) hashMap.get(str);
            java.lang.String str2 = "set" + str;
            try {
                int i9 = androidx.constraintlayout.widget.b.a.f8530a[bVar.f8524b.ordinal()];
                java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
                java.lang.Class<?> cls3 = java.lang.Float.TYPE;
                switch (i9) {
                    case 1:
                        cls.getMethod(str2, cls2).invoke(view, java.lang.Integer.valueOf(bVar.f8529g));
                        break;
                    case 2:
                        java.lang.reflect.Method method = cls.getMethod(str2, android.graphics.drawable.Drawable.class);
                        android.graphics.drawable.ColorDrawable colorDrawable = new android.graphics.drawable.ColorDrawable();
                        colorDrawable.setColor(bVar.f8529g);
                        method.invoke(view, colorDrawable);
                        break;
                    case 3:
                        cls.getMethod(str2, cls2).invoke(view, java.lang.Integer.valueOf(bVar.f8525c));
                        break;
                    case 4:
                        cls.getMethod(str2, cls3).invoke(view, java.lang.Float.valueOf(bVar.f8526d));
                        break;
                    case 5:
                        cls.getMethod(str2, java.lang.CharSequence.class).invoke(view, bVar.f8527e);
                        break;
                    case 6:
                        cls.getMethod(str2, java.lang.Boolean.TYPE).invoke(view, java.lang.Boolean.valueOf(bVar.f8528f));
                        break;
                    case 7:
                        cls.getMethod(str2, cls3).invoke(view, java.lang.Float.valueOf(bVar.f8526d));
                        break;
                }
            } catch (java.lang.IllegalAccessException e9) {
                android.util.Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e9.printStackTrace();
            } catch (java.lang.NoSuchMethodException e10) {
                android.util.Log.e("TransitionLayout", e10.getMessage());
                android.util.Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(str2);
                android.util.Log.e("TransitionLayout", sb.toString());
            } catch (java.lang.reflect.InvocationTargetException e11) {
                android.util.Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e11.printStackTrace();
            }
        }
    }

    public void d(java.lang.Object obj) {
        switch (androidx.constraintlayout.widget.b.a.f8530a[this.f8524b.ordinal()]) {
            case 1:
            case 2:
                this.f8529g = ((java.lang.Integer) obj).intValue();
                break;
            case 3:
                this.f8525c = ((java.lang.Integer) obj).intValue();
                break;
            case 4:
                this.f8526d = ((java.lang.Float) obj).floatValue();
                break;
            case 5:
                this.f8527e = (java.lang.String) obj;
                break;
            case 6:
                this.f8528f = ((java.lang.Boolean) obj).booleanValue();
                break;
            case 7:
                this.f8526d = ((java.lang.Float) obj).floatValue();
                break;
        }
    }

    public b(androidx.constraintlayout.widget.b bVar, java.lang.Object obj) {
        this.f8523a = bVar.f8523a;
        this.f8524b = bVar.f8524b;
        d(obj);
    }
}
