package L;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import com.appff.haptic.base.Utils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {

    static class a {
        static int a(TypedArray typedArray, int i5) {
            return typedArray.getType(i5);
        }
    }

    public interface b {
    }

    public static final class c implements b {

        /* renamed from: a, reason: collision with root package name */
        private final d[] f1202a;

        public c(d[] dVarArr) {
            this.f1202a = dVarArr;
        }

        public d[] a() {
            return this.f1202a;
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final String f1203a;

        /* renamed from: b, reason: collision with root package name */
        private final int f1204b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f1205c;

        /* renamed from: d, reason: collision with root package name */
        private final String f1206d;

        /* renamed from: e, reason: collision with root package name */
        private final int f1207e;

        /* renamed from: f, reason: collision with root package name */
        private final int f1208f;

        public d(String str, int i5, boolean z5, String str2, int i6, int i7) {
            this.f1203a = str;
            this.f1204b = i5;
            this.f1205c = z5;
            this.f1206d = str2;
            this.f1207e = i6;
            this.f1208f = i7;
        }

        public String a() {
            return this.f1203a;
        }

        public int b() {
            return this.f1208f;
        }

        public int c() {
            return this.f1207e;
        }

        public String d() {
            return this.f1206d;
        }

        public int e() {
            return this.f1204b;
        }

        public boolean f() {
            return this.f1205c;
        }
    }

    /* renamed from: L.e$e, reason: collision with other inner class name */
    public static final class C0031e implements b {

        /* renamed from: a, reason: collision with root package name */
        private final S.j f1209a;

        /* renamed from: b, reason: collision with root package name */
        private final S.j f1210b;

        /* renamed from: c, reason: collision with root package name */
        private final int f1211c;

        /* renamed from: d, reason: collision with root package name */
        private final int f1212d;

        /* renamed from: e, reason: collision with root package name */
        private final String f1213e;

        public C0031e(S.j jVar, S.j jVar2, int i5, int i6, String str) {
            this.f1209a = jVar;
            this.f1210b = jVar2;
            this.f1212d = i5;
            this.f1211c = i6;
            this.f1213e = str;
        }

        public S.j a() {
            return this.f1210b;
        }

        public int b() {
            return this.f1212d;
        }

        public S.j c() {
            return this.f1209a;
        }

        public String d() {
            return this.f1213e;
        }

        public int e() {
            return this.f1211c;
        }
    }

    private static int a(TypedArray typedArray, int i5) {
        return a.a(typedArray, i5);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i5) {
        if (i5 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i5);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(obtainTypedArray, 0) == 1) {
                for (int i6 = 0; i6 < obtainTypedArray.length(); i6++) {
                    int resourceId = obtainTypedArray.getResourceId(i6, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i5)));
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), J.d.f1044h);
        String string = obtainAttributes.getString(J.d.f1045i);
        String string2 = obtainAttributes.getString(J.d.f1050n);
        String string3 = obtainAttributes.getString(J.d.f1051o);
        String string4 = obtainAttributes.getString(J.d.f1047k);
        int resourceId = obtainAttributes.getResourceId(J.d.f1046j, 0);
        int integer = obtainAttributes.getInteger(J.d.f1048l, 1);
        int integer2 = obtainAttributes.getInteger(J.d.f1049m, 500);
        String string5 = obtainAttributes.getString(J.d.f1052p);
        obtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            List c5 = c(resources, resourceId);
            return new C0031e(new S.j(string, string2, string3, c5), string4 != null ? new S.j(string, string2, string4, c5) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) {
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), J.d.f1053q);
        int i5 = obtainAttributes.getInt(obtainAttributes.hasValue(J.d.f1062z) ? J.d.f1062z : J.d.f1055s, Utils.HE_DEFAULT_RELATIVE_TIME);
        boolean z5 = 1 == obtainAttributes.getInt(obtainAttributes.hasValue(J.d.f1060x) ? J.d.f1060x : J.d.f1056t, 0);
        int i6 = obtainAttributes.hasValue(J.d.f1020A) ? J.d.f1020A : J.d.f1057u;
        String string = obtainAttributes.getString(obtainAttributes.hasValue(J.d.f1061y) ? J.d.f1061y : J.d.f1058v);
        int i7 = obtainAttributes.getInt(i6, 0);
        int i8 = obtainAttributes.hasValue(J.d.f1059w) ? J.d.f1059w : J.d.f1054r;
        int resourceId = obtainAttributes.getResourceId(i8, 0);
        String string2 = obtainAttributes.getString(i8);
        obtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i5, z5, string, i7, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) {
        int i5 = 1;
        while (i5 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i5++;
            } else if (next == 3) {
                i5--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
