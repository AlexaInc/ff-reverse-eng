package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import r4.InterfaceC2331f;
import r4.InterfaceC2334i;
import r4.InterfaceC2337l;

/* renamed from: com.google.android.gms.measurement.internal.i2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1305i2 extends com.google.android.gms.internal.measurement.O implements InterfaceC2331f {
    C1305i2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // r4.InterfaceC2331f
    public final zzap B1(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        Parcel g5 = g(21, f5);
        zzap zzapVar = (zzap) com.google.android.gms.internal.measurement.Q.a(g5, zzap.CREATOR);
        g5.recycle();
        return zzapVar;
    }

    @Override // r4.InterfaceC2331f
    public final List C(String str, String str2, boolean z5, zzr zzrVar) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        int i5 = com.google.android.gms.internal.measurement.Q.f14436b;
        f5.writeInt(z5 ? 1 : 0);
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        Parcel g5 = g(14, f5);
        ArrayList createTypedArrayList = g5.createTypedArrayList(zzqb.CREATOR);
        g5.recycle();
        return createTypedArrayList;
    }

    @Override // r4.InterfaceC2331f
    public final void D0(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(4, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void E1(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(20, f5);
    }

    @Override // r4.InterfaceC2331f
    public final List F1(String str, String str2, zzr zzrVar) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeString(str2);
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        Parcel g5 = g(16, f5);
        ArrayList createTypedArrayList = g5.createTypedArrayList(zzai.CREATOR);
        g5.recycle();
        return createTypedArrayList;
    }

    @Override // r4.InterfaceC2331f
    public final String I0(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        Parcel g5 = g(11, f5);
        String readString = g5.readString();
        g5.recycle();
        return readString;
    }

    @Override // r4.InterfaceC2331f
    public final void I1(long j5, String str, String str2, String str3) {
        Parcel f5 = f();
        f5.writeLong(j5);
        f5.writeString(str);
        f5.writeString(str2);
        f5.writeString(str3);
        k(10, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void N(zzr zzrVar, zzpc zzpcVar, InterfaceC2337l interfaceC2337l) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        com.google.android.gms.internal.measurement.Q.d(f5, zzpcVar);
        com.google.android.gms.internal.measurement.Q.e(f5, interfaceC2337l);
        k(29, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void P(Bundle bundle, zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, bundle);
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(19, f5);
    }

    @Override // r4.InterfaceC2331f
    public final byte[] R0(zzbh zzbhVar, String str) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzbhVar);
        f5.writeString(str);
        Parcel g5 = g(9, f5);
        byte[] createByteArray = g5.createByteArray();
        g5.recycle();
        return createByteArray;
    }

    @Override // r4.InterfaceC2331f
    public final void S0(zzai zzaiVar, zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzaiVar);
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(12, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void V0(zzqb zzqbVar, zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzqbVar);
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(2, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void a1(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(25, f5);
    }

    @Override // r4.InterfaceC2331f
    public final List c0(String str, String str2, String str3) {
        Parcel f5 = f();
        f5.writeString(null);
        f5.writeString(str2);
        f5.writeString(str3);
        Parcel g5 = g(17, f5);
        ArrayList createTypedArrayList = g5.createTypedArrayList(zzai.CREATOR);
        g5.recycle();
        return createTypedArrayList;
    }

    @Override // r4.InterfaceC2331f
    public final void e0(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(26, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void g0(zzr zzrVar, Bundle bundle, InterfaceC2334i interfaceC2334i) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        com.google.android.gms.internal.measurement.Q.d(f5, bundle);
        com.google.android.gms.internal.measurement.Q.e(f5, interfaceC2334i);
        k(31, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void p1(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(27, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void q(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(18, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void s1(zzr zzrVar, zzag zzagVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        com.google.android.gms.internal.measurement.Q.d(f5, zzagVar);
        k(30, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void t(zzbh zzbhVar, zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzbhVar);
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(1, f5);
    }

    @Override // r4.InterfaceC2331f
    public final void x0(zzr zzrVar) {
        Parcel f5 = f();
        com.google.android.gms.internal.measurement.Q.d(f5, zzrVar);
        k(6, f5);
    }

    @Override // r4.InterfaceC2331f
    public final List z0(String str, String str2, String str3, boolean z5) {
        Parcel f5 = f();
        f5.writeString(null);
        f5.writeString(str2);
        f5.writeString(str3);
        int i5 = com.google.android.gms.internal.measurement.Q.f14436b;
        f5.writeInt(z5 ? 1 : 0);
        Parcel g5 = g(15, f5);
        ArrayList createTypedArrayList = g5.createTypedArrayList(zzqb.CREATOR);
        g5.recycle();
        return createTypedArrayList;
    }
}
