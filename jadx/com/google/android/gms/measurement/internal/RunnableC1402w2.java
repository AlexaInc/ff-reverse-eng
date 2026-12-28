package com.google.android.gms.measurement.internal;

import java.util.Map;
import r4.AbstractC2341p;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.w2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1402w2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1395v2 f16642a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16643b;

    /* renamed from: c, reason: collision with root package name */
    private final Throwable f16644c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f16645d;

    /* renamed from: e, reason: collision with root package name */
    private final String f16646e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f16647f;

    /* synthetic */ RunnableC1402w2(String str, InterfaceC1395v2 interfaceC1395v2, int i5, Throwable th, byte[] bArr, Map map, AbstractC2341p abstractC2341p) {
        AbstractC2546k.l(interfaceC1395v2);
        this.f16642a = interfaceC1395v2;
        this.f16643b = i5;
        this.f16644c = th;
        this.f16645d = bArr;
        this.f16646e = str;
        this.f16647f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16642a.a(this.f16646e, this.f16643b, this.f16644c, this.f16645d, this.f16647f);
    }
}
