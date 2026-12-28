package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f5604a;

    /* renamed from: b, reason: collision with root package name */
    int f5605b = -1;

    /* renamed from: c, reason: collision with root package name */
    int f5606c = -1;

    /* renamed from: d, reason: collision with root package name */
    private SparseArray f5607d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    private SparseArray f5608e = new SparseArray();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f5609a;

        /* renamed from: b, reason: collision with root package name */
        ArrayList f5610b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        int f5611c;

        /* renamed from: d, reason: collision with root package name */
        e f5612d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f5611c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.f5827R4);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                if (index == i.f5833S4) {
                    this.f5609a = obtainStyledAttributes.getResourceId(index, this.f5609a);
                } else if (index == i.f5839T4) {
                    this.f5611c = obtainStyledAttributes.getResourceId(index, this.f5611c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5611c);
                    context.getResources().getResourceName(this.f5611c);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f5612d = eVar;
                        eVar.e(context, this.f5611c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f5610b.add(bVar);
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        float f5613a;

        /* renamed from: b, reason: collision with root package name */
        float f5614b;

        /* renamed from: c, reason: collision with root package name */
        float f5615c;

        /* renamed from: d, reason: collision with root package name */
        float f5616d;

        /* renamed from: e, reason: collision with root package name */
        int f5617e;

        /* renamed from: f, reason: collision with root package name */
        e f5618f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f5613a = Float.NaN;
            this.f5614b = Float.NaN;
            this.f5615c = Float.NaN;
            this.f5616d = Float.NaN;
            this.f5617e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.n5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                if (index == i.o5) {
                    this.f5617e = obtainStyledAttributes.getResourceId(index, this.f5617e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5617e);
                    context.getResources().getResourceName(this.f5617e);
                    if ("layout".equals(resourceTypeName)) {
                        e eVar = new e();
                        this.f5618f = eVar;
                        eVar.e(context, this.f5617e);
                    }
                } else if (index == i.p5) {
                    this.f5616d = obtainStyledAttributes.getDimension(index, this.f5616d);
                } else if (index == i.q5) {
                    this.f5614b = obtainStyledAttributes.getDimension(index, this.f5614b);
                } else if (index == i.r5) {
                    this.f5615c = obtainStyledAttributes.getDimension(index, this.f5615c);
                } else if (index == i.s5) {
                    this.f5613a = obtainStyledAttributes.getDimension(index, this.f5613a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    d(Context context, ConstraintLayout constraintLayout, int i5) {
        this.f5604a = constraintLayout;
        a(context, i5);
    }

    private void a(Context context, int i5) {
        char c5;
        XmlResourceParser xml = context.getResources().getXml(i5);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c5 = 4;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c5 = 2;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c5 = 1;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c5 = 0;
                                break;
                            }
                            c5 = 65535;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c5 = 3;
                                break;
                            }
                            c5 = 65535;
                            break;
                        default:
                            c5 = 65535;
                            break;
                    }
                    if (c5 != 0 && c5 != 1) {
                        if (c5 == 2) {
                            aVar = new a(context, xml);
                            this.f5607d.put(aVar.f5609a, aVar);
                        } else if (c5 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (c5 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        e eVar = new e();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i5 = 0; i5 < attributeCount; i5++) {
            if ("id".equals(xmlPullParser.getAttributeName(i5))) {
                String attributeValue = xmlPullParser.getAttributeValue(i5);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                eVar.l(context, xmlPullParser);
                this.f5608e.put(identifier, eVar);
                return;
            }
        }
    }

    public void c(f fVar) {
    }
}
