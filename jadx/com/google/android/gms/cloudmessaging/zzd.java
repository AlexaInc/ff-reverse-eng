package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzd implements Parcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    Messenger f12637a;

    public zzd(IBinder iBinder) {
        this.f12637a = new Messenger(iBinder);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return i().equals(((zzd) obj).i());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return i().hashCode();
    }

    public final IBinder i() {
        Messenger messenger = this.f12637a;
        messenger.getClass();
        return messenger.getBinder();
    }

    public final void l(Message message) {
        Messenger messenger = this.f12637a;
        messenger.getClass();
        messenger.send(message);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        Messenger messenger = this.f12637a;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
