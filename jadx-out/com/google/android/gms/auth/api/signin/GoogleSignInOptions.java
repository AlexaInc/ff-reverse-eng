package com.google.android.gms.auth.api.signin;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class GoogleSignInOptions extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.api.a.d, com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.GoogleSignInOptions> CREATOR;

    /* renamed from: X, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope f15653X;

    /* renamed from: Y, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope f15654Y;

    /* renamed from: Z, reason: collision with root package name */
    private static final java.util.Comparator f15655Z;

    /* renamed from: l, reason: collision with root package name */
    public static final com.google.android.gms.auth.api.signin.GoogleSignInOptions f15656l;

    /* renamed from: v, reason: collision with root package name */
    public static final com.google.android.gms.auth.api.signin.GoogleSignInOptions f15657v;

    /* renamed from: w, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope f15658w = new com.google.android.gms.common.api.Scope("profile");

    /* renamed from: x, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope f15659x = new com.google.android.gms.common.api.Scope("email");

    /* renamed from: y, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope f15660y = new com.google.android.gms.common.api.Scope("openid");

    /* renamed from: a, reason: collision with root package name */
    final int f15661a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.ArrayList f15662b;

    /* renamed from: c, reason: collision with root package name */
    private android.accounts.Account f15663c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f15664d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f15665e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f15666f;

    /* renamed from: g, reason: collision with root package name */
    private java.lang.String f15667g;

    /* renamed from: h, reason: collision with root package name */
    private java.lang.String f15668h;

    /* renamed from: i, reason: collision with root package name */
    private java.util.ArrayList f15669i;

    /* renamed from: j, reason: collision with root package name */
    private java.lang.String f15670j;

    /* renamed from: k, reason: collision with root package name */
    private java.util.Map f15671k;

    static {
        com.google.android.gms.common.api.Scope scope = new com.google.android.gms.common.api.Scope("https://www.googleapis.com/auth/games_lite");
        f15653X = scope;
        f15654Y = new com.google.android.gms.common.api.Scope("https://www.googleapis.com/auth/games");
        com.google.android.gms.auth.api.signin.GoogleSignInOptions.a aVar = new com.google.android.gms.auth.api.signin.GoogleSignInOptions.a();
        aVar.c();
        aVar.e();
        f15656l = aVar.a();
        com.google.android.gms.auth.api.signin.GoogleSignInOptions.a aVar2 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions.a();
        aVar2.f(scope, new com.google.android.gms.common.api.Scope[0]);
        f15657v = aVar2.a();
        CREATOR = new com.google.android.gms.auth.api.signin.e();
        f15655Z = new com.google.android.gms.auth.api.signin.d();
    }

    public static com.google.android.gms.auth.api.signin.GoogleSignInOptions R2(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
        java.util.HashSet hashSet = new java.util.HashSet();
        org.json.JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            hashSet.add(new com.google.android.gms.common.api.Scope(jSONArray.getString(i9)));
        }
        java.lang.String optString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new com.google.android.gms.auth.api.signin.GoogleSignInOptions(3, new java.util.ArrayList(hashSet), !android.text.TextUtils.isEmpty(optString) ? new android.accounts.Account(optString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new java.util.HashMap(), (java.lang.String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.util.Map c3(java.util.List list) {
        java.util.HashMap hashMap = new java.util.HashMap();
        if (list != null) {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable) it.next();
                hashMap.put(java.lang.Integer.valueOf(googleSignInOptionsExtensionParcelable.getType()), googleSignInOptionsExtensionParcelable);
            }
        }
        return hashMap;
    }

    public android.accounts.Account I2() {
        return this.f15663c;
    }

    public java.util.ArrayList J2() {
        return this.f15669i;
    }

    public java.lang.String K2() {
        return this.f15670j;
    }

    public java.util.ArrayList L2() {
        return new java.util.ArrayList(this.f15662b);
    }

    public java.lang.String M2() {
        return this.f15667g;
    }

    public boolean N2() {
        return this.f15666f;
    }

    public boolean O2() {
        return this.f15664d;
    }

    public boolean P2() {
        return this.f15665e;
    }

    public final java.lang.String V2() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            org.json.JSONArray jSONArray = new org.json.JSONArray();
            java.util.Collections.sort(this.f15662b, f15655Z);
            java.util.ArrayList arrayList = this.f15662b;
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                jSONArray.put(((com.google.android.gms.common.api.Scope) obj).I2());
            }
            jSONObject.put("scopes", jSONArray);
            android.accounts.Account account = this.f15663c;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.f15664d);
            jSONObject.put("forceCodeForRefreshToken", this.f15666f);
            jSONObject.put("serverAuthRequested", this.f15665e);
            if (!android.text.TextUtils.isEmpty(this.f15667g)) {
                jSONObject.put("serverClientId", this.f15667g);
            }
            if (!android.text.TextUtils.isEmpty(this.f15668h)) {
                jSONObject.put("hostedDomain", this.f15668h);
            }
            return jSONObject.toString();
        } catch (org.json.JSONException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0048, code lost:
    
        if (r1.equals(r4.I2()) != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r4     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r1 = r3.f15669i     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.isEmpty()     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
            java.util.ArrayList r1 = r4.f15669i     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.isEmpty()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L18
            goto L90
        L18:
            java.util.ArrayList r1 = r3.f15662b     // Catch: java.lang.ClassCastException -> L90
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r2 = r4.L2()     // Catch: java.lang.ClassCastException -> L90
            int r2 = r2.size()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            java.util.ArrayList r1 = r3.f15662b     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r2 = r4.L2()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.containsAll(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L35
            goto L90
        L35:
            android.accounts.Account r1 = r3.f15663c     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L40
            android.accounts.Account r1 = r4.I2()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L90
            goto L4a
        L40:
            android.accounts.Account r2 = r4.I2()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
        L4a:
            java.lang.String r1 = r3.f15667g     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L5d
            java.lang.String r1 = r4.M2()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
            goto L6a
        L5d:
            java.lang.String r1 = r3.f15667g     // Catch: java.lang.ClassCastException -> L90
            java.lang.String r2 = r4.M2()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L6a
            goto L90
        L6a:
            boolean r1 = r3.f15666f     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.N2()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            boolean r1 = r3.f15664d     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.O2()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            boolean r1 = r3.f15665e     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.P2()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            java.lang.String r1 = r3.f15670j     // Catch: java.lang.ClassCastException -> L90
            java.lang.String r4 = r4.K2()     // Catch: java.lang.ClassCastException -> L90
            boolean r4 = android.text.TextUtils.equals(r1, r4)     // Catch: java.lang.ClassCastException -> L90
            if (r4 == 0) goto L90
            r4 = 1
            return r4
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = this.f15662b;
        int size = arrayList2.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(((com.google.android.gms.common.api.Scope) arrayList2.get(i9)).I2());
        }
        java.util.Collections.sort(arrayList);
        t3.C3265a c3265a = new t3.C3265a();
        c3265a.a(arrayList);
        c3265a.a(this.f15663c);
        c3265a.a(this.f15667g);
        c3265a.c(this.f15666f);
        c3265a.c(this.f15664d);
        c3265a.c(this.f15665e);
        c3265a.a(this.f15670j);
        return c3265a.b();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f15661a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.A(parcel, 2, L2(), false);
        A3.b.u(parcel, 3, I2(), i9, false);
        A3.b.c(parcel, 4, O2());
        A3.b.c(parcel, 5, P2());
        A3.b.c(parcel, 6, N2());
        A3.b.w(parcel, 7, M2(), false);
        A3.b.w(parcel, 8, this.f15668h, false);
        A3.b.A(parcel, 9, J2(), false);
        A3.b.w(parcel, 10, K2(), false);
        A3.b.b(parcel, a9);
    }

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private java.util.Set f15672a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f15673b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f15674c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f15675d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.String f15676e;

        /* renamed from: f, reason: collision with root package name */
        private android.accounts.Account f15677f;

        /* renamed from: g, reason: collision with root package name */
        private java.lang.String f15678g;

        /* renamed from: h, reason: collision with root package name */
        private java.util.Map f15679h;

        /* renamed from: i, reason: collision with root package name */
        private java.lang.String f15680i;

        public a() {
            this.f15672a = new java.util.HashSet();
            this.f15679h = new java.util.HashMap();
        }

        private final java.lang.String h(java.lang.String str) {
            z3.AbstractC3519k.f(str);
            java.lang.String str2 = this.f15676e;
            boolean z9 = true;
            if (str2 != null && !str2.equals(str)) {
                z9 = false;
            }
            z3.AbstractC3519k.b(z9, "two different server client ids provided");
            return str;
        }

        public com.google.android.gms.auth.api.signin.GoogleSignInOptions a() {
            if (this.f15672a.contains(com.google.android.gms.auth.api.signin.GoogleSignInOptions.f15654Y)) {
                java.util.Set set = this.f15672a;
                com.google.android.gms.common.api.Scope scope = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f15653X;
                if (set.contains(scope)) {
                    this.f15672a.remove(scope);
                }
            }
            if (this.f15675d && (this.f15677f == null || !this.f15672a.isEmpty())) {
                c();
            }
            return new com.google.android.gms.auth.api.signin.GoogleSignInOptions(new java.util.ArrayList(this.f15672a), this.f15677f, this.f15675d, this.f15673b, this.f15674c, this.f15676e, this.f15678g, this.f15679h, this.f15680i);
        }

        public com.google.android.gms.auth.api.signin.GoogleSignInOptions.a b() {
            this.f15672a.add(com.google.android.gms.auth.api.signin.GoogleSignInOptions.f15659x);
            return this;
        }

        public com.google.android.gms.auth.api.signin.GoogleSignInOptions.a c() {
            this.f15672a.add(com.google.android.gms.auth.api.signin.GoogleSignInOptions.f15660y);
            return this;
        }

        public com.google.android.gms.auth.api.signin.GoogleSignInOptions.a d(java.lang.String str) {
            this.f15675d = true;
            h(str);
            this.f15676e = str;
            return this;
        }

        public com.google.android.gms.auth.api.signin.GoogleSignInOptions.a e() {
            this.f15672a.add(com.google.android.gms.auth.api.signin.GoogleSignInOptions.f15658w);
            return this;
        }

        public com.google.android.gms.auth.api.signin.GoogleSignInOptions.a f(com.google.android.gms.common.api.Scope scope, com.google.android.gms.common.api.Scope... scopeArr) {
            this.f15672a.add(scope);
            this.f15672a.addAll(java.util.Arrays.asList(scopeArr));
            return this;
        }

        public com.google.android.gms.auth.api.signin.GoogleSignInOptions.a g(java.lang.String str) {
            this.f15680i = str;
            return this;
        }

        public a(com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions) {
            this.f15672a = new java.util.HashSet();
            this.f15679h = new java.util.HashMap();
            z3.AbstractC3519k.l(googleSignInOptions);
            this.f15672a = new java.util.HashSet(googleSignInOptions.f15662b);
            this.f15673b = googleSignInOptions.f15665e;
            this.f15674c = googleSignInOptions.f15666f;
            this.f15675d = googleSignInOptions.f15664d;
            this.f15676e = googleSignInOptions.f15667g;
            this.f15677f = googleSignInOptions.f15663c;
            this.f15678g = googleSignInOptions.f15668h;
            this.f15679h = com.google.android.gms.auth.api.signin.GoogleSignInOptions.c3(googleSignInOptions.f15669i);
            this.f15680i = googleSignInOptions.f15670j;
        }
    }

    GoogleSignInOptions(int i9, java.util.ArrayList arrayList, android.accounts.Account account, boolean z9, boolean z10, boolean z11, java.lang.String str, java.lang.String str2, java.util.ArrayList arrayList2, java.lang.String str3) {
        this(i9, arrayList, account, z9, z10, z11, str, str2, c3(arrayList2), str3);
    }

    private GoogleSignInOptions(int i9, java.util.ArrayList arrayList, android.accounts.Account account, boolean z9, boolean z10, boolean z11, java.lang.String str, java.lang.String str2, java.util.Map map, java.lang.String str3) {
        this.f15661a = i9;
        this.f15662b = arrayList;
        this.f15663c = account;
        this.f15664d = z9;
        this.f15665e = z10;
        this.f15666f = z11;
        this.f15667g = str;
        this.f15668h = str2;
        this.f15669i = new java.util.ArrayList(map.values());
        this.f15671k = map;
        this.f15670j = str3;
    }
}
