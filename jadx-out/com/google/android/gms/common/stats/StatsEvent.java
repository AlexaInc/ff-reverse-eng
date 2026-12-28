package com.google.android.gms.common.stats;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class StatsEvent extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {
    public abstract java.lang.String a();

    public final java.lang.String toString() {
        long zza = zza();
        int zzb = zzb();
        java.lang.String a9 = a();
        int length = java.lang.String.valueOf(zza).length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 1 + java.lang.String.valueOf(zzb).length() + 3 + a9.length());
        sb.append(zza);
        sb.append("\t");
        sb.append(zzb);
        sb.append("\t-1");
        sb.append(a9);
        return sb.toString();
    }

    public abstract long zza();

    public abstract int zzb();
}
