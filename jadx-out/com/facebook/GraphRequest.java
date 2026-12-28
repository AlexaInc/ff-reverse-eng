package com.facebook;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class GraphRequest {

    /* renamed from: n, reason: collision with root package name */
    public static final com.facebook.GraphRequest.c f14128n = new com.facebook.GraphRequest.c(null);

    /* renamed from: o, reason: collision with root package name */
    public static final java.lang.String f14129o = com.facebook.GraphRequest.class.getSimpleName();

    /* renamed from: p, reason: collision with root package name */
    private static final java.lang.String f14130p;

    /* renamed from: q, reason: collision with root package name */
    private static java.lang.String f14131q;

    /* renamed from: r, reason: collision with root package name */
    private static final java.util.regex.Pattern f14132r;

    /* renamed from: s, reason: collision with root package name */
    private static volatile java.lang.String f14133s;

    /* renamed from: a, reason: collision with root package name */
    private com.facebook.AccessToken f14134a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f14135b;

    /* renamed from: c, reason: collision with root package name */
    private org.json.JSONObject f14136c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.String f14137d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.String f14138e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14139f;

    /* renamed from: g, reason: collision with root package name */
    private android.os.Bundle f14140g;

    /* renamed from: h, reason: collision with root package name */
    private java.lang.Object f14141h;

    /* renamed from: i, reason: collision with root package name */
    private java.lang.String f14142i;

    /* renamed from: j, reason: collision with root package name */
    private com.facebook.GraphRequest.b f14143j;

    /* renamed from: k, reason: collision with root package name */
    private R1.A f14144k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f14145l;

    /* renamed from: m, reason: collision with root package name */
    private java.lang.String f14146m;

    @kotlin.Metadata
    public static final class ParcelableResourceWithMimeType<RESOURCE extends android.os.Parcelable> implements android.os.Parcelable {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f14148a;

        /* renamed from: b, reason: collision with root package name */
        private final android.os.Parcelable f14149b;

        /* renamed from: c, reason: collision with root package name */
        public static final com.facebook.GraphRequest.ParcelableResourceWithMimeType.b f14147c = new com.facebook.GraphRequest.ParcelableResourceWithMimeType.b(null);

        @org.jetbrains.annotations.NotNull
        public static final android.os.Parcelable.Creator<com.facebook.GraphRequest.ParcelableResourceWithMimeType<?>> CREATOR = new com.facebook.GraphRequest.ParcelableResourceWithMimeType.a();

        public static final class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.facebook.GraphRequest.ParcelableResourceWithMimeType createFromParcel(android.os.Parcel source) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
                return new com.facebook.GraphRequest.ParcelableResourceWithMimeType(source, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.facebook.GraphRequest.ParcelableResourceWithMimeType[] newArray(int i9) {
                return new com.facebook.GraphRequest.ParcelableResourceWithMimeType[i9];
            }
        }

        public static final class b {
            public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ ParcelableResourceWithMimeType(android.os.Parcel parcel, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        public final java.lang.String i() {
            return this.f14148a;
        }

        public final android.os.Parcelable l() {
            return this.f14149b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel out, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.f14148a);
            out.writeParcelable(this.f14149b, i9);
        }

        public ParcelableResourceWithMimeType(android.os.Parcelable parcelable, java.lang.String str) {
            this.f14148a = str;
            this.f14149b = parcelable;
        }

        private ParcelableResourceWithMimeType(android.os.Parcel parcel) {
            this.f14148a = parcel.readString();
            this.f14149b = parcel.readParcelable(com.facebook.e.l().getClassLoader());
        }
    }

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final com.facebook.GraphRequest f14150a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Object f14151b;

        public a(com.facebook.GraphRequest request, java.lang.Object obj) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
            this.f14150a = request;
            this.f14151b = obj;
        }

        public final com.facebook.GraphRequest a() {
            return this.f14150a;
        }

        public final java.lang.Object b() {
            return this.f14151b;
        }
    }

    public interface b {
        void a(com.facebook.h hVar);
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final java.lang.String C(java.lang.Object obj) {
            if (obj instanceof java.lang.String) {
                return (java.lang.String) obj;
            }
            if ((obj instanceof java.lang.Boolean) || (obj instanceof java.lang.Number)) {
                return obj.toString();
            }
            if (!(obj instanceof java.util.Date)) {
                throw new java.lang.IllegalArgumentException("Unsupported parameter type.");
            }
            java.lang.String format = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", java.util.Locale.US).format((java.util.Date) obj);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(...)");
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

        private final void E(java.lang.String str, java.lang.Object obj, com.facebook.GraphRequest.e eVar, boolean z9) {
            java.lang.Class<?> cls = obj.getClass();
            if (org.json.JSONObject.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                org.json.JSONObject jSONObject = (org.json.JSONObject) obj;
                if (z9) {
                    java.util.Iterator<java.lang.String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        java.lang.String next = keys.next();
                        G7.G g9 = G7.G.f1234a;
                        java.lang.String format = java.lang.String.format("%s[%s]", java.util.Arrays.copyOf(new java.lang.Object[]{str, next}, 2));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                        java.lang.Object opt = jSONObject.opt(next);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(opt, "opt(...)");
                        E(format, opt, eVar, z9);
                    }
                    return;
                }
                if (jSONObject.has("id")) {
                    java.lang.String optString = jSONObject.optString("id");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                    E(str, optString, eVar, z9);
                    return;
                } else if (jSONObject.has("url")) {
                    java.lang.String optString2 = jSONObject.optString("url");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                    E(str, optString2, eVar, z9);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        java.lang.String jSONObject2 = jSONObject.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
                        E(str, jSONObject2, eVar, z9);
                        return;
                    }
                    return;
                }
            }
            if (org.json.JSONArray.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
                org.json.JSONArray jSONArray = (org.json.JSONArray) obj;
                int length = jSONArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    G7.G g10 = G7.G.f1234a;
                    java.lang.String format2 = java.lang.String.format(java.util.Locale.ROOT, "%s[%d]", java.util.Arrays.copyOf(new java.lang.Object[]{str, java.lang.Integer.valueOf(i9)}, 2));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format2, "format(locale, format, *args)");
                    java.lang.Object opt2 = jSONArray.opt(i9);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(opt2, "opt(...)");
                    E(format2, opt2, eVar, z9);
                }
                return;
            }
            if (java.lang.String.class.isAssignableFrom(cls) || java.lang.Number.class.isAssignableFrom(cls) || java.lang.Boolean.class.isAssignableFrom(cls)) {
                eVar.a(str, obj.toString());
                return;
            }
            if (java.util.Date.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type java.util.Date");
                java.lang.String format3 = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", java.util.Locale.US).format((java.util.Date) obj);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
                eVar.a(str, format3);
                return;
            }
            n2.W.k0(com.facebook.GraphRequest.f14129o, "The type of property " + str + " in the graph object is unknown. It won't be sent in the request.");
        }

        private final void F(com.facebook.g gVar, n2.C2981H c2981h, int i9, java.net.URL url, java.io.OutputStream outputStream, boolean z9) {
            com.facebook.GraphRequest.f fVar = new com.facebook.GraphRequest.f(outputStream, c2981h, z9);
            if (i9 != 1) {
                java.lang.String p9 = p(gVar);
                if (p9.length() == 0) {
                    throw new R1.j("App ID was not specified at the request or Settings.");
                }
                fVar.a("batch_app_id", p9);
                java.util.HashMap hashMap = new java.util.HashMap();
                K(fVar, gVar, hashMap);
                if (c2981h != null) {
                    c2981h.b("  Attachments:\n");
                }
                I(hashMap, fVar);
                return;
            }
            com.facebook.GraphRequest graphRequest = gVar.get(0);
            java.util.HashMap hashMap2 = new java.util.HashMap();
            for (java.lang.String str : graphRequest.u().keySet()) {
                java.lang.Object obj = graphRequest.u().get(str);
                if (v(obj)) {
                    kotlin.jvm.internal.Intrinsics.c(str);
                    hashMap2.put(str, new com.facebook.GraphRequest.a(graphRequest, obj));
                }
            }
            if (c2981h != null) {
                c2981h.b("  Parameters:\n");
            }
            J(graphRequest.u(), fVar, graphRequest);
            if (c2981h != null) {
                c2981h.b("  Attachments:\n");
            }
            I(hashMap2, fVar);
            org.json.JSONObject q9 = graphRequest.q();
            if (q9 != null) {
                java.lang.String path = url.getPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                D(q9, path, fVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void H(java.util.ArrayList callbacks, com.facebook.g requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callbacks, "$callbacks");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "$requests");
            int size = callbacks.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = callbacks.get(i9);
                i9++;
                android.util.Pair pair = (android.util.Pair) obj;
                com.facebook.GraphRequest.b bVar = (com.facebook.GraphRequest.b) pair.first;
                java.lang.Object second = pair.second;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(second, "second");
                bVar.a((com.facebook.h) second);
            }
            java.util.Iterator it = requests.n().iterator();
            while (it.hasNext()) {
                ((com.facebook.g.a) it.next()).a(requests);
            }
        }

        private final void I(java.util.Map map, com.facebook.GraphRequest.f fVar) {
            for (java.util.Map.Entry entry : map.entrySet()) {
                if (com.facebook.GraphRequest.f14128n.v(((com.facebook.GraphRequest.a) entry.getValue()).b())) {
                    fVar.j((java.lang.String) entry.getKey(), ((com.facebook.GraphRequest.a) entry.getValue()).b(), ((com.facebook.GraphRequest.a) entry.getValue()).a());
                }
            }
        }

        private final void J(android.os.Bundle bundle, com.facebook.GraphRequest.f fVar, com.facebook.GraphRequest graphRequest) {
            for (java.lang.String str : bundle.keySet()) {
                java.lang.Object obj = bundle.get(str);
                if (w(obj)) {
                    kotlin.jvm.internal.Intrinsics.c(str);
                    fVar.j(str, obj, graphRequest);
                }
            }
        }

        private final void K(com.facebook.GraphRequest.f fVar, java.util.Collection collection, java.util.Map map) {
            org.json.JSONArray jSONArray = new org.json.JSONArray();
            java.util.Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((com.facebook.GraphRequest) it.next()).C(jSONArray, map);
            }
            fVar.l("batch", jSONArray, collection);
        }

        private final void M(java.net.HttpURLConnection httpURLConnection, boolean z9) {
            if (!z9) {
                httpURLConnection.setRequestProperty("Content-Type", q());
            } else {
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            }
        }

        private final java.net.HttpURLConnection g(java.net.URL url) {
            java.net.URLConnection openConnection = url.openConnection();
            kotlin.jvm.internal.Intrinsics.d(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) openConnection;
            httpURLConnection.setRequestProperty("User-Agent", r());
            httpURLConnection.setRequestProperty("Accept-Language", java.util.Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        private final java.lang.String p(com.facebook.g gVar) {
            java.lang.String l9 = gVar.l();
            if (l9 != null && !gVar.isEmpty()) {
                return l9;
            }
            java.util.Iterator<E> it = gVar.iterator();
            while (it.hasNext()) {
                com.facebook.AccessToken m9 = ((com.facebook.GraphRequest) it.next()).m();
                if (m9 != null) {
                    return m9.O();
                }
            }
            java.lang.String str = com.facebook.GraphRequest.f14131q;
            return (str == null || str.length() <= 0) ? com.facebook.e.m() : str;
        }

        private final java.lang.String q() {
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format("multipart/form-data; boundary=%s", java.util.Arrays.copyOf(new java.lang.Object[]{com.facebook.GraphRequest.f14130p}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            return format;
        }

        private final java.lang.String r() {
            if (com.facebook.GraphRequest.f14133s == null) {
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format("%s.%s", java.util.Arrays.copyOf(new java.lang.Object[]{"FBAndroidSDK", "16.2.0"}, 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                com.facebook.GraphRequest.f14133s = format;
                java.lang.String a9 = n2.C2978E.a();
                if (!n2.W.d0(a9)) {
                    java.lang.String format2 = java.lang.String.format(java.util.Locale.ROOT, "%s/%s", java.util.Arrays.copyOf(new java.lang.Object[]{com.facebook.GraphRequest.f14133s, a9}, 2));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format2, "format(locale, format, *args)");
                    com.facebook.GraphRequest.f14133s = format2;
                }
            }
            return com.facebook.GraphRequest.f14133s;
        }

        private final boolean s(com.facebook.g gVar) {
            for (com.facebook.g.a aVar : gVar.n()) {
            }
            java.util.Iterator<E> it = gVar.iterator();
            while (it.hasNext()) {
                ((com.facebook.GraphRequest) it.next()).o();
            }
            return false;
        }

        private final boolean t(com.facebook.g gVar) {
            java.util.Iterator<E> it = gVar.iterator();
            while (it.hasNext()) {
                com.facebook.GraphRequest graphRequest = (com.facebook.GraphRequest) it.next();
                java.util.Iterator<java.lang.String> it2 = graphRequest.u().keySet().iterator();
                while (it2.hasNext()) {
                    if (v(graphRequest.u().get(it2.next()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        private final boolean u(java.lang.String str) {
            java.util.regex.Matcher matcher = com.facebook.GraphRequest.f14132r.matcher(str);
            if (matcher.matches()) {
                str = matcher.group(1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "group(...)");
            }
            return kotlin.text.StringsKt.J(str, "me/", false, 2, null) || kotlin.text.StringsKt.J(str, "/me/", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean v(java.lang.Object obj) {
            return (obj instanceof android.graphics.Bitmap) || (obj instanceof byte[]) || (obj instanceof android.net.Uri) || (obj instanceof android.os.ParcelFileDescriptor) || (obj instanceof com.facebook.GraphRequest.ParcelableResourceWithMimeType);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean w(java.lang.Object obj) {
            return (obj instanceof java.lang.String) || (obj instanceof java.lang.Boolean) || (obj instanceof java.lang.Number) || (obj instanceof java.util.Date);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(com.facebook.GraphRequest.d dVar, com.facebook.h response) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
            if (dVar != null) {
                dVar.a(response.c(), response);
            }
        }

        public final com.facebook.GraphRequest A(com.facebook.AccessToken accessToken, java.lang.String str, org.json.JSONObject jSONObject, com.facebook.GraphRequest.b bVar) {
            com.facebook.GraphRequest graphRequest = new com.facebook.GraphRequest(accessToken, str, null, R1.A.f3726b, bVar, null, 32, null);
            graphRequest.F(jSONObject);
            return graphRequest;
        }

        public final com.facebook.GraphRequest B(com.facebook.AccessToken accessToken, java.lang.String str, android.os.Bundle bundle, com.facebook.GraphRequest.b bVar) {
            return new com.facebook.GraphRequest(accessToken, str, bundle, R1.A.f3726b, bVar, null, 32, null);
        }

        public final void G(final com.facebook.g requests, java.util.List responses) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responses, "responses");
            int size = requests.size();
            final java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i9 = 0; i9 < size; i9++) {
                com.facebook.GraphRequest graphRequest = requests.get(i9);
                if (graphRequest.o() != null) {
                    arrayList.add(new android.util.Pair(graphRequest.o(), responses.get(i9)));
                }
            }
            if (arrayList.size() > 0) {
                java.lang.Runnable runnable = new java.lang.Runnable() { // from class: R1.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.GraphRequest.c.H(arrayList, requests);
                    }
                };
                android.os.Handler m9 = requests.m();
                if (m9 != null) {
                    m9.post(runnable);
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

        public final java.net.HttpURLConnection N(com.facebook.g requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            O(requests);
            try {
                java.net.HttpURLConnection httpURLConnection = null;
                try {
                    httpURLConnection = g(requests.size() == 1 ? new java.net.URL(requests.get(0).x()) : new java.net.URL(n2.C2987N.h()));
                    L(requests, httpURLConnection);
                    return httpURLConnection;
                } catch (java.io.IOException e9) {
                    n2.W.q(httpURLConnection);
                    throw new R1.j("could not construct request body", e9);
                } catch (org.json.JSONException e10) {
                    n2.W.q(httpURLConnection);
                    throw new R1.j("could not construct request body", e10);
                }
            } catch (java.net.MalformedURLException e11) {
                throw new R1.j("could not construct URL for request", e11);
            }
        }

        public final void O(com.facebook.g requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            java.util.Iterator<E> it = requests.iterator();
            while (it.hasNext()) {
                com.facebook.GraphRequest graphRequest = (com.facebook.GraphRequest) it.next();
                if (R1.A.f3725a == graphRequest.t() && n2.W.d0(graphRequest.u().getString("fields"))) {
                    n2.C2981H.a aVar = n2.C2981H.f29405e;
                    R1.B b9 = R1.B.f3735f;
                    java.lang.String r9 = graphRequest.r();
                    if (r9 == null) {
                        r9 = "";
                    }
                    aVar.a(b9, 5, "Request", "GET requests for /" + r9 + " should contain an explicit \"fields\" parameter.");
                }
            }
        }

        public final com.facebook.h h(com.facebook.GraphRequest request) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
            java.util.List k9 = k(request);
            if (k9.size() == 1) {
                return (com.facebook.h) k9.get(0);
            }
            throw new R1.j("invalid state: expected a single response");
        }

        public final java.util.List i(com.facebook.g requests) {
            java.lang.Exception exc;
            java.net.HttpURLConnection httpURLConnection;
            java.util.List list;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            n2.X.l(requests, "requests");
            java.net.HttpURLConnection httpURLConnection2 = null;
            try {
                httpURLConnection = N(requests);
                exc = null;
            } catch (java.lang.Exception e9) {
                exc = e9;
                httpURLConnection = null;
            } catch (java.lang.Throwable th) {
                th = th;
                n2.W.q(httpURLConnection2);
                throw th;
            }
            try {
                if (httpURLConnection != null) {
                    list = o(httpURLConnection, requests);
                } else {
                    java.util.List a9 = com.facebook.h.f14243i.a(requests.q(), null, new R1.j(exc));
                    G(requests, a9);
                    list = a9;
                }
                n2.W.q(httpURLConnection);
                return list;
            } catch (java.lang.Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                n2.W.q(httpURLConnection2);
                throw th;
            }
        }

        public final java.util.List j(java.util.Collection requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            return i(new com.facebook.g(requests));
        }

        public final java.util.List k(com.facebook.GraphRequest... requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            return j(kotlin.collections.AbstractC2701j.S(requests));
        }

        public final com.facebook.f l(com.facebook.g requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            n2.X.l(requests, "requests");
            com.facebook.f fVar = new com.facebook.f(requests);
            fVar.executeOnExecutor(com.facebook.e.t(), new java.lang.Void[0]);
            return fVar;
        }

        public final com.facebook.f m(java.util.Collection requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            return l(new com.facebook.g(requests));
        }

        public final com.facebook.f n(com.facebook.GraphRequest... requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            return m(kotlin.collections.AbstractC2701j.S(requests));
        }

        public final java.util.List o(java.net.HttpURLConnection connection, com.facebook.g requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connection, "connection");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            java.util.List f9 = com.facebook.h.f14243i.f(connection, requests);
            n2.W.q(connection);
            int size = requests.size();
            if (size == f9.size()) {
                G(requests, f9);
                com.facebook.d.f14179f.e().h();
                return f9;
            }
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format(java.util.Locale.US, "Received %d responses while expecting %d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(f9.size()), java.lang.Integer.valueOf(size)}, 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            throw new R1.j(format);
        }

        public final com.facebook.GraphRequest x(com.facebook.AccessToken accessToken, java.lang.String str, com.facebook.GraphRequest.b bVar) {
            return new com.facebook.GraphRequest(accessToken, str, null, null, bVar, null, 32, null);
        }

        public final com.facebook.GraphRequest y(com.facebook.AccessToken accessToken, final com.facebook.GraphRequest.d dVar) {
            return new com.facebook.GraphRequest(accessToken, "me", null, null, new com.facebook.GraphRequest.b() { // from class: R1.y
                @Override // com.facebook.GraphRequest.b
                public final void a(com.facebook.h hVar) {
                    com.facebook.GraphRequest.c.z(com.facebook.GraphRequest.d.this, hVar);
                }
            }, null, 32, null);
        }

        private c() {
        }
    }

    public interface d {
        void a(org.json.JSONObject jSONObject, com.facebook.h hVar);
    }

    private interface e {
        void a(java.lang.String str, java.lang.String str2);
    }

    private static final class f implements com.facebook.GraphRequest.e {

        /* renamed from: a, reason: collision with root package name */
        private final java.io.OutputStream f14152a;

        /* renamed from: b, reason: collision with root package name */
        private final n2.C2981H f14153b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f14154c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f14155d;

        public f(java.io.OutputStream outputStream, n2.C2981H c2981h, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outputStream, "outputStream");
            this.f14152a = outputStream;
            this.f14153b = c2981h;
            this.f14154c = true;
            this.f14155d = z9;
        }

        private final java.lang.RuntimeException b() {
            return new java.lang.IllegalArgumentException("value is not a supported type.");
        }

        @Override // com.facebook.GraphRequest.e
        public void a(java.lang.String key, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            f(key, null, null);
            i("%s", value);
            k();
            n2.C2981H c2981h = this.f14153b;
            if (c2981h != null) {
                c2981h.d("    " + key, value);
            }
        }

        public final void c(java.lang.String format, java.lang.Object... args) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
            if (this.f14155d) {
                java.io.OutputStream outputStream = this.f14152a;
                G7.G g9 = G7.G.f1234a;
                java.util.Locale locale = java.util.Locale.US;
                java.lang.Object[] copyOf = java.util.Arrays.copyOf(args, args.length);
                java.lang.String format2 = java.lang.String.format(locale, format, java.util.Arrays.copyOf(copyOf, copyOf.length));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format2, "format(locale, format, *args)");
                java.lang.String encode = java.net.URLEncoder.encode(format2, "UTF-8");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encode, "encode(...)");
                byte[] bytes = encode.getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.f14154c) {
                java.io.OutputStream outputStream2 = this.f14152a;
                java.nio.charset.Charset charset = kotlin.text.Charsets.UTF_8;
                byte[] bytes2 = "--".getBytes(charset);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes2);
                java.io.OutputStream outputStream3 = this.f14152a;
                byte[] bytes3 = com.facebook.GraphRequest.f14130p.getBytes(charset);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes3, "this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes3);
                java.io.OutputStream outputStream4 = this.f14152a;
                byte[] bytes4 = "\r\n".getBytes(charset);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes4, "this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes4);
                this.f14154c = false;
            }
            java.io.OutputStream outputStream5 = this.f14152a;
            G7.G g10 = G7.G.f1234a;
            java.lang.Object[] copyOf2 = java.util.Arrays.copyOf(args, args.length);
            java.lang.String format3 = java.lang.String.format(format, java.util.Arrays.copyOf(copyOf2, copyOf2.length));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format3, "format(format, *args)");
            byte[] bytes5 = format3.getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes5, "this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes5);
        }

        public final void d(java.lang.String key, android.graphics.Bitmap bitmap) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            f(key, key, "image/png");
            bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, this.f14152a);
            i("", new java.lang.Object[0]);
            k();
            n2.C2981H c2981h = this.f14153b;
            if (c2981h != null) {
                c2981h.d("    " + key, "<Image>");
            }
        }

        public final void e(java.lang.String key, byte[] bytes) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
            f(key, key, "content/unknown");
            this.f14152a.write(bytes);
            i("", new java.lang.Object[0]);
            k();
            n2.C2981H c2981h = this.f14153b;
            if (c2981h != null) {
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format(java.util.Locale.ROOT, "<Data: %d>", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(bytes.length)}, 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                c2981h.d("    " + key, format);
            }
        }

        public final void f(java.lang.String str, java.lang.String str2, java.lang.String str3) {
            if (this.f14155d) {
                java.io.OutputStream outputStream = this.f14152a;
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format("%s=", java.util.Arrays.copyOf(new java.lang.Object[]{str}, 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                byte[] bytes = format.getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            c("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                c("; filename=\"%s\"", str2);
            }
            i("", new java.lang.Object[0]);
            if (str3 != null) {
                i("%s: %s", "Content-Type", str3);
            }
            i("", new java.lang.Object[0]);
        }

        public final void g(java.lang.String key, android.net.Uri contentUri, java.lang.String str) {
            int p9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contentUri, "contentUri");
            if (str == null) {
                str = "content/unknown";
            }
            f(key, key, str);
            if (this.f14152a instanceof R1.D) {
                ((R1.D) this.f14152a).b(n2.W.z(contentUri));
                p9 = 0;
            } else {
                p9 = n2.W.p(com.facebook.e.l().getContentResolver().openInputStream(contentUri), this.f14152a);
            }
            i("", new java.lang.Object[0]);
            k();
            n2.C2981H c2981h = this.f14153b;
            if (c2981h != null) {
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format(java.util.Locale.ROOT, "<Data: %d>", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(p9)}, 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                c2981h.d("    " + key, format);
            }
        }

        public final void h(java.lang.String key, android.os.ParcelFileDescriptor descriptor, java.lang.String str) {
            int p9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            if (str == null) {
                str = "content/unknown";
            }
            f(key, key, str);
            java.io.OutputStream outputStream = this.f14152a;
            if (outputStream instanceof R1.D) {
                ((R1.D) outputStream).b(descriptor.getStatSize());
                p9 = 0;
            } else {
                p9 = n2.W.p(new android.os.ParcelFileDescriptor.AutoCloseInputStream(descriptor), this.f14152a);
            }
            i("", new java.lang.Object[0]);
            k();
            n2.C2981H c2981h = this.f14153b;
            if (c2981h != null) {
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format(java.util.Locale.ROOT, "<Data: %d>", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(p9)}, 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                c2981h.d("    " + key, format);
            }
        }

        public final void i(java.lang.String format, java.lang.Object... args) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
            c(format, java.util.Arrays.copyOf(args, args.length));
            if (this.f14155d) {
                return;
            }
            c("\r\n", new java.lang.Object[0]);
        }

        public final void j(java.lang.String key, java.lang.Object obj, com.facebook.GraphRequest graphRequest) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            java.io.Closeable closeable = this.f14152a;
            if (closeable instanceof R1.E) {
                kotlin.jvm.internal.Intrinsics.d(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
                ((R1.E) closeable).a(graphRequest);
            }
            com.facebook.GraphRequest.c cVar = com.facebook.GraphRequest.f14128n;
            if (cVar.w(obj)) {
                a(key, cVar.C(obj));
                return;
            }
            if (obj instanceof android.graphics.Bitmap) {
                d(key, (android.graphics.Bitmap) obj);
                return;
            }
            if (obj instanceof byte[]) {
                e(key, (byte[]) obj);
                return;
            }
            if (obj instanceof android.net.Uri) {
                g(key, (android.net.Uri) obj, null);
                return;
            }
            if (obj instanceof android.os.ParcelFileDescriptor) {
                h(key, (android.os.ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof com.facebook.GraphRequest.ParcelableResourceWithMimeType)) {
                throw b();
            }
            com.facebook.GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = (com.facebook.GraphRequest.ParcelableResourceWithMimeType) obj;
            android.os.Parcelable l9 = parcelableResourceWithMimeType.l();
            java.lang.String i9 = parcelableResourceWithMimeType.i();
            if (l9 instanceof android.os.ParcelFileDescriptor) {
                h(key, (android.os.ParcelFileDescriptor) l9, i9);
            } else {
                if (!(l9 instanceof android.net.Uri)) {
                    throw b();
                }
                g(key, (android.net.Uri) l9, i9);
            }
        }

        public final void k() {
            if (!this.f14155d) {
                i("--%s", com.facebook.GraphRequest.f14130p);
                return;
            }
            java.io.OutputStream outputStream = this.f14152a;
            byte[] bytes = "&".getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        public final void l(java.lang.String key, org.json.JSONArray requestJsonArray, java.util.Collection requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requestJsonArray, "requestJsonArray");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            java.io.Closeable closeable = this.f14152a;
            if (!(closeable instanceof R1.E)) {
                java.lang.String jSONArray = requestJsonArray.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONArray, "toString(...)");
                a(key, jSONArray);
                return;
            }
            kotlin.jvm.internal.Intrinsics.d(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
            R1.E e9 = (R1.E) closeable;
            f(key, null, null);
            c("[", new java.lang.Object[0]);
            java.util.Iterator it = requests.iterator();
            int i9 = 0;
            while (it.hasNext()) {
                int i10 = i9 + 1;
                com.facebook.GraphRequest graphRequest = (com.facebook.GraphRequest) it.next();
                org.json.JSONObject jSONObject = requestJsonArray.getJSONObject(i9);
                e9.a(graphRequest);
                if (i9 > 0) {
                    c(",%s", jSONObject.toString());
                } else {
                    c("%s", jSONObject.toString());
                }
                i9 = i10;
            }
            c("]", new java.lang.Object[0]);
            n2.C2981H c2981h = this.f14153b;
            if (c2981h != null) {
                java.lang.String jSONArray2 = requestJsonArray.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONArray2, "toString(...)");
                c2981h.d("    " + key, jSONArray2);
            }
        }
    }

    public static final class g implements com.facebook.GraphRequest.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.ArrayList f14156a;

        g(java.util.ArrayList arrayList) {
            this.f14156a = arrayList;
        }

        @Override // com.facebook.GraphRequest.e
        public void a(java.lang.String key, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            java.util.ArrayList arrayList = this.f14156a;
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format(java.util.Locale.US, "%s=%s", java.util.Arrays.copyOf(new java.lang.Object[]{key, java.net.URLEncoder.encode(value, "UTF-8")}, 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
            arrayList.add(format);
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.security.SecureRandom secureRandom = new java.security.SecureRandom();
        int nextInt = secureRandom.nextInt(11) + 30;
        for (int i9 = 0; i9 < nextInt; i9++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        f14130p = sb2;
        f14132r = java.util.regex.Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public GraphRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    private final boolean A() {
        if (kotlin.jvm.internal.Intrinsics.a(com.facebook.e.x(), "instagram.com")) {
            return !z();
        }
        return true;
    }

    public static final com.facebook.GraphRequest B(com.facebook.AccessToken accessToken, com.facebook.GraphRequest.d dVar) {
        return f14128n.y(accessToken, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(org.json.JSONArray jSONArray, java.util.Map map) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        java.lang.String str = this.f14137d;
        if (str != null) {
            jSONObject.put("name", str);
            jSONObject.put("omit_response_on_success", this.f14139f);
        }
        java.lang.String str2 = this.f14138e;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        java.lang.String v9 = v();
        jSONObject.put("relative_url", v9);
        jSONObject.put("method", this.f14144k);
        com.facebook.AccessToken accessToken = this.f14134a;
        if (accessToken != null) {
            n2.C2981H.f29405e.d(accessToken.z());
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<java.lang.String> it = this.f14140g.keySet().iterator();
        while (it.hasNext()) {
            java.lang.Object obj = this.f14140g.get(it.next());
            if (f14128n.v(obj)) {
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format(java.util.Locale.ROOT, "%s%d", java.util.Arrays.copyOf(new java.lang.Object[]{"file", java.lang.Integer.valueOf(map.size())}, 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                arrayList.add(format);
                map.put(format, new com.facebook.GraphRequest.a(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", android.text.TextUtils.join(",", arrayList));
        }
        org.json.JSONObject jSONObject2 = this.f14136c;
        if (jSONObject2 != null) {
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            f14128n.D(jSONObject2, v9, new com.facebook.GraphRequest.g(arrayList2));
            jSONObject.put("body", android.text.TextUtils.join("&", arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    private final boolean J() {
        java.lang.String n9 = n();
        boolean P8 = n9 != null ? kotlin.text.StringsKt.P(n9, "|", false, 2, null) : false;
        if (n9 == null || !kotlin.text.StringsKt.J(n9, "IG", false, 2, null) || P8 || !z()) {
            return (A() || P8) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(com.facebook.GraphRequest.b bVar, com.facebook.h response) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
        org.json.JSONObject c9 = response.c();
        org.json.JSONObject optJSONObject = c9 != null ? c9.optJSONObject("__debug__") : null;
        org.json.JSONArray optJSONArray = optJSONObject != null ? optJSONObject.optJSONArray("messages") : null;
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                org.json.JSONObject optJSONObject2 = optJSONArray.optJSONObject(i9);
                java.lang.String optString = optJSONObject2 != null ? optJSONObject2.optString("message") : null;
                java.lang.String optString2 = optJSONObject2 != null ? optJSONObject2.optString("type") : null;
                java.lang.String optString3 = optJSONObject2 != null ? optJSONObject2.optString("link") : null;
                if (optString != null && optString2 != null) {
                    R1.B b9 = R1.B.f3737h;
                    if (kotlin.jvm.internal.Intrinsics.a(optString2, "warning")) {
                        b9 = R1.B.f3736g;
                    }
                    if (!n2.W.d0(optString3)) {
                        optString = optString + " Link: " + optString3;
                    }
                    n2.C2981H.a aVar = n2.C2981H.f29405e;
                    java.lang.String TAG = f14129o;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    aVar.b(b9, TAG, optString);
                }
            }
        }
        if (bVar != null) {
            bVar.a(response);
        }
    }

    private final void i() {
        android.os.Bundle bundle = this.f14140g;
        if (J()) {
            bundle.putString("access_token", p());
        } else {
            java.lang.String n9 = n();
            if (n9 != null) {
                bundle.putString("access_token", n9);
            }
        }
        if (!bundle.containsKey("access_token") && n2.W.d0(com.facebook.e.r())) {
            android.util.Log.w(f14129o, "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        if (com.facebook.e.H(R1.B.f3737h)) {
            bundle.putString(com.FF.voiceengine.BuildConfig.BUILD_TYPE, "info");
        } else if (com.facebook.e.H(R1.B.f3736g)) {
            bundle.putString(com.FF.voiceengine.BuildConfig.BUILD_TYPE, "warning");
        }
    }

    private final java.lang.String j(java.lang.String str, boolean z9) {
        if (!z9 && this.f14144k == R1.A.f3726b) {
            return str;
        }
        android.net.Uri.Builder buildUpon = android.net.Uri.parse(str).buildUpon();
        for (java.lang.String str2 : this.f14140g.keySet()) {
            java.lang.Object obj = this.f14140g.get(str2);
            if (obj == null) {
                obj = "";
            }
            com.facebook.GraphRequest.c cVar = f14128n;
            if (cVar.w(obj)) {
                buildUpon.appendQueryParameter(str2, cVar.C(obj).toString());
            } else if (this.f14144k != R1.A.f3725a) {
                G7.G g9 = G7.G.f1234a;
                java.lang.String format = java.lang.String.format(java.util.Locale.US, "Unsupported parameter type for GET request: %s", java.util.Arrays.copyOf(new java.lang.Object[]{obj.getClass().getSimpleName()}, 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
                throw new java.lang.IllegalArgumentException(format);
            }
        }
        java.lang.String builder = buildUpon.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(builder, "toString(...)");
        return builder;
    }

    private final java.lang.String n() {
        com.facebook.AccessToken accessToken = this.f14134a;
        if (accessToken != null) {
            if (!this.f14140g.containsKey("access_token")) {
                java.lang.String z9 = accessToken.z();
                n2.C2981H.f29405e.d(z9);
                return z9;
            }
        } else if (!this.f14140g.containsKey("access_token")) {
            return p();
        }
        return this.f14140g.getString("access_token");
    }

    private final java.lang.String p() {
        java.lang.String m9 = com.facebook.e.m();
        java.lang.String r9 = com.facebook.e.r();
        if (m9.length() <= 0 || r9.length() <= 0) {
            n2.W.k0(f14129o, "Warning: Request without access token missing application ID or client token.");
            return null;
        }
        return m9 + "|" + r9;
    }

    private final java.lang.String s() {
        if (f14132r.matcher(this.f14135b).matches()) {
            return this.f14135b;
        }
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("%s/%s", java.util.Arrays.copyOf(new java.lang.Object[]{this.f14142i, this.f14135b}, 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    private final java.lang.String y(java.lang.String str) {
        if (!A()) {
            str = n2.C2987N.f();
        }
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("%s/%s", java.util.Arrays.copyOf(new java.lang.Object[]{str, s()}, 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    private final boolean z() {
        if (this.f14135b == null) {
            return false;
        }
        java.lang.String m9 = com.facebook.e.m();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("^/?");
        sb.append(m9);
        sb.append("/?.*");
        return this.f14145l || java.util.regex.Pattern.matches(sb.toString(), this.f14135b) || java.util.regex.Pattern.matches("^/?app/?.*", this.f14135b);
    }

    public final void D(final com.facebook.GraphRequest.b bVar) {
        if (com.facebook.e.H(R1.B.f3737h) || com.facebook.e.H(R1.B.f3736g)) {
            this.f14143j = new com.facebook.GraphRequest.b() { // from class: R1.x
                @Override // com.facebook.GraphRequest.b
                public final void a(com.facebook.h hVar) {
                    com.facebook.GraphRequest.b(com.facebook.GraphRequest.b.this, hVar);
                }
            };
        } else {
            this.f14143j = bVar;
        }
    }

    public final void E(boolean z9) {
        this.f14145l = z9;
    }

    public final void F(org.json.JSONObject jSONObject) {
        this.f14136c = jSONObject;
    }

    public final void G(R1.A a9) {
        if (this.f14146m != null && a9 != R1.A.f3725a) {
            throw new R1.j("Can't change HTTP method on request with overridden URL.");
        }
        if (a9 == null) {
            a9 = R1.A.f3725a;
        }
        this.f14144k = a9;
    }

    public final void H(android.os.Bundle bundle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.f14140g = bundle;
    }

    public final void I(java.lang.Object obj) {
        this.f14141h = obj;
    }

    public final com.facebook.h k() {
        return f14128n.h(this);
    }

    public final com.facebook.f l() {
        return f14128n.n(this);
    }

    public final com.facebook.AccessToken m() {
        return this.f14134a;
    }

    public final com.facebook.GraphRequest.b o() {
        return this.f14143j;
    }

    public final org.json.JSONObject q() {
        return this.f14136c;
    }

    public final java.lang.String r() {
        return this.f14135b;
    }

    public final R1.A t() {
        return this.f14144k;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("{Request: ");
        sb.append(" accessToken: ");
        java.lang.Object obj = this.f14134a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.f14135b);
        sb.append(", graphObject: ");
        sb.append(this.f14136c);
        sb.append(", httpMethod: ");
        sb.append(this.f14144k);
        sb.append(", parameters: ");
        sb.append(this.f14140g);
        sb.append("}");
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final android.os.Bundle u() {
        return this.f14140g;
    }

    public final java.lang.String v() {
        if (this.f14146m != null) {
            throw new R1.j("Can't override URL for a batch request");
        }
        java.lang.String y9 = y(n2.C2987N.h());
        i();
        android.net.Uri parse = android.net.Uri.parse(j(y9, true));
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("%s?%s", java.util.Arrays.copyOf(new java.lang.Object[]{parse.getPath(), parse.getQuery()}, 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public final java.lang.Object w() {
        return this.f14141h;
    }

    public final java.lang.String x() {
        java.lang.String str = this.f14146m;
        if (str != null) {
            return java.lang.String.valueOf(str);
        }
        java.lang.String str2 = this.f14135b;
        java.lang.String y9 = y((this.f14144k == R1.A.f3726b && str2 != null && kotlin.text.StringsKt.x(str2, "/videos", false, 2, null)) ? n2.C2987N.j() : n2.C2987N.i(com.facebook.e.x()));
        i();
        return j(y9, false);
    }

    public /* synthetic */ GraphRequest(com.facebook.AccessToken accessToken, java.lang.String str, android.os.Bundle bundle, R1.A a9, com.facebook.GraphRequest.b bVar, java.lang.String str2, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : accessToken, (i9 & 2) != 0 ? null : str, (i9 & 4) != 0 ? null : bundle, (i9 & 8) != 0 ? null : a9, (i9 & 16) != 0 ? null : bVar, (i9 & 32) != 0 ? null : str2);
    }

    public GraphRequest(com.facebook.AccessToken accessToken, java.lang.String str, android.os.Bundle bundle, R1.A a9, com.facebook.GraphRequest.b bVar, java.lang.String str2) {
        this.f14139f = true;
        this.f14134a = accessToken;
        this.f14135b = str;
        this.f14142i = str2;
        D(bVar);
        G(a9);
        if (bundle != null) {
            this.f14140g = new android.os.Bundle(bundle);
        } else {
            this.f14140g = new android.os.Bundle();
        }
        if (this.f14142i == null) {
            this.f14142i = com.facebook.e.w();
        }
    }
}
