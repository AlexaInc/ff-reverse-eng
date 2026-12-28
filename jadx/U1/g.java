package U1;

import R1.B;
import U1.g;
import com.FF.voiceengine.FFVoiceConst;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.collections.L;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import n2.C2207H;
import n2.W;
import org.json.JSONArray;
import org.json.JSONObject;
import s7.u;
import s7.w;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f2747a = new g();

    /* renamed from: b, reason: collision with root package name */
    private static final HashSet f2748b = L.f(new Integer[]{200, 202});

    /* renamed from: c, reason: collision with root package name */
    private static final HashSet f2749c = L.f(new Integer[]{503, 504, 429});

    /* renamed from: d, reason: collision with root package name */
    public static a f2750d;

    /* renamed from: e, reason: collision with root package name */
    public static List f2751e;

    /* renamed from: f, reason: collision with root package name */
    private static int f2752f;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f2753a;

        /* renamed from: b, reason: collision with root package name */
        private final String f2754b;

        /* renamed from: c, reason: collision with root package name */
        private final String f2755c;

        public a(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "datasetID");
            Intrinsics.checkNotNullParameter(str2, "cloudBridgeURL");
            Intrinsics.checkNotNullParameter(str3, "accessKey");
            this.f2753a = str;
            this.f2754b = str2;
            this.f2755c = str3;
        }

        public final String a() {
            return this.f2755c;
        }

        public final String b() {
            return this.f2754b;
        }

        public final String c() {
            return this.f2753a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f2753a, aVar.f2753a) && Intrinsics.a(this.f2754b, aVar.f2754b) && Intrinsics.a(this.f2755c, aVar.f2755c);
        }

        public int hashCode() {
            return (((this.f2753a.hashCode() * 31) + this.f2754b.hashCode()) * 31) + this.f2755c.hashCode();
        }

        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.f2753a + ", cloudBridgeURL=" + this.f2754b + ", accessKey=" + this.f2755c + ")";
        }
    }

    static final class b extends G7.n implements Function2 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f2756b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list) {
            super(2);
            this.f2756b = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(Integer num, List list) {
            Intrinsics.checkNotNullParameter(list, "$processedEvents");
            if (CollectionsKt.F(g.f2748b, num)) {
                return;
            }
            g.f2747a.g(num, list, 5);
        }

        public final void c(String str, final Integer num) {
            final List list = this.f2756b;
            W.E0(new Runnable() { // from class: U1.h
                @Override // java.lang.Runnable
                public final void run() {
                    g.b.e(num, list);
                }
            });
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((String) obj, (Integer) obj2);
            return Unit.a;
        }
    }

    private g() {
    }

    public static final void d(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "datasetID");
        Intrinsics.checkNotNullParameter(str2, "url");
        Intrinsics.checkNotNullParameter(str3, "accessKey");
        C2207H.f22397e.c(B.f2210e, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, str2, str3);
        g gVar = f2747a;
        gVar.i(new a(str, str2, str3));
        gVar.j(new ArrayList());
    }

    private final List k(GraphRequest graphRequest) {
        JSONObject q5 = graphRequest.q();
        if (q5 == null) {
            return null;
        }
        Map v5 = F.v(W.n(q5));
        Object w5 = graphRequest.w();
        Intrinsics.d(w5, "null cannot be cast to non-null type kotlin.Any");
        v5.put("custom_events", w5);
        StringBuilder sb = new StringBuilder();
        for (String str : v5.keySet()) {
            sb.append(str);
            sb.append(" : ");
            sb.append(v5.get(str));
            sb.append(System.getProperty("line.separator"));
        }
        C2207H.f22397e.c(B.f2210e, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb);
        return e.f2722a.e(v5);
    }

    public static final void l(final GraphRequest graphRequest) {
        Intrinsics.checkNotNullParameter(graphRequest, "request");
        W.E0(new Runnable() { // from class: U1.f
            @Override // java.lang.Runnable
            public final void run() {
                g.m(GraphRequest.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(GraphRequest graphRequest) {
        Intrinsics.checkNotNullParameter(graphRequest, "$request");
        String r5 = graphRequest.r();
        List split$default = r5 != null ? StringsKt.split$default(r5, new String[]{"/"}, false, 0, 6, (Object) null) : null;
        if (split$default == null || split$default.size() != 2) {
            C2207H.f22397e.c(B.f2211f, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", graphRequest);
            return;
        }
        try {
            g gVar = f2747a;
            String str = gVar.e().b() + "/capi/" + gVar.e().c() + "/events";
            List k5 = gVar.k(graphRequest);
            if (k5 == null) {
                return;
            }
            gVar.c(k5);
            int min = Math.min(gVar.f().size(), 10);
            List g02 = CollectionsKt.g0(gVar.f(), new IntRange(0, min - 1));
            gVar.f().subList(0, min).clear();
            JSONArray jSONArray = new JSONArray((Collection) g02);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("data", jSONArray);
            linkedHashMap.put("accessKey", gVar.e().a());
            JSONObject jSONObject = new JSONObject(linkedHashMap);
            C2207H.a aVar = C2207H.f22397e;
            B b5 = B.f2210e;
            String jSONObject2 = jSONObject.toString(2);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            aVar.c(b5, "CAPITransformerWebRequests", "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str, graphRequest, jSONObject2);
            gVar.h(str, "POST", jSONObject.toString(), F.f(u.a("Content-Type", "application/json")), 60000, new b(g02));
        } catch (w e5) {
            C2207H.f22397e.c(B.f2211f, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e5);
        }
    }

    public final void c(List list) {
        if (list != null) {
            f().addAll(list);
        }
        int max = Math.max(0, f().size() + FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_UNKNOWN);
        if (max > 0) {
            List G5 = CollectionsKt.G(f(), max);
            Intrinsics.d(G5, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
            j(kotlin.jvm.internal.a.a(G5));
        }
    }

    public final a e() {
        a aVar = f2750d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.q("credentials");
        return null;
    }

    public final List f() {
        List list = f2751e;
        if (list != null) {
            return list;
        }
        Intrinsics.q("transformedEvents");
        return null;
    }

    public final void g(Integer num, List list, int i5) {
        Intrinsics.checkNotNullParameter(list, "processedEvents");
        if (CollectionsKt.F(f2749c, num)) {
            if (f2752f >= i5) {
                f().clear();
                f2752f = 0;
            } else {
                f().addAll(0, list);
                f2752f++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a2 A[Catch: IOException -> 0x0046, UnknownHostException -> 0x0049, TRY_LEAVE, TryCatch #4 {UnknownHostException -> 0x0049, IOException -> 0x0046, blocks: (B:3:0x0011, B:5:0x0026, B:7:0x002c, B:8:0x0030, B:10:0x0036, B:12:0x004c, B:14:0x0058, B:18:0x0068, B:20:0x00a2, B:27:0x00be, B:35:0x00c4, B:36:0x00c7, B:38:0x00c8, B:40:0x00eb), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb A[Catch: IOException -> 0x0046, UnknownHostException -> 0x0049, TRY_LEAVE, TryCatch #4 {UnknownHostException -> 0x0049, IOException -> 0x0046, blocks: (B:3:0x0011, B:5:0x0026, B:7:0x002c, B:8:0x0030, B:10:0x0036, B:12:0x004c, B:14:0x0058, B:18:0x0068, B:20:0x00a2, B:27:0x00be, B:35:0x00c4, B:36:0x00c7, B:38:0x00c8, B:40:0x00eb), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.util.Map r11, int r12, kotlin.jvm.functions.Function2 r13) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U1.g.h(java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, kotlin.jvm.functions.Function2):void");
    }

    public final void i(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        f2750d = aVar;
    }

    public final void j(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        f2751e = list;
    }
}
