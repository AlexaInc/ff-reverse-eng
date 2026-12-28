package com.facebook;

import R1.B;
import R1.EnumC0328c;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.i;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import n2.X;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AccessToken implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AccessToken> CREATOR;

    /* renamed from: l, reason: collision with root package name */
    public static final c f10947l = new c(null);

    /* renamed from: v, reason: collision with root package name */
    private static final Date f10948v;

    /* renamed from: w, reason: collision with root package name */
    private static final Date f10949w;

    /* renamed from: x, reason: collision with root package name */
    private static final Date f10950x;

    /* renamed from: y, reason: collision with root package name */
    private static final EnumC0328c f10951y;

    /* renamed from: a, reason: collision with root package name */
    private final Date f10952a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f10953b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f10954c;

    /* renamed from: d, reason: collision with root package name */
    private final Set f10955d;

    /* renamed from: e, reason: collision with root package name */
    private final String f10956e;

    /* renamed from: f, reason: collision with root package name */
    private final EnumC0328c f10957f;

    /* renamed from: g, reason: collision with root package name */
    private final Date f10958g;

    /* renamed from: h, reason: collision with root package name */
    private final String f10959h;

    /* renamed from: i, reason: collision with root package name */
    private final String f10960i;

    /* renamed from: j, reason: collision with root package name */
    private final Date f10961j;

    /* renamed from: k, reason: collision with root package name */
    private final String f10962k;

    public interface a {
        void a(R1.j jVar);

        void b(AccessToken accessToken);
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccessToken createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new AccessToken(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AccessToken[] newArray(int i5) {
            return new AccessToken[i5];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccessToken a(AccessToken accessToken) {
            Intrinsics.checkNotNullParameter(accessToken, "current");
            return new AccessToken(accessToken.z(), accessToken.O(), accessToken.B(), accessToken.w(), accessToken.o(), accessToken.p(), accessToken.y(), new Date(), new Date(), accessToken.n(), null, 1024, null);
        }

        public final AccessToken b(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
            if (jSONObject.getInt("version") > 1) {
                throw new R1.j("Unknown AccessToken serialization format.");
            }
            String string = jSONObject.getString("token");
            Date date = new Date(jSONObject.getLong("expires_at"));
            JSONArray jSONArray = jSONObject.getJSONArray("permissions");
            JSONArray jSONArray2 = jSONObject.getJSONArray("declined_permissions");
            JSONArray optJSONArray = jSONObject.optJSONArray("expired_permissions");
            Date date2 = new Date(jSONObject.getLong("last_refresh"));
            String string2 = jSONObject.getString("source");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            EnumC0328c valueOf = EnumC0328c.valueOf(string2);
            String string3 = jSONObject.getString("application_id");
            String string4 = jSONObject.getString("user_id");
            Date date3 = new Date(jSONObject.optLong("data_access_expiration_time", 0L));
            String optString = jSONObject.optString("graph_domain", null);
            Intrinsics.c(string);
            Intrinsics.c(string3);
            Intrinsics.c(string4);
            Intrinsics.c(jSONArray);
            List h02 = W.h0(jSONArray);
            Intrinsics.c(jSONArray2);
            return new AccessToken(string, string3, string4, h02, W.h0(jSONArray2), optJSONArray == null ? new ArrayList() : W.h0(optJSONArray), valueOf, date, date2, date3, optString);
        }

        public final AccessToken c(Bundle bundle) {
            String string;
            AccessToken accessToken;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            List f5 = f(bundle, "com.facebook.TokenCachingStrategy.Permissions");
            List f6 = f(bundle, "com.facebook.TokenCachingStrategy.DeclinedPermissions");
            List f7 = f(bundle, "com.facebook.TokenCachingStrategy.ExpiredPermissions");
            i.a aVar = i.f11170c;
            String a5 = aVar.a(bundle);
            if (W.d0(a5)) {
                a5 = e.m();
            }
            String str = a5;
            String f8 = aVar.f(bundle);
            if (f8 == null) {
                return null;
            }
            JSONObject f9 = W.f(f8);
            if (f9 != null) {
                try {
                    string = f9.getString("id");
                    accessToken = null;
                } catch (JSONException unused) {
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
            return new AccessToken(f8, str, string, f5, f6, f7, aVar.e(bundle), aVar.c(bundle), aVar.d(bundle), null, null, 1024, null);
        }

        public final void d() {
            AccessToken i5 = com.facebook.d.f11096f.e().i();
            if (i5 != null) {
                i(a(i5));
            }
        }

        public final AccessToken e() {
            return com.facebook.d.f11096f.e().i();
        }

        public final List f(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
            if (stringArrayList == null) {
                return CollectionsKt.k();
            }
            List unmodifiableList = DesugarCollections.unmodifiableList(new ArrayList(stringArrayList));
            Intrinsics.c(unmodifiableList);
            return unmodifiableList;
        }

        public final boolean g() {
            AccessToken i5 = com.facebook.d.f11096f.e().i();
            return (i5 == null || i5.C()) ? false : true;
        }

        public final void h(a aVar) {
            com.facebook.d.f11096f.e().k(aVar);
        }

        public final void i(AccessToken accessToken) {
            com.facebook.d.f11096f.e().r(accessToken);
        }

        private c() {
        }
    }

    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10963a;

        static {
            int[] iArr = new int[EnumC0328c.values().length];
            try {
                iArr[EnumC0328c.f2231c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0328c.f2235g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0328c.f2234f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10963a = iArr;
        }
    }

    static {
        Date date = new Date(Long.MAX_VALUE);
        f10948v = date;
        f10949w = date;
        f10950x = new Date();
        f10951y = EnumC0328c.f2231c;
        CREATOR = new b();
    }

    public /* synthetic */ AccessToken(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, EnumC0328c enumC0328c, Date date, Date date2, Date date3, String str4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, collection, collection2, collection3, enumC0328c, date, date2, date3, (i5 & 1024) != 0 ? "facebook" : str4);
    }

    public static final void D(AccessToken accessToken) {
        f10947l.i(accessToken);
    }

    private final String F() {
        return e.H(B.f2207b) ? this.f10956e : "ACCESS_TOKEN_REMOVED";
    }

    private final void i(StringBuilder sb) {
        sb.append(" permissions:");
        sb.append("[");
        sb.append(TextUtils.join(", ", this.f10953b));
        sb.append("]");
    }

    private final EnumC0328c l(EnumC0328c enumC0328c, String str) {
        if (str == null || !str.equals("instagram")) {
            return enumC0328c;
        }
        int i5 = d.f10963a[enumC0328c.ordinal()];
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? enumC0328c : EnumC0328c.f2241v : EnumC0328c.f2240l : EnumC0328c.f2239k;
    }

    public static final AccessToken m() {
        return f10947l.e();
    }

    public final String B() {
        return this.f10960i;
    }

    public final boolean C() {
        return new Date().after(this.f10952a);
    }

    public final JSONObject E() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f10956e);
        jSONObject.put("expires_at", this.f10952a.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.f10953b));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f10954c));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f10955d));
        jSONObject.put("last_refresh", this.f10958g.getTime());
        jSONObject.put("source", this.f10957f.name());
        jSONObject.put("application_id", this.f10959h);
        jSONObject.put("user_id", this.f10960i);
        jSONObject.put("data_access_expiration_time", this.f10961j.getTime());
        String str = this.f10962k;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    public final String O() {
        return this.f10959h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) obj;
        if (Intrinsics.a(this.f10952a, accessToken.f10952a) && Intrinsics.a(this.f10953b, accessToken.f10953b) && Intrinsics.a(this.f10954c, accessToken.f10954c) && Intrinsics.a(this.f10955d, accessToken.f10955d) && Intrinsics.a(this.f10956e, accessToken.f10956e) && this.f10957f == accessToken.f10957f && Intrinsics.a(this.f10958g, accessToken.f10958g) && Intrinsics.a(this.f10959h, accessToken.f10959h) && Intrinsics.a(this.f10960i, accessToken.f10960i) && Intrinsics.a(this.f10961j, accessToken.f10961j)) {
            String str = this.f10962k;
            String str2 = accessToken.f10962k;
            if (str == null ? str2 == null : Intrinsics.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((((((((((((((527 + this.f10952a.hashCode()) * 31) + this.f10953b.hashCode()) * 31) + this.f10954c.hashCode()) * 31) + this.f10955d.hashCode()) * 31) + this.f10956e.hashCode()) * 31) + this.f10957f.hashCode()) * 31) + this.f10958g.hashCode()) * 31) + this.f10959h.hashCode()) * 31) + this.f10960i.hashCode()) * 31) + this.f10961j.hashCode()) * 31;
        String str = this.f10962k;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final Date n() {
        return this.f10961j;
    }

    public final Set o() {
        return this.f10954c;
    }

    public final Set p() {
        return this.f10955d;
    }

    public final Date q() {
        return this.f10952a;
    }

    public final String r() {
        return this.f10962k;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{AccessToken");
        sb.append(" token:");
        sb.append(F());
        i(sb);
        sb.append("}");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final Date v() {
        return this.f10958g;
    }

    public final Set w() {
        return this.f10953b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeLong(this.f10952a.getTime());
        parcel.writeStringList(new ArrayList(this.f10953b));
        parcel.writeStringList(new ArrayList(this.f10954c));
        parcel.writeStringList(new ArrayList(this.f10955d));
        parcel.writeString(this.f10956e);
        parcel.writeString(this.f10957f.name());
        parcel.writeLong(this.f10958g.getTime());
        parcel.writeString(this.f10959h);
        parcel.writeString(this.f10960i);
        parcel.writeLong(this.f10961j.getTime());
        parcel.writeString(this.f10962k);
    }

    public final EnumC0328c y() {
        return this.f10957f;
    }

    public final String z() {
        return this.f10956e;
    }

    public AccessToken(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, EnumC0328c enumC0328c, Date date, Date date2, Date date3, String str4) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str2, "applicationId");
        Intrinsics.checkNotNullParameter(str3, "userId");
        X.j(str, "accessToken");
        X.j(str2, "applicationId");
        X.j(str3, "userId");
        this.f10952a = date == null ? f10949w : date;
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(...)");
        this.f10953b = unmodifiableSet;
        Set unmodifiableSet2 = DesugarCollections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(unmodifiableSet2, "unmodifiableSet(...)");
        this.f10954c = unmodifiableSet2;
        Set unmodifiableSet3 = DesugarCollections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(unmodifiableSet3, "unmodifiableSet(...)");
        this.f10955d = unmodifiableSet3;
        this.f10956e = str;
        this.f10957f = l(enumC0328c == null ? f10951y : enumC0328c, str4);
        this.f10958g = date2 == null ? f10950x : date2;
        this.f10959h = str2;
        this.f10960i = str3;
        this.f10961j = (date3 == null || date3.getTime() == 0) ? f10949w : date3;
        this.f10962k = str4 == null ? "facebook" : str4;
    }

    public AccessToken(Parcel parcel) {
        EnumC0328c enumC0328c;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f10952a = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(...)");
        this.f10953b = unmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet2 = DesugarCollections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(unmodifiableSet2, "unmodifiableSet(...)");
        this.f10954c = unmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set unmodifiableSet3 = DesugarCollections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(unmodifiableSet3, "unmodifiableSet(...)");
        this.f10955d = unmodifiableSet3;
        this.f10956e = X.n(parcel.readString(), "token");
        String readString = parcel.readString();
        if (readString != null) {
            enumC0328c = EnumC0328c.valueOf(readString);
        } else {
            enumC0328c = f10951y;
        }
        this.f10957f = enumC0328c;
        this.f10958g = new Date(parcel.readLong());
        this.f10959h = X.n(parcel.readString(), "applicationId");
        this.f10960i = X.n(parcel.readString(), "userId");
        this.f10961j = new Date(parcel.readLong());
        this.f10962k = parcel.readString();
    }
}
