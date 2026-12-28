package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
final class E extends com.google.android.gms.common.D {

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f15728h;

    E(byte[] bArr) {
        super(java.util.Arrays.copyOfRange(bArr, 0, 25));
        this.f15728h = bArr;
    }

    @Override // com.google.android.gms.common.D
    final byte[] k() {
        return this.f15728h;
    }
}
