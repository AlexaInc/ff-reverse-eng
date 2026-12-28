package com.facebook;

import G7.G;
import Y0.u;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import g.x;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import n2.W;
import n2.X;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AuthenticationTokenClaims implements Parcelable {

    /* renamed from: W0, reason: collision with root package name */
    private final String f10971W0;

    /* renamed from: X, reason: collision with root package name */
    private final Map f10972X;

    /* renamed from: Y, reason: collision with root package name */
    private final Map f10973Y;

    /* renamed from: Z, reason: collision with root package name */
    private final String f10974Z;

    /* renamed from: a, reason: collision with root package name */
    private final String f10975a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10976b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10977c;

    /* renamed from: d, reason: collision with root package name */
    private final String f10978d;

    /* renamed from: e, reason: collision with root package name */
    private final long f10979e;

    /* renamed from: f, reason: collision with root package name */
    private final long f10980f;

    /* renamed from: g, reason: collision with root package name */
    private final String f10981g;

    /* renamed from: h, reason: collision with root package name */
    private final String f10982h;

    /* renamed from: i, reason: collision with root package name */
    private final String f10983i;

    /* renamed from: j, reason: collision with root package name */
    private final String f10984j;

    /* renamed from: k, reason: collision with root package name */
    private final String f10985k;

    /* renamed from: l, reason: collision with root package name */
    private final String f10986l;

    /* renamed from: v, reason: collision with root package name */
    private final String f10987v;

    /* renamed from: w, reason: collision with root package name */
    private final Set f10988w;

    /* renamed from: x, reason: collision with root package name */
    private final String f10989x;

    /* renamed from: y, reason: collision with root package name */
    private final Map f10990y;

    /* renamed from: X0, reason: collision with root package name */
    public static final b f10970X0 = new b(null);

    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenClaims createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new AuthenticationTokenClaims(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenClaims[] newArray(int i5) {
            return new AuthenticationTokenClaims[i5];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(JSONObject jSONObject, String str) {
            Intrinsics.checkNotNullParameter(jSONObject, "<this>");
            Intrinsics.checkNotNullParameter(str, "name");
            if (jSONObject.has(str)) {
                return jSONObject.getString(str);
            }
            return null;
        }

        private b() {
        }
    }

    public AuthenticationTokenClaims(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "encodedClaims");
        Intrinsics.checkNotNullParameter(str2, "expectedNonce");
        X.j(str, "encodedClaims");
        byte[] decode = Base64.decode(str, 8);
        Intrinsics.c(decode);
        JSONObject jSONObject = new JSONObject(new String(decode, Charsets.UTF_8));
        if (!i(jSONObject, str2)) {
            throw new IllegalArgumentException("Invalid claims");
        }
        String string = jSONObject.getString("jti");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f10975a = string;
        String string2 = jSONObject.getString("iss");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.f10976b = string2;
        String string3 = jSONObject.getString("aud");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.f10977c = string3;
        String string4 = jSONObject.getString("nonce");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.f10978d = string4;
        this.f10979e = jSONObject.getLong("exp");
        this.f10980f = jSONObject.getLong("iat");
        String string5 = jSONObject.getString("sub");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        this.f10981g = string5;
        b bVar = f10970X0;
        this.f10982h = bVar.a(jSONObject, "name");
        this.f10983i = bVar.a(jSONObject, "given_name");
        this.f10984j = bVar.a(jSONObject, "middle_name");
        this.f10985k = bVar.a(jSONObject, "family_name");
        this.f10986l = bVar.a(jSONObject, "email");
        this.f10987v = bVar.a(jSONObject, "picture");
        JSONArray optJSONArray = jSONObject.optJSONArray("user_friends");
        this.f10988w = optJSONArray == null ? null : DesugarCollections.unmodifiableSet(W.g0(optJSONArray));
        this.f10989x = bVar.a(jSONObject, "user_birthday");
        JSONObject optJSONObject = jSONObject.optJSONObject("user_age_range");
        this.f10990y = optJSONObject == null ? null : DesugarCollections.unmodifiableMap(W.n(optJSONObject));
        JSONObject optJSONObject2 = jSONObject.optJSONObject("user_hometown");
        this.f10972X = optJSONObject2 == null ? null : DesugarCollections.unmodifiableMap(W.o(optJSONObject2));
        JSONObject optJSONObject3 = jSONObject.optJSONObject("user_location");
        this.f10973Y = optJSONObject3 != null ? DesugarCollections.unmodifiableMap(W.o(optJSONObject3)) : null;
        this.f10974Z = bVar.a(jSONObject, "user_gender");
        this.f10971W0 = bVar.a(jSONObject, "user_link");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(new java.net.URL(r1).getHost(), "www.facebook.com") == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean i(org.json.JSONObject r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "jti"
            java.lang.String r1 = r7.optString(r1)
            kotlin.jvm.internal.Intrinsics.c(r1)
            int r1 = r1.length()
            if (r1 != 0) goto L14
            return r0
        L14:
            java.lang.String r1 = "iss"
            java.lang.String r1 = r7.optString(r1)     // Catch: java.net.MalformedURLException -> Lc4
            kotlin.jvm.internal.Intrinsics.c(r1)     // Catch: java.net.MalformedURLException -> Lc4
            int r2 = r1.length()     // Catch: java.net.MalformedURLException -> Lc4
            if (r2 != 0) goto L24
            goto L46
        L24:
            java.net.URL r2 = new java.net.URL     // Catch: java.net.MalformedURLException -> Lc4
            r2.<init>(r1)     // Catch: java.net.MalformedURLException -> Lc4
            java.lang.String r2 = r2.getHost()     // Catch: java.net.MalformedURLException -> Lc4
            java.lang.String r3 = "facebook.com"
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r3)     // Catch: java.net.MalformedURLException -> Lc4
            if (r2 != 0) goto L47
            java.net.URL r2 = new java.net.URL     // Catch: java.net.MalformedURLException -> Lc4
            r2.<init>(r1)     // Catch: java.net.MalformedURLException -> Lc4
            java.lang.String r1 = r2.getHost()     // Catch: java.net.MalformedURLException -> Lc4
            java.lang.String r2 = "www.facebook.com"
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r2)     // Catch: java.net.MalformedURLException -> Lc4
            if (r1 != 0) goto L47
        L46:
            return r0
        L47:
            java.lang.String r1 = "aud"
            java.lang.String r1 = r7.optString(r1)
            kotlin.jvm.internal.Intrinsics.c(r1)
            int r2 = r1.length()
            if (r2 != 0) goto L57
            goto L61
        L57:
            java.lang.String r2 = com.facebook.e.m()
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r2)
            if (r1 != 0) goto L62
        L61:
            return r0
        L62:
            java.util.Date r1 = new java.util.Date
            java.lang.String r2 = "exp"
            long r2 = r7.optLong(r2)
            r4 = 1000(0x3e8, float:1.401E-42)
            long r4 = (long) r4
            long r2 = r2 * r4
            r1.<init>(r2)
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            boolean r1 = r2.after(r1)
            if (r1 == 0) goto L7e
            return r0
        L7e:
            java.lang.String r1 = "iat"
            long r1 = r7.optLong(r1)
            java.util.Date r3 = new java.util.Date
            long r1 = r1 * r4
            r4 = 600000(0x927c0, double:2.964394E-318)
            long r1 = r1 + r4
            r3.<init>(r1)
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            boolean r1 = r1.after(r3)
            if (r1 == 0) goto L9b
            return r0
        L9b:
            java.lang.String r1 = "sub"
            java.lang.String r1 = r7.optString(r1)
            kotlin.jvm.internal.Intrinsics.c(r1)
            int r1 = r1.length()
            if (r1 != 0) goto Lab
            return r0
        Lab:
            java.lang.String r1 = "nonce"
            java.lang.String r7 = r7.optString(r1)
            kotlin.jvm.internal.Intrinsics.c(r7)
            int r1 = r7.length()
            if (r1 != 0) goto Lbb
            goto Lc1
        Lbb:
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
            if (r7 != 0) goto Lc2
        Lc1:
            return r0
        Lc2:
            r7 = 1
            return r7
        Lc4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.i(org.json.JSONObject, java.lang.String):boolean");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenClaims)) {
            return false;
        }
        AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) obj;
        return Intrinsics.a(this.f10975a, authenticationTokenClaims.f10975a) && Intrinsics.a(this.f10976b, authenticationTokenClaims.f10976b) && Intrinsics.a(this.f10977c, authenticationTokenClaims.f10977c) && Intrinsics.a(this.f10978d, authenticationTokenClaims.f10978d) && this.f10979e == authenticationTokenClaims.f10979e && this.f10980f == authenticationTokenClaims.f10980f && Intrinsics.a(this.f10981g, authenticationTokenClaims.f10981g) && Intrinsics.a(this.f10982h, authenticationTokenClaims.f10982h) && Intrinsics.a(this.f10983i, authenticationTokenClaims.f10983i) && Intrinsics.a(this.f10984j, authenticationTokenClaims.f10984j) && Intrinsics.a(this.f10985k, authenticationTokenClaims.f10985k) && Intrinsics.a(this.f10986l, authenticationTokenClaims.f10986l) && Intrinsics.a(this.f10987v, authenticationTokenClaims.f10987v) && Intrinsics.a(this.f10988w, authenticationTokenClaims.f10988w) && Intrinsics.a(this.f10989x, authenticationTokenClaims.f10989x) && Intrinsics.a(this.f10990y, authenticationTokenClaims.f10990y) && Intrinsics.a(this.f10972X, authenticationTokenClaims.f10972X) && Intrinsics.a(this.f10973Y, authenticationTokenClaims.f10973Y) && Intrinsics.a(this.f10974Z, authenticationTokenClaims.f10974Z) && Intrinsics.a(this.f10971W0, authenticationTokenClaims.f10971W0);
    }

    public int hashCode() {
        int hashCode = (((((((((((((527 + this.f10975a.hashCode()) * 31) + this.f10976b.hashCode()) * 31) + this.f10977c.hashCode()) * 31) + this.f10978d.hashCode()) * 31) + u.a(this.f10979e)) * 31) + u.a(this.f10980f)) * 31) + this.f10981g.hashCode()) * 31;
        String str = this.f10982h;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10983i;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10984j;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f10985k;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f10986l;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f10987v;
        int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set set = this.f10988w;
        int hashCode8 = (hashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.f10989x;
        int hashCode9 = (hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map map = this.f10990y;
        int hashCode10 = (hashCode9 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.f10972X;
        int hashCode11 = (hashCode10 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.f10973Y;
        int hashCode12 = (hashCode11 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.f10974Z;
        int hashCode13 = (hashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f10971W0;
        return hashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    public final JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f10975a);
        jSONObject.put("iss", this.f10976b);
        jSONObject.put("aud", this.f10977c);
        jSONObject.put("nonce", this.f10978d);
        jSONObject.put("exp", this.f10979e);
        jSONObject.put("iat", this.f10980f);
        String str = this.f10981g;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f10982h;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.f10983i;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f10984j;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f10985k;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f10986l;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.f10987v;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        if (this.f10988w != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) this.f10988w));
        }
        String str8 = this.f10989x;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        if (this.f10990y != null) {
            jSONObject.put("user_age_range", new JSONObject(this.f10990y));
        }
        if (this.f10972X != null) {
            jSONObject.put("user_hometown", new JSONObject(this.f10972X));
        }
        if (this.f10973Y != null) {
            jSONObject.put("user_location", new JSONObject(this.f10973Y));
        }
        String str9 = this.f10974Z;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f10971W0;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    public String toString() {
        String jSONObject = l().toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeString(this.f10975a);
        parcel.writeString(this.f10976b);
        parcel.writeString(this.f10977c);
        parcel.writeString(this.f10978d);
        parcel.writeLong(this.f10979e);
        parcel.writeLong(this.f10980f);
        parcel.writeString(this.f10981g);
        parcel.writeString(this.f10982h);
        parcel.writeString(this.f10983i);
        parcel.writeString(this.f10984j);
        parcel.writeString(this.f10985k);
        parcel.writeString(this.f10986l);
        parcel.writeString(this.f10987v);
        if (this.f10988w == null) {
            parcel.writeStringList(null);
        } else {
            parcel.writeStringList(new ArrayList(this.f10988w));
        }
        parcel.writeString(this.f10989x);
        parcel.writeMap(this.f10990y);
        parcel.writeMap(this.f10972X);
        parcel.writeMap(this.f10973Y);
        parcel.writeString(this.f10974Z);
        parcel.writeString(this.f10971W0);
    }

    public AuthenticationTokenClaims(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f10975a = X.n(parcel.readString(), "jti");
        this.f10976b = X.n(parcel.readString(), "iss");
        this.f10977c = X.n(parcel.readString(), "aud");
        this.f10978d = X.n(parcel.readString(), "nonce");
        this.f10979e = parcel.readLong();
        this.f10980f = parcel.readLong();
        this.f10981g = X.n(parcel.readString(), "sub");
        this.f10982h = parcel.readString();
        this.f10983i = parcel.readString();
        this.f10984j = parcel.readString();
        this.f10985k = parcel.readString();
        this.f10986l = parcel.readString();
        this.f10987v = parcel.readString();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        this.f10988w = createStringArrayList != null ? DesugarCollections.unmodifiableSet(new HashSet(createStringArrayList)) : null;
        this.f10989x = parcel.readString();
        HashMap readHashMap = parcel.readHashMap(G7.m.a.getClass().getClassLoader());
        readHashMap = x.a(readHashMap) ? readHashMap : null;
        this.f10990y = readHashMap != null ? DesugarCollections.unmodifiableMap(readHashMap) : null;
        G g5 = G.a;
        HashMap readHashMap2 = parcel.readHashMap(g5.getClass().getClassLoader());
        readHashMap2 = x.a(readHashMap2) ? readHashMap2 : null;
        this.f10972X = readHashMap2 != null ? DesugarCollections.unmodifiableMap(readHashMap2) : null;
        HashMap readHashMap3 = parcel.readHashMap(g5.getClass().getClassLoader());
        readHashMap3 = x.a(readHashMap3) ? readHashMap3 : null;
        this.f10973Y = readHashMap3 != null ? DesugarCollections.unmodifiableMap(readHashMap3) : null;
        this.f10974Z = parcel.readString();
        this.f10971W0 = parcel.readString();
    }
}
