package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class CloudMessage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CloudMessage> CREATOR = new v3.b();

    /* renamed from: a, reason: collision with root package name */
    final Intent f12615a;

    public CloudMessage(Intent intent) {
        this.f12615a = intent;
    }

    public Intent I2() {
        return this.f12615a;
    }

    public String J2() {
        String stringExtra = this.f12615a.getStringExtra("google.message_id");
        return stringExtra == null ? this.f12615a.getStringExtra("message_id") : stringExtra;
    }

    final Integer K2() {
        if (this.f12615a.hasExtra("google.product_id")) {
            return Integer.valueOf(this.f12615a.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f12615a, i5, false);
        A3.b.b(parcel, a5);
    }
}
