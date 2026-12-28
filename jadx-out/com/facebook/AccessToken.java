package com.facebook;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AccessToken implements android.os.Parcelable {

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.AccessToken> CREATOR;

    /* renamed from: l, reason: collision with root package name */
    public static final com.facebook.AccessToken.c f14030l = new com.facebook.AccessToken.c(null);

    /* renamed from: v, reason: collision with root package name */
    private static final java.util.Date f14031v;

    /* renamed from: w, reason: collision with root package name */
    private static final java.util.Date f14032w;

    /* renamed from: x, reason: collision with root package name */
    private static final java.util.Date f14033x;

    /* renamed from: y, reason: collision with root package name */
    private static final R1.EnumC0610c f14034y;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Date f14035a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Set f14036b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Set f14037c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Set f14038d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f14039e;

    /* renamed from: f, reason: collision with root package name */
    private final R1.EnumC0610c f14040f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.Date f14041g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f14042h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f14043i;

    /* renamed from: j, reason: collision with root package name */
    private final java.util.Date f14044j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f14045k;

    public interface a {
        void a(R1.j jVar);

        void b(com.facebook.AccessToken accessToken);
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.AccessToken createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.AccessToken(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.AccessToken[] newArray(int i9) {
            return new com.facebook.AccessToken[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.facebook.AccessToken a(com.facebook.AccessToken current) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(current, "current");
            return new com.facebook.AccessToken(current.z(), current.O(), current.B(), current.w(), current.o(), current.p(), current.y(), new java.util.Date(), new java.util.Date(), current.n(), null, 1024, null);
        }

        public final com.facebook.AccessToken b(org.json.JSONObject jsonObject) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            if (jsonObject.getInt("version") > 1) {
                throw new R1.j("Unknown AccessToken serialization format.");
            }
            java.lang.String string = jsonObject.getString("token");
            java.util.Date date = new java.util.Date(jsonObject.getLong("expires_at"));
            org.json.JSONArray jSONArray = jsonObject.getJSONArray("permissions");
            org.json.JSONArray jSONArray2 = jsonObject.getJSONArray("declined_permissions");
            org.json.JSONArray optJSONArray = jsonObject.optJSONArray("expired_permissions");
            java.util.Date date2 = new java.util.Date(jsonObject.getLong("last_refresh"));
            java.lang.String string2 = jsonObject.getString("source");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            R1.EnumC0610c valueOf = R1.EnumC0610c.valueOf(string2);
            java.lang.String string3 = jsonObject.getString("application_id");
            java.lang.String string4 = jsonObject.getString("user_id");
            java.util.Date date3 = new java.util.Date(jsonObject.optLong("data_access_expiration_time", 0L));
            java.lang.String optString = jsonObject.optString("graph_domain", null);
            kotlin.jvm.internal.Intrinsics.c(string);
            kotlin.jvm.internal.Intrinsics.c(string3);
            kotlin.jvm.internal.Intrinsics.c(string4);
            kotlin.jvm.internal.Intrinsics.c(jSONArray);
            java.util.List h02 = n2.W.h0(jSONArray);
            kotlin.jvm.internal.Intrinsics.c(jSONArray2);
            return new com.facebook.AccessToken(string, string3, string4, h02, n2.W.h0(jSONArray2), optJSONArray == null ? new java.util.ArrayList() : n2.W.h0(optJSONArray), valueOf, date, date2, date3, optString);
        }

        public final com.facebook.AccessToken c(android.os.Bundle bundle) {
            java.lang.String string;
            com.facebook.AccessToken accessToken;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            java.util.List f9 = f(bundle, "com.facebook.TokenCachingStrategy.Permissions");
            java.util.List f10 = f(bundle, "com.facebook.TokenCachingStrategy.DeclinedPermissions");
            java.util.List f11 = f(bundle, "com.facebook.TokenCachingStrategy.ExpiredPermissions");
            com.facebook.i.a aVar = com.facebook.i.f14253c;
            java.lang.String a9 = aVar.a(bundle);
            if (n2.W.d0(a9)) {
                a9 = com.facebook.e.m();
            }
            java.lang.String str = a9;
            java.lang.String f12 = aVar.f(bundle);
            if (f12 == null) {
                return null;
            }
            org.json.JSONObject f13 = n2.W.f(f12);
            if (f13 != null) {
                try {
                    string = f13.getString("id");
                    accessToken = null;
                } catch (org.json.JSONException unused) {
                    return null;
                }
            } else {
                string = null;
                accessToken = null;
            }
            if (str == null) {
                return accessToken;
            }
            if (string == null) {
                return accessToken;
            }
            return new com.facebook.AccessToken(f12, str, string, f9, f10, f11, aVar.e(bundle), aVar.c(bundle), aVar.d(bundle), null, null, 1024, null);
        }

        public final void d() {
            com.facebook.AccessToken i9 = com.facebook.d.f14179f.e().i();
            if (i9 != null) {
                i(a(i9));
            }
        }

        public final com.facebook.AccessToken e() {
            return com.facebook.d.f14179f.e().i();
        }

        public final java.util.List f(android.os.Bundle bundle, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bundle, "bundle");
            java.util.ArrayList<java.lang.String> stringArrayList = bundle.getStringArrayList(str);
            if (stringArrayList == null) {
                return kotlin.collections.CollectionsKt.k();
            }
            java.util.List unmodifiableList = j$.util.DesugarCollections.unmodifiableList(new java.util.ArrayList(stringArrayList));
            kotlin.jvm.internal.Intrinsics.c(unmodifiableList);
            return unmodifiableList;
        }

        public final boolean g() {
            com.facebook.AccessToken i9 = com.facebook.d.f14179f.e().i();
            return (i9 == null || i9.C()) ? false : true;
        }

        public final void h(com.facebook.AccessToken.a aVar) {
            com.facebook.d.f14179f.e().k(aVar);
        }

        public final void i(com.facebook.AccessToken accessToken) {
            com.facebook.d.f14179f.e().r(accessToken);
        }

        private c() {
        }
    }

    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14046a;

        static {
            int[] iArr = new int[R1.EnumC0610c.values().length];
            try {
                iArr[R1.EnumC0610c.f3755c.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[R1.EnumC0610c.f3759g.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[R1.EnumC0610c.f3758f.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            f14046a = iArr;
        }
    }

    static {
        java.util.Date date = new java.util.Date(Long.MAX_VALUE);
        f14031v = date;
        f14032w = date;
        f14033x = new java.util.Date();
        f14034y = R1.EnumC0610c.f3755c;
        CREATOR = new com.facebook.AccessToken.b();
    }

    public /* synthetic */ AccessToken(java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.Collection collection, java.util.Collection collection2, java.util.Collection collection3, R1.EnumC0610c enumC0610c, java.util.Date date, java.util.Date date2, java.util.Date date3, java.lang.String str4, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, collection, collection2, collection3, enumC0610c, date, date2, date3, (i9 & 1024) != 0 ? "facebook" : str4);
    }

    public static final void D(com.facebook.AccessToken accessToken) {
        f14030l.i(accessToken);
    }

    private final java.lang.String F() {
        return com.facebook.e.H(R1.B.f3731b) ? this.f14039e : "ACCESS_TOKEN_REMOVED";
    }

    private final void i(java.lang.StringBuilder sb) {
        sb.append(" permissions:");
        sb.append("[");
        sb.append(android.text.TextUtils.join(", ", this.f14036b));
        sb.append("]");
    }

    private final R1.EnumC0610c l(R1.EnumC0610c enumC0610c, java.lang.String str) {
        if (str == null || !str.equals("instagram")) {
            return enumC0610c;
        }
        int i9 = com.facebook.AccessToken.d.f14046a[enumC0610c.ordinal()];
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? enumC0610c : R1.EnumC0610c.f3765v : R1.EnumC0610c.f3764l : R1.EnumC0610c.f3763k;
    }

    public static final com.facebook.AccessToken m() {
        return f14030l.e();
    }

    public final java.lang.String B() {
        return this.f14043i;
    }

    public final boolean C() {
        return new java.util.Date().after(this.f14035a);
    }

    public final org.json.JSONObject E() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f14039e);
        jSONObject.put("expires_at", this.f14035a.getTime());
        jSONObject.put("permissions", new org.json.JSONArray((java.util.Collection) this.f14036b));
        jSONObject.put("declined_permissions", new org.json.JSONArray((java.util.Collection) this.f14037c));
        jSONObject.put("expired_permissions", new org.json.JSONArray((java.util.Collection) this.f14038d));
        jSONObject.put("last_refresh", this.f14041g.getTime());
        jSONObject.put("source", this.f14040f.name());
        jSONObject.put("application_id", this.f14042h);
        jSONObject.put("user_id", this.f14043i);
        jSONObject.put("data_access_expiration_time", this.f14044j.getTime());
        java.lang.String str = this.f14045k;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    public final java.lang.String O() {
        return this.f14042h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.facebook.AccessToken)) {
            return false;
        }
        com.facebook.AccessToken accessToken = (com.facebook.AccessToken) obj;
        if (kotlin.jvm.internal.Intrinsics.a(this.f14035a, accessToken.f14035a) && kotlin.jvm.internal.Intrinsics.a(this.f14036b, accessToken.f14036b) && kotlin.jvm.internal.Intrinsics.a(this.f14037c, accessToken.f14037c) && kotlin.jvm.internal.Intrinsics.a(this.f14038d, accessToken.f14038d) && kotlin.jvm.internal.Intrinsics.a(this.f14039e, accessToken.f14039e) && this.f14040f == accessToken.f14040f && kotlin.jvm.internal.Intrinsics.a(this.f14041g, accessToken.f14041g) && kotlin.jvm.internal.Intrinsics.a(this.f14042h, accessToken.f14042h) && kotlin.jvm.internal.Intrinsics.a(this.f14043i, accessToken.f14043i) && kotlin.jvm.internal.Intrinsics.a(this.f14044j, accessToken.f14044j)) {
            java.lang.String str = this.f14045k;
            java.lang.String str2 = accessToken.f14045k;
            if (str == null ? str2 == null : kotlin.jvm.internal.Intrinsics.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((((((((((((((527 + this.f14035a.hashCode()) * 31) + this.f14036b.hashCode()) * 31) + this.f14037c.hashCode()) * 31) + this.f14038d.hashCode()) * 31) + this.f14039e.hashCode()) * 31) + this.f14040f.hashCode()) * 31) + this.f14041g.hashCode()) * 31) + this.f14042h.hashCode()) * 31) + this.f14043i.hashCode()) * 31) + this.f14044j.hashCode()) * 31;
        java.lang.String str = this.f14045k;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final java.util.Date n() {
        return this.f14044j;
    }

    public final java.util.Set o() {
        return this.f14037c;
    }

    public final java.util.Set p() {
        return this.f14038d;
    }

    public final java.util.Date q() {
        return this.f14035a;
    }

    public final java.lang.String r() {
        return this.f14045k;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("{AccessToken");
        sb.append(" token:");
        sb.append(F());
        i(sb);
        sb.append("}");
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final java.util.Date v() {
        return this.f14041g;
    }

    public final java.util.Set w() {
        return this.f14036b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.f14035a.getTime());
        dest.writeStringList(new java.util.ArrayList(this.f14036b));
        dest.writeStringList(new java.util.ArrayList(this.f14037c));
        dest.writeStringList(new java.util.ArrayList(this.f14038d));
        dest.writeString(this.f14039e);
        dest.writeString(this.f14040f.name());
        dest.writeLong(this.f14041g.getTime());
        dest.writeString(this.f14042h);
        dest.writeString(this.f14043i);
        dest.writeLong(this.f14044j.getTime());
        dest.writeString(this.f14045k);
    }

    public final R1.EnumC0610c y() {
        return this.f14040f;
    }

    public final java.lang.String z() {
        return this.f14039e;
    }

    public AccessToken(java.lang.String accessToken, java.lang.String applicationId, java.lang.String userId, java.util.Collection collection, java.util.Collection collection2, java.util.Collection collection3, R1.EnumC0610c enumC0610c, java.util.Date date, java.util.Date date2, java.util.Date date3, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userId, "userId");
        n2.X.j(accessToken, "accessToken");
        n2.X.j(applicationId, "applicationId");
        n2.X.j(userId, "userId");
        this.f14035a = date == null ? f14032w : date;
        java.util.Set unmodifiableSet = j$.util.DesugarCollections.unmodifiableSet(collection != null ? new java.util.HashSet(collection) : new java.util.HashSet());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(...)");
        this.f14036b = unmodifiableSet;
        java.util.Set unmodifiableSet2 = j$.util.DesugarCollections.unmodifiableSet(collection2 != null ? new java.util.HashSet(collection2) : new java.util.HashSet());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet2, "unmodifiableSet(...)");
        this.f14037c = unmodifiableSet2;
        java.util.Set unmodifiableSet3 = j$.util.DesugarCollections.unmodifiableSet(collection3 != null ? new java.util.HashSet(collection3) : new java.util.HashSet());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet3, "unmodifiableSet(...)");
        this.f14038d = unmodifiableSet3;
        this.f14039e = accessToken;
        this.f14040f = l(enumC0610c == null ? f14034y : enumC0610c, str);
        this.f14041g = date2 == null ? f14033x : date2;
        this.f14042h = applicationId;
        this.f14043i = userId;
        this.f14044j = (date3 == null || date3.getTime() == 0) ? f14032w : date3;
        this.f14045k = str == null ? "facebook" : str;
    }

    public AccessToken(android.os.Parcel parcel) {
        R1.EnumC0610c enumC0610c;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14035a = new java.util.Date(parcel.readLong());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        parcel.readStringList(arrayList);
        java.util.Set unmodifiableSet = j$.util.DesugarCollections.unmodifiableSet(new java.util.HashSet(arrayList));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(...)");
        this.f14036b = unmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        java.util.Set unmodifiableSet2 = j$.util.DesugarCollections.unmodifiableSet(new java.util.HashSet(arrayList));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet2, "unmodifiableSet(...)");
        this.f14037c = unmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        java.util.Set unmodifiableSet3 = j$.util.DesugarCollections.unmodifiableSet(new java.util.HashSet(arrayList));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet3, "unmodifiableSet(...)");
        this.f14038d = unmodifiableSet3;
        this.f14039e = n2.X.n(parcel.readString(), "token");
        java.lang.String readString = parcel.readString();
        if (readString != null) {
            enumC0610c = R1.EnumC0610c.valueOf(readString);
        } else {
            enumC0610c = f14034y;
        }
        this.f14040f = enumC0610c;
        this.f14041g = new java.util.Date(parcel.readLong());
        this.f14042h = n2.X.n(parcel.readString(), "applicationId");
        this.f14043i = n2.X.n(parcel.readString(), "userId");
        this.f14044j = new java.util.Date(parcel.readLong());
        this.f14045k = parcel.readString();
    }
}
