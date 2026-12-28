package com.google.android.gms.cloudmessaging;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzd implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.cloudmessaging.zzd> CREATOR = new com.google.android.gms.cloudmessaging.d();

    /* renamed from: a, reason: collision with root package name */
    android.os.Messenger f15720a;

    public zzd(android.os.IBinder iBinder) {
        this.f15720a = new android.os.Messenger(iBinder);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return i().equals(((com.google.android.gms.cloudmessaging.zzd) obj).i());
        } catch (java.lang.ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return i().hashCode();
    }

    public final android.os.IBinder i() {
        android.os.Messenger messenger = this.f15720a;
        messenger.getClass();
        return messenger.getBinder();
    }

    public final void l(android.os.Message message) {
        android.os.Messenger messenger = this.f15720a;
        messenger.getClass();
        messenger.send(message);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        android.os.Messenger messenger = this.f15720a;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
