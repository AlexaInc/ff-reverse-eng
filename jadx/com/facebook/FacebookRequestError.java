package com.facebook;

import R1.w;
import android.os.Parcel;
import android.os.Parcelable;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2228o;
import n2.C2235w;
import n2.W;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class FacebookRequestError implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final int f11024a;

    /* renamed from: b, reason: collision with root package name */
    private final int f11025b;

    /* renamed from: c, reason: collision with root package name */
    private final int f11026c;

    /* renamed from: d, reason: collision with root package name */
    private final String f11027d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11028e;

    /* renamed from: f, reason: collision with root package name */
    private final String f11029f;

    /* renamed from: g, reason: collision with root package name */
    private final JSONObject f11030g;

    /* renamed from: h, reason: collision with root package name */
    private final JSONObject f11031h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f11032i;

    /* renamed from: j, reason: collision with root package name */
    private final HttpURLConnection f11033j;

    /* renamed from: k, reason: collision with root package name */
    private final String f11034k;

    /* renamed from: l, reason: collision with root package name */
    private R1.j f11035l;

    /* renamed from: v, reason: collision with root package name */
    private final a f11036v;

    /* renamed from: w, reason: collision with root package name */
    private final String f11037w;

    /* renamed from: x, reason: collision with root package name */
    public static final c f11022x = new c(null);

    /* renamed from: y, reason: collision with root package name */
    private static final d f11023y = new d(200, 299);

    @NotNull
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = new b();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f11038a = new a("LOGIN_RECOVERABLE", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final a f11039b = new a("OTHER", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final a f11040c = new a("TRANSIENT", 2);

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ a[] f11041d;

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ y7.a f11042e;

        static {
            a[] a5 = a();
            f11041d = a5;
            f11042e = y7.b.a(a5);
        }

        private a(String str, int i5) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f11038a, f11039b, f11040c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f11041d.clone();
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FacebookRequestError(parcel, (DefaultConstructorMarker) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError[] newArray(int i5) {
            return new FacebookRequestError[i5];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FacebookRequestError a(JSONObject jSONObject, Object obj, HttpURLConnection httpURLConnection) {
            String str;
            String optString;
            int optInt;
            String str2;
            Object obj2;
            String str3;
            String str4;
            boolean z5;
            Intrinsics.checkNotNullParameter(jSONObject, "singleResult");
            try {
                if (jSONObject.has("code")) {
                    int i5 = jSONObject.getInt("code");
                    Object O5 = W.O(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                    if (O5 == null || !(O5 instanceof JSONObject)) {
                        str = "body";
                    } else {
                        boolean z6 = true;
                        if (((JSONObject) O5).has("error")) {
                            JSONObject jSONObject2 = (JSONObject) W.O((JSONObject) O5, "error", null);
                            String optString2 = jSONObject2 != null ? jSONObject2.optString("type", null) : null;
                            optString = jSONObject2 != null ? jSONObject2.optString("message", null) : null;
                            int optInt2 = jSONObject2 != null ? jSONObject2.optInt("code", -1) : -1;
                            r12 = jSONObject2 != null ? jSONObject2.optInt("error_subcode", -1) : -1;
                            str4 = jSONObject2 != null ? jSONObject2.optString("error_user_msg", null) : null;
                            String optString3 = jSONObject2 != null ? jSONObject2.optString("error_user_title", null) : null;
                            boolean optBoolean = jSONObject2 != null ? jSONObject2.optBoolean("is_transient", false) : false;
                            str = "body";
                            optInt = r12;
                            r12 = optInt2;
                            str2 = optString2;
                            obj2 = O5;
                            str3 = optString3;
                            z5 = optBoolean;
                        } else {
                            if (!((JSONObject) O5).has("error_code") && !((JSONObject) O5).has("error_msg") && !((JSONObject) O5).has("error_reason")) {
                                str = "body";
                                obj2 = O5;
                                str2 = null;
                                str3 = null;
                                optString = null;
                                str4 = null;
                                optInt = -1;
                                z6 = false;
                                z5 = false;
                            }
                            String optString4 = ((JSONObject) O5).optString("error_reason", null);
                            optString = ((JSONObject) O5).optString("error_msg", null);
                            r12 = ((JSONObject) O5).optInt("error_code", -1);
                            str = "body";
                            optInt = ((JSONObject) O5).optInt("error_subcode", -1);
                            str2 = optString4;
                            obj2 = O5;
                            str3 = null;
                            str4 = null;
                            z5 = false;
                        }
                        if (z6) {
                            return new FacebookRequestError(i5, r12, optInt, str2, optString, str3, str4, (JSONObject) obj2, jSONObject, obj, httpURLConnection, null, z5, null);
                        }
                    }
                    if (!c().a(i5)) {
                        return new FacebookRequestError(i5, -1, -1, null, null, null, null, jSONObject.has(str) ? (JSONObject) W.O(jSONObject, str, "FACEBOOK_NON_JSON_RESULT") : null, jSONObject, obj, httpURLConnection, null, false, null);
                    }
                }
            } catch (JSONException unused) {
            }
            return null;
        }

        public final synchronized C2228o b() {
            C2235w f5 = C2200A.f(e.m());
            if (f5 == null) {
                return C2228o.f22561g.b();
            }
            return f5.d();
        }

        public final d c() {
            return FacebookRequestError.f11023y;
        }

        private c() {
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final int f11043a;

        /* renamed from: b, reason: collision with root package name */
        private final int f11044b;

        public d(int i5, int i6) {
            this.f11043a = i5;
            this.f11044b = i6;
        }

        public final boolean a(int i5) {
            return i5 <= this.f11044b && this.f11043a <= i5;
        }
    }

    public /* synthetic */ FacebookRequestError(int i5, int i6, int i7, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, R1.j jVar, boolean z5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i5, i6, i7, str, str2, str3, str4, jSONObject, jSONObject2, obj, httpURLConnection, jVar, z5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int l() {
        return this.f11025b;
    }

    public final String m() {
        String str = this.f11034k;
        if (str != null) {
            return str;
        }
        R1.j jVar = this.f11035l;
        if (jVar != null) {
            return jVar.getLocalizedMessage();
        }
        return null;
    }

    public final String n() {
        return this.f11027d;
    }

    public final R1.j o() {
        return this.f11035l;
    }

    public final int p() {
        return this.f11024a;
    }

    public final int q() {
        return this.f11026c;
    }

    public String toString() {
        String str = "{HttpStatus: " + this.f11024a + ", errorCode: " + this.f11025b + ", subErrorCode: " + this.f11026c + ", errorType: " + this.f11027d + ", errorMessage: " + m() + "}";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(this.f11024a);
        parcel.writeInt(this.f11025b);
        parcel.writeInt(this.f11026c);
        parcel.writeString(this.f11027d);
        parcel.writeString(m());
        parcel.writeString(this.f11028e);
        parcel.writeString(this.f11029f);
    }

    public /* synthetic */ FacebookRequestError(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    private FacebookRequestError(int i5, int i6, int i7, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, R1.j jVar, boolean z5) {
        a c5;
        this.f11024a = i5;
        this.f11025b = i6;
        this.f11026c = i7;
        this.f11027d = str;
        this.f11028e = str3;
        this.f11029f = str4;
        this.f11030g = jSONObject;
        this.f11031h = jSONObject2;
        this.f11032i = obj;
        this.f11033j = httpURLConnection;
        this.f11034k = str2;
        if (jVar != null) {
            this.f11035l = jVar;
            c5 = a.f11039b;
        } else {
            this.f11035l = new w(this, m());
            c5 = f11022x.b().c(i6, i7, z5);
        }
        this.f11036v = c5;
        this.f11037w = f11022x.b().d(c5);
    }

    public FacebookRequestError(HttpURLConnection httpURLConnection, Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, null, null, httpURLConnection, exc instanceof R1.j ? (R1.j) exc : new R1.j(exc), false);
    }

    public FacebookRequestError(int i5, String str, String str2) {
        this(-1, i5, -1, str, str2, null, null, null, null, null, null, null, false);
    }

    private FacebookRequestError(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, null, null, null, false);
    }
}
