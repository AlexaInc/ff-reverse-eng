package com.facebook;

import G7.G;
import R1.A;
import R1.B;
import R1.D;
import R1.E;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.FF.voiceengine.BuildConfig;
import com.facebook.GraphRequest;
import com.facebook.g;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import n2.C2204E;
import n2.C2207H;
import n2.C2213N;
import n2.W;
import n2.X;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GraphRequest {

    /* renamed from: n, reason: collision with root package name */
    public static final c f11045n = new c(null);

    /* renamed from: o, reason: collision with root package name */
    public static final String f11046o = GraphRequest.class.getSimpleName();

    /* renamed from: p, reason: collision with root package name */
    private static final String f11047p;

    /* renamed from: q, reason: collision with root package name */
    private static String f11048q;

    /* renamed from: r, reason: collision with root package name */
    private static final Pattern f11049r;

    /* renamed from: s, reason: collision with root package name */
    private static volatile String f11050s;

    /* renamed from: a, reason: collision with root package name */
    private AccessToken f11051a;

    /* renamed from: b, reason: collision with root package name */
    private String f11052b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f11053c;

    /* renamed from: d, reason: collision with root package name */
    private String f11054d;

    /* renamed from: e, reason: collision with root package name */
    private String f11055e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11056f;

    /* renamed from: g, reason: collision with root package name */
    private Bundle f11057g;

    /* renamed from: h, reason: collision with root package name */
    private Object f11058h;

    /* renamed from: i, reason: collision with root package name */
    private String f11059i;

    /* renamed from: j, reason: collision with root package name */
    private b f11060j;

    /* renamed from: k, reason: collision with root package name */
    private A f11061k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f11062l;

    /* renamed from: m, reason: collision with root package name */
    private String f11063m;

    @Metadata
    public static final class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {

        /* renamed from: a, reason: collision with root package name */
        private final String f11065a;

        /* renamed from: b, reason: collision with root package name */
        private final Parcelable f11066b;

        /* renamed from: c, reason: collision with root package name */
        public static final b f11064c = new b(null);

        @NotNull
        public static final Parcelable.Creator<ParcelableResourceWithMimeType<?>> CREATOR = new a();

        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "source");
                return new ParcelableResourceWithMimeType(parcel, (DefaultConstructorMarker) null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType[] newArray(int i5) {
                return new ParcelableResourceWithMimeType[i5];
            }
        }

        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ ParcelableResourceWithMimeType(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        public final String i() {
            return this.f11065a;
        }

        public final Parcelable l() {
            return this.f11066b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.f11065a);
            parcel.writeParcelable(this.f11066b, i5);
        }

        public ParcelableResourceWithMimeType(Parcelable parcelable, String str) {
            this.f11065a = str;
            this.f11066b = parcelable;
        }

        private ParcelableResourceWithMimeType(Parcel parcel) {
            this.f11065a = parcel.readString();
            this.f11066b = parcel.readParcelable(com.facebook.e.l().getClassLoader());
        }
    }

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final GraphRequest f11067a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f11068b;

        public a(GraphRequest graphRequest, Object obj) {
            Intrinsics.checkNotNullParameter(graphRequest, "request");
            this.f11067a = graphRequest;
            this.f11068b = obj;
        }

        public final GraphRequest a() {
            return this.f11067a;
        }

        public final Object b() {
            return this.f11068b;
        }
    }

    public interface b {
        void a(h hVar);
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String C(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            if ((obj instanceof Boolean) || (obj instanceof Number)) {
                return obj.toString();
            }
            if (!(obj instanceof Date)) {
                throw new IllegalArgumentException("Unsupported parameter type.");
            }
            String format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void D(org.json.JSONObject r10, java.lang.String r11, com.facebook.GraphRequest.e r12) {
            /*
                r9 = this;
                boolean r0 = r9.u(r11)
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L23
                r7 = 6
                r8 = 0
                java.lang.String r4 = ":"
                r5 = 0
                r6 = 0
                r3 = r11
                int r11 = kotlin.text.StringsKt.Z(r3, r4, r5, r6, r7, r8)
                java.lang.String r4 = "?"
                int r0 = kotlin.text.StringsKt.Z(r3, r4, r5, r6, r7, r8)
                r3 = 3
                if (r11 <= r3) goto L23
                r3 = -1
                if (r0 == r3) goto L21
                if (r11 >= r0) goto L23
            L21:
                r11 = 1
                goto L24
            L23:
                r11 = 0
            L24:
                java.util.Iterator r0 = r10.keys()
            L28:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L4f
                java.lang.Object r3 = r0.next()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r4 = r10.opt(r3)
                if (r11 == 0) goto L44
                java.lang.String r5 = "image"
                boolean r5 = kotlin.text.StringsKt.y(r3, r5, r1)
                if (r5 == 0) goto L44
                r5 = 1
                goto L45
            L44:
                r5 = 0
            L45:
                kotlin.jvm.internal.Intrinsics.c(r3)
                kotlin.jvm.internal.Intrinsics.c(r4)
                r9.E(r3, r4, r12, r5)
                goto L28
            L4f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.c.D(org.json.JSONObject, java.lang.String, com.facebook.GraphRequest$e):void");
        }

        private final void E(String str, Object obj, e eVar, boolean z5) {
            Class<?> cls = obj.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                Intrinsics.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                if (z5) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        G g5 = G.a;
                        String format = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                        Object opt = jSONObject.opt(next);
                        Intrinsics.checkNotNullExpressionValue(opt, "opt(...)");
                        E(format, opt, eVar, z5);
                    }
                    return;
                }
                if (jSONObject.has("id")) {
                    String optString = jSONObject.optString("id");
                    Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                    E(str, optString, eVar, z5);
                    return;
                } else if (jSONObject.has("url")) {
                    String optString2 = jSONObject.optString("url");
                    Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                    E(str, optString2, eVar, z5);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        String jSONObject2 = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
                        E(str, jSONObject2, eVar, z5);
                        return;
                    }
                    return;
                }
            }
            if (JSONArray.class.isAssignableFrom(cls)) {
                Intrinsics.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    G g6 = G.a;
                    String format2 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i5)}, 2));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(locale, format, *args)");
                    Object opt2 = jSONArray.opt(i5);
                    Intrinsics.checkNotNullExpressionValue(opt2, "opt(...)");
                    E(format2, opt2, eVar, z5);
                }
                return;
            }
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                eVar.a(str, obj.toString());
                return;
            }
            if (Date.class.isAssignableFrom(cls)) {
                Intrinsics.d(obj, "null cannot be cast to non-null type java.util.Date");
                String format3 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
                eVar.a(str, format3);
                return;
            }
            W.k0(GraphRequest.f11046o, "The type of property " + str + " in the graph object is unknown. It won't be sent in the request.");
        }

        private final void F(com.facebook.g gVar, C2207H c2207h, int i5, URL url, OutputStream outputStream, boolean z5) {
            f fVar = new f(outputStream, c2207h, z5);
            if (i5 != 1) {
                String p5 = p(gVar);
                if (p5.length() == 0) {
                    throw new R1.j("App ID was not specified at the request or Settings.");
                }
                fVar.a("batch_app_id", p5);
                HashMap hashMap = new HashMap();
                K(fVar, gVar, hashMap);
                if (c2207h != null) {
                    c2207h.b("  Attachments:\n");
                }
                I(hashMap, fVar);
                return;
            }
            GraphRequest graphRequest = gVar.get(0);
            HashMap hashMap2 = new HashMap();
            for (String str : graphRequest.u().keySet()) {
                Object obj = graphRequest.u().get(str);
                if (v(obj)) {
                    Intrinsics.c(str);
                    hashMap2.put(str, new a(graphRequest, obj));
                }
            }
            if (c2207h != null) {
                c2207h.b("  Parameters:\n");
            }
            J(graphRequest.u(), fVar, graphRequest);
            if (c2207h != null) {
                c2207h.b("  Attachments:\n");
            }
            I(hashMap2, fVar);
            JSONObject q5 = graphRequest.q();
            if (q5 != null) {
                String path = url.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                D(q5, path, fVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void H(ArrayList arrayList, com.facebook.g gVar) {
            Intrinsics.checkNotNullParameter(arrayList, "$callbacks");
            Intrinsics.checkNotNullParameter(gVar, "$requests");
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                Pair pair = (Pair) obj;
                b bVar = (b) pair.first;
                Object obj2 = pair.second;
                Intrinsics.checkNotNullExpressionValue(obj2, "second");
                bVar.a((h) obj2);
            }
            Iterator it = gVar.n().iterator();
            while (it.hasNext()) {
                ((g.a) it.next()).a(gVar);
            }
        }

        private final void I(Map map, f fVar) {
            for (Map.Entry entry : map.entrySet()) {
                if (GraphRequest.f11045n.v(((a) entry.getValue()).b())) {
                    fVar.j((String) entry.getKey(), ((a) entry.getValue()).b(), ((a) entry.getValue()).a());
                }
            }
        }

        private final void J(Bundle bundle, f fVar, GraphRequest graphRequest) {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (w(obj)) {
                    Intrinsics.c(str);
                    fVar.j(str, obj, graphRequest);
                }
            }
        }

        private final void K(f fVar, Collection collection, Map map) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((GraphRequest) it.next()).C(jSONArray, map);
            }
            fVar.l("batch", jSONArray, collection);
        }

        private final void M(HttpURLConnection httpURLConnection, boolean z5) {
            if (!z5) {
                httpURLConnection.setRequestProperty("Content-Type", q());
            } else {
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            }
        }

        private final HttpURLConnection g(URL url) {
            URLConnection openConnection = url.openConnection();
            Intrinsics.d(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestProperty("User-Agent", r());
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        private final String p(com.facebook.g gVar) {
            String l5 = gVar.l();
            if (l5 != null && !gVar.isEmpty()) {
                return l5;
            }
            Iterator<E> it = gVar.iterator();
            while (it.hasNext()) {
                AccessToken m5 = ((GraphRequest) it.next()).m();
                if (m5 != null) {
                    return m5.O();
                }
            }
            String str = GraphRequest.f11048q;
            return (str == null || str.length() <= 0) ? com.facebook.e.m() : str;
        }

        private final String q() {
            G g5 = G.a;
            String format = String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{GraphRequest.f11047p}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            return format;
        }

        private final String r() {
            if (GraphRequest.f11050s == null) {
                G g5 = G.a;
                String format = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "16.2.0"}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                GraphRequest.f11050s = format;
                String a5 = C2204E.a();
                if (!W.d0(a5)) {
                    String format2 = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{GraphRequest.f11050s, a5}, 2));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(locale, format, *args)");
                    GraphRequest.f11050s = format2;
                }
            }
            return GraphRequest.f11050s;
        }

        private final boolean s(com.facebook.g gVar) {
            for (g.a aVar : gVar.n()) {
            }
            Iterator<E> it = gVar.iterator();
            while (it.hasNext()) {
                ((GraphRequest) it.next()).o();
            }
            return false;
        }

        private final boolean t(com.facebook.g gVar) {
            Iterator<E> it = gVar.iterator();
            while (it.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it.next();
                Iterator<String> it2 = graphRequest.u().keySet().iterator();
                while (it2.hasNext()) {
                    if (v(graphRequest.u().get(it2.next()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        private final boolean u(String str) {
            Matcher matcher = GraphRequest.f11049r.matcher(str);
            if (matcher.matches()) {
                str = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(str, "group(...)");
            }
            return StringsKt.J(str, "me/", false, 2, (Object) null) || StringsKt.J(str, "/me/", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean v(Object obj) {
            return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof ParcelableResourceWithMimeType);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean w(Object obj) {
            return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(d dVar, h hVar) {
            Intrinsics.checkNotNullParameter(hVar, "response");
            if (dVar != null) {
                dVar.a(hVar.c(), hVar);
            }
        }

        public final GraphRequest A(AccessToken accessToken, String str, JSONObject jSONObject, b bVar) {
            GraphRequest graphRequest = new GraphRequest(accessToken, str, null, A.f2202b, bVar, null, 32, null);
            graphRequest.F(jSONObject);
            return graphRequest;
        }

        public final GraphRequest B(AccessToken accessToken, String str, Bundle bundle, b bVar) {
            return new GraphRequest(accessToken, str, bundle, A.f2202b, bVar, null, 32, null);
        }

        public final void G(final com.facebook.g gVar, List list) {
            Intrinsics.checkNotNullParameter(gVar, "requests");
            Intrinsics.checkNotNullParameter(list, "responses");
            int size = gVar.size();
            final ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < size; i5++) {
                GraphRequest graphRequest = gVar.get(i5);
                if (graphRequest.o() != null) {
                    arrayList.add(new Pair(graphRequest.o(), list.get(i5)));
                }
            }
            if (arrayList.size() > 0) {
                Runnable runnable = new Runnable() { // from class: R1.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        GraphRequest.c.H(arrayList, gVar);
                    }
                };
                Handler m5 = gVar.m();
                if (m5 != null) {
                    m5.post(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:22:? A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void L(com.facebook.g r12, java.net.HttpURLConnection r13) {
            /*
                Method dump skipped, instructions count: 256
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.c.L(com.facebook.g, java.net.HttpURLConnection):void");
        }

        public final HttpURLConnection N(com.facebook.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "requests");
            O(gVar);
            try {
                HttpURLConnection httpURLConnection = null;
                try {
                    httpURLConnection = g(gVar.size() == 1 ? new URL(gVar.get(0).x()) : new URL(C2213N.h()));
                    L(gVar, httpURLConnection);
                    return httpURLConnection;
                } catch (IOException e5) {
                    W.q(httpURLConnection);
                    throw new R1.j("could not construct request body", e5);
                } catch (JSONException e6) {
                    W.q(httpURLConnection);
                    throw new R1.j("could not construct request body", e6);
                }
            } catch (MalformedURLException e7) {
                throw new R1.j("could not construct URL for request", e7);
            }
        }

        public final void O(com.facebook.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "requests");
            Iterator<E> it = gVar.iterator();
            while (it.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it.next();
                if (A.f2201a == graphRequest.t() && W.d0(graphRequest.u().getString("fields"))) {
                    C2207H.a aVar = C2207H.f22397e;
                    B b5 = B.f2211f;
                    String r5 = graphRequest.r();
                    if (r5 == null) {
                        r5 = "";
                    }
                    aVar.a(b5, 5, "Request", "GET requests for /" + r5 + " should contain an explicit \"fields\" parameter.");
                }
            }
        }

        public final h h(GraphRequest graphRequest) {
            Intrinsics.checkNotNullParameter(graphRequest, "request");
            List k5 = k(graphRequest);
            if (k5.size() == 1) {
                return (h) k5.get(0);
            }
            throw new R1.j("invalid state: expected a single response");
        }

        public final List i(com.facebook.g gVar) {
            Exception exc;
            HttpURLConnection httpURLConnection;
            List list;
            Intrinsics.checkNotNullParameter(gVar, "requests");
            X.l(gVar, "requests");
            HttpURLConnection httpURLConnection2 = null;
            try {
                httpURLConnection = N(gVar);
                exc = null;
            } catch (Exception e5) {
                exc = e5;
                httpURLConnection = null;
            } catch (Throwable th) {
                th = th;
                W.q(httpURLConnection2);
                throw th;
            }
            try {
                if (httpURLConnection != null) {
                    list = o(httpURLConnection, gVar);
                } else {
                    List a5 = h.f11160i.a(gVar.q(), null, new R1.j(exc));
                    G(gVar, a5);
                    list = a5;
                }
                W.q(httpURLConnection);
                return list;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                W.q(httpURLConnection2);
                throw th;
            }
        }

        public final List j(Collection collection) {
            Intrinsics.checkNotNullParameter(collection, "requests");
            return i(new com.facebook.g(collection));
        }

        public final List k(GraphRequest... graphRequestArr) {
            Intrinsics.checkNotNullParameter(graphRequestArr, "requests");
            return j(kotlin.collections.j.S(graphRequestArr));
        }

        public final com.facebook.f l(com.facebook.g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "requests");
            X.l(gVar, "requests");
            com.facebook.f fVar = new com.facebook.f(gVar);
            fVar.executeOnExecutor(com.facebook.e.t(), new Void[0]);
            return fVar;
        }

        public final com.facebook.f m(Collection collection) {
            Intrinsics.checkNotNullParameter(collection, "requests");
            return l(new com.facebook.g(collection));
        }

        public final com.facebook.f n(GraphRequest... graphRequestArr) {
            Intrinsics.checkNotNullParameter(graphRequestArr, "requests");
            return m(kotlin.collections.j.S(graphRequestArr));
        }

        public final List o(HttpURLConnection httpURLConnection, com.facebook.g gVar) {
            Intrinsics.checkNotNullParameter(httpURLConnection, "connection");
            Intrinsics.checkNotNullParameter(gVar, "requests");
            List f5 = h.f11160i.f(httpURLConnection, gVar);
            W.q(httpURLConnection);
            int size = gVar.size();
            if (size == f5.size()) {
                G(gVar, f5);
                com.facebook.d.f11096f.e().h();
                return f5;
            }
            G g5 = G.a;
            String format = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(f5.size()), Integer.valueOf(size)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            throw new R1.j(format);
        }

        public final GraphRequest x(AccessToken accessToken, String str, b bVar) {
            return new GraphRequest(accessToken, str, null, null, bVar, null, 32, null);
        }

        public final GraphRequest y(AccessToken accessToken, final d dVar) {
            return new GraphRequest(accessToken, "me", null, null, new b() { // from class: R1.y
                @Override // com.facebook.GraphRequest.b
                public final void a(com.facebook.h hVar) {
                    GraphRequest.c.z(GraphRequest.d.this, hVar);
                }
            }, null, 32, null);
        }

        private c() {
        }
    }

    public interface d {
        void a(JSONObject jSONObject, h hVar);
    }

    private interface e {
        void a(String str, String str2);
    }

    private static final class f implements e {

        /* renamed from: a, reason: collision with root package name */
        private final OutputStream f11069a;

        /* renamed from: b, reason: collision with root package name */
        private final C2207H f11070b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f11071c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f11072d;

        public f(OutputStream outputStream, C2207H c2207h, boolean z5) {
            Intrinsics.checkNotNullParameter(outputStream, "outputStream");
            this.f11069a = outputStream;
            this.f11070b = c2207h;
            this.f11071c = true;
            this.f11072d = z5;
        }

        private final RuntimeException b() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        @Override // com.facebook.GraphRequest.e
        public void a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(str2, "value");
            f(str, null, null);
            i("%s", str2);
            k();
            C2207H c2207h = this.f11070b;
            if (c2207h != null) {
                c2207h.d("    " + str, str2);
            }
        }

        public final void c(String str, Object... objArr) {
            Intrinsics.checkNotNullParameter(str, "format");
            Intrinsics.checkNotNullParameter(objArr, "args");
            if (this.f11072d) {
                OutputStream outputStream = this.f11069a;
                G g5 = G.a;
                Locale locale = Locale.US;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                String encode = URLEncoder.encode(format, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(encode, "encode(...)");
                byte[] bytes = encode.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.f11071c) {
                OutputStream outputStream2 = this.f11069a;
                Charset charset = Charsets.UTF_8;
                byte[] bytes2 = "--".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes2);
                OutputStream outputStream3 = this.f11069a;
                byte[] bytes3 = GraphRequest.f11047p.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes3, "this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes3);
                OutputStream outputStream4 = this.f11069a;
                byte[] bytes4 = "\r\n".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes4, "this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes4);
                this.f11071c = false;
            }
            OutputStream outputStream5 = this.f11069a;
            G g6 = G.a;
            Object[] copyOf2 = Arrays.copyOf(objArr, objArr.length);
            String format2 = String.format(str, Arrays.copyOf(copyOf2, copyOf2.length));
            Intrinsics.checkNotNullExpressionValue(format2, "format(format, *args)");
            byte[] bytes5 = format2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes5, "this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes5);
        }

        public final void d(String str, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            f(str, str, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.f11069a);
            i("", new Object[0]);
            k();
            C2207H c2207h = this.f11070b;
            if (c2207h != null) {
                c2207h.d("    " + str, "<Image>");
            }
        }

        public final void e(String str, byte[] bArr) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(bArr, "bytes");
            f(str, str, "content/unknown");
            this.f11069a.write(bArr);
            i("", new Object[0]);
            k();
            C2207H c2207h = this.f11070b;
            if (c2207h != null) {
                G g5 = G.a;
                String format = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                c2207h.d("    " + str, format);
            }
        }

        public final void f(String str, String str2, String str3) {
            if (this.f11072d) {
                OutputStream outputStream = this.f11069a;
                G g5 = G.a;
                String format = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                byte[] bytes = format.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            c("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                c("; filename=\"%s\"", str2);
            }
            i("", new Object[0]);
            if (str3 != null) {
                i("%s: %s", "Content-Type", str3);
            }
            i("", new Object[0]);
        }

        public final void g(String str, Uri uri, String str2) {
            int p5;
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(uri, "contentUri");
            if (str2 == null) {
                str2 = "content/unknown";
            }
            f(str, str, str2);
            if (this.f11069a instanceof D) {
                ((D) this.f11069a).b(W.z(uri));
                p5 = 0;
            } else {
                p5 = W.p(com.facebook.e.l().getContentResolver().openInputStream(uri), this.f11069a);
            }
            i("", new Object[0]);
            k();
            C2207H c2207h = this.f11070b;
            if (c2207h != null) {
                G g5 = G.a;
                String format = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(p5)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                c2207h.d("    " + str, format);
            }
        }

        public final void h(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) {
            int p5;
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(parcelFileDescriptor, "descriptor");
            if (str2 == null) {
                str2 = "content/unknown";
            }
            f(str, str, str2);
            OutputStream outputStream = this.f11069a;
            if (outputStream instanceof D) {
                ((D) outputStream).b(parcelFileDescriptor.getStatSize());
                p5 = 0;
            } else {
                p5 = W.p(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.f11069a);
            }
            i("", new Object[0]);
            k();
            C2207H c2207h = this.f11070b;
            if (c2207h != null) {
                G g5 = G.a;
                String format = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(p5)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                c2207h.d("    " + str, format);
            }
        }

        public final void i(String str, Object... objArr) {
            Intrinsics.checkNotNullParameter(str, "format");
            Intrinsics.checkNotNullParameter(objArr, "args");
            c(str, Arrays.copyOf(objArr, objArr.length));
            if (this.f11072d) {
                return;
            }
            c("\r\n", new Object[0]);
        }

        public final void j(String str, Object obj, GraphRequest graphRequest) {
            Intrinsics.checkNotNullParameter(str, "key");
            Closeable closeable = this.f11069a;
            if (closeable instanceof E) {
                Intrinsics.d(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
                ((E) closeable).a(graphRequest);
            }
            c cVar = GraphRequest.f11045n;
            if (cVar.w(obj)) {
                a(str, cVar.C(obj));
                return;
            }
            if (obj instanceof Bitmap) {
                d(str, (Bitmap) obj);
                return;
            }
            if (obj instanceof byte[]) {
                e(str, (byte[]) obj);
                return;
            }
            if (obj instanceof Uri) {
                g(str, (Uri) obj, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                h(str, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof ParcelableResourceWithMimeType)) {
                throw b();
            }
            ParcelableResourceWithMimeType parcelableResourceWithMimeType = (ParcelableResourceWithMimeType) obj;
            Parcelable l5 = parcelableResourceWithMimeType.l();
            String i5 = parcelableResourceWithMimeType.i();
            if (l5 instanceof ParcelFileDescriptor) {
                h(str, (ParcelFileDescriptor) l5, i5);
            } else {
                if (!(l5 instanceof Uri)) {
                    throw b();
                }
                g(str, (Uri) l5, i5);
            }
        }

        public final void k() {
            if (!this.f11072d) {
                i("--%s", GraphRequest.f11047p);
                return;
            }
            OutputStream outputStream = this.f11069a;
            byte[] bytes = "&".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        public final void l(String str, JSONArray jSONArray, Collection collection) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(jSONArray, "requestJsonArray");
            Intrinsics.checkNotNullParameter(collection, "requests");
            Closeable closeable = this.f11069a;
            if (!(closeable instanceof E)) {
                String jSONArray2 = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(jSONArray2, "toString(...)");
                a(str, jSONArray2);
                return;
            }
            Intrinsics.d(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
            E e5 = (E) closeable;
            f(str, null, null);
            c("[", new Object[0]);
            Iterator it = collection.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                int i6 = i5 + 1;
                GraphRequest graphRequest = (GraphRequest) it.next();
                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                e5.a(graphRequest);
                if (i5 > 0) {
                    c(",%s", jSONObject.toString());
                } else {
                    c("%s", jSONObject.toString());
                }
                i5 = i6;
            }
            c("]", new Object[0]);
            C2207H c2207h = this.f11070b;
            if (c2207h != null) {
                String jSONArray3 = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(jSONArray3, "toString(...)");
                c2207h.d("    " + str, jSONArray3);
            }
        }
    }

    public static final class g implements e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f11073a;

        g(ArrayList arrayList) {
            this.f11073a = arrayList;
        }

        @Override // com.facebook.GraphRequest.e
        public void a(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(str2, "value");
            ArrayList arrayList = this.f11073a;
            G g5 = G.a;
            String format = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(str2, "UTF-8")}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            arrayList.add(format);
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int nextInt = secureRandom.nextInt(11) + 30;
        for (int i5 = 0; i5 < nextInt; i5++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        f11047p = sb2;
        f11049r = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public GraphRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    private final boolean A() {
        if (Intrinsics.a(com.facebook.e.x(), "instagram.com")) {
            return !z();
        }
        return true;
    }

    public static final GraphRequest B(AccessToken accessToken, d dVar) {
        return f11045n.y(accessToken, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(JSONArray jSONArray, Map map) {
        JSONObject jSONObject = new JSONObject();
        String str = this.f11054d;
        if (str != null) {
            jSONObject.put("name", str);
            jSONObject.put("omit_response_on_success", this.f11056f);
        }
        String str2 = this.f11055e;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        String v5 = v();
        jSONObject.put("relative_url", v5);
        jSONObject.put("method", this.f11061k);
        AccessToken accessToken = this.f11051a;
        if (accessToken != null) {
            C2207H.f22397e.d(accessToken.z());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f11057g.keySet().iterator();
        while (it.hasNext()) {
            Object obj = this.f11057g.get(it.next());
            if (f11045n.v(obj)) {
                G g5 = G.a;
                String format = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map.size())}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                arrayList.add(format);
                map.put(format, new a(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", TextUtils.join(",", arrayList));
        }
        JSONObject jSONObject2 = this.f11053c;
        if (jSONObject2 != null) {
            ArrayList arrayList2 = new ArrayList();
            f11045n.D(jSONObject2, v5, new g(arrayList2));
            jSONObject.put("body", TextUtils.join("&", arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    private final boolean J() {
        String n5 = n();
        boolean P5 = n5 != null ? StringsKt.P(n5, "|", false, 2, (Object) null) : false;
        if (n5 == null || !StringsKt.J(n5, "IG", false, 2, (Object) null) || P5 || !z()) {
            return (A() || P5) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(b bVar, h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "response");
        JSONObject c5 = hVar.c();
        JSONObject optJSONObject = c5 != null ? c5.optJSONObject("__debug__") : null;
        JSONArray optJSONArray = optJSONObject != null ? optJSONObject.optJSONArray("messages") : null;
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i5);
                String optString = optJSONObject2 != null ? optJSONObject2.optString("message") : null;
                String optString2 = optJSONObject2 != null ? optJSONObject2.optString("type") : null;
                String optString3 = optJSONObject2 != null ? optJSONObject2.optString("link") : null;
                if (optString != null && optString2 != null) {
                    B b5 = B.f2213h;
                    if (Intrinsics.a(optString2, "warning")) {
                        b5 = B.f2212g;
                    }
                    if (!W.d0(optString3)) {
                        optString = optString + " Link: " + optString3;
                    }
                    C2207H.a aVar = C2207H.f22397e;
                    String str = f11046o;
                    Intrinsics.checkNotNullExpressionValue(str, "TAG");
                    aVar.b(b5, str, optString);
                }
            }
        }
        if (bVar != null) {
            bVar.a(hVar);
        }
    }

    private final void i() {
        Bundle bundle = this.f11057g;
        if (J()) {
            bundle.putString("access_token", p());
        } else {
            String n5 = n();
            if (n5 != null) {
                bundle.putString("access_token", n5);
            }
        }
        if (!bundle.containsKey("access_token") && W.d0(com.facebook.e.r())) {
            Log.w(f11046o, "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        if (com.facebook.e.H(B.f2213h)) {
            bundle.putString(BuildConfig.BUILD_TYPE, "info");
        } else if (com.facebook.e.H(B.f2212g)) {
            bundle.putString(BuildConfig.BUILD_TYPE, "warning");
        }
    }

    private final String j(String str, boolean z5) {
        if (!z5 && this.f11061k == A.f2202b) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f11057g.keySet()) {
            Object obj = this.f11057g.get(str2);
            if (obj == null) {
                obj = "";
            }
            c cVar = f11045n;
            if (cVar.w(obj)) {
                buildUpon.appendQueryParameter(str2, cVar.C(obj).toString());
            } else if (this.f11061k != A.f2201a) {
                G g5 = G.a;
                String format = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                throw new IllegalArgumentException(format);
            }
        }
        String builder = buildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(builder, "toString(...)");
        return builder;
    }

    private final String n() {
        AccessToken accessToken = this.f11051a;
        if (accessToken != null) {
            if (!this.f11057g.containsKey("access_token")) {
                String z5 = accessToken.z();
                C2207H.f22397e.d(z5);
                return z5;
            }
        } else if (!this.f11057g.containsKey("access_token")) {
            return p();
        }
        return this.f11057g.getString("access_token");
    }

    private final String p() {
        String m5 = com.facebook.e.m();
        String r5 = com.facebook.e.r();
        if (m5.length() <= 0 || r5.length() <= 0) {
            W.k0(f11046o, "Warning: Request without access token missing application ID or client token.");
            return null;
        }
        return m5 + "|" + r5;
    }

    private final String s() {
        if (f11049r.matcher(this.f11052b).matches()) {
            return this.f11052b;
        }
        G g5 = G.a;
        String format = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f11059i, this.f11052b}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    private final String y(String str) {
        if (!A()) {
            str = C2213N.f();
        }
        G g5 = G.a;
        String format = String.format("%s/%s", Arrays.copyOf(new Object[]{str, s()}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    private final boolean z() {
        if (this.f11052b == null) {
            return false;
        }
        String m5 = com.facebook.e.m();
        StringBuilder sb = new StringBuilder();
        sb.append("^/?");
        sb.append(m5);
        sb.append("/?.*");
        return this.f11062l || Pattern.matches(sb.toString(), this.f11052b) || Pattern.matches("^/?app/?.*", this.f11052b);
    }

    public final void D(final b bVar) {
        if (com.facebook.e.H(B.f2213h) || com.facebook.e.H(B.f2212g)) {
            this.f11060j = new b() { // from class: R1.x
                @Override // com.facebook.GraphRequest.b
                public final void a(com.facebook.h hVar) {
                    GraphRequest.b(GraphRequest.b.this, hVar);
                }
            };
        } else {
            this.f11060j = bVar;
        }
    }

    public final void E(boolean z5) {
        this.f11062l = z5;
    }

    public final void F(JSONObject jSONObject) {
        this.f11053c = jSONObject;
    }

    public final void G(A a5) {
        if (this.f11063m != null && a5 != A.f2201a) {
            throw new R1.j("Can't change HTTP method on request with overridden URL.");
        }
        if (a5 == null) {
            a5 = A.f2201a;
        }
        this.f11061k = a5;
    }

    public final void H(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.f11057g = bundle;
    }

    public final void I(Object obj) {
        this.f11058h = obj;
    }

    public final h k() {
        return f11045n.h(this);
    }

    public final com.facebook.f l() {
        return f11045n.n(this);
    }

    public final AccessToken m() {
        return this.f11051a;
    }

    public final b o() {
        return this.f11060j;
    }

    public final JSONObject q() {
        return this.f11053c;
    }

    public final String r() {
        return this.f11052b;
    }

    public final A t() {
        return this.f11061k;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{Request: ");
        sb.append(" accessToken: ");
        Object obj = this.f11051a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.f11052b);
        sb.append(", graphObject: ");
        sb.append(this.f11053c);
        sb.append(", httpMethod: ");
        sb.append(this.f11061k);
        sb.append(", parameters: ");
        sb.append(this.f11057g);
        sb.append("}");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final Bundle u() {
        return this.f11057g;
    }

    public final String v() {
        if (this.f11063m != null) {
            throw new R1.j("Can't override URL for a batch request");
        }
        String y5 = y(C2213N.h());
        i();
        Uri parse = Uri.parse(j(y5, true));
        G g5 = G.a;
        String format = String.format("%s?%s", Arrays.copyOf(new Object[]{parse.getPath(), parse.getQuery()}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public final Object w() {
        return this.f11058h;
    }

    public final String x() {
        String str = this.f11063m;
        if (str != null) {
            return String.valueOf(str);
        }
        String str2 = this.f11052b;
        String y5 = y((this.f11061k == A.f2202b && str2 != null && StringsKt.x(str2, "/videos", false, 2, (Object) null)) ? C2213N.j() : C2213N.i(com.facebook.e.x()));
        i();
        return j(y5, false);
    }

    public /* synthetic */ GraphRequest(AccessToken accessToken, String str, Bundle bundle, A a5, b bVar, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : accessToken, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? null : bundle, (i5 & 8) != 0 ? null : a5, (i5 & 16) != 0 ? null : bVar, (i5 & 32) != 0 ? null : str2);
    }

    public GraphRequest(AccessToken accessToken, String str, Bundle bundle, A a5, b bVar, String str2) {
        this.f11056f = true;
        this.f11051a = accessToken;
        this.f11052b = str;
        this.f11059i = str2;
        D(bVar);
        G(a5);
        if (bundle != null) {
            this.f11057g = new Bundle(bundle);
        } else {
            this.f11057g = new Bundle();
        }
        if (this.f11059i == null) {
            this.f11059i = com.facebook.e.w();
        }
    }
}
