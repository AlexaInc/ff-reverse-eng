package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
    public abstract String a();

    public final String toString() {
        long zza = zza();
        int zzb = zzb();
        String a5 = a();
        int length = String.valueOf(zza).length();
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(zzb).length() + 3 + a5.length());
        sb.append(zza);
        sb.append("\t");
        sb.append(zzb);
        sb.append("\t-1");
        sb.append(a5);
        return sb.toString();
    }

    public abstract long zza();

    public abstract int zzb();
}
