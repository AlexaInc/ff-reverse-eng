package b2;

import a2.k;
import android.os.Bundle;
import android.text.TextUtils;
import b2.f;
import com.facebook.GraphRequest;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import n2.C2231s;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s7.n;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f8944a = new f();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f8945b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final List f8946c = CollectionsKt.n(new String[]{"other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout"});

    /* renamed from: d, reason: collision with root package name */
    private static final List f8947d = CollectionsKt.n(new String[]{"none", "address", "health"});

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f8948a = new a("MTML_INTEGRITY_DETECT", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final a f8949b = new a("MTML_APP_EVENT_PREDICTION", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ a[] f8950c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.a f8951d;

        /* renamed from: b2.f$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0144a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f8952a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.f8948a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.f8949b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f8952a = iArr;
            }
        }

        static {
            a[] a5 = a();
            f8950c = a5;
            f8951d = y7.b.a(a5);
        }

        private a(String str, int i5) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f8948a, f8949b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f8950c.clone();
        }

        public final String b() {
            int i5 = C0144a.f8952a[ordinal()];
            if (i5 == 1) {
                return "integrity_detect";
            }
            if (i5 == 2) {
                return "app_event_pred";
            }
            throw new n();
        }

        public final String c() {
            int i5 = C0144a.f8952a[ordinal()];
            if (i5 == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i5 == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new n();
        }
    }

    public static final class b {

        /* renamed from: i, reason: collision with root package name */
        public static final a f8953i = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private String f8954a;

        /* renamed from: b, reason: collision with root package name */
        private String f8955b;

        /* renamed from: c, reason: collision with root package name */
        private String f8956c;

        /* renamed from: d, reason: collision with root package name */
        private int f8957d;

        /* renamed from: e, reason: collision with root package name */
        private float[] f8958e;

        /* renamed from: f, reason: collision with root package name */
        private File f8959f;

        /* renamed from: g, reason: collision with root package name */
        private C0554b f8960g;

        /* renamed from: h, reason: collision with root package name */
        private Runnable f8961h;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final void d(String str, int i5) {
                File[] listFiles;
                File a5 = j.a();
                if (a5 == null || (listFiles = a5.listFiles()) == null || listFiles.length == 0) {
                    return;
                }
                String str2 = str + "_" + i5;
                for (File file : listFiles) {
                    String name = file.getName();
                    Intrinsics.c(name);
                    if (StringsKt.J(name, str, false, 2, (Object) null) && !StringsKt.J(name, str2, false, 2, (Object) null)) {
                        file.delete();
                    }
                }
            }

            private final void e(String str, String str2, k.a aVar) {
                File file = new File(j.a(), str2);
                if (str == null || file.exists()) {
                    aVar.a(file);
                } else {
                    new k(str, file, aVar).execute(new String[0]);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void g(List list, File file) {
                Intrinsics.checkNotNullParameter(list, "$slaves");
                Intrinsics.checkNotNullParameter(file, "file");
                final C0554b a5 = C0554b.f8930m.a(file);
                if (a5 != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        final b bVar = (b) it.next();
                        b.f8953i.e(bVar.e(), bVar.g() + "_" + bVar.h() + "_rule", new k.a() { // from class: b2.h
                            @Override // a2.k.a
                            public final void a(File file2) {
                                f.b.a.h(f.b.this, a5, file2);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void h(b bVar, C0554b c0554b, File file) {
                Intrinsics.checkNotNullParameter(bVar, "$slave");
                Intrinsics.checkNotNullParameter(file, "file");
                bVar.i(c0554b);
                bVar.k(file);
                Runnable runnable = bVar.f8961h;
                if (runnable != null) {
                    runnable.run();
                }
            }

            public final b c(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String string = jSONObject.getString("use_case");
                    String string2 = jSONObject.getString("asset_uri");
                    String optString = jSONObject.optString("rules_uri", null);
                    int i5 = jSONObject.getInt("version_id");
                    float[] o5 = f.f8944a.o(jSONObject.getJSONArray("thresholds"));
                    Intrinsics.c(string);
                    Intrinsics.c(string2);
                    return new b(string, string2, optString, i5, o5);
                } catch (Exception unused) {
                    return null;
                }
            }

            public final void f(b bVar, final List list) {
                Intrinsics.checkNotNullParameter(bVar, "master");
                Intrinsics.checkNotNullParameter(list, "slaves");
                d(bVar.g(), bVar.h());
                e(bVar.b(), bVar.g() + "_" + bVar.h(), new k.a() { // from class: b2.g
                    @Override // a2.k.a
                    public final void a(File file) {
                        f.b.a.g(list, file);
                    }
                });
            }

            private a() {
            }
        }

        public b(String str, String str2, String str3, int i5, float[] fArr) {
            Intrinsics.checkNotNullParameter(str, "useCase");
            Intrinsics.checkNotNullParameter(str2, "assetUri");
            this.f8954a = str;
            this.f8955b = str2;
            this.f8956c = str3;
            this.f8957d = i5;
            this.f8958e = fArr;
        }

        public final String b() {
            return this.f8955b;
        }

        public final C0554b c() {
            return this.f8960g;
        }

        public final File d() {
            return this.f8959f;
        }

        public final String e() {
            return this.f8956c;
        }

        public final float[] f() {
            return this.f8958e;
        }

        public final String g() {
            return this.f8954a;
        }

        public final int h() {
            return this.f8957d;
        }

        public final void i(C0554b c0554b) {
            this.f8960g = c0554b;
        }

        public final b j(Runnable runnable) {
            this.f8961h = runnable;
            return this;
        }

        public final void k(File file) {
            this.f8959f = file;
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8962a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.f8949b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.f8948a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8962a = iArr;
        }
    }

    private f() {
    }

    private final void e(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                b c5 = b.f8953i.c(jSONObject.getJSONObject(keys.next()));
                if (c5 != null) {
                    f8945b.put(c5.g(), c5);
                }
            } catch (JSONException unused) {
                return;
            }
        }
    }

    public static final void f() {
        W.E0(new Runnable() { // from class: b2.c
            @Override // java.lang.Runnable
            public final void run() {
                f.g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d A[Catch: Exception -> 0x006c, TryCatch #0 {Exception -> 0x006c, blocks: (B:3:0x0004, B:5:0x0016, B:8:0x001d, B:9:0x0028, B:11:0x0036, B:13:0x003c, B:15:0x0064, B:19:0x0044, B:23:0x004d, B:24:0x0023), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g() {
        /*
            java.lang.String r0 = "model_request_timestamp"
            java.lang.String r1 = "models"
            android.content.Context r2 = com.facebook.e.l()     // Catch: java.lang.Exception -> L6c
            java.lang.String r3 = "com.facebook.internal.MODEL_STORE"
            r4 = 0
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r3, r4)     // Catch: java.lang.Exception -> L6c
            r3 = 0
            java.lang.String r3 = r2.getString(r1, r3)     // Catch: java.lang.Exception -> L6c
            if (r3 == 0) goto L23
            int r4 = r3.length()     // Catch: java.lang.Exception -> L6c
            if (r4 != 0) goto L1d
            goto L23
        L1d:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6c
            r4.<init>(r3)     // Catch: java.lang.Exception -> L6c
            goto L28
        L23:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6c
            r4.<init>()     // Catch: java.lang.Exception -> L6c
        L28:
            r5 = 0
            long r5 = r2.getLong(r0, r5)     // Catch: java.lang.Exception -> L6c
            n2.s$b r3 = n2.C2231s.b.f22610v     // Catch: java.lang.Exception -> L6c
            boolean r3 = n2.C2231s.g(r3)     // Catch: java.lang.Exception -> L6c
            if (r3 == 0) goto L44
            int r3 = r4.length()     // Catch: java.lang.Exception -> L6c
            if (r3 == 0) goto L44
            b2.f r3 = b2.f.f8944a     // Catch: java.lang.Exception -> L6c
            boolean r3 = r3.n(r5)     // Catch: java.lang.Exception -> L6c
            if (r3 != 0) goto L64
        L44:
            b2.f r3 = b2.f.f8944a     // Catch: java.lang.Exception -> L6c
            org.json.JSONObject r4 = r3.k()     // Catch: java.lang.Exception -> L6c
            if (r4 != 0) goto L4d
            goto L6c
        L4d:
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch: java.lang.Exception -> L6c
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Exception -> L6c
            android.content.SharedPreferences$Editor r1 = r2.putString(r1, r3)     // Catch: java.lang.Exception -> L6c
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L6c
            android.content.SharedPreferences$Editor r0 = r1.putLong(r0, r2)     // Catch: java.lang.Exception -> L6c
            r0.apply()     // Catch: java.lang.Exception -> L6c
        L64:
            b2.f r0 = b2.f.f8944a     // Catch: java.lang.Exception -> L6c
            r0.e(r4)     // Catch: java.lang.Exception -> L6c
            r0.h()     // Catch: java.lang.Exception -> L6c
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.f.g():void");
    }

    private final void h() {
        ArrayList arrayList = new ArrayList();
        String str = null;
        int i5 = 0;
        for (Map.Entry entry : f8945b.entrySet()) {
            String str2 = (String) entry.getKey();
            b bVar = (b) entry.getValue();
            if (Intrinsics.a(str2, a.f8949b.c())) {
                String b5 = bVar.b();
                int max = Math.max(i5, bVar.h());
                if (C2231s.g(C2231s.b.f22604k) && m()) {
                    arrayList.add(bVar.j(new Runnable() { // from class: b2.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.i();
                        }
                    }));
                }
                str = b5;
                i5 = max;
            }
            if (Intrinsics.a(str2, a.f8948a.c())) {
                str = bVar.b();
                i5 = Math.max(i5, bVar.h());
                if (C2231s.g(C2231s.b.f22606l)) {
                    arrayList.add(bVar.j(new Runnable() { // from class: b2.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.j();
                        }
                    }));
                }
            }
        }
        if (str == null || i5 <= 0 || arrayList.isEmpty()) {
            return;
        }
        b.f8953i.f(new b("MTML", str, null, i5, null), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i() {
        e2.e.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j() {
        Z1.a.a();
    }

    private final JSONObject k() {
        Bundle bundle = new Bundle();
        bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
        GraphRequest x5 = GraphRequest.f11045n.x(null, "app/model_asset", null);
        x5.H(bundle);
        JSONObject c5 = x5.k().c();
        if (c5 == null) {
            return null;
        }
        return p(c5);
    }

    public static final File l(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "task");
        b bVar = (b) f8945b.get(aVar.c());
        if (bVar == null) {
            return null;
        }
        return bVar.d();
    }

    private final boolean m() {
        Locale N5 = W.N();
        if (N5 == null) {
            return true;
        }
        String language = N5.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return StringsKt.P(language, "en", false, 2, (Object) null);
    }

    private final boolean n(long j5) {
        return j5 != 0 && System.currentTimeMillis() - j5 < 259200000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float[] o(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        float[] fArr = new float[jSONArray.length()];
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            try {
                String string = jSONArray.getString(i5);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                fArr[i5] = Float.parseFloat(string);
            } catch (JSONException unused) {
            }
        }
        return fArr;
    }

    private final JSONObject p(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("data");
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i5);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                if (jSONObject3.has("rules_uri")) {
                    jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                }
                jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
            }
            return jSONObject2;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public static final String[] q(a aVar, float[][] fArr, String[] strArr) {
        C0554b c5;
        Intrinsics.checkNotNullParameter(aVar, "task");
        Intrinsics.checkNotNullParameter(fArr, "denses");
        Intrinsics.checkNotNullParameter(strArr, "texts");
        b bVar = (b) f8945b.get(aVar.c());
        if (bVar != null && (c5 = bVar.c()) != null) {
            float[] f5 = bVar.f();
            int length = strArr.length;
            int length2 = fArr[0].length;
            C0553a c0553a = new C0553a(new int[]{length, length2});
            for (int i5 = 0; i5 < length; i5++) {
                System.arraycopy(fArr[i5], 0, c0553a.a(), i5 * length2, length2);
            }
            C0553a b5 = c5.b(c0553a, strArr, aVar.b());
            if (b5 != null && f5 != null && b5.a().length != 0 && f5.length != 0) {
                int i6 = c.f8962a[aVar.ordinal()];
                if (i6 == 1) {
                    return f8944a.s(b5, f5);
                }
                if (i6 == 2) {
                    return f8944a.r(b5, f5);
                }
                throw new n();
            }
        }
        return null;
    }

    private final String[] r(C0553a c0553a, float[] fArr) {
        int b5 = c0553a.b(0);
        int b6 = c0553a.b(1);
        float[] a5 = c0553a.a();
        if (b6 != fArr.length) {
            return null;
        }
        IntRange k5 = kotlin.ranges.d.k(0, b5);
        ArrayList arrayList = new ArrayList(CollectionsKt.v(k5, 10));
        E it = k5.iterator();
        while (it.hasNext()) {
            int a6 = it.a();
            int length = fArr.length;
            Object obj = "none";
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                int i7 = i6 + 1;
                if (a5[(a6 * b6) + i6] >= fArr[i5]) {
                    obj = f8947d.get(i6);
                }
                i5++;
                i6 = i7;
            }
            arrayList.add((String) obj);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private final String[] s(C0553a c0553a, float[] fArr) {
        int b5 = c0553a.b(0);
        int b6 = c0553a.b(1);
        float[] a5 = c0553a.a();
        if (b6 != fArr.length) {
            return null;
        }
        IntRange k5 = kotlin.ranges.d.k(0, b5);
        ArrayList arrayList = new ArrayList(CollectionsKt.v(k5, 10));
        E it = k5.iterator();
        while (it.hasNext()) {
            int a6 = it.a();
            int length = fArr.length;
            Object obj = "other";
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                int i7 = i6 + 1;
                if (a5[(a6 * b6) + i6] >= fArr[i5]) {
                    obj = f8946c.get(i6);
                }
                i5++;
                i6 = i7;
            }
            arrayList.add((String) obj);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
