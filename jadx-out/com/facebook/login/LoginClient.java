package com.facebook.login;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public class LoginClient implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private com.facebook.login.LoginMethodHandler[] f14329a;

    /* renamed from: b, reason: collision with root package name */
    private int f14330b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.fragment.app.Fragment f14331c;

    /* renamed from: d, reason: collision with root package name */
    private com.facebook.login.LoginClient.d f14332d;

    /* renamed from: e, reason: collision with root package name */
    private com.facebook.login.LoginClient.a f14333e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14334f;

    /* renamed from: g, reason: collision with root package name */
    private com.facebook.login.LoginClient.Request f14335g;

    /* renamed from: h, reason: collision with root package name */
    private java.util.Map f14336h;

    /* renamed from: i, reason: collision with root package name */
    private java.util.Map f14337i;

    /* renamed from: j, reason: collision with root package name */
    private com.facebook.login.t f14338j;

    /* renamed from: k, reason: collision with root package name */
    private int f14339k;

    /* renamed from: l, reason: collision with root package name */
    private int f14340l;

    /* renamed from: v, reason: collision with root package name */
    public static final com.facebook.login.LoginClient.c f14328v = new com.facebook.login.LoginClient.c(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.login.LoginClient> CREATOR = new com.facebook.login.LoginClient.b();

    @kotlin.Metadata
    public static final class Request implements android.os.Parcelable {

        /* renamed from: X, reason: collision with root package name */
        private final java.lang.String f14342X;

        /* renamed from: Y, reason: collision with root package name */
        private final com.facebook.login.EnumC1141a f14343Y;

        /* renamed from: a, reason: collision with root package name */
        private final com.facebook.login.n f14344a;

        /* renamed from: b, reason: collision with root package name */
        private java.util.Set f14345b;

        /* renamed from: c, reason: collision with root package name */
        private final com.facebook.login.EnumC1144d f14346c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f14347d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.String f14348e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f14349f;

        /* renamed from: g, reason: collision with root package name */
        private java.lang.String f14350g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.String f14351h;

        /* renamed from: i, reason: collision with root package name */
        private java.lang.String f14352i;

        /* renamed from: j, reason: collision with root package name */
        private java.lang.String f14353j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f14354k;

        /* renamed from: l, reason: collision with root package name */
        private final com.facebook.login.z f14355l;

        /* renamed from: v, reason: collision with root package name */
        private boolean f14356v;

        /* renamed from: w, reason: collision with root package name */
        private boolean f14357w;

        /* renamed from: x, reason: collision with root package name */
        private final java.lang.String f14358x;

        /* renamed from: y, reason: collision with root package name */
        private final java.lang.String f14359y;

        /* renamed from: Z, reason: collision with root package name */
        public static final com.facebook.login.LoginClient.Request.b f14341Z = new com.facebook.login.LoginClient.Request.b(null);

        @org.jetbrains.annotations.NotNull
        public static final android.os.Parcelable.Creator<com.facebook.login.LoginClient.Request> CREATOR = new com.facebook.login.LoginClient.Request.a();

        public static final class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.facebook.login.LoginClient.Request createFromParcel(android.os.Parcel source) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
                return new com.facebook.login.LoginClient.Request(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.facebook.login.LoginClient.Request[] newArray(int i9) {
                return new com.facebook.login.LoginClient.Request[i9];
            }
        }

        public static final class b {
            public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ Request(android.os.Parcel parcel, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        public final java.util.Set B() {
            return this.f14345b;
        }

        public final boolean C() {
            return this.f14354k;
        }

        public final boolean D() {
            java.util.Iterator it = this.f14345b.iterator();
            while (it.hasNext()) {
                if (com.facebook.login.w.f14471j.e((java.lang.String) it.next())) {
                    return true;
                }
            }
            return false;
        }

        public final boolean E() {
            return this.f14356v;
        }

        public final boolean F() {
            return this.f14355l == com.facebook.login.z.f14498d;
        }

        public final boolean H() {
            return this.f14349f;
        }

        public final void I(boolean z9) {
            this.f14356v = z9;
        }

        public final void J(java.lang.String str) {
            this.f14353j = str;
        }

        public final void K(java.util.Set set) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.f14345b = set;
        }

        public final void N(boolean z9) {
            this.f14349f = z9;
        }

        public final java.lang.String O() {
            return this.f14347d;
        }

        public final void P(boolean z9) {
            this.f14354k = z9;
        }

        public final void R(boolean z9) {
            this.f14357w = z9;
        }

        public final boolean T() {
            return this.f14357w;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final java.lang.String i() {
            return this.f14348e;
        }

        public final java.lang.String l() {
            return this.f14351h;
        }

        public final java.lang.String m() {
            return this.f14342X;
        }

        public final com.facebook.login.EnumC1141a n() {
            return this.f14343Y;
        }

        public final java.lang.String o() {
            return this.f14359y;
        }

        public final com.facebook.login.EnumC1144d p() {
            return this.f14346c;
        }

        public final java.lang.String q() {
            return this.f14352i;
        }

        public final java.lang.String r() {
            return this.f14350g;
        }

        public final com.facebook.login.n v() {
            return this.f14344a;
        }

        public final com.facebook.login.z w() {
            return this.f14355l;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel dest, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.f14344a.name());
            dest.writeStringList(new java.util.ArrayList(this.f14345b));
            dest.writeString(this.f14346c.name());
            dest.writeString(this.f14347d);
            dest.writeString(this.f14348e);
            dest.writeByte(this.f14349f ? (byte) 1 : (byte) 0);
            dest.writeString(this.f14350g);
            dest.writeString(this.f14351h);
            dest.writeString(this.f14352i);
            dest.writeString(this.f14353j);
            dest.writeByte(this.f14354k ? (byte) 1 : (byte) 0);
            dest.writeString(this.f14355l.name());
            dest.writeByte(this.f14356v ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f14357w ? (byte) 1 : (byte) 0);
            dest.writeString(this.f14358x);
            dest.writeString(this.f14359y);
            dest.writeString(this.f14342X);
            com.facebook.login.EnumC1141a enumC1141a = this.f14343Y;
            dest.writeString(enumC1141a != null ? enumC1141a.name() : null);
        }

        public final java.lang.String y() {
            return this.f14353j;
        }

        public final java.lang.String z() {
            return this.f14358x;
        }

        public Request(com.facebook.login.n loginBehavior, java.util.Set set, com.facebook.login.EnumC1144d defaultAudience, java.lang.String authType, java.lang.String applicationId, java.lang.String authId, com.facebook.login.z zVar, java.lang.String str, java.lang.String str2, java.lang.String str3, com.facebook.login.EnumC1141a enumC1141a) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(loginBehavior, "loginBehavior");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authType, "authType");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authId, "authId");
            this.f14344a = loginBehavior;
            this.f14345b = set == null ? new java.util.HashSet() : set;
            this.f14346c = defaultAudience;
            this.f14351h = authType;
            this.f14347d = applicationId;
            this.f14348e = authId;
            this.f14355l = zVar == null ? com.facebook.login.z.f14497c : zVar;
            if (str == null || str.length() == 0) {
                java.lang.String uuid = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
                this.f14358x = uuid;
            } else {
                this.f14358x = str;
            }
            this.f14359y = str2;
            this.f14342X = str3;
            this.f14343Y = enumC1141a;
        }

        private Request(android.os.Parcel parcel) {
            com.facebook.login.EnumC1144d enumC1144d;
            com.facebook.login.z zVar;
            this.f14344a = com.facebook.login.n.valueOf(n2.X.n(parcel.readString(), "loginBehavior"));
            java.util.ArrayList arrayList = new java.util.ArrayList();
            parcel.readStringList(arrayList);
            this.f14345b = new java.util.HashSet(arrayList);
            java.lang.String readString = parcel.readString();
            if (readString != null) {
                enumC1144d = com.facebook.login.EnumC1144d.valueOf(readString);
            } else {
                enumC1144d = com.facebook.login.EnumC1144d.f14407b;
            }
            this.f14346c = enumC1144d;
            this.f14347d = n2.X.n(parcel.readString(), "applicationId");
            this.f14348e = n2.X.n(parcel.readString(), "authId");
            this.f14349f = parcel.readByte() != 0;
            this.f14350g = parcel.readString();
            this.f14351h = n2.X.n(parcel.readString(), "authType");
            this.f14352i = parcel.readString();
            this.f14353j = parcel.readString();
            this.f14354k = parcel.readByte() != 0;
            java.lang.String readString2 = parcel.readString();
            if (readString2 != null) {
                zVar = com.facebook.login.z.valueOf(readString2);
            } else {
                zVar = com.facebook.login.z.f14497c;
            }
            this.f14355l = zVar;
            this.f14356v = parcel.readByte() != 0;
            this.f14357w = parcel.readByte() != 0;
            this.f14358x = n2.X.n(parcel.readString(), "nonce");
            this.f14359y = parcel.readString();
            this.f14342X = parcel.readString();
            java.lang.String readString3 = parcel.readString();
            this.f14343Y = readString3 != null ? com.facebook.login.EnumC1141a.valueOf(readString3) : null;
        }
    }

    @kotlin.Metadata
    public static final class Result implements android.os.Parcelable {

        /* renamed from: a, reason: collision with root package name */
        public final com.facebook.login.LoginClient.Result.a f14361a;

        /* renamed from: b, reason: collision with root package name */
        public final com.facebook.AccessToken f14362b;

        /* renamed from: c, reason: collision with root package name */
        public final com.facebook.AuthenticationToken f14363c;

        /* renamed from: d, reason: collision with root package name */
        public final java.lang.String f14364d;

        /* renamed from: e, reason: collision with root package name */
        public final java.lang.String f14365e;

        /* renamed from: f, reason: collision with root package name */
        public final com.facebook.login.LoginClient.Request f14366f;

        /* renamed from: g, reason: collision with root package name */
        public java.util.Map f14367g;

        /* renamed from: h, reason: collision with root package name */
        public java.util.Map f14368h;

        /* renamed from: i, reason: collision with root package name */
        public static final com.facebook.login.LoginClient.Result.c f14360i = new com.facebook.login.LoginClient.Result.c(null);

        @org.jetbrains.annotations.NotNull
        public static final android.os.Parcelable.Creator<com.facebook.login.LoginClient.Result> CREATOR = new com.facebook.login.LoginClient.Result.b();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class a {

            /* renamed from: b, reason: collision with root package name */
            public static final com.facebook.login.LoginClient.Result.a f14369b = new com.facebook.login.LoginClient.Result.a("SUCCESS", 0, "success");

            /* renamed from: c, reason: collision with root package name */
            public static final com.facebook.login.LoginClient.Result.a f14370c = new com.facebook.login.LoginClient.Result.a("CANCEL", 1, "cancel");

            /* renamed from: d, reason: collision with root package name */
            public static final com.facebook.login.LoginClient.Result.a f14371d = new com.facebook.login.LoginClient.Result.a("ERROR", 2, "error");

            /* renamed from: e, reason: collision with root package name */
            private static final /* synthetic */ com.facebook.login.LoginClient.Result.a[] f14372e;

            /* renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ y7.InterfaceC3488a f14373f;

            /* renamed from: a, reason: collision with root package name */
            private final java.lang.String f14374a;

            static {
                com.facebook.login.LoginClient.Result.a[] a9 = a();
                f14372e = a9;
                f14373f = y7.AbstractC3489b.a(a9);
            }

            private a(java.lang.String str, int i9, java.lang.String str2) {
                this.f14374a = str2;
            }

            private static final /* synthetic */ com.facebook.login.LoginClient.Result.a[] a() {
                return new com.facebook.login.LoginClient.Result.a[]{f14369b, f14370c, f14371d};
            }

            public static com.facebook.login.LoginClient.Result.a valueOf(java.lang.String str) {
                return (com.facebook.login.LoginClient.Result.a) java.lang.Enum.valueOf(com.facebook.login.LoginClient.Result.a.class, str);
            }

            public static com.facebook.login.LoginClient.Result.a[] values() {
                return (com.facebook.login.LoginClient.Result.a[]) f14372e.clone();
            }

            public final java.lang.String b() {
                return this.f14374a;
            }
        }

        public static final class b implements android.os.Parcelable.Creator {
            b() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.facebook.login.LoginClient.Result createFromParcel(android.os.Parcel source) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
                return new com.facebook.login.LoginClient.Result(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.facebook.login.LoginClient.Result[] newArray(int i9) {
                return new com.facebook.login.LoginClient.Result[i9];
            }
        }

        public static final class c {
            public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ com.facebook.login.LoginClient.Result d(com.facebook.login.LoginClient.Result.c cVar, com.facebook.login.LoginClient.Request request, java.lang.String str, java.lang.String str2, java.lang.String str3, int i9, java.lang.Object obj) {
                if ((i9 & 8) != 0) {
                    str3 = null;
                }
                return cVar.c(request, str, str2, str3);
            }

            public final com.facebook.login.LoginClient.Result a(com.facebook.login.LoginClient.Request request, java.lang.String str) {
                return new com.facebook.login.LoginClient.Result(request, com.facebook.login.LoginClient.Result.a.f14370c, null, str, null);
            }

            public final com.facebook.login.LoginClient.Result b(com.facebook.login.LoginClient.Request request, com.facebook.AccessToken accessToken, com.facebook.AuthenticationToken authenticationToken) {
                return new com.facebook.login.LoginClient.Result(request, com.facebook.login.LoginClient.Result.a.f14369b, accessToken, authenticationToken, null, null);
            }

            public final com.facebook.login.LoginClient.Result c(com.facebook.login.LoginClient.Request request, java.lang.String str, java.lang.String str2, java.lang.String str3) {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                if (str != null) {
                    arrayList.add(str);
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
                return new com.facebook.login.LoginClient.Result(request, com.facebook.login.LoginClient.Result.a.f14371d, null, android.text.TextUtils.join(": ", arrayList), str3);
            }

            public final com.facebook.login.LoginClient.Result e(com.facebook.login.LoginClient.Request request, com.facebook.AccessToken token) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
                return new com.facebook.login.LoginClient.Result(request, com.facebook.login.LoginClient.Result.a.f14369b, token, null, null);
            }

            private c() {
            }
        }

        public /* synthetic */ Result(android.os.Parcel parcel, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel dest, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.f14361a.name());
            dest.writeParcelable(this.f14362b, i9);
            dest.writeParcelable(this.f14363c, i9);
            dest.writeString(this.f14364d);
            dest.writeString(this.f14365e);
            dest.writeParcelable(this.f14366f, i9);
            n2.W.J0(dest, this.f14367g);
            n2.W.J0(dest, this.f14368h);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(com.facebook.login.LoginClient.Request request, com.facebook.login.LoginClient.Result.a code, com.facebook.AccessToken accessToken, java.lang.String str, java.lang.String str2) {
            this(request, code, accessToken, null, str, str2);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
        }

        public Result(com.facebook.login.LoginClient.Request request, com.facebook.login.LoginClient.Result.a code, com.facebook.AccessToken accessToken, com.facebook.AuthenticationToken authenticationToken, java.lang.String str, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
            this.f14366f = request;
            this.f14362b = accessToken;
            this.f14363c = authenticationToken;
            this.f14364d = str;
            this.f14361a = code;
            this.f14365e = str2;
        }

        private Result(android.os.Parcel parcel) {
            java.lang.String readString = parcel.readString();
            this.f14361a = com.facebook.login.LoginClient.Result.a.valueOf(readString == null ? "error" : readString);
            this.f14362b = (com.facebook.AccessToken) parcel.readParcelable(com.facebook.AccessToken.class.getClassLoader());
            this.f14363c = (com.facebook.AuthenticationToken) parcel.readParcelable(com.facebook.AuthenticationToken.class.getClassLoader());
            this.f14364d = parcel.readString();
            this.f14365e = parcel.readString();
            this.f14366f = (com.facebook.login.LoginClient.Request) parcel.readParcelable(com.facebook.login.LoginClient.Request.class.getClassLoader());
            this.f14367g = n2.W.u0(parcel);
            this.f14368h = n2.W.u0(parcel);
        }
    }

    public interface a {
        void a();

        void b();
    }

    public static final class b implements android.os.Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.login.LoginClient createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.login.LoginClient(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.login.LoginClient[] newArray(int i9) {
            return new com.facebook.login.LoginClient[i9];
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.lang.String a() {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            try {
                jSONObject.put("init", java.lang.System.currentTimeMillis());
            } catch (org.json.JSONException unused) {
            }
            java.lang.String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            return jSONObject2;
        }

        public final int b() {
            return n2.C2992e.c.f29533b.b();
        }

        private c() {
        }
    }

    public interface d {
        void a(com.facebook.login.LoginClient.Result result);
    }

    public LoginClient(androidx.fragment.app.Fragment fragment) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f14330b = -1;
        P(fragment);
    }

    private final com.facebook.login.t C() {
        java.lang.String m9;
        com.facebook.login.t tVar = this.f14338j;
        if (tVar != null) {
            java.lang.String b9 = tVar.b();
            com.facebook.login.LoginClient.Request request = this.f14335g;
            if (kotlin.jvm.internal.Intrinsics.a(b9, request != null ? request.O() : null)) {
                return tVar;
            }
        }
        android.content.Context v9 = v();
        if (v9 == null) {
            v9 = com.facebook.e.l();
        }
        com.facebook.login.LoginClient.Request request2 = this.f14335g;
        if (request2 == null || (m9 = request2.O()) == null) {
            m9 = com.facebook.e.m();
        }
        com.facebook.login.t tVar2 = new com.facebook.login.t(v9, m9);
        this.f14338j = tVar2;
        return tVar2;
    }

    private final void E(java.lang.String str, com.facebook.login.LoginClient.Result result, java.util.Map map) {
        F(str, result.f14361a.b(), result.f14364d, result.f14365e, map);
    }

    private final void F(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.util.Map map) {
        com.facebook.login.LoginClient.Request request = this.f14335g;
        if (request == null) {
            C().j("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", str);
        } else {
            C().c(request.i(), str, str2, str3, str4, map, request.E() ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete");
        }
    }

    private final void J(com.facebook.login.LoginClient.Result result) {
        com.facebook.login.LoginClient.d dVar = this.f14332d;
        if (dVar != null) {
            dVar.a(result);
        }
    }

    private final void i(java.lang.String str, java.lang.String str2, boolean z9) {
        java.util.Map map = this.f14336h;
        if (map == null) {
            map = new java.util.HashMap();
        }
        if (this.f14336h == null) {
            this.f14336h = map;
        }
        if (map.containsKey(str) && z9) {
            str2 = map.get(str) + "," + str2;
        }
        map.put(str, str2);
    }

    private final void r() {
        p(com.facebook.login.LoginClient.Result.c.d(com.facebook.login.LoginClient.Result.f14360i, this.f14335g, "Login attempt failed.", null, null, 8, null));
    }

    public final boolean B() {
        return this.f14335g != null && this.f14330b >= 0;
    }

    public final com.facebook.login.LoginClient.Request D() {
        return this.f14335g;
    }

    public final void H() {
        com.facebook.login.LoginClient.a aVar = this.f14333e;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void I() {
        com.facebook.login.LoginClient.a aVar = this.f14333e;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final boolean K(int i9, int i10, android.content.Intent intent) {
        this.f14339k++;
        if (this.f14335g != null) {
            if (intent != null && intent.getBooleanExtra(com.facebook.CustomTabMainActivity.f14095j, false)) {
                W();
                return false;
            }
            com.facebook.login.LoginMethodHandler w9 = w();
            if (w9 != null && (!w9.C() || intent != null || this.f14339k >= this.f14340l)) {
                return w9.w(i9, i10, intent);
            }
        }
        return false;
    }

    public final void N(com.facebook.login.LoginClient.a aVar) {
        this.f14333e = aVar;
    }

    public final void P(androidx.fragment.app.Fragment fragment) {
        if (this.f14331c != null) {
            throw new R1.j("Can't set fragment once it is already set.");
        }
        this.f14331c = fragment;
    }

    public final void R(com.facebook.login.LoginClient.d dVar) {
        this.f14332d = dVar;
    }

    public final void T(com.facebook.login.LoginClient.Request request) {
        if (B()) {
            return;
        }
        l(request);
    }

    public final boolean U() {
        com.facebook.login.LoginMethodHandler w9 = w();
        if (w9 == null) {
            return false;
        }
        if (w9.v() && !n()) {
            i("no_internet_permission", "1", false);
            return false;
        }
        com.facebook.login.LoginClient.Request request = this.f14335g;
        if (request == null) {
            return false;
        }
        int D9 = w9.D(request);
        this.f14339k = 0;
        if (D9 > 0) {
            C().e(request.i(), w9.p(), request.E() ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start");
            this.f14340l = D9;
        } else {
            C().d(request.i(), w9.p(), request.E() ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried");
            i("not_tried", w9.p(), true);
        }
        return D9 > 0;
    }

    public final void W() {
        com.facebook.login.LoginClient loginClient;
        com.facebook.login.LoginMethodHandler w9 = w();
        if (w9 != null) {
            loginClient = this;
            loginClient.F(w9.p(), "skipped", null, null, w9.o());
        } else {
            loginClient = this;
        }
        com.facebook.login.LoginMethodHandler[] loginMethodHandlerArr = loginClient.f14329a;
        while (loginMethodHandlerArr != null) {
            int i9 = loginClient.f14330b;
            if (i9 >= loginMethodHandlerArr.length - 1) {
                break;
            }
            loginClient.f14330b = i9 + 1;
            if (U()) {
                return;
            }
        }
        if (loginClient.f14335g != null) {
            r();
        }
    }

    public final void Y(com.facebook.login.LoginClient.Result pendingResult) {
        com.facebook.login.LoginClient.Result b9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pendingResult, "pendingResult");
        if (pendingResult.f14362b == null) {
            throw new R1.j("Can't validate without a token");
        }
        com.facebook.AccessToken e9 = com.facebook.AccessToken.f14030l.e();
        com.facebook.AccessToken accessToken = pendingResult.f14362b;
        if (e9 != null) {
            try {
                if (kotlin.jvm.internal.Intrinsics.a(e9.B(), accessToken.B())) {
                    b9 = com.facebook.login.LoginClient.Result.f14360i.b(this.f14335g, pendingResult.f14362b, pendingResult.f14363c);
                    p(b9);
                }
            } catch (java.lang.Exception e10) {
                p(com.facebook.login.LoginClient.Result.c.d(com.facebook.login.LoginClient.Result.f14360i, this.f14335g, "Caught exception", e10.getMessage(), null, 8, null));
                return;
            }
        }
        b9 = com.facebook.login.LoginClient.Result.c.d(com.facebook.login.LoginClient.Result.f14360i, this.f14335g, "User logged in as different Facebook user.", null, null, 8, null);
        p(b9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void l(com.facebook.login.LoginClient.Request request) {
        if (request == null) {
            return;
        }
        if (this.f14335g != null) {
            throw new R1.j("Attempted to authorize while a request is pending.");
        }
        if (!com.facebook.AccessToken.f14030l.g() || n()) {
            this.f14335g = request;
            this.f14329a = z(request);
            W();
        }
    }

    public final void m() {
        com.facebook.login.LoginMethodHandler w9 = w();
        if (w9 != null) {
            w9.l();
        }
    }

    public final boolean n() {
        if (this.f14334f) {
            return true;
        }
        if (o("android.permission.INTERNET") == 0) {
            this.f14334f = true;
            return true;
        }
        androidx.fragment.app.AbstractActivityC0842h v9 = v();
        p(com.facebook.login.LoginClient.Result.c.d(com.facebook.login.LoginClient.Result.f14360i, this.f14335g, v9 != null ? v9.getString(h2.e.f24322c) : null, v9 != null ? v9.getString(h2.e.f24321b) : null, null, 8, null));
        return false;
    }

    public final int o(java.lang.String permission) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permission, "permission");
        androidx.fragment.app.AbstractActivityC0842h v9 = v();
        if (v9 != null) {
            return v9.checkCallingOrSelfPermission(permission);
        }
        return -1;
    }

    public final void p(com.facebook.login.LoginClient.Result outcome) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outcome, "outcome");
        com.facebook.login.LoginMethodHandler w9 = w();
        if (w9 != null) {
            E(w9.p(), outcome, w9.o());
        }
        java.util.Map map = this.f14336h;
        if (map != null) {
            outcome.f14367g = map;
        }
        java.util.Map map2 = this.f14337i;
        if (map2 != null) {
            outcome.f14368h = map2;
        }
        this.f14329a = null;
        this.f14330b = -1;
        this.f14335g = null;
        this.f14336h = null;
        this.f14339k = 0;
        this.f14340l = 0;
        J(outcome);
    }

    public final void q(com.facebook.login.LoginClient.Result outcome) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (outcome.f14362b == null || !com.facebook.AccessToken.f14030l.g()) {
            p(outcome);
        } else {
            Y(outcome);
        }
    }

    public final androidx.fragment.app.AbstractActivityC0842h v() {
        androidx.fragment.app.Fragment fragment = this.f14331c;
        if (fragment != null) {
            return fragment.n();
        }
        return null;
    }

    public final com.facebook.login.LoginMethodHandler w() {
        com.facebook.login.LoginMethodHandler[] loginMethodHandlerArr;
        int i9 = this.f14330b;
        if (i9 < 0 || (loginMethodHandlerArr = this.f14329a) == null) {
            return null;
        }
        return loginMethodHandlerArr[i9];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelableArray(this.f14329a, i9);
        dest.writeInt(this.f14330b);
        dest.writeParcelable(this.f14335g, i9);
        n2.W.J0(dest, this.f14336h);
        n2.W.J0(dest, this.f14337i);
    }

    public final androidx.fragment.app.Fragment y() {
        return this.f14331c;
    }

    public com.facebook.login.LoginMethodHandler[] z(com.facebook.login.LoginClient.Request request) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        com.facebook.login.n v9 = request.v();
        if (!request.F()) {
            if (v9.d()) {
                arrayList.add(new com.facebook.login.GetTokenLoginMethodHandler(this));
            }
            if (!com.facebook.e.f14213s && v9.f()) {
                arrayList.add(new com.facebook.login.KatanaProxyLoginMethodHandler(this));
            }
        } else if (!com.facebook.e.f14213s && v9.e()) {
            arrayList.add(new com.facebook.login.InstagramAppLoginMethodHandler(this));
        }
        if (v9.b()) {
            arrayList.add(new com.facebook.login.CustomTabLoginMethodHandler(this));
        }
        if (v9.g()) {
            arrayList.add(new com.facebook.login.WebViewLoginMethodHandler(this));
        }
        if (!request.F() && v9.c()) {
            arrayList.add(new com.facebook.login.DeviceAuthMethodHandler(this));
        }
        return (com.facebook.login.LoginMethodHandler[]) arrayList.toArray(new com.facebook.login.LoginMethodHandler[0]);
    }

    public LoginClient(android.os.Parcel source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        this.f14330b = -1;
        android.os.Parcelable[] readParcelableArray = source.readParcelableArray(com.facebook.login.LoginMethodHandler.class.getClassLoader());
        readParcelableArray = readParcelableArray == null ? new android.os.Parcelable[0] : readParcelableArray;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int length = readParcelableArray.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                break;
            }
            android.os.Parcelable parcelable = readParcelableArray[i9];
            com.facebook.login.LoginMethodHandler loginMethodHandler = parcelable instanceof com.facebook.login.LoginMethodHandler ? (com.facebook.login.LoginMethodHandler) parcelable : null;
            if (loginMethodHandler != null) {
                loginMethodHandler.B(this);
            }
            if (loginMethodHandler != null) {
                arrayList.add(loginMethodHandler);
            }
            i9++;
        }
        this.f14329a = (com.facebook.login.LoginMethodHandler[]) arrayList.toArray(new com.facebook.login.LoginMethodHandler[0]);
        this.f14330b = source.readInt();
        this.f14335g = (com.facebook.login.LoginClient.Request) source.readParcelable(com.facebook.login.LoginClient.Request.class.getClassLoader());
        java.util.Map u02 = n2.W.u0(source);
        this.f14336h = u02 != null ? kotlin.collections.F.v(u02) : null;
        java.util.Map u03 = n2.W.u0(source);
        this.f14337i = u03 != null ? kotlin.collections.F.v(u03) : null;
    }
}
