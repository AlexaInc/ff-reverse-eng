package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class W implements android.os.Parcelable.Creator {
    static void c(com.google.firebase.messaging.RemoteMessage remoteMessage, android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.f(parcel, 2, remoteMessage.f22309a, false);
        A3.b.b(parcel, a9);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.messaging.RemoteMessage createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        android.os.Bundle bundle = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 2) {
                A3.a.L(parcel, D9);
            } else {
                bundle = A3.a.f(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.firebase.messaging.RemoteMessage(bundle);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.messaging.RemoteMessage[] newArray(int i9) {
        return new com.google.firebase.messaging.RemoteMessage[i9];
    }
}
