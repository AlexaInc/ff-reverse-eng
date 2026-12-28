package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class COSEAlgorithmIdentifier implements android.os.Parcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier> CREATOR = new com.google.android.gms.fido.fido2.api.common.v();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.a f16360a;

    public static class a extends java.lang.Exception {
        public a(int i9) {
            super("Algorithm with COSE value " + i9 + " not supported");
        }
    }

    COSEAlgorithmIdentifier(com.google.android.gms.fido.fido2.api.common.a aVar) {
        this.f16360a = (com.google.android.gms.fido.fido2.api.common.a) z3.AbstractC3519k.l(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier i(int i9) {
        R3.b bVar;
        if (i9 == R3.b.LEGACY_RS1.a()) {
            bVar = R3.b.RS1;
        } else {
            R3.b[] values = R3.b.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    for (R3.b bVar2 : R3.a.values()) {
                        if (bVar2.a() == i9) {
                            bVar = bVar2;
                        }
                    }
                    throw new com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier.a(i9);
                }
                R3.b bVar3 = values[i10];
                if (bVar3.a() == i9) {
                    bVar = bVar3;
                    break;
                }
                i10++;
            }
        }
        return new com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier(bVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier) && this.f16360a.a() == ((com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier) obj).f16360a.a();
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16360a);
    }

    public int l() {
        return this.f16360a.a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f16360a.a());
    }
}
