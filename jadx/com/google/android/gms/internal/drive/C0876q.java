package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.events.ChangeEvent;
import com.google.android.gms.drive.events.CompletionEvent;
import com.google.android.gms.drive.events.zzb;
import com.google.android.gms.drive.events.zzv;

/* renamed from: com.google.android.gms.internal.drive.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0876q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ChangeEvent changeEvent = null;
        CompletionEvent completionEvent = null;
        com.google.android.gms.drive.events.zzo zzoVar = null;
        zzb zzbVar = null;
        zzv zzvVar = null;
        com.google.android.gms.drive.events.zzr zzrVar = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 3) {
                changeEvent = (ChangeEvent) A3.a.p(parcel, D5, ChangeEvent.CREATOR);
            } else if (w5 == 5) {
                completionEvent = (CompletionEvent) A3.a.p(parcel, D5, CompletionEvent.CREATOR);
            } else if (w5 == 6) {
                zzoVar = (com.google.android.gms.drive.events.zzo) A3.a.p(parcel, D5, com.google.android.gms.drive.events.zzo.CREATOR);
            } else if (w5 == 7) {
                zzbVar = (zzb) A3.a.p(parcel, D5, zzb.CREATOR);
            } else if (w5 == 9) {
                zzvVar = (zzv) A3.a.p(parcel, D5, zzv.CREATOR);
            } else if (w5 != 10) {
                A3.a.L(parcel, D5);
            } else {
                zzrVar = (com.google.android.gms.drive.events.zzr) A3.a.p(parcel, D5, com.google.android.gms.drive.events.zzr.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzfp(i5, changeEvent, completionEvent, zzoVar, zzbVar, zzvVar, zzrVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzfp[i5];
    }
}
