package com.facebook;

import G7.G;
import R1.B;
import android.util.Log;
import com.facebook.AccessToken;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.C2207H;
import n2.W;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {

    /* renamed from: i, reason: collision with root package name */
    public static final a f11160i = new a(null);

    /* renamed from: j, reason: collision with root package name */
    private static final String f11161j = h.class.getCanonicalName();

    /* renamed from: a, reason: collision with root package name */
    private final GraphRequest f11162a;

    /* renamed from: b, reason: collision with root package name */
    private final HttpURLConnection f11163b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11164c;

    /* renamed from: d, reason: collision with root package name */
    private final JSONObject f11165d;

    /* renamed from: e, reason: collision with root package name */
    private final JSONArray f11166e;

    /* renamed from: f, reason: collision with root package name */
    private final FacebookRequestError f11167f;

    /* renamed from: g, reason: collision with root package name */
    private final JSONObject f11168g;

    /* renamed from: h, reason: collision with root package name */
    private final JSONArray f11169h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final h b(GraphRequest graphRequest, HttpURLConnection httpURLConnection, Object obj, Object obj2) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                FacebookRequestError a5 = FacebookRequestError.f11022x.a(jSONObject, obj2, httpURLConnection);
                if (a5 != null) {
                    Log.e(h.f11161j, a5.toString());
                    if (a5.l() == 190 && W.Z(graphRequest.m())) {
                        if (a5.q() != 493) {
                            AccessToken.f10947l.i(null);
                        } else {
                            AccessToken.c cVar = AccessToken.f10947l;
                            AccessToken e5 = cVar.e();
                            if (e5 != null && !e5.C()) {
                                cVar.d();
                            }
                        }
                    }
                    return new h(graphRequest, httpURLConnection, a5);
                }
                Object O5 = W.O(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (O5 instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) O5;
                    return new h(graphRequest, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (O5 instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) O5;
                    return new h(graphRequest, httpURLConnection, jSONArray.toString(), jSONArray);
                }
                obj = JSONObject.NULL;
                Intrinsics.checkNotNullExpressionValue(obj, "NULL");
            }
            if (obj == JSONObject.NULL) {
                return new h(graphRequest, httpURLConnection, obj.toString(), (JSONObject) null);
            }
            throw new R1.j("Got unexpected object type in response, class: " + obj.getClass().getSimpleName());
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

        public final List a(List list, HttpURLConnection httpURLConnection, R1.j jVar) {
            Intrinsics.checkNotNullParameter(list, "requests");
            ArrayList arrayList = new ArrayList(CollectionsKt.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new h((GraphRequest) it.next(), httpURLConnection, new FacebookRequestError(httpURLConnection, jVar)));
            }
            return arrayList;
        }

        public final List d(InputStream inputStream, HttpURLConnection httpURLConnection, g gVar) {
            Intrinsics.checkNotNullParameter(gVar, "requests");
            String v02 = W.v0(inputStream);
            C2207H.f22397e.c(B.f2208c, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(v02.length()), v02);
            return e(v02, httpURLConnection, gVar);
        }

        public final List e(String str, HttpURLConnection httpURLConnection, g gVar) {
            Intrinsics.checkNotNullParameter(str, "responseString");
            Intrinsics.checkNotNullParameter(gVar, "requests");
            Object nextValue = new JSONTokener(str).nextValue();
            Intrinsics.c(nextValue);
            List c5 = c(httpURLConnection, gVar, nextValue);
            C2207H.f22397e.c(B.f2206a, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", gVar.p(), Integer.valueOf(str.length()), c5);
            return c5;
        }

        public final List f(HttpURLConnection httpURLConnection, g gVar) {
            List a5;
            Intrinsics.checkNotNullParameter(httpURLConnection, "connection");
            Intrinsics.checkNotNullParameter(gVar, "requests");
            try {
                try {
                    try {
                        if (!e.E()) {
                            Log.e(h.f11161j, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                            throw new R1.j("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        }
                        InputStream errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                        List d5 = d(errorStream, httpURLConnection, gVar);
                        W.j(errorStream);
                        return d5;
                    } catch (R1.j e5) {
                        C2207H.f22397e.c(B.f2206a, "Response", "Response <Error>: %s", e5);
                        a5 = a(gVar, httpURLConnection, e5);
                        W.j(null);
                        return a5;
                    }
                } catch (Exception e6) {
                    C2207H.f22397e.c(B.f2206a, "Response", "Response <Error>: %s", e6);
                    a5 = a(gVar, httpURLConnection, new R1.j(e6));
                    W.j(null);
                    return a5;
                }
            } catch (Throwable th) {
                W.j(null);
                throw th;
            }
        }

        private a() {
        }
    }

    public h(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        Intrinsics.checkNotNullParameter(graphRequest, "request");
        this.f11162a = graphRequest;
        this.f11163b = httpURLConnection;
        this.f11164c = str;
        this.f11165d = jSONObject;
        this.f11166e = jSONArray;
        this.f11167f = facebookRequestError;
        this.f11168g = jSONObject;
        this.f11169h = jSONArray;
    }

    public final FacebookRequestError b() {
        return this.f11167f;
    }

    public final JSONObject c() {
        return this.f11165d;
    }

    public final JSONObject d() {
        return this.f11168g;
    }

    public String toString() {
        String str;
        try {
            G g5 = G.a;
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f11163b;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.f11165d + ", error: " + this.f11167f + "}";
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(graphRequest, httpURLConnection, str, jSONObject, null, null);
        Intrinsics.checkNotNullParameter(graphRequest, "request");
        Intrinsics.checkNotNullParameter(str, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONArray jSONArray) {
        this(graphRequest, httpURLConnection, str, null, jSONArray, null);
        Intrinsics.checkNotNullParameter(graphRequest, "request");
        Intrinsics.checkNotNullParameter(str, "rawResponse");
        Intrinsics.checkNotNullParameter(jSONArray, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(GraphRequest graphRequest, HttpURLConnection httpURLConnection, FacebookRequestError facebookRequestError) {
        this(graphRequest, httpURLConnection, null, null, null, facebookRequestError);
        Intrinsics.checkNotNullParameter(graphRequest, "request");
        Intrinsics.checkNotNullParameter(facebookRequestError, "error");
    }
}
