package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    java.lang.Object[] f18320a = new java.lang.Object[8];

    /* renamed from: b, reason: collision with root package name */
    int f18321b = 0;

    /* renamed from: c, reason: collision with root package name */
    com.google.android.gms.internal.play_billing.K f18322c;

    public final com.google.android.gms.internal.play_billing.L a(java.lang.Object obj, java.lang.Object obj2) {
        int i9 = this.f18321b + 1;
        java.lang.Object[] objArr = this.f18320a;
        int length = objArr.length;
        int i10 = i9 + i9;
        if (i10 > length) {
            if (i10 > length) {
                length = length + (length >> 1) + 1;
                if (length < i10) {
                    int highestOneBit = java.lang.Integer.highestOneBit(i10 - 1);
                    length = highestOneBit + highestOneBit;
                }
                if (length < 0) {
                    length = com.google.protobuf.Reader.READ_DONE;
                }
            }
            this.f18320a = java.util.Arrays.copyOf(objArr, length);
        }
        com.google.android.gms.internal.play_billing.E.a(obj, obj2);
        java.lang.Object[] objArr2 = this.f18320a;
        int i11 = this.f18321b;
        int i12 = i11 + i11;
        objArr2[i12] = obj;
        objArr2[i12 + 1] = obj2;
        this.f18321b = i11 + 1;
        return this;
    }

    public final com.google.android.gms.internal.play_billing.M b() {
        com.google.android.gms.internal.play_billing.K k9 = this.f18322c;
        if (k9 != null) {
            throw k9.a();
        }
        com.google.android.gms.internal.play_billing.X i9 = com.google.android.gms.internal.play_billing.X.i(this.f18321b, this.f18320a, this);
        com.google.android.gms.internal.play_billing.K k10 = this.f18322c;
        if (k10 == null) {
            return i9;
        }
        throw k10.a();
    }
}
