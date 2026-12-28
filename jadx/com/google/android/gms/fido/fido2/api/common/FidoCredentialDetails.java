package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FidoCredentialDetails extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<FidoCredentialDetails> CREATOR = new y();

    /* renamed from: a, reason: collision with root package name */
    private final String f13293a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13294b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13295c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f13296d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13297e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f13298f;

    FidoCredentialDetails(String str, String str2, byte[] bArr, byte[] bArr2, boolean z5, boolean z6) {
        this.f13293a = str;
        this.f13294b = str2;
        this.f13295c = bArr;
        this.f13296d = bArr2;
        this.f13297e = z5;
        this.f13298f = z6;
    }

    public byte[] I2() {
        return this.f13296d;
    }

    public boolean J2() {
        return this.f13297e;
    }

    public boolean K2() {
        return this.f13298f;
    }

    public String L2() {
        return this.f13294b;
    }

    public byte[] M2() {
        return this.f13295c;
    }

    public String N2() {
        return this.f13293a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FidoCredentialDetails)) {
            return false;
        }
        FidoCredentialDetails fidoCredentialDetails = (FidoCredentialDetails) obj;
        return AbstractC2544i.a(this.f13293a, fidoCredentialDetails.f13293a) && AbstractC2544i.a(this.f13294b, fidoCredentialDetails.f13294b) && Arrays.equals(this.f13295c, fidoCredentialDetails.f13295c) && Arrays.equals(this.f13296d, fidoCredentialDetails.f13296d) && this.f13297e == fidoCredentialDetails.f13297e && this.f13298f == fidoCredentialDetails.f13298f;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13293a, this.f13294b, this.f13295c, this.f13296d, Boolean.valueOf(this.f13297e), Boolean.valueOf(this.f13298f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, N2(), false);
        A3.b.w(parcel, 2, L2(), false);
        A3.b.g(parcel, 3, M2(), false);
        A3.b.g(parcel, 4, I2(), false);
        A3.b.c(parcel, 5, J2());
        A3.b.c(parcel, 6, K2());
        A3.b.b(parcel, a5);
    }
}
