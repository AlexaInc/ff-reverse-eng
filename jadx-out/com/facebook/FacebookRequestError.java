package com.facebook;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class FacebookRequestError implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final int f14107a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14108b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14109c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f14110d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f14111e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f14112f;

    /* renamed from: g, reason: collision with root package name */
    private final org.json.JSONObject f14113g;

    /* renamed from: h, reason: collision with root package name */
    private final org.json.JSONObject f14114h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.Object f14115i;

    /* renamed from: j, reason: collision with root package name */
    private final java.net.HttpURLConnection f14116j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f14117k;

    /* renamed from: l, reason: collision with root package name */
    private R1.j f14118l;

    /* renamed from: v, reason: collision with root package name */
    private final com.facebook.FacebookRequestError.a f14119v;

    /* renamed from: w, reason: collision with root package name */
    private final java.lang.String f14120w;

    /* renamed from: x, reason: collision with root package name */
    public static final com.facebook.FacebookRequestError.c f14105x = new com.facebook.FacebookRequestError.c(null);

    /* renamed from: y, reason: collision with root package name */
    private static final com.facebook.FacebookRequestError.d f14106y = new com.facebook.FacebookRequestError.d(200, 299);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.FacebookRequestError> CREATOR = new com.facebook.FacebookRequestError.b();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final com.facebook.FacebookRequestError.a f14121a = new com.facebook.FacebookRequestError.a("LOGIN_RECOVERABLE", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final com.facebook.FacebookRequestError.a f14122b = new com.facebook.FacebookRequestError.a("OTHER", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final com.facebook.FacebookRequestError.a f14123c = new com.facebook.FacebookRequestError.a("TRANSIENT", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ com.facebook.FacebookRequestError.a[] f14124d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.InterfaceC3488a f14125e;

        static {
            com.facebook.FacebookRequestError.a[] a9 = a();
            f14124d = a9;
            f14125e = y7.AbstractC3489b.a(a9);
        }

        private a(java.lang.String str, int i9) {
        }

        private static final /* synthetic */ com.facebook.FacebookRequestError.a[] a() {
            return new com.facebook.FacebookRequestError.a[]{f14121a, f14122b, f14123c};
        }

        public static com.facebook.FacebookRequestError.a valueOf(java.lang.String str) {
            return (com.facebook.FacebookRequestError.a) java.lang.Enum.valueOf(com.facebook.FacebookRequestError.a.class, str);
        }

        public static com.facebook.FacebookRequestError.a[] values() {
            return (com.facebook.FacebookRequestError.a[]) f14124d.clone();
        }
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.FacebookRequestError createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.facebook.FacebookRequestError(parcel, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.FacebookRequestError[] newArray(int i9) {
            return new com.facebook.FacebookRequestError[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.facebook.FacebookRequestError a(org.json.JSONObject singleResult, java.lang.Object obj, java.net.HttpURLConnection httpURLConnection) {
            java.lang.String str;
            java.lang.String optString;
            int optInt;
            java.lang.String str2;
            java.lang.Object obj2;
            java.lang.String str3;
            java.lang.String str4;
            boolean z9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(singleResult, "singleResult");
            try {
                if (singleResult.has("code")) {
                    int i9 = singleResult.getInt("code");
                    java.lang.Object O9 = n2.W.O(singleResult, "body", "FACEBOOK_NON_JSON_RESULT");
                    if (O9 == null || !(O9 instanceof org.json.JSONObject)) {
                        str = "body";
                    } else {
                        boolean z10 = true;
                        if (((org.json.JSONObject) O9).has("error")) {
                            org.json.JSONObject jSONObject = (org.json.JSONObject) n2.W.O((org.json.JSONObject) O9, "error", null);
                            java.lang.String optString2 = jSONObject != null ? jSONObject.optString("type", null) : null;
                            optString = jSONObject != null ? jSONObject.optString("message", null) : null;
                            int optInt2 = jSONObject != null ? jSONObject.optInt("code", -1) : -1;
                            r12 = jSONObject != null ? jSONObject.optInt("error_subcode", -1) : -1;
                            str4 = jSONObject != null ? jSONObject.optString("error_user_msg", null) : null;
                            java.lang.String optString3 = jSONObject != null ? jSONObject.optString("error_user_title", null) : null;
                            boolean optBoolean = jSONObject != null ? jSONObject.optBoolean("is_transient", false) : false;
                            str = "body";
                            optInt = r12;
                            r12 = optInt2;
                            str2 = optString2;
                            obj2 = O9;
                            str3 = optString3;
                            z9 = optBoolean;
                        } else {
                            if (!((org.json.JSONObject) O9).has("error_code") && !((org.json.JSONObject) O9).has("error_msg") && !((org.json.JSONObject) O9).has("error_reason")) {
                                str = "body";
                                obj2 = O9;
                                str2 = null;
                                str3 = null;
                                optString = null;
                                str4 = null;
                                optInt = -1;
                                z10 = false;
                                z9 = false;
                            }
                            java.lang.String optString4 = ((org.json.JSONObject) O9).optString("error_reason", null);
                            optString = ((org.json.JSONObject) O9).optString("error_msg", null);
                            r12 = ((org.json.JSONObject) O9).optInt("error_code", -1);
                            str = "body";
                            optInt = ((org.json.JSONObject) O9).optInt("error_subcode", -1);
                            str2 = optString4;
                            obj2 = O9;
                            str3 = null;
                            str4 = null;
                            z9 = false;
                        }
                        if (z10) {
                            return new com.facebook.FacebookRequestError(i9, r12, optInt, str2, optString, str3, str4, (org.json.JSONObject) obj2, singleResult, obj, httpURLConnection, null, z9, null);
                        }
                    }
                    if (!c().a(i9)) {
                        return new com.facebook.FacebookRequestError(i9, -1, -1, null, null, null, null, singleResult.has(str) ? (org.json.JSONObject) n2.W.O(singleResult, str, "FACEBOOK_NON_JSON_RESULT") : null, singleResult, obj, httpURLConnection, null, false, null);
                    }
                }
            } catch (org.json.JSONException unused) {
            }
            return null;
        }

        public final synchronized n2.C3002o b() {
            n2.C3009w f9 = n2.C2974A.f(com.facebook.e.m());
            if (f9 == null) {
                return n2.C3002o.f29569g.b();
            }
            return f9.d();
        }

        public final com.facebook.FacebookRequestError.d c() {
            return com.facebook.FacebookRequestError.f14106y;
        }

        private c() {
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final int f14126a;

        /* renamed from: b, reason: collision with root package name */
        private final int f14127b;

        public d(int i9, int i10) {
            this.f14126a = i9;
            this.f14127b = i10;
        }

        public final boolean a(int i9) {
            return i9 <= this.f14127b && this.f14126a <= i9;
        }
    }

    public /* synthetic */ FacebookRequestError(int i9, int i10, int i11, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, org.json.JSONObject jSONObject, org.json.JSONObject jSONObject2, java.lang.Object obj, java.net.HttpURLConnection httpURLConnection, R1.j jVar, boolean z9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, i10, i11, str, str2, str3, str4, jSONObject, jSONObject2, obj, httpURLConnection, jVar, z9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int l() {
        return this.f14108b;
    }

    public final java.lang.String m() {
        java.lang.String str = this.f14117k;
        if (str != null) {
            return str;
        }
        R1.j jVar = this.f14118l;
        if (jVar != null) {
            return jVar.getLocalizedMessage();
        }
        return null;
    }

    public final java.lang.String n() {
        return this.f14110d;
    }

    public final R1.j o() {
        return this.f14118l;
    }

    public final int p() {
        return this.f14107a;
    }

    public final int q() {
        return this.f14109c;
    }

    public java.lang.String toString() {
        java.lang.String str = "{HttpStatus: " + this.f14107a + ", errorCode: " + this.f14108b + ", subErrorCode: " + this.f14109c + ", errorType: " + this.f14110d + ", errorMessage: " + m() + "}";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.f14107a);
        out.writeInt(this.f14108b);
        out.writeInt(this.f14109c);
        out.writeString(this.f14110d);
        out.writeString(m());
        out.writeString(this.f14111e);
        out.writeString(this.f14112f);
    }

    public /* synthetic */ FacebookRequestError(android.os.Parcel parcel, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    private FacebookRequestError(int i9, int i10, int i11, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, org.json.JSONObject jSONObject, org.json.JSONObject jSONObject2, java.lang.Object obj, java.net.HttpURLConnection httpURLConnection, R1.j jVar, boolean z9) {
        com.facebook.FacebookRequestError.a c9;
        this.f14107a = i9;
        this.f14108b = i10;
        this.f14109c = i11;
        this.f14110d = str;
        this.f14111e = str3;
        this.f14112f = str4;
        this.f14113g = jSONObject;
        this.f14114h = jSONObject2;
        this.f14115i = obj;
        this.f14116j = httpURLConnection;
        this.f14117k = str2;
        if (jVar != null) {
            this.f14118l = jVar;
            c9 = com.facebook.FacebookRequestError.a.f14122b;
        } else {
            this.f14118l = new R1.w(this, m());
            c9 = f14105x.b().c(i10, i11, z9);
        }
        this.f14119v = c9;
        this.f14120w = f14105x.b().d(c9);
    }

    public FacebookRequestError(java.net.HttpURLConnection httpURLConnection, java.lang.Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, null, null, httpURLConnection, exc instanceof R1.j ? (R1.j) exc : new R1.j(exc), false);
    }

    public FacebookRequestError(int i9, java.lang.String str, java.lang.String str2) {
        this(-1, i9, -1, str, str2, null, null, null, null, null, null, null, false);
    }

    private FacebookRequestError(android.os.Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, null, null, null, false);
    }
}
