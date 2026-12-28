package com.google.android.gms.measurement.internal;

import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O5 implements InterfaceC1395v2 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15880a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Z5 f15881b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ W5 f15882c;

    O5(W5 w5, String str, Z5 z5) {
        this.f15880a = str;
        this.f15881b = z5;
        this.f15882c = w5;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1395v2
    public final void a(String str, int i5, Throwable th, byte[] bArr, Map map) {
        this.f15882c.E(this.f15880a, i5, th, bArr, this.f15881b);
    }
}
