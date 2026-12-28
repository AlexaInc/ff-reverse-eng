package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.AbstractActivityC0504h;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.CustomTabMainActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.C2218e;
import n2.W;
import n2.X;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class LoginClient implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private LoginMethodHandler[] f11246a;

    /* renamed from: b, reason: collision with root package name */
    private int f11247b;

    /* renamed from: c, reason: collision with root package name */
    private Fragment f11248c;

    /* renamed from: d, reason: collision with root package name */
    private d f11249d;

    /* renamed from: e, reason: collision with root package name */
    private a f11250e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11251f;

    /* renamed from: g, reason: collision with root package name */
    private Request f11252g;

    /* renamed from: h, reason: collision with root package name */
    private Map f11253h;

    /* renamed from: i, reason: collision with root package name */
    private Map f11254i;

    /* renamed from: j, reason: collision with root package name */
    private t f11255j;

    /* renamed from: k, reason: collision with root package name */
    private int f11256k;

    /* renamed from: l, reason: collision with root package name */
    private int f11257l;

    /* renamed from: v, reason: collision with root package name */
    public static final c f11245v = new c(null);

    @NotNull
    public static final Parcelable.Creator<LoginClient> CREATOR = new b();

    @Metadata
    public static final class Request implements Parcelable {

        /* renamed from: X, reason: collision with root package name */
        private final String f11259X;

        /* renamed from: Y, reason: collision with root package name */
        private final EnumC0781a f11260Y;

        /* renamed from: a, reason: collision with root package name */
        private final n f11261a;

        /* renamed from: b, reason: collision with root package name */
        private Set f11262b;

        /* renamed from: c, reason: collision with root package name */
        private final EnumC0784d f11263c;

        /* renamed from: d, reason: collision with root package name */
        private final String f11264d;

        /* renamed from: e, reason: collision with root package name */
        private String f11265e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f11266f;

        /* renamed from: g, reason: collision with root package name */
        private String f11267g;

        /* renamed from: h, reason: collision with root package name */
        private String f11268h;

        /* renamed from: i, reason: collision with root package name */
        private String f11269i;

        /* renamed from: j, reason: collision with root package name */
        private String f11270j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f11271k;

        /* renamed from: l, reason: collision with root package name */
        private final z f11272l;

        /* renamed from: v, reason: collision with root package name */
        private boolean f11273v;

        /* renamed from: w, reason: collision with root package name */
        private boolean f11274w;

        /* renamed from: x, reason: collision with root package name */
        private final String f11275x;

        /* renamed from: y, reason: collision with root package name */
        private final String f11276y;

        /* renamed from: Z, reason: collision with root package name */
        public static final b f11258Z = new b(null);

        @NotNull
        public static final Parcelable.Creator<Request> CREATOR = new a();

        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Request createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "source");
                return new Request(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Request[] newArray(int i5) {
                return new Request[i5];
            }
        }

        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ Request(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        public final Set B() {
            return this.f11262b;
        }

        public final boolean C() {
            return this.f11271k;
        }

        public final boolean D() {
            Iterator it = this.f11262b.iterator();
            while (it.hasNext()) {
                if (w.f11388j.e((String) it.next())) {
                    return true;
                }
            }
            return false;
        }

        public final boolean E() {
            return this.f11273v;
        }

        public final boolean F() {
            return this.f11272l == z.f11415d;
        }

        public final boolean H() {
            return this.f11266f;
        }

        public final void I(boolean z5) {
            this.f11273v = z5;
        }

        public final void J(String str) {
            this.f11270j = str;
        }

        public final void K(Set set) {
            Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.f11262b = set;
        }

        public final void N(boolean z5) {
            this.f11266f = z5;
        }

        public final String O() {
            return this.f11264d;
        }

        public final void P(boolean z5) {
            this.f11271k = z5;
        }

        public final void R(boolean z5) {
            this.f11274w = z5;
        }

        public final boolean T() {
            return this.f11274w;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final String i() {
            return this.f11265e;
        }

        public final String l() {
            return this.f11268h;
        }

        public final String m() {
            return this.f11259X;
        }

        public final EnumC0781a n() {
            return this.f11260Y;
        }

        public final String o() {
            return this.f11276y;
        }

        public final EnumC0784d p() {
            return this.f11263c;
        }

        public final String q() {
            return this.f11269i;
        }

        public final String r() {
            return this.f11267g;
        }

        public final n v() {
            return this.f11261a;
        }

        public final z w() {
            return this.f11272l;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            Intrinsics.checkNotNullParameter(parcel, "dest");
            parcel.writeString(this.f11261a.name());
            parcel.writeStringList(new ArrayList(this.f11262b));
            parcel.writeString(this.f11263c.name());
            parcel.writeString(this.f11264d);
            parcel.writeString(this.f11265e);
            parcel.writeByte(this.f11266f ? (byte) 1 : (byte) 0);
            parcel.writeString(this.f11267g);
            parcel.writeString(this.f11268h);
            parcel.writeString(this.f11269i);
            parcel.writeString(this.f11270j);
            parcel.writeByte(this.f11271k ? (byte) 1 : (byte) 0);
            parcel.writeString(this.f11272l.name());
            parcel.writeByte(this.f11273v ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f11274w ? (byte) 1 : (byte) 0);
            parcel.writeString(this.f11275x);
            parcel.writeString(this.f11276y);
            parcel.writeString(this.f11259X);
            EnumC0781a enumC0781a = this.f11260Y;
            parcel.writeString(enumC0781a != null ? enumC0781a.name() : null);
        }

        public final String y() {
            return this.f11270j;
        }

        public final String z() {
            return this.f11275x;
        }

        public Request(n nVar, Set set, EnumC0784d enumC0784d, String str, String str2, String str3, z zVar, String str4, String str5, String str6, EnumC0781a enumC0781a) {
            Intrinsics.checkNotNullParameter(nVar, "loginBehavior");
            Intrinsics.checkNotNullParameter(enumC0784d, "defaultAudience");
            Intrinsics.checkNotNullParameter(str, "authType");
            Intrinsics.checkNotNullParameter(str2, "applicationId");
            Intrinsics.checkNotNullParameter(str3, "authId");
            this.f11261a = nVar;
            this.f11262b = set == null ? new HashSet() : set;
            this.f11263c = enumC0784d;
            this.f11268h = str;
            this.f11264d = str2;
            this.f11265e = str3;
            this.f11272l = zVar == null ? z.f11414c : zVar;
            if (str4 == null || str4.length() == 0) {
                String uuid = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
                this.f11275x = uuid;
            } else {
                this.f11275x = str4;
            }
            this.f11276y = str5;
            this.f11259X = str6;
            this.f11260Y = enumC0781a;
        }

        private Request(Parcel parcel) {
            EnumC0784d enumC0784d;
            z zVar;
            this.f11261a = n.valueOf(X.n(parcel.readString(), "loginBehavior"));
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.f11262b = new HashSet(arrayList);
            String readString = parcel.readString();
            if (readString != null) {
                enumC0784d = EnumC0784d.valueOf(readString);
            } else {
                enumC0784d = EnumC0784d.f11324b;
            }
            this.f11263c = enumC0784d;
            this.f11264d = X.n(parcel.readString(), "applicationId");
            this.f11265e = X.n(parcel.readString(), "authId");
            this.f11266f = parcel.readByte() != 0;
            this.f11267g = parcel.readString();
            this.f11268h = X.n(parcel.readString(), "authType");
            this.f11269i = parcel.readString();
            this.f11270j = parcel.readString();
            this.f11271k = parcel.readByte() != 0;
            String readString2 = parcel.readString();
            if (readString2 != null) {
                zVar = z.valueOf(readString2);
            } else {
                zVar = z.f11414c;
            }
            this.f11272l = zVar;
            this.f11273v = parcel.readByte() != 0;
            this.f11274w = parcel.readByte() != 0;
            this.f11275x = X.n(parcel.readString(), "nonce");
            this.f11276y = parcel.readString();
            this.f11259X = parcel.readString();
            String readString3 = parcel.readString();
            this.f11260Y = readString3 != null ? EnumC0781a.valueOf(readString3) : null;
        }
    }

    @Metadata
    public static final class Result implements Parcelable {

        /* renamed from: a, reason: collision with root package name */
        public final a f11278a;

        /* renamed from: b, reason: collision with root package name */
        public final AccessToken f11279b;

        /* renamed from: c, reason: collision with root package name */
        public final AuthenticationToken f11280c;

        /* renamed from: d, reason: collision with root package name */
        public final String f11281d;

        /* renamed from: e, reason: collision with root package name */
        public final String f11282e;

        /* renamed from: f, reason: collision with root package name */
        public final Request f11283f;

        /* renamed from: g, reason: collision with root package name */
        public Map f11284g;

        /* renamed from: h, reason: collision with root package name */
        public Map f11285h;

        /* renamed from: i, reason: collision with root package name */
        public static final c f11277i = new c(null);

        @NotNull
        public static final Parcelable.Creator<Result> CREATOR = new b();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class a {

            /* renamed from: b, reason: collision with root package name */
            public static final a f11286b = new a("SUCCESS", 0, "success");

            /* renamed from: c, reason: collision with root package name */
            public static final a f11287c = new a("CANCEL", 1, "cancel");

            /* renamed from: d, reason: collision with root package name */
            public static final a f11288d = new a("ERROR", 2, "error");

            /* renamed from: e, reason: collision with root package name */
            private static final /* synthetic */ a[] f11289e;

            /* renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ y7.a f11290f;

            /* renamed from: a, reason: collision with root package name */
            private final String f11291a;

            static {
                a[] a5 = a();
                f11289e = a5;
                f11290f = y7.b.a(a5);
            }

            private a(String str, int i5, String str2) {
                this.f11291a = str2;
            }

            private static final /* synthetic */ a[] a() {
                return new a[]{f11286b, f11287c, f11288d};
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) f11289e.clone();
            }

            public final String b() {
                return this.f11291a;
            }
        }

        public static final class b implements Parcelable.Creator {
            b() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Result createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "source");
                return new Result(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Result[] newArray(int i5) {
                return new Result[i5];
            }
        }

        public static final class c {
            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ Result d(c cVar, Request request, String str, String str2, String str3, int i5, Object obj) {
                if ((i5 & 8) != 0) {
                    str3 = null;
                }
                return cVar.c(request, str, str2, str3);
            }

            public final Result a(Request request, String str) {
                return new Result(request, a.f11287c, null, str, null);
            }

            public final Result b(Request request, AccessToken accessToken, AuthenticationToken authenticationToken) {
                return new Result(request, a.f11286b, accessToken, authenticationToken, null, null);
            }

            public final Result c(Request request, String str, String str2, String str3) {
                ArrayList arrayList = new ArrayList();
                if (str != null) {
                    arrayList.add(str);
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
                return new Result(request, a.f11288d, null, TextUtils.join(": ", arrayList), str3);
            }

            public final Result e(Request request, AccessToken accessToken) {
                Intrinsics.checkNotNullParameter(accessToken, "token");
                return new Result(request, a.f11286b, accessToken, null, null);
            }

            private c() {
            }
        }

        public /* synthetic */ Result(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            Intrinsics.checkNotNullParameter(parcel, "dest");
            parcel.writeString(this.f11278a.name());
            parcel.writeParcelable(this.f11279b, i5);
            parcel.writeParcelable(this.f11280c, i5);
            parcel.writeString(this.f11281d);
            parcel.writeString(this.f11282e);
            parcel.writeParcelable(this.f11283f, i5);
            W.J0(parcel, this.f11284g);
            W.J0(parcel, this.f11285h);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(Request request, a aVar, AccessToken accessToken, String str, String str2) {
            this(request, aVar, accessToken, null, str, str2);
            Intrinsics.checkNotNullParameter(aVar, "code");
        }

        public Result(Request request, a aVar, AccessToken accessToken, AuthenticationToken authenticationToken, String str, String str2) {
            Intrinsics.checkNotNullParameter(aVar, "code");
            this.f11283f = request;
            this.f11279b = accessToken;
            this.f11280c = authenticationToken;
            this.f11281d = str;
            this.f11278a = aVar;
            this.f11282e = str2;
        }

        private Result(Parcel parcel) {
            String readString = parcel.readString();
            this.f11278a = a.valueOf(readString == null ? "error" : readString);
            this.f11279b = (AccessToken) parcel.readParcelable(AccessToken.class.getClassLoader());
            this.f11280c = (AuthenticationToken) parcel.readParcelable(AuthenticationToken.class.getClassLoader());
            this.f11281d = parcel.readString();
            this.f11282e = parcel.readString();
            this.f11283f = (Request) parcel.readParcelable(Request.class.getClassLoader());
            this.f11284g = W.u0(parcel);
            this.f11285h = W.u0(parcel);
        }
    }

    public interface a {
        void a();

        void b();
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginClient createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new LoginClient(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LoginClient[] newArray(int i5) {
            return new LoginClient[i5];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("init", System.currentTimeMillis());
            } catch (JSONException unused) {
            }
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            return jSONObject2;
        }

        public final int b() {
            return C2218e.c.f22525b.b();
        }

        private c() {
        }
    }

    public interface d {
        void a(Result result);
    }

    public LoginClient(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f11247b = -1;
        P(fragment);
    }

    private final t C() {
        String m5;
        t tVar = this.f11255j;
        if (tVar != null) {
            String b5 = tVar.b();
            Request request = this.f11252g;
            if (Intrinsics.a(b5, request != null ? request.O() : null)) {
                return tVar;
            }
        }
        Context v5 = v();
        if (v5 == null) {
            v5 = com.facebook.e.l();
        }
        Request request2 = this.f11252g;
        if (request2 == null || (m5 = request2.O()) == null) {
            m5 = com.facebook.e.m();
        }
        t tVar2 = new t(v5, m5);
        this.f11255j = tVar2;
        return tVar2;
    }

    private final void E(String str, Result result, Map map) {
        F(str, result.f11278a.b(), result.f11281d, result.f11282e, map);
    }

    private final void F(String str, String str2, String str3, String str4, Map map) {
        Request request = this.f11252g;
        if (request == null) {
            C().j("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", str);
        } else {
            C().c(request.i(), str, str2, str3, str4, map, request.E() ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete");
        }
    }

    private final void J(Result result) {
        d dVar = this.f11249d;
        if (dVar != null) {
            dVar.a(result);
        }
    }

    private final void i(String str, String str2, boolean z5) {
        Map map = this.f11253h;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f11253h == null) {
            this.f11253h = map;
        }
        if (map.containsKey(str) && z5) {
            str2 = map.get(str) + "," + str2;
        }
        map.put(str, str2);
    }

    private final void r() {
        p(Result.c.d(Result.f11277i, this.f11252g, "Login attempt failed.", null, null, 8, null));
    }

    public final boolean B() {
        return this.f11252g != null && this.f11247b >= 0;
    }

    public final Request D() {
        return this.f11252g;
    }

    public final void H() {
        a aVar = this.f11250e;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void I() {
        a aVar = this.f11250e;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final boolean K(int i5, int i6, Intent intent) {
        this.f11256k++;
        if (this.f11252g != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f11012j, false)) {
                W();
                return false;
            }
            LoginMethodHandler w5 = w();
            if (w5 != null && (!w5.C() || intent != null || this.f11256k >= this.f11257l)) {
                return w5.w(i5, i6, intent);
            }
        }
        return false;
    }

    public final void N(a aVar) {
        this.f11250e = aVar;
    }

    public final void P(Fragment fragment) {
        if (this.f11248c != null) {
            throw new R1.j("Can't set fragment once it is already set.");
        }
        this.f11248c = fragment;
    }

    public final void R(d dVar) {
        this.f11249d = dVar;
    }

    public final void T(Request request) {
        if (B()) {
            return;
        }
        l(request);
    }

    public final boolean U() {
        LoginMethodHandler w5 = w();
        if (w5 == null) {
            return false;
        }
        if (w5.v() && !n()) {
            i("no_internet_permission", "1", false);
            return false;
        }
        Request request = this.f11252g;
        if (request == null) {
            return false;
        }
        int D5 = w5.D(request);
        this.f11256k = 0;
        if (D5 > 0) {
            C().e(request.i(), w5.p(), request.E() ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start");
            this.f11257l = D5;
        } else {
            C().d(request.i(), w5.p(), request.E() ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried");
            i("not_tried", w5.p(), true);
        }
        return D5 > 0;
    }

    public final void W() {
        LoginClient loginClient;
        LoginMethodHandler w5 = w();
        if (w5 != null) {
            loginClient = this;
            loginClient.F(w5.p(), "skipped", null, null, w5.o());
        } else {
            loginClient = this;
        }
        LoginMethodHandler[] loginMethodHandlerArr = loginClient.f11246a;
        while (loginMethodHandlerArr != null) {
            int i5 = loginClient.f11247b;
            if (i5 >= loginMethodHandlerArr.length - 1) {
                break;
            }
            loginClient.f11247b = i5 + 1;
            if (U()) {
                return;
            }
        }
        if (loginClient.f11252g != null) {
            r();
        }
    }

    public final void Y(Result result) {
        Result b5;
        Intrinsics.checkNotNullParameter(result, "pendingResult");
        if (result.f11279b == null) {
            throw new R1.j("Can't validate without a token");
        }
        AccessToken e5 = AccessToken.f10947l.e();
        AccessToken accessToken = result.f11279b;
        if (e5 != null) {
            try {
                if (Intrinsics.a(e5.B(), accessToken.B())) {
                    b5 = Result.f11277i.b(this.f11252g, result.f11279b, result.f11280c);
                    p(b5);
                }
            } catch (Exception e6) {
                p(Result.c.d(Result.f11277i, this.f11252g, "Caught exception", e6.getMessage(), null, 8, null));
                return;
            }
        }
        b5 = Result.c.d(Result.f11277i, this.f11252g, "User logged in as different Facebook user.", null, null, 8, null);
        p(b5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void l(Request request) {
        if (request == null) {
            return;
        }
        if (this.f11252g != null) {
            throw new R1.j("Attempted to authorize while a request is pending.");
        }
        if (!AccessToken.f10947l.g() || n()) {
            this.f11252g = request;
            this.f11246a = z(request);
            W();
        }
    }

    public final void m() {
        LoginMethodHandler w5 = w();
        if (w5 != null) {
            w5.l();
        }
    }

    public final boolean n() {
        if (this.f11251f) {
            return true;
        }
        if (o("android.permission.INTERNET") == 0) {
            this.f11251f = true;
            return true;
        }
        AbstractActivityC0504h v5 = v();
        p(Result.c.d(Result.f11277i, this.f11252g, v5 != null ? v5.getString(h2.e.f19065c) : null, v5 != null ? v5.getString(h2.e.f19064b) : null, null, 8, null));
        return false;
    }

    public final int o(String str) {
        Intrinsics.checkNotNullParameter(str, "permission");
        AbstractActivityC0504h v5 = v();
        if (v5 != null) {
            return v5.checkCallingOrSelfPermission(str);
        }
        return -1;
    }

    public final void p(Result result) {
        Intrinsics.checkNotNullParameter(result, "outcome");
        LoginMethodHandler w5 = w();
        if (w5 != null) {
            E(w5.p(), result, w5.o());
        }
        Map map = this.f11253h;
        if (map != null) {
            result.f11284g = map;
        }
        Map map2 = this.f11254i;
        if (map2 != null) {
            result.f11285h = map2;
        }
        this.f11246a = null;
        this.f11247b = -1;
        this.f11252g = null;
        this.f11253h = null;
        this.f11256k = 0;
        this.f11257l = 0;
        J(result);
    }

    public final void q(Result result) {
        Intrinsics.checkNotNullParameter(result, "outcome");
        if (result.f11279b == null || !AccessToken.f10947l.g()) {
            p(result);
        } else {
            Y(result);
        }
    }

    public final AbstractActivityC0504h v() {
        Fragment fragment = this.f11248c;
        if (fragment != null) {
            return fragment.n();
        }
        return null;
    }

    public final LoginMethodHandler w() {
        LoginMethodHandler[] loginMethodHandlerArr;
        int i5 = this.f11247b;
        if (i5 < 0 || (loginMethodHandlerArr = this.f11246a) == null) {
            return null;
        }
        return loginMethodHandlerArr[i5];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeParcelableArray(this.f11246a, i5);
        parcel.writeInt(this.f11247b);
        parcel.writeParcelable(this.f11252g, i5);
        W.J0(parcel, this.f11253h);
        W.J0(parcel, this.f11254i);
    }

    public final Fragment y() {
        return this.f11248c;
    }

    public LoginMethodHandler[] z(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ArrayList arrayList = new ArrayList();
        n v5 = request.v();
        if (!request.F()) {
            if (v5.d()) {
                arrayList.add(new GetTokenLoginMethodHandler(this));
            }
            if (!com.facebook.e.f11130s && v5.f()) {
                arrayList.add(new KatanaProxyLoginMethodHandler(this));
            }
        } else if (!com.facebook.e.f11130s && v5.e()) {
            arrayList.add(new InstagramAppLoginMethodHandler(this));
        }
        if (v5.b()) {
            arrayList.add(new CustomTabLoginMethodHandler(this));
        }
        if (v5.g()) {
            arrayList.add(new WebViewLoginMethodHandler(this));
        }
        if (!request.F() && v5.c()) {
            arrayList.add(new DeviceAuthMethodHandler(this));
        }
        return (LoginMethodHandler[]) arrayList.toArray(new LoginMethodHandler[0]);
    }

    public LoginClient(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "source");
        this.f11247b = -1;
        Parcelable[] readParcelableArray = parcel.readParcelableArray(LoginMethodHandler.class.getClassLoader());
        readParcelableArray = readParcelableArray == null ? new Parcelable[0] : readParcelableArray;
        ArrayList arrayList = new ArrayList();
        int length = readParcelableArray.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            Parcelable parcelable = readParcelableArray[i5];
            LoginMethodHandler loginMethodHandler = parcelable instanceof LoginMethodHandler ? (LoginMethodHandler) parcelable : null;
            if (loginMethodHandler != null) {
                loginMethodHandler.B(this);
            }
            if (loginMethodHandler != null) {
                arrayList.add(loginMethodHandler);
            }
            i5++;
        }
        this.f11246a = (LoginMethodHandler[]) arrayList.toArray(new LoginMethodHandler[0]);
        this.f11247b = parcel.readInt();
        this.f11252g = (Request) parcel.readParcelable(Request.class.getClassLoader());
        Map u02 = W.u0(parcel);
        this.f11253h = u02 != null ? F.v(u02) : null;
        Map u03 = W.u0(parcel);
        this.f11254i = u03 != null ? F.v(u03) : null;
    }
}
