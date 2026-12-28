package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import r4.InterfaceC2331f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Q4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzbh f15905a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15906b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.B0 f15907c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15908d;

    Q4(C1301h5 c1301h5, zzbh zzbhVar, String str, com.google.android.gms.internal.measurement.B0 b02) {
        this.f15905a = zzbhVar;
        this.f15906b = str;
        this.f15907c = b02;
        this.f15908d = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.B0 b02;
        f6 Q5;
        C1301h5 c1301h5;
        InterfaceC2331f interfaceC2331f;
        byte[] bArr = null;
        try {
            try {
                c1301h5 = this.f15908d;
                interfaceC2331f = c1301h5.f16331d;
            } catch (RemoteException e5) {
                this.f15908d.f16617a.b().r().b("Failed to send event to the service to bundle", e5);
            }
            if (interfaceC2331f == null) {
                X2 x22 = c1301h5.f16617a;
                x22.b().r().a("Discarding data. Failed to send event to service to bundle");
                Q5 = x22.Q();
                b02 = this.f15907c;
                Q5.K(b02, bArr);
            }
            bArr = interfaceC2331f.R0(this.f15905a, this.f15906b);
            c1301h5.T();
            C1301h5 c1301h52 = this.f15908d;
            b02 = this.f15907c;
            Q5 = c1301h52.f16617a.Q();
            Q5.K(b02, bArr);
        } catch (Throwable th) {
            C1301h5 c1301h53 = this.f15908d;
            c1301h53.f16617a.Q().K(this.f15907c, null);
            throw th;
        }
    }
}
