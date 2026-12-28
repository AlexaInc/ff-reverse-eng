package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.AccessToken;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import n2.X;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Profile implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final String f11076a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11077b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11078c;

    /* renamed from: d, reason: collision with root package name */
    private final String f11079d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11080e;

    /* renamed from: f, reason: collision with root package name */
    private final Uri f11081f;

    /* renamed from: g, reason: collision with root package name */
    private final Uri f11082g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f11074h = new b(null);

    /* renamed from: i, reason: collision with root package name */
    private static final String f11075i = Profile.class.getSimpleName();

    @NotNull
    public static final Parcelable.Creator<Profile> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Profile createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new Profile(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Profile[] newArray(int i5) {
            return new Profile[i5];
        }
    }

    public static final class b {

        public static final class a implements W.a {
            a() {
            }

            @Override // n2.W.a
            public void a(JSONObject jSONObject) {
                String optString = jSONObject != null ? jSONObject.optString("id") : null;
                if (optString == null) {
                    Log.w(Profile.f11075i, "No user ID returned on Me request");
                    return;
                }
                String optString2 = jSONObject.optString("link");
                String optString3 = jSONObject.optString("profile_picture", null);
                Profile.f11074h.c(new Profile(optString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), optString2 != null ? Uri.parse(optString2) : null, optString3 != null ? Uri.parse(optString3) : null));
            }

            @Override // n2.W.a
            public void b(R1.j jVar) {
                Log.e(Profile.f11075i, "Got unexpected exception: " + jVar);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            AccessToken.c cVar = AccessToken.f10947l;
            AccessToken e5 = cVar.e();
            if (e5 == null) {
                return;
            }
            if (cVar.g()) {
                W.G(e5.z(), new a());
            } else {
                c(null);
            }
        }

        public final Profile b() {
            return j.f11176d.a().c();
        }

        public final void c(Profile profile) {
            j.f11176d.a().f(profile);
        }

        private b() {
        }
    }

    public /* synthetic */ Profile(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        Uri uri2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        String str5 = this.f11076a;
        return ((str5 == null && ((Profile) obj).f11076a == null) || Intrinsics.a(str5, ((Profile) obj).f11076a)) && (((str = this.f11077b) == null && ((Profile) obj).f11077b == null) || Intrinsics.a(str, ((Profile) obj).f11077b)) && ((((str2 = this.f11078c) == null && ((Profile) obj).f11078c == null) || Intrinsics.a(str2, ((Profile) obj).f11078c)) && ((((str3 = this.f11079d) == null && ((Profile) obj).f11079d == null) || Intrinsics.a(str3, ((Profile) obj).f11079d)) && ((((str4 = this.f11080e) == null && ((Profile) obj).f11080e == null) || Intrinsics.a(str4, ((Profile) obj).f11080e)) && ((((uri = this.f11081f) == null && ((Profile) obj).f11081f == null) || Intrinsics.a(uri, ((Profile) obj).f11081f)) && (((uri2 = this.f11082g) == null && ((Profile) obj).f11082g == null) || Intrinsics.a(uri2, ((Profile) obj).f11082g))))));
    }

    public int hashCode() {
        String str = this.f11076a;
        int hashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.f11077b;
        if (str2 != null) {
            hashCode = (hashCode * 31) + str2.hashCode();
        }
        String str3 = this.f11078c;
        if (str3 != null) {
            hashCode = (hashCode * 31) + str3.hashCode();
        }
        String str4 = this.f11079d;
        if (str4 != null) {
            hashCode = (hashCode * 31) + str4.hashCode();
        }
        String str5 = this.f11080e;
        if (str5 != null) {
            hashCode = (hashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f11081f;
        if (uri != null) {
            hashCode = (hashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f11082g;
        return uri2 != null ? (hashCode * 31) + uri2.hashCode() : hashCode;
    }

    public final JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f11076a);
            jSONObject.put("first_name", this.f11077b);
            jSONObject.put("middle_name", this.f11078c);
            jSONObject.put("last_name", this.f11079d);
            jSONObject.put("name", this.f11080e);
            Uri uri = this.f11081f;
            if (uri != null) {
                jSONObject.put("link_uri", uri.toString());
            }
            Uri uri2 = this.f11082g;
            if (uri2 != null) {
                jSONObject.put("picture_uri", uri2.toString());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeString(this.f11076a);
        parcel.writeString(this.f11077b);
        parcel.writeString(this.f11078c);
        parcel.writeString(this.f11079d);
        parcel.writeString(this.f11080e);
        Uri uri = this.f11081f;
        parcel.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.f11082g;
        parcel.writeString(uri2 != null ? uri2.toString() : null);
    }

    public Profile(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        X.n(str, "id");
        this.f11076a = str;
        this.f11077b = str2;
        this.f11078c = str3;
        this.f11079d = str4;
        this.f11080e = str5;
        this.f11081f = uri;
        this.f11082g = uri2;
    }

    public Profile(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        this.f11076a = jSONObject.optString("id", null);
        this.f11077b = jSONObject.optString("first_name", null);
        this.f11078c = jSONObject.optString("middle_name", null);
        this.f11079d = jSONObject.optString("last_name", null);
        this.f11080e = jSONObject.optString("name", null);
        String optString = jSONObject.optString("link_uri", null);
        this.f11081f = optString == null ? null : Uri.parse(optString);
        String optString2 = jSONObject.optString("picture_uri", null);
        this.f11082g = optString2 != null ? Uri.parse(optString2) : null;
    }

    private Profile(Parcel parcel) {
        this.f11076a = parcel.readString();
        this.f11077b = parcel.readString();
        this.f11078c = parcel.readString();
        this.f11079d = parcel.readString();
        this.f11080e = parcel.readString();
        String readString = parcel.readString();
        this.f11081f = readString == null ? null : Uri.parse(readString);
        String readString2 = parcel.readString();
        this.f11082g = readString2 != null ? Uri.parse(readString2) : null;
    }
}
