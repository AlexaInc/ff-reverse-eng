package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t3.C2376a;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements a.d, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: X, reason: collision with root package name */
    public static final Scope f12570X;

    /* renamed from: Y, reason: collision with root package name */
    public static final Scope f12571Y;

    /* renamed from: Z, reason: collision with root package name */
    private static final Comparator f12572Z;

    /* renamed from: l, reason: collision with root package name */
    public static final GoogleSignInOptions f12573l;

    /* renamed from: v, reason: collision with root package name */
    public static final GoogleSignInOptions f12574v;

    /* renamed from: w, reason: collision with root package name */
    public static final Scope f12575w = new Scope("profile");

    /* renamed from: x, reason: collision with root package name */
    public static final Scope f12576x = new Scope("email");

    /* renamed from: y, reason: collision with root package name */
    public static final Scope f12577y = new Scope("openid");

    /* renamed from: a, reason: collision with root package name */
    final int f12578a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f12579b;

    /* renamed from: c, reason: collision with root package name */
    private Account f12580c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f12581d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f12582e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f12583f;

    /* renamed from: g, reason: collision with root package name */
    private String f12584g;

    /* renamed from: h, reason: collision with root package name */
    private String f12585h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f12586i;

    /* renamed from: j, reason: collision with root package name */
    private String f12587j;

    /* renamed from: k, reason: collision with root package name */
    private Map f12588k;

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f12570X = scope;
        f12571Y = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.c();
        aVar.e();
        f12573l = aVar.a();
        a aVar2 = new a();
        aVar2.f(scope, new Scope[0]);
        f12574v = aVar2.a();
        CREATOR = new e();
        f12572Z = new d();
    }

    public static GoogleSignInOptions R2(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            hashSet.add(new Scope(jSONArray.getString(i5)));
        }
        String optString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(optString) ? new Account(optString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map c3(List list) {
        HashMap hashMap = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                hashMap.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.getType()), googleSignInOptionsExtensionParcelable);
            }
        }
        return hashMap;
    }

    public Account I2() {
        return this.f12580c;
    }

    public ArrayList J2() {
        return this.f12586i;
    }

    public String K2() {
        return this.f12587j;
    }

    public ArrayList L2() {
        return new ArrayList(this.f12579b);
    }

    public String M2() {
        return this.f12584g;
    }

    public boolean N2() {
        return this.f12583f;
    }

    public boolean O2() {
        return this.f12581d;
    }

    public boolean P2() {
        return this.f12582e;
    }

    public final String V2() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f12579b, f12572Z);
            ArrayList arrayList = this.f12579b;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                jSONArray.put(((Scope) obj).I2());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.f12580c;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.f12581d);
            jSONObject.put("forceCodeForRefreshToken", this.f12583f);
            jSONObject.put("serverAuthRequested", this.f12582e);
            if (!TextUtils.isEmpty(this.f12584g)) {
                jSONObject.put("serverClientId", this.f12584g);
            }
            if (!TextUtils.isEmpty(this.f12585h)) {
                jSONObject.put("hostedDomain", this.f12585h);
            }
            return jSONObject.toString();
        } catch (JSONException e5) {
            throw new RuntimeException(e5);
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
            java.util.ArrayList r1 = r3.f12586i     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.isEmpty()     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
            java.util.ArrayList r1 = r4.f12586i     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.isEmpty()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L18
            goto L90
        L18:
            java.util.ArrayList r1 = r3.f12579b     // Catch: java.lang.ClassCastException -> L90
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r2 = r4.L2()     // Catch: java.lang.ClassCastException -> L90
            int r2 = r2.size()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            java.util.ArrayList r1 = r3.f12579b     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r2 = r4.L2()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.containsAll(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L35
            goto L90
        L35:
            android.accounts.Account r1 = r3.f12580c     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L40
            android.accounts.Account r1 = r4.I2()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L90
            goto L4a
        L40:
            android.accounts.Account r2 = r4.I2()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
        L4a:
            java.lang.String r1 = r3.f12584g     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L5d
            java.lang.String r1 = r4.M2()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
            goto L6a
        L5d:
            java.lang.String r1 = r3.f12584g     // Catch: java.lang.ClassCastException -> L90
            java.lang.String r2 = r4.M2()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L6a
            goto L90
        L6a:
            boolean r1 = r3.f12583f     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.N2()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            boolean r1 = r3.f12581d     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.O2()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            boolean r1 = r3.f12582e     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.P2()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            java.lang.String r1 = r3.f12587j     // Catch: java.lang.ClassCastException -> L90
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
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f12579b;
        int size = arrayList2.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(((Scope) arrayList2.get(i5)).I2());
        }
        Collections.sort(arrayList);
        C2376a c2376a = new C2376a();
        c2376a.a(arrayList);
        c2376a.a(this.f12580c);
        c2376a.a(this.f12584g);
        c2376a.c(this.f12583f);
        c2376a.c(this.f12581d);
        c2376a.c(this.f12582e);
        c2376a.a(this.f12587j);
        return c2376a.b();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12578a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.A(parcel, 2, L2(), false);
        A3.b.u(parcel, 3, I2(), i5, false);
        A3.b.c(parcel, 4, O2());
        A3.b.c(parcel, 5, P2());
        A3.b.c(parcel, 6, N2());
        A3.b.w(parcel, 7, M2(), false);
        A3.b.w(parcel, 8, this.f12585h, false);
        A3.b.A(parcel, 9, J2(), false);
        A3.b.w(parcel, 10, K2(), false);
        A3.b.b(parcel, a5);
    }

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Set f12589a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f12590b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f12591c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f12592d;

        /* renamed from: e, reason: collision with root package name */
        private String f12593e;

        /* renamed from: f, reason: collision with root package name */
        private Account f12594f;

        /* renamed from: g, reason: collision with root package name */
        private String f12595g;

        /* renamed from: h, reason: collision with root package name */
        private Map f12596h;

        /* renamed from: i, reason: collision with root package name */
        private String f12597i;

        public a() {
            this.f12589a = new HashSet();
            this.f12596h = new HashMap();
        }

        private final String h(String str) {
            AbstractC2546k.f(str);
            String str2 = this.f12593e;
            boolean z5 = true;
            if (str2 != null && !str2.equals(str)) {
                z5 = false;
            }
            AbstractC2546k.b(z5, "two different server client ids provided");
            return str;
        }

        public GoogleSignInOptions a() {
            if (this.f12589a.contains(GoogleSignInOptions.f12571Y)) {
                Set set = this.f12589a;
                Scope scope = GoogleSignInOptions.f12570X;
                if (set.contains(scope)) {
                    this.f12589a.remove(scope);
                }
            }
            if (this.f12592d && (this.f12594f == null || !this.f12589a.isEmpty())) {
                c();
            }
            return new GoogleSignInOptions(new ArrayList(this.f12589a), this.f12594f, this.f12592d, this.f12590b, this.f12591c, this.f12593e, this.f12595g, this.f12596h, this.f12597i);
        }

        public a b() {
            this.f12589a.add(GoogleSignInOptions.f12576x);
            return this;
        }

        public a c() {
            this.f12589a.add(GoogleSignInOptions.f12577y);
            return this;
        }

        public a d(String str) {
            this.f12592d = true;
            h(str);
            this.f12593e = str;
            return this;
        }

        public a e() {
            this.f12589a.add(GoogleSignInOptions.f12575w);
            return this;
        }

        public a f(Scope scope, Scope... scopeArr) {
            this.f12589a.add(scope);
            this.f12589a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public a g(String str) {
            this.f12597i = str;
            return this;
        }

        public a(GoogleSignInOptions googleSignInOptions) {
            this.f12589a = new HashSet();
            this.f12596h = new HashMap();
            AbstractC2546k.l(googleSignInOptions);
            this.f12589a = new HashSet(googleSignInOptions.f12579b);
            this.f12590b = googleSignInOptions.f12582e;
            this.f12591c = googleSignInOptions.f12583f;
            this.f12592d = googleSignInOptions.f12581d;
            this.f12593e = googleSignInOptions.f12584g;
            this.f12594f = googleSignInOptions.f12580c;
            this.f12595g = googleSignInOptions.f12585h;
            this.f12596h = GoogleSignInOptions.c3(googleSignInOptions.f12586i);
            this.f12597i = googleSignInOptions.f12587j;
        }
    }

    GoogleSignInOptions(int i5, ArrayList arrayList, Account account, boolean z5, boolean z6, boolean z7, String str, String str2, ArrayList arrayList2, String str3) {
        this(i5, arrayList, account, z5, z6, z7, str, str2, c3(arrayList2), str3);
    }

    private GoogleSignInOptions(int i5, ArrayList arrayList, Account account, boolean z5, boolean z6, boolean z7, String str, String str2, Map map, String str3) {
        this.f12578a = i5;
        this.f12579b = arrayList;
        this.f12580c = account;
        this.f12581d = z5;
        this.f12582e = z6;
        this.f12583f = z7;
        this.f12584g = str;
        this.f12585h = str2;
        this.f12586i = new ArrayList(map.values());
        this.f12588k = map;
        this.f12587j = str3;
    }
}
