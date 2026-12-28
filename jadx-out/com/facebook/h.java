package com.facebook;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h {

    /* renamed from: i, reason: collision with root package name */
    public static final com.facebook.h.a f14243i = new com.facebook.h.a(null);

    /* renamed from: j, reason: collision with root package name */
    private static final java.lang.String f14244j = com.facebook.h.class.getCanonicalName();

    /* renamed from: a, reason: collision with root package name */
    private final com.facebook.GraphRequest f14245a;

    /* renamed from: b, reason: collision with root package name */
    private final java.net.HttpURLConnection f14246b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f14247c;

    /* renamed from: d, reason: collision with root package name */
    private final org.json.JSONObject f14248d;

    /* renamed from: e, reason: collision with root package name */
    private final org.json.JSONArray f14249e;

    /* renamed from: f, reason: collision with root package name */
    private final com.facebook.FacebookRequestError f14250f;

    /* renamed from: g, reason: collision with root package name */
    private final org.json.JSONObject f14251g;

    /* renamed from: h, reason: collision with root package name */
    private final org.json.JSONArray f14252h;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final com.facebook.h b(com.facebook.GraphRequest graphRequest, java.net.HttpURLConnection httpURLConnection, java.lang.Object NULL, java.lang.Object obj) {
            if (NULL instanceof org.json.JSONObject) {
                org.json.JSONObject jSONObject = (org.json.JSONObject) NULL;
                com.facebook.FacebookRequestError a9 = com.facebook.FacebookRequestError.f14105x.a(jSONObject, obj, httpURLConnection);
                if (a9 != null) {
                    android.util.Log.e(com.facebook.h.f14244j, a9.toString());
                    if (a9.l() == 190 && n2.W.Z(graphRequest.m())) {
                        if (a9.q() != 493) {
                            com.facebook.AccessToken.f14030l.i(null);
                        } else {
                            com.facebook.AccessToken.c cVar = com.facebook.AccessToken.f14030l;
                            com.facebook.AccessToken e9 = cVar.e();
                            if (e9 != null && !e9.C()) {
                                cVar.d();
                            }
                        }
                    }
                    return new com.facebook.h(graphRequest, httpURLConnection, a9);
                }
                java.lang.Object O9 = n2.W.O(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (O9 instanceof org.json.JSONObject) {
                    org.json.JSONObject jSONObject2 = (org.json.JSONObject) O9;
                    return new com.facebook.h(graphRequest, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (O9 instanceof org.json.JSONArray) {
                    org.json.JSONArray jSONArray = (org.json.JSONArray) O9;
                    return new com.facebook.h(graphRequest, httpURLConnection, jSONArray.toString(), jSONArray);
                }
                NULL = org.json.JSONObject.NULL;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(NULL, "NULL");
            }
            if (NULL == org.json.JSONObject.NULL) {
                return new com.facebook.h(graphRequest, httpURLConnection, NULL.toString(), (org.json.JSONObject) null);
            }
            throw new R1.j("Got unexpected object type in response, class: " + NULL.getClass().getSimpleName());
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0058  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.util.List c(java.net.HttpURLConnection r9, java.util.List r10, java.lang.Object r11) {
            /*
                r8 = this;
                int r0 = r10.size()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r0)
                r2 = 1
                r3 = 0
                if (r0 != r2) goto L53
                java.lang.Object r2 = r10.get(r3)
                com.facebook.GraphRequest r2 = (com.facebook.GraphRequest) r2
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.io.IOException -> L24 org.json.JSONException -> L26
                r4.<init>()     // Catch: java.io.IOException -> L24 org.json.JSONException -> L26
                java.lang.String r5 = "body"
                r4.put(r5, r11)     // Catch: java.io.IOException -> L24 org.json.JSONException -> L26
                if (r9 == 0) goto L28
                int r5 = r9.getResponseCode()     // Catch: java.io.IOException -> L24 org.json.JSONException -> L26
                goto L2a
            L24:
                r4 = move-exception
                goto L38
            L26:
                r4 = move-exception
                goto L46
            L28:
                r5 = 200(0xc8, float:2.8E-43)
            L2a:
                java.lang.String r6 = "code"
                r4.put(r6, r5)     // Catch: java.io.IOException -> L24 org.json.JSONException -> L26
                org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.io.IOException -> L24 org.json.JSONException -> L26
                r5.<init>()     // Catch: java.io.IOException -> L24 org.json.JSONException -> L26
                r5.put(r4)     // Catch: java.io.IOException -> L24 org.json.JSONException -> L26
                goto L54
            L38:
                com.facebook.h r5 = new com.facebook.h
                com.facebook.FacebookRequestError r6 = new com.facebook.FacebookRequestError
                r6.<init>(r9, r4)
                r5.<init>(r2, r9, r6)
                r1.add(r5)
                goto L53
            L46:
                com.facebook.h r5 = new com.facebook.h
                com.facebook.FacebookRequestError r6 = new com.facebook.FacebookRequestError
                r6.<init>(r9, r4)
                r5.<init>(r2, r9, r6)
                r1.add(r5)
            L53:
                r5 = r11
            L54:
                boolean r2 = r5 instanceof org.json.JSONArray
                if (r2 == 0) goto La2
                r2 = r5
                org.json.JSONArray r2 = (org.json.JSONArray) r2
                int r4 = r2.length()
                if (r4 != r0) goto La2
                int r0 = r2.length()
            L65:
                if (r3 >= r0) goto La1
                java.lang.Object r2 = r10.get(r3)
                com.facebook.GraphRequest r2 = (com.facebook.GraphRequest) r2
                r4 = r5
                org.json.JSONArray r4 = (org.json.JSONArray) r4     // Catch: R1.j -> L7f org.json.JSONException -> L81
                java.lang.Object r4 = r4.get(r3)     // Catch: R1.j -> L7f org.json.JSONException -> L81
                kotlin.jvm.internal.Intrinsics.c(r4)     // Catch: R1.j -> L7f org.json.JSONException -> L81
                com.facebook.h r4 = r8.b(r2, r9, r4, r11)     // Catch: R1.j -> L7f org.json.JSONException -> L81
                r1.add(r4)     // Catch: R1.j -> L7f org.json.JSONException -> L81
                goto L9e
            L7f:
                r4 = move-exception
                goto L83
            L81:
                r4 = move-exception
                goto L91
            L83:
                com.facebook.h r6 = new com.facebook.h
                com.facebook.FacebookRequestError r7 = new com.facebook.FacebookRequestError
                r7.<init>(r9, r4)
                r6.<init>(r2, r9, r7)
                r1.add(r6)
                goto L9e
            L91:
                com.facebook.h r6 = new com.facebook.h
                com.facebook.FacebookRequestError r7 = new com.facebook.FacebookRequestError
                r7.<init>(r9, r4)
                r6.<init>(r2, r9, r7)
                r1.add(r6)
            L9e:
                int r3 = r3 + 1
                goto L65
            La1:
                return r1
            La2:
                R1.j r9 = new R1.j
                java.lang.String r10 = "Unexpected number of results"
                r9.<init>(r10)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.h.a.c(java.net.HttpURLConnection, java.util.List, java.lang.Object):java.util.List");
        }

        public final java.util.List a(java.util.List requests, java.net.HttpURLConnection httpURLConnection, R1.j jVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(requests, 10));
            java.util.Iterator it = requests.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.facebook.h((com.facebook.GraphRequest) it.next(), httpURLConnection, new com.facebook.FacebookRequestError(httpURLConnection, jVar)));
            }
            return arrayList;
        }

        public final java.util.List d(java.io.InputStream inputStream, java.net.HttpURLConnection httpURLConnection, com.facebook.g requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            java.lang.String v02 = n2.W.v0(inputStream);
            n2.C2981H.f29405e.c(R1.B.f3732c, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", java.lang.Integer.valueOf(v02.length()), v02);
            return e(v02, httpURLConnection, requests);
        }

        public final java.util.List e(java.lang.String responseString, java.net.HttpURLConnection httpURLConnection, com.facebook.g requests) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responseString, "responseString");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            java.lang.Object nextValue = new org.json.JSONTokener(responseString).nextValue();
            kotlin.jvm.internal.Intrinsics.c(nextValue);
            java.util.List c9 = c(httpURLConnection, requests, nextValue);
            n2.C2981H.f29405e.c(R1.B.f3730a, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", requests.p(), java.lang.Integer.valueOf(responseString.length()), c9);
            return c9;
        }

        public final java.util.List f(java.net.HttpURLConnection connection, com.facebook.g requests) {
            java.util.List a9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connection, "connection");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requests, "requests");
            try {
                try {
                    try {
                        if (!com.facebook.e.E()) {
                            android.util.Log.e(com.facebook.h.f14244j, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                            throw new R1.j("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        }
                        java.io.InputStream errorStream = connection.getResponseCode() >= 400 ? connection.getErrorStream() : connection.getInputStream();
                        java.util.List d9 = d(errorStream, connection, requests);
                        n2.W.j(errorStream);
                        return d9;
                    } catch (R1.j e9) {
                        n2.C2981H.f29405e.c(R1.B.f3730a, "Response", "Response <Error>: %s", e9);
                        a9 = a(requests, connection, e9);
                        n2.W.j(null);
                        return a9;
                    }
                } catch (java.lang.Exception e10) {
                    n2.C2981H.f29405e.c(R1.B.f3730a, "Response", "Response <Error>: %s", e10);
                    a9 = a(requests, connection, new R1.j(e10));
                    n2.W.j(null);
                    return a9;
                }
            } catch (java.lang.Throwable th) {
                n2.W.j(null);
                throw th;
            }
        }

        private a() {
        }
    }

    public h(com.facebook.GraphRequest request, java.net.HttpURLConnection httpURLConnection, java.lang.String str, org.json.JSONObject jSONObject, org.json.JSONArray jSONArray, com.facebook.FacebookRequestError facebookRequestError) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        this.f14245a = request;
        this.f14246b = httpURLConnection;
        this.f14247c = str;
        this.f14248d = jSONObject;
        this.f14249e = jSONArray;
        this.f14250f = facebookRequestError;
        this.f14251g = jSONObject;
        this.f14252h = jSONArray;
    }

    public final com.facebook.FacebookRequestError b() {
        return this.f14250f;
    }

    public final org.json.JSONObject c() {
        return this.f14248d;
    }

    public final org.json.JSONObject d() {
        return this.f14251g;
    }

    public java.lang.String toString() {
        java.lang.String str;
        try {
            G7.G g9 = G7.G.f1234a;
            java.util.Locale locale = java.util.Locale.US;
            java.net.HttpURLConnection httpURLConnection = this.f14246b;
            str = java.lang.String.format(locale, "%d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        } catch (java.io.IOException unused) {
            str = "unknown";
        }
        java.lang.String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.f14248d + ", error: " + this.f14250f + "}";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(com.facebook.GraphRequest request, java.net.HttpURLConnection httpURLConnection, java.lang.String rawResponse, org.json.JSONObject jSONObject) {
        this(request, httpURLConnection, rawResponse, jSONObject, null, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(com.facebook.GraphRequest request, java.net.HttpURLConnection httpURLConnection, java.lang.String rawResponse, org.json.JSONArray graphObjects) {
        this(request, httpURLConnection, rawResponse, null, graphObjects, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(graphObjects, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(com.facebook.GraphRequest request, java.net.HttpURLConnection httpURLConnection, com.facebook.FacebookRequestError error) {
        this(request, httpURLConnection, null, null, null, error);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, "error");
    }
}
