package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();

    /* renamed from: v, reason: collision with root package name */
    public static final com.google.android.gms.common.util.e f12557v = h.d();

    /* renamed from: a, reason: collision with root package name */
    private final String f12558a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12559b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12560c;

    /* renamed from: d, reason: collision with root package name */
    private final String f12561d;

    /* renamed from: e, reason: collision with root package name */
    private final Uri f12562e;

    /* renamed from: f, reason: collision with root package name */
    private String f12563f;

    /* renamed from: g, reason: collision with root package name */
    private final long f12564g;

    /* renamed from: h, reason: collision with root package name */
    private final String f12565h;

    /* renamed from: i, reason: collision with root package name */
    final List f12566i;

    /* renamed from: j, reason: collision with root package name */
    private final String f12567j;

    /* renamed from: k, reason: collision with root package name */
    private final String f12568k;

    /* renamed from: l, reason: collision with root package name */
    private final Set f12569l = new HashSet();

    GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j5, String str6, List list, String str7, String str8) {
        this.f12558a = str;
        this.f12559b = str2;
        this.f12560c = str3;
        this.f12561d = str4;
        this.f12562e = uri;
        this.f12563f = str5;
        this.f12564g = j5;
        this.f12565h = str6;
        this.f12566i = list;
        this.f12567j = str7;
        this.f12568k = str8;
    }

    public static GoogleSignInAccount I2() {
        return X2(new Account("<<default account>>", "com.google"), new HashSet());
    }

    public static GoogleSignInAccount T2(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l5, String str7, Set set) {
        return new GoogleSignInAccount(str, str2, str3, str4, uri, null, l5.longValue(), AbstractC2546k.f(str7), new ArrayList((Collection) AbstractC2546k.l(set)), str5, str6);
    }

    public static GoogleSignInAccount U2(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        Uri parse = !TextUtils.isEmpty(optString) ? Uri.parse(optString) : null;
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            hashSet.add(new Scope(jSONArray.getString(i5)));
        }
        GoogleSignInAccount T22 = T2(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, parse, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        T22.f12563f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return T22;
    }

    private static GoogleSignInAccount X2(Account account, Set set) {
        return T2(null, null, account.name, null, null, null, null, 0L, account.name, set);
    }

    public Account J2() {
        String str = this.f12560c;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public String K2() {
        return this.f12560c;
    }

    public String L2() {
        return this.f12568k;
    }

    public String M2() {
        return this.f12567j;
    }

    public String N2() {
        return this.f12558a;
    }

    public String O2() {
        return this.f12559b;
    }

    public Uri P2() {
        return this.f12562e;
    }

    public Set Q2() {
        HashSet hashSet = new HashSet(this.f12566i);
        hashSet.addAll(this.f12569l);
        return hashSet;
    }

    public String R2() {
        return this.f12563f;
    }

    public boolean S2() {
        return f12557v.a() / 1000 >= this.f12564g + (-300);
    }

    public final String V2() {
        return this.f12565h;
    }

    public final String W2() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (N2() != null) {
                jSONObject.put("id", N2());
            }
            if (O2() != null) {
                jSONObject.put("tokenId", O2());
            }
            if (K2() != null) {
                jSONObject.put("email", K2());
            }
            if (k() != null) {
                jSONObject.put("displayName", k());
            }
            if (M2() != null) {
                jSONObject.put("givenName", M2());
            }
            if (L2() != null) {
                jSONObject.put("familyName", L2());
            }
            Uri P22 = P2();
            if (P22 != null) {
                jSONObject.put("photoUrl", P22.toString());
            }
            if (R2() != null) {
                jSONObject.put("serverAuthCode", R2());
            }
            jSONObject.put("expirationTime", this.f12564g);
            jSONObject.put("obfuscatedIdentifier", this.f12565h);
            JSONArray jSONArray = new JSONArray();
            List list = this.f12566i;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: s3.c
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).I2().compareTo(((Scope) obj2).I2());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.I2());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e5) {
            throw new RuntimeException(e5);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f12565h.equals(this.f12565h) && googleSignInAccount.Q2().equals(Q2());
    }

    public int hashCode() {
        return ((this.f12565h.hashCode() + 527) * 31) + Q2().hashCode();
    }

    public String k() {
        return this.f12561d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, N2(), false);
        A3.b.w(parcel, 3, O2(), false);
        A3.b.w(parcel, 4, K2(), false);
        A3.b.w(parcel, 5, k(), false);
        A3.b.u(parcel, 6, P2(), i5, false);
        A3.b.w(parcel, 7, R2(), false);
        A3.b.r(parcel, 8, this.f12564g);
        A3.b.w(parcel, 9, this.f12565h, false);
        A3.b.A(parcel, 10, this.f12566i, false);
        A3.b.w(parcel, 11, M2(), false);
        A3.b.w(parcel, 12, L2(), false);
        A3.b.b(parcel, a5);
    }
}
