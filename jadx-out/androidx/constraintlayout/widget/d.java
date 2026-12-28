package androidx.constraintlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.constraintlayout.widget.ConstraintLayout f8547a;

    /* renamed from: b, reason: collision with root package name */
    int f8548b = -1;

    /* renamed from: c, reason: collision with root package name */
    int f8549c = -1;

    /* renamed from: d, reason: collision with root package name */
    private android.util.SparseArray f8550d = new android.util.SparseArray();

    /* renamed from: e, reason: collision with root package name */
    private android.util.SparseArray f8551e = new android.util.SparseArray();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f8552a;

        /* renamed from: b, reason: collision with root package name */
        java.util.ArrayList f8553b = new java.util.ArrayList();

        /* renamed from: c, reason: collision with root package name */
        int f8554c;

        /* renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.widget.e f8555d;

        public a(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser) {
            this.f8554c = -1;
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(android.util.Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.i.f8770R4);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == androidx.constraintlayout.widget.i.f8776S4) {
                    this.f8552a = obtainStyledAttributes.getResourceId(index, this.f8552a);
                } else if (index == androidx.constraintlayout.widget.i.f8782T4) {
                    this.f8554c = obtainStyledAttributes.getResourceId(index, this.f8554c);
                    java.lang.String resourceTypeName = context.getResources().getResourceTypeName(this.f8554c);
                    context.getResources().getResourceName(this.f8554c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
                        this.f8555d = eVar;
                        eVar.e(context, this.f8554c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(androidx.constraintlayout.widget.d.b bVar) {
            this.f8553b.add(bVar);
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        float f8556a;

        /* renamed from: b, reason: collision with root package name */
        float f8557b;

        /* renamed from: c, reason: collision with root package name */
        float f8558c;

        /* renamed from: d, reason: collision with root package name */
        float f8559d;

        /* renamed from: e, reason: collision with root package name */
        int f8560e;

        /* renamed from: f, reason: collision with root package name */
        androidx.constraintlayout.widget.e f8561f;

        public b(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser) {
            this.f8556a = Float.NaN;
            this.f8557b = Float.NaN;
            this.f8558c = Float.NaN;
            this.f8559d = Float.NaN;
            this.f8560e = -1;
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(android.util.Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.i.f8916n5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == androidx.constraintlayout.widget.i.f8923o5) {
                    this.f8560e = obtainStyledAttributes.getResourceId(index, this.f8560e);
                    java.lang.String resourceTypeName = context.getResources().getResourceTypeName(this.f8560e);
                    context.getResources().getResourceName(this.f8560e);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
                        this.f8561f = eVar;
                        eVar.e(context, this.f8560e);
                    }
                } else if (index == androidx.constraintlayout.widget.i.f8930p5) {
                    this.f8559d = obtainStyledAttributes.getDimension(index, this.f8559d);
                } else if (index == androidx.constraintlayout.widget.i.f8937q5) {
                    this.f8557b = obtainStyledAttributes.getDimension(index, this.f8557b);
                } else if (index == androidx.constraintlayout.widget.i.f8944r5) {
                    this.f8558c = obtainStyledAttributes.getDimension(index, this.f8558c);
                } else if (index == androidx.constraintlayout.widget.i.f8951s5) {
                    this.f8556a = obtainStyledAttributes.getDimension(index, this.f8556a);
                } else {
                    android.util.Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    d(android.content.Context context, androidx.constraintlayout.widget.ConstraintLayout constraintLayout, int i9) {
        this.f8547a = constraintLayout;
        a(context, i9);
    }

    private void a(android.content.Context context, int i9) {
        char c9;
        android.content.res.XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            androidx.constraintlayout.widget.d.a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    java.lang.String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c9 = 4;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c9 = 2;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c9 = 1;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c9 = 0;
                                break;
                            }
                            c9 = 65535;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c9 = 3;
                                break;
                            }
                            c9 = 65535;
                            break;
                        default:
                            c9 = 65535;
                            break;
                    }
                    if (c9 != 0 && c9 != 1) {
                        if (c9 == 2) {
                            aVar = new androidx.constraintlayout.widget.d.a(context, xml);
                            this.f8550d.put(aVar.f8552a, aVar);
                        } else if (c9 == 3) {
                            androidx.constraintlayout.widget.d.b bVar = new androidx.constraintlayout.widget.d.b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (c9 != 4) {
                            android.util.Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b(context, xml);
                        }
                    }
                }
            }
        } catch (java.io.IOException e9) {
            e9.printStackTrace();
        } catch (org.xmlpull.v1.XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    private void b(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i9 = 0; i9 < attributeCount; i9++) {
            if ("id".equals(xmlPullParser.getAttributeName(i9))) {
                java.lang.String attributeValue = xmlPullParser.getAttributeValue(i9);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = java.lang.Integer.parseInt(attributeValue.substring(1));
                    } else {
                        android.util.Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                eVar.l(context, xmlPullParser);
                this.f8551e.put(identifier, eVar);
                return;
            }
        }
    }

    public void c(androidx.constraintlayout.widget.f fVar) {
    }
}
