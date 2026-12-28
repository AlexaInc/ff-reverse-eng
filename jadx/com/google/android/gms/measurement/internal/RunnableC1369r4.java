package com.google.android.gms.measurement.internal;

import java.net.URL;
import java.util.Map;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.r4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1369r4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final URL f16566a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f16567b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1349o4 f16568c;

    /* renamed from: d, reason: collision with root package name */
    private final String f16569d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f16570e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ C1376s4 f16571f;

    public RunnableC1369r4(C1376s4 c1376s4, String str, URL url, byte[] bArr, Map map, InterfaceC1349o4 interfaceC1349o4) {
        this.f16571f = c1376s4;
        AbstractC2546k.f(str);
        AbstractC2546k.l(url);
        AbstractC2546k.l(interfaceC1349o4);
        this.f16566a = url;
        this.f16567b = bArr;
        this.f16568c = interfaceC1349o4;
        this.f16569d = str;
        this.f16570e = map;
    }

    private final void b(final int i5, final Exception exc, final byte[] bArr, final Map map) {
        this.f16571f.f16617a.f().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.p4
            @Override // java.lang.Runnable
            public final void run() {
                r0.f16568c.a(RunnableC1369r4.this.f16569d, i5, exc, bArr, map);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.OutputStream] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.RunnableC1369r4.run():void");
    }
}
