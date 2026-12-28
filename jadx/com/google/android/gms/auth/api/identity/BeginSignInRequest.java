package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BeginSignInRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<BeginSignInRequest> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private final PasswordRequestOptions f12480a;

    /* renamed from: b, reason: collision with root package name */
    private final GoogleIdTokenRequestOptions f12481b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12482c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f12483d;

    /* renamed from: e, reason: collision with root package name */
    private final int f12484e;

    /* renamed from: f, reason: collision with root package name */
    private final PasskeysRequestOptions f12485f;

    /* renamed from: g, reason: collision with root package name */
    private final PasskeyJsonRequestOptions f12486g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f12487h;

    @Deprecated
    public static final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<GoogleIdTokenRequestOptions> CREATOR = new e();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f12488a;

        /* renamed from: b, reason: collision with root package name */
        private final String f12489b;

        /* renamed from: c, reason: collision with root package name */
        private final String f12490c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f12491d;

        /* renamed from: e, reason: collision with root package name */
        private final String f12492e;

        /* renamed from: f, reason: collision with root package name */
        private final List f12493f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f12494g;

        GoogleIdTokenRequestOptions(boolean z5, String str, String str2, boolean z6, String str3, List list, boolean z7) {
            boolean z8 = true;
            if (z6 && z7) {
                z8 = false;
            }
            AbstractC2546k.b(z8, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.f12488a = z5;
            if (z5) {
                AbstractC2546k.m(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.f12489b = str;
            this.f12490c = str2;
            this.f12491d = z6;
            Parcelable.Creator<BeginSignInRequest> creator = BeginSignInRequest.CREATOR;
            ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                arrayList = new ArrayList(list);
                Collections.sort(arrayList);
            }
            this.f12493f = arrayList;
            this.f12492e = str3;
            this.f12494g = z7;
        }

        public boolean I2() {
            return this.f12491d;
        }

        public List J2() {
            return this.f12493f;
        }

        public String K2() {
            return this.f12492e;
        }

        public String L2() {
            return this.f12490c;
        }

        public String M2() {
            return this.f12489b;
        }

        public boolean N2() {
            return this.f12488a;
        }

        public boolean O2() {
            return this.f12494g;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.f12488a == googleIdTokenRequestOptions.f12488a && AbstractC2544i.a(this.f12489b, googleIdTokenRequestOptions.f12489b) && AbstractC2544i.a(this.f12490c, googleIdTokenRequestOptions.f12490c) && this.f12491d == googleIdTokenRequestOptions.f12491d && AbstractC2544i.a(this.f12492e, googleIdTokenRequestOptions.f12492e) && AbstractC2544i.a(this.f12493f, googleIdTokenRequestOptions.f12493f) && this.f12494g == googleIdTokenRequestOptions.f12494g;
        }

        public int hashCode() {
            return AbstractC2544i.b(Boolean.valueOf(this.f12488a), this.f12489b, this.f12490c, Boolean.valueOf(this.f12491d), this.f12492e, this.f12493f, Boolean.valueOf(this.f12494g));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            int a5 = A3.b.a(parcel);
            A3.b.c(parcel, 1, N2());
            A3.b.w(parcel, 2, M2(), false);
            A3.b.w(parcel, 3, L2(), false);
            A3.b.c(parcel, 4, I2());
            A3.b.w(parcel, 5, K2(), false);
            A3.b.y(parcel, 6, J2(), false);
            A3.b.c(parcel, 7, O2());
            A3.b.b(parcel, a5);
        }
    }

    @Deprecated
    public static final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeyJsonRequestOptions> CREATOR = new f();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f12495a;

        /* renamed from: b, reason: collision with root package name */
        private final String f12496b;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f12497a = false;

            /* renamed from: b, reason: collision with root package name */
            private String f12498b;

            public PasskeyJsonRequestOptions a() {
                return new PasskeyJsonRequestOptions(this.f12497a, this.f12498b);
            }

            public a b(boolean z5) {
                this.f12497a = z5;
                return this;
            }
        }

        PasskeyJsonRequestOptions(boolean z5, String str) {
            if (z5) {
                AbstractC2546k.l(str);
            }
            this.f12495a = z5;
            this.f12496b = str;
        }

        public static a I2() {
            return new a();
        }

        public String J2() {
            return this.f12496b;
        }

        public boolean K2() {
            return this.f12495a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeyJsonRequestOptions)) {
                return false;
            }
            PasskeyJsonRequestOptions passkeyJsonRequestOptions = (PasskeyJsonRequestOptions) obj;
            return this.f12495a == passkeyJsonRequestOptions.f12495a && AbstractC2544i.a(this.f12496b, passkeyJsonRequestOptions.f12496b);
        }

        public int hashCode() {
            return AbstractC2544i.b(Boolean.valueOf(this.f12495a), this.f12496b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            int a5 = A3.b.a(parcel);
            A3.b.c(parcel, 1, K2());
            A3.b.w(parcel, 2, J2(), false);
            A3.b.b(parcel, a5);
        }
    }

    @Deprecated
    public static final class PasskeysRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeysRequestOptions> CREATOR = new g();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f12499a;

        /* renamed from: b, reason: collision with root package name */
        private final byte[] f12500b;

        /* renamed from: c, reason: collision with root package name */
        private final String f12501c;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f12502a = false;

            /* renamed from: b, reason: collision with root package name */
            private byte[] f12503b;

            /* renamed from: c, reason: collision with root package name */
            private String f12504c;

            public PasskeysRequestOptions a() {
                return new PasskeysRequestOptions(this.f12502a, this.f12503b, this.f12504c);
            }

            public a b(boolean z5) {
                this.f12502a = z5;
                return this;
            }
        }

        PasskeysRequestOptions(boolean z5, byte[] bArr, String str) {
            if (z5) {
                AbstractC2546k.l(bArr);
                AbstractC2546k.l(str);
            }
            this.f12499a = z5;
            this.f12500b = bArr;
            this.f12501c = str;
        }

        public static a I2() {
            return new a();
        }

        public byte[] J2() {
            return this.f12500b;
        }

        public String K2() {
            return this.f12501c;
        }

        public boolean L2() {
            return this.f12499a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeysRequestOptions)) {
                return false;
            }
            PasskeysRequestOptions passkeysRequestOptions = (PasskeysRequestOptions) obj;
            return this.f12499a == passkeysRequestOptions.f12499a && Arrays.equals(this.f12500b, passkeysRequestOptions.f12500b) && Objects.equals(this.f12501c, passkeysRequestOptions.f12501c);
        }

        public int hashCode() {
            return (Objects.hash(new Object[]{Boolean.valueOf(this.f12499a), this.f12501c}) * 31) + Arrays.hashCode(this.f12500b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            int a5 = A3.b.a(parcel);
            A3.b.c(parcel, 1, L2());
            A3.b.g(parcel, 2, J2(), false);
            A3.b.w(parcel, 3, K2(), false);
            A3.b.b(parcel, a5);
        }
    }

    @Deprecated
    public static final class PasswordRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = new h();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f12505a;

        PasswordRequestOptions(boolean z5) {
            this.f12505a = z5;
        }

        public boolean I2() {
            return this.f12505a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.f12505a == ((PasswordRequestOptions) obj).f12505a;
        }

        public int hashCode() {
            return AbstractC2544i.b(Boolean.valueOf(this.f12505a));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            int a5 = A3.b.a(parcel);
            A3.b.c(parcel, 1, I2());
            A3.b.b(parcel, a5);
        }
    }

    BeginSignInRequest(PasswordRequestOptions passwordRequestOptions, GoogleIdTokenRequestOptions googleIdTokenRequestOptions, String str, boolean z5, int i5, PasskeysRequestOptions passkeysRequestOptions, PasskeyJsonRequestOptions passkeyJsonRequestOptions, boolean z6) {
        this.f12480a = (PasswordRequestOptions) AbstractC2546k.l(passwordRequestOptions);
        this.f12481b = (GoogleIdTokenRequestOptions) AbstractC2546k.l(googleIdTokenRequestOptions);
        this.f12482c = str;
        this.f12483d = z5;
        this.f12484e = i5;
        if (passkeysRequestOptions == null) {
            PasskeysRequestOptions.a I22 = PasskeysRequestOptions.I2();
            I22.b(false);
            passkeysRequestOptions = I22.a();
        }
        this.f12485f = passkeysRequestOptions;
        if (passkeyJsonRequestOptions == null) {
            PasskeyJsonRequestOptions.a I23 = PasskeyJsonRequestOptions.I2();
            I23.b(false);
            passkeyJsonRequestOptions = I23.a();
        }
        this.f12486g = passkeyJsonRequestOptions;
        this.f12487h = z6;
    }

    public GoogleIdTokenRequestOptions I2() {
        return this.f12481b;
    }

    public PasskeyJsonRequestOptions J2() {
        return this.f12486g;
    }

    public PasskeysRequestOptions K2() {
        return this.f12485f;
    }

    public PasswordRequestOptions L2() {
        return this.f12480a;
    }

    public boolean M2() {
        return this.f12487h;
    }

    public boolean N2() {
        return this.f12483d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return AbstractC2544i.a(this.f12480a, beginSignInRequest.f12480a) && AbstractC2544i.a(this.f12481b, beginSignInRequest.f12481b) && AbstractC2544i.a(this.f12485f, beginSignInRequest.f12485f) && AbstractC2544i.a(this.f12486g, beginSignInRequest.f12486g) && AbstractC2544i.a(this.f12482c, beginSignInRequest.f12482c) && this.f12483d == beginSignInRequest.f12483d && this.f12484e == beginSignInRequest.f12484e && this.f12487h == beginSignInRequest.f12487h;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12480a, this.f12481b, this.f12485f, this.f12486g, this.f12482c, Boolean.valueOf(this.f12483d), Integer.valueOf(this.f12484e), Boolean.valueOf(this.f12487h));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, L2(), i5, false);
        A3.b.u(parcel, 2, I2(), i5, false);
        A3.b.w(parcel, 3, this.f12482c, false);
        A3.b.c(parcel, 4, N2());
        A3.b.n(parcel, 5, this.f12484e);
        A3.b.u(parcel, 6, K2(), i5, false);
        A3.b.u(parcel, 7, J2(), i5, false);
        A3.b.c(parcel, 8, M2());
        A3.b.b(parcel, a5);
    }
}
