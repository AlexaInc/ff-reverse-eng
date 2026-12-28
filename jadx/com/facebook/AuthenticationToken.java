package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.X;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import w2.C2437c;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AuthenticationToken implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final String f10965a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10966b;

    /* renamed from: c, reason: collision with root package name */
    private final AuthenticationTokenHeader f10967c;

    /* renamed from: d, reason: collision with root package name */
    private final AuthenticationTokenClaims f10968d;

    /* renamed from: e, reason: collision with root package name */
    private final String f10969e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f10964f = new b(null);

    @NotNull
    public static final Parcelable.Creator<AuthenticationToken> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthenticationToken createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "source");
            return new AuthenticationToken(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthenticationToken[] newArray(int i5) {
            return new AuthenticationToken[i5];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(AuthenticationToken authenticationToken) {
            AuthenticationTokenManager.f10995d.a().e(authenticationToken);
        }

        private b() {
        }
    }

    public AuthenticationToken(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "token");
        Intrinsics.checkNotNullParameter(str2, "expectedNonce");
        X.j(str, "token");
        X.j(str2, "expectedNonce");
        List split$default = StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null);
        if (split$default.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str3 = (String) split$default.get(0);
        String str4 = (String) split$default.get(1);
        String str5 = (String) split$default.get(2);
        this.f10965a = str;
        this.f10966b = str2;
        AuthenticationTokenHeader authenticationTokenHeader = new AuthenticationTokenHeader(str3);
        this.f10967c = authenticationTokenHeader;
        this.f10968d = new AuthenticationTokenClaims(str4, str2);
        if (!i(str3, str4, str5, authenticationTokenHeader.i())) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f10969e = str5;
    }

    private final boolean i(String str, String str2, String str3, String str4) {
        try {
            String c5 = C2437c.c(str4);
            if (c5 == null) {
                return false;
            }
            return C2437c.e(C2437c.b(c5), str + "." + str2, str3);
        } catch (IOException | InvalidKeySpecException unused) {
            return false;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationToken)) {
            return false;
        }
        AuthenticationToken authenticationToken = (AuthenticationToken) obj;
        return Intrinsics.a(this.f10965a, authenticationToken.f10965a) && Intrinsics.a(this.f10966b, authenticationToken.f10966b) && Intrinsics.a(this.f10967c, authenticationToken.f10967c) && Intrinsics.a(this.f10968d, authenticationToken.f10968d) && Intrinsics.a(this.f10969e, authenticationToken.f10969e);
    }

    public int hashCode() {
        return ((((((((527 + this.f10965a.hashCode()) * 31) + this.f10966b.hashCode()) * 31) + this.f10967c.hashCode()) * 31) + this.f10968d.hashCode()) * 31) + this.f10969e.hashCode();
    }

    public final JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token_string", this.f10965a);
        jSONObject.put("expected_nonce", this.f10966b);
        jSONObject.put("header", this.f10967c.m());
        jSONObject.put("claims", this.f10968d.l());
        jSONObject.put("signature", this.f10969e);
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "dest");
        parcel.writeString(this.f10965a);
        parcel.writeString(this.f10966b);
        parcel.writeParcelable(this.f10967c, i5);
        parcel.writeParcelable(this.f10968d, i5);
        parcel.writeString(this.f10969e);
    }

    public AuthenticationToken(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f10965a = X.n(parcel.readString(), "token");
        this.f10966b = X.n(parcel.readString(), "expectedNonce");
        Parcelable readParcelable = parcel.readParcelable(AuthenticationTokenHeader.class.getClassLoader());
        if (readParcelable != null) {
            this.f10967c = (AuthenticationTokenHeader) readParcelable;
            Parcelable readParcelable2 = parcel.readParcelable(AuthenticationTokenClaims.class.getClassLoader());
            if (readParcelable2 != null) {
                this.f10968d = (AuthenticationTokenClaims) readParcelable2;
                this.f10969e = X.n(parcel.readString(), "signature");
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
