package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.events.ChangeEvent;
import com.google.android.gms.drive.events.CompletionEvent;
import com.google.android.gms.drive.events.zzb;
import com.google.android.gms.drive.events.zzv;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzfp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfp> CREATOR = new C0876q();

    /* renamed from: a, reason: collision with root package name */
    private final int f14087a;

    /* renamed from: b, reason: collision with root package name */
    private final ChangeEvent f14088b;

    /* renamed from: c, reason: collision with root package name */
    private final CompletionEvent f14089c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.drive.events.zzo f14090d;

    /* renamed from: e, reason: collision with root package name */
    private final zzb f14091e;

    /* renamed from: f, reason: collision with root package name */
    private final zzv f14092f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.drive.events.zzr f14093g;

    zzfp(int i5, ChangeEvent changeEvent, CompletionEvent completionEvent, com.google.android.gms.drive.events.zzo zzoVar, zzb zzbVar, zzv zzvVar, com.google.android.gms.drive.events.zzr zzrVar) {
        this.f14087a = i5;
        this.f14088b = changeEvent;
        this.f14089c = completionEvent;
        this.f14090d = zzoVar;
        this.f14091e = zzbVar;
        this.f14092f = zzvVar;
        this.f14093g = zzrVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f14087a);
        A3.b.u(parcel, 3, this.f14088b, i5, false);
        A3.b.u(parcel, 5, this.f14089c, i5, false);
        A3.b.u(parcel, 6, this.f14090d, i5, false);
        A3.b.u(parcel, 7, this.f14091e, i5, false);
        A3.b.u(parcel, 9, this.f14092f, i5, false);
        A3.b.u(parcel, 10, this.f14093g, i5, false);
        A3.b.b(parcel, a5);
    }
}
