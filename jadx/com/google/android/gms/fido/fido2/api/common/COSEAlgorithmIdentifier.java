package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class COSEAlgorithmIdentifier implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = new v();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.a f13277a;

    public static class a extends Exception {
        public a(int i5) {
            super("Algorithm with COSE value " + i5 + " not supported");
        }
    }

    COSEAlgorithmIdentifier(com.google.android.gms.fido.fido2.api.common.a aVar) {
        this.f13277a = (com.google.android.gms.fido.fido2.api.common.a) AbstractC2546k.l(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static COSEAlgorithmIdentifier i(int i5) {
        R3.b bVar;
        if (i5 == R3.b.LEGACY_RS1.a()) {
            bVar = R3.b.RS1;
        } else {
            R3.b[] values = R3.b.values();
            int length = values.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    for (R3.b bVar2 : R3.a.values()) {
                        if (bVar2.a() == i5) {
                            bVar = bVar2;
                        }
                    }
                    throw new a(i5);
                }
                R3.b bVar3 = values[i6];
                if (bVar3.a() == i5) {
                    bVar = bVar3;
                    break;
                }
                i6++;
            }
        }
        return new COSEAlgorithmIdentifier(bVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof COSEAlgorithmIdentifier) && this.f13277a.a() == ((COSEAlgorithmIdentifier) obj).f13277a.a();
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13277a);
    }

    public int l() {
        return this.f13277a.a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f13277a.a());
    }
}
