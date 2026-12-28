package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g4.AbstractC1516i;
import java.util.Arrays;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TokenBinding extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TokenBinding> CREATOR = new i();

    /* renamed from: c, reason: collision with root package name */
    public static final TokenBinding f13349c = new TokenBinding(TokenBindingStatus.SUPPORTED.toString(), null);

    /* renamed from: d, reason: collision with root package name */
    public static final TokenBinding f13350d = new TokenBinding(TokenBindingStatus.NOT_SUPPORTED.toString(), null);

    /* renamed from: a, reason: collision with root package name */
    private final TokenBindingStatus f13351a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13352b;

    public enum TokenBindingStatus implements Parcelable {
        PRESENT("present"),
        SUPPORTED("supported"),
        NOT_SUPPORTED("not-supported");


        @NonNull
        public static final Parcelable.Creator<TokenBindingStatus> CREATOR = new h();

        /* renamed from: a, reason: collision with root package name */
        private final String f13357a;

        TokenBindingStatus(String str) {
            this.f13357a = str;
        }

        public static TokenBindingStatus l(String str) {
            for (TokenBindingStatus tokenBindingStatus : values()) {
                if (str.equals(tokenBindingStatus.f13357a)) {
                    return tokenBindingStatus;
                }
            }
            throw new a(str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f13357a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeString(this.f13357a);
        }
    }

    public static class a extends Exception {
        public a(String str) {
            super(String.format("TokenBindingStatus %s not supported", str));
        }
    }

    TokenBinding(String str, String str2) {
        AbstractC2546k.l(str);
        try {
            this.f13351a = TokenBindingStatus.l(str);
            this.f13352b = str2;
        } catch (a e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public String I2() {
        return this.f13352b;
    }

    public String J2() {
        return this.f13351a.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TokenBinding)) {
            return false;
        }
        TokenBinding tokenBinding = (TokenBinding) obj;
        return AbstractC1516i.a(this.f13351a, tokenBinding.f13351a) && AbstractC1516i.a(this.f13352b, tokenBinding.f13352b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13351a, this.f13352b});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, I2(), false);
        A3.b.b(parcel, a5);
    }
}
