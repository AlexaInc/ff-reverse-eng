package com.google.android.play.deku;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class s extends d implements t {
    public s() {
        super("com.google.android.play.deku.protocol.IDekuSdkController");
    }

    @Override // com.google.android.play.deku.d
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        v vVar = null;
        w wVar = null;
        w wVar2 = null;
        switch (i5) {
            case 1:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.play.deku.protocol.IDekuServiceController");
                    vVar = queryLocalInterface instanceof v ? (v) queryLocalInterface : new u(readStrongBinder);
                }
                Bundle bundle = (Bundle) e.a(parcel, Bundle.CREATOR);
                e.c(parcel);
                f0(vVar, bundle);
                return true;
            case 2:
                int readInt = parcel.readInt();
                Bundle bundle2 = (Bundle) e.a(parcel, Bundle.CREATOR);
                e.c(parcel);
                F(readInt, bundle2);
                return true;
            case 3:
                Bundle bundle3 = (Bundle) e.a(parcel, Bundle.CREATOR);
                e.c(parcel);
                h0(bundle3);
                return true;
            case 4:
                Bundle bundle4 = (Bundle) e.a(parcel, Bundle.CREATOR);
                e.c(parcel);
                d(bundle4);
                return true;
            case 5:
                int readInt2 = parcel.readInt();
                Bundle bundle5 = (Bundle) e.a(parcel, Bundle.CREATOR);
                e.c(parcel);
                A1(readInt2, bundle5);
                return true;
            case 6:
                int i7 = e.f18237a;
                boolean z5 = parcel.readInt() != 0;
                Bundle bundle6 = (Bundle) e.a(parcel, Bundle.CREATOR);
                e.c(parcel);
                d1(z5, bundle6);
                return true;
            case 7:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.play.deku.protocol.IGameStateListener");
                    wVar2 = queryLocalInterface2 instanceof w ? (w) queryLocalInterface2 : new w(readStrongBinder2);
                }
                String readString = parcel.readString();
                Bundle bundle7 = (Bundle) e.a(parcel, Bundle.CREATOR);
                e.c(parcel);
                x(wVar2, readString, bundle7);
                return true;
            case 8:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.play.deku.protocol.IGameStateListener");
                    wVar = queryLocalInterface3 instanceof w ? (w) queryLocalInterface3 : new w(readStrongBinder3);
                }
                String readString2 = parcel.readString();
                Bundle bundle8 = (Bundle) e.a(parcel, Bundle.CREATOR);
                e.c(parcel);
                n(wVar, readString2, bundle8);
                return true;
            default:
                return false;
        }
    }
}
