package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import n2.X;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AuthenticationTokenHeader implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final String f10992a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10993b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10994c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f10991d = new b(null);

    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenHeader> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenHeader createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new AuthenticationTokenHeader(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthenticationTokenHeader[] newArray(int i5) {
            return new AuthenticationTokenHeader[i5];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public AuthenticationTokenHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "encodedHeaderString");
        if (!l(str)) {
            throw new IllegalArgumentException("Invalid Header");
        }
        byte[] decode = Base64.decode(str, 0);
        Intrinsics.c(decode);
        JSONObject jSONObject = new JSONObject(new String(decode, Charsets.UTF_8));
        String string = jSONObject.getString("alg");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f10992a = string;
        String string2 = jSONObject.getString("typ");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.f10993b = string2;
        String string3 = jSONObject.getString("kid");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.f10994c = string3;
    }

    private final boolean l(String str) {
        boolean z5;
        boolean z6;
        String optString;
        X.j(str, "encodedHeaderString");
        byte[] decode = Base64.decode(str, 0);
        Intrinsics.c(decode);
        try {
            JSONObject jSONObject = new JSONObject(new String(decode, Charsets.UTF_8));
            String optString2 = jSONObject.optString("alg");
            Intrinsics.c(optString2);
            z5 = optString2.length() > 0 && Intrinsics.a(optString2, "RS256");
            String optString3 = jSONObject.optString("kid");
            Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
            z6 = optString3.length() > 0;
            optString = jSONObject.optString("typ");
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        } catch (JSONException unused) {
        }
        return z5 && z6 && (optString.length() > 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenHeader)) {
            return false;
        }
        AuthenticationTokenHeader authenticationTokenHeader = (AuthenticationTokenHeader) obj;
        return Intrinsics.a(this.f10992a, authenticationTokenHeader.f10992a) && Intrinsics.a(this.f10993b, authenticationTokenHeader.f10993b) && Intrinsics.a(this.f10994c, authenticationTokenHeader.f10994c);
    }

    public int hashCode() {
        return ((((527 + this.f10992a.hashCode()) * 31) + this.f10993b.hashCode()) * 31) + this.f10994c.hashCode();
    }

    public final String i() {
        return this.f10994c;
    }

    public final JSONObject m() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f10992a);
        jSONObject.put("typ", this.f10993b);
        jSONObject.put("kid", this.f10994c);
        return jSONObject;
    }

    public String toString() {
        String jSONObject = m().toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeString(this.f10992a);
        parcel.writeString(this.f10993b);
        parcel.writeString(this.f10994c);
    }

    public AuthenticationTokenHeader(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f10992a = X.n(parcel.readString(), "alg");
        this.f10993b = X.n(parcel.readString(), "typ");
        this.f10994c = X.n(parcel.readString(), "kid");
    }
}
