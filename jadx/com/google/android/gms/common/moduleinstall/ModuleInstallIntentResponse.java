package com.google.android.gms.common.moduleinstall;

import A3.b;
import D3.f;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ModuleInstallIntentResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallIntentResponse> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    private final PendingIntent f12954a;

    public ModuleInstallIntentResponse(PendingIntent pendingIntent) {
        this.f12954a = pendingIntent;
    }

    public PendingIntent I2() {
        return this.f12954a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.u(parcel, 1, I2(), i5, false);
        b.b(parcel, a5);
    }
}
