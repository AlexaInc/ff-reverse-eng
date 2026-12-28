package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N5 implements InterfaceC1395v2 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15873a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f15874b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ W5 f15875c;

    N5(W5 w5, String str, List list) {
        this.f15873a = str;
        this.f15874b = list;
        this.f15875c = w5;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1395v2
    public final void a(String str, int i5, Throwable th, byte[] bArr, Map map) {
        this.f15875c.D(true, i5, th, bArr, this.f15873a, this.f15874b);
    }
}
