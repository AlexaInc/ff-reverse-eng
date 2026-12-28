package com.google.android.gms.common;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class E extends D {

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f12645h;

    E(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f12645h = bArr;
    }

    @Override // com.google.android.gms.common.D
    final byte[] k() {
        return this.f12645h;
    }
}
