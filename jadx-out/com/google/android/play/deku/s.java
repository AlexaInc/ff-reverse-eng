package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class s extends com.google.android.play.deku.d implements com.google.android.play.deku.t {
    public s() {
        super("com.google.android.play.deku.protocol.IDekuSdkController");
    }

    @Override // com.google.android.play.deku.d
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        com.google.android.play.deku.v vVar = null;
        com.google.android.play.deku.w wVar = null;
        com.google.android.play.deku.w wVar2 = null;
        switch (i9) {
            case 1:
                android.os.IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    android.os.IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.play.deku.protocol.IDekuServiceController");
                    vVar = queryLocalInterface instanceof com.google.android.play.deku.v ? (com.google.android.play.deku.v) queryLocalInterface : new com.google.android.play.deku.u(readStrongBinder);
                }
                android.os.Bundle bundle = (android.os.Bundle) com.google.android.play.deku.e.a(parcel, android.os.Bundle.CREATOR);
                com.google.android.play.deku.e.c(parcel);
                f0(vVar, bundle);
                return true;
            case 2:
                int readInt = parcel.readInt();
                android.os.Bundle bundle2 = (android.os.Bundle) com.google.android.play.deku.e.a(parcel, android.os.Bundle.CREATOR);
                com.google.android.play.deku.e.c(parcel);
                F(readInt, bundle2);
                return true;
            case 3:
                android.os.Bundle bundle3 = (android.os.Bundle) com.google.android.play.deku.e.a(parcel, android.os.Bundle.CREATOR);
                com.google.android.play.deku.e.c(parcel);
                h0(bundle3);
                return true;
            case 4:
                android.os.Bundle bundle4 = (android.os.Bundle) com.google.android.play.deku.e.a(parcel, android.os.Bundle.CREATOR);
                com.google.android.play.deku.e.c(parcel);
                d(bundle4);
                return true;
            case 5:
                int readInt2 = parcel.readInt();
                android.os.Bundle bundle5 = (android.os.Bundle) com.google.android.play.deku.e.a(parcel, android.os.Bundle.CREATOR);
                com.google.android.play.deku.e.c(parcel);
                A1(readInt2, bundle5);
                return true;
            case 6:
                int i11 = com.google.android.play.deku.e.f21320a;
                boolean z9 = parcel.readInt() != 0;
                android.os.Bundle bundle6 = (android.os.Bundle) com.google.android.play.deku.e.a(parcel, android.os.Bundle.CREATOR);
                com.google.android.play.deku.e.c(parcel);
                d1(z9, bundle6);
                return true;
            case 7:
                android.os.IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    android.os.IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.play.deku.protocol.IGameStateListener");
                    wVar2 = queryLocalInterface2 instanceof com.google.android.play.deku.w ? (com.google.android.play.deku.w) queryLocalInterface2 : new com.google.android.play.deku.w(readStrongBinder2);
                }
                java.lang.String readString = parcel.readString();
                android.os.Bundle bundle7 = (android.os.Bundle) com.google.android.play.deku.e.a(parcel, android.os.Bundle.CREATOR);
                com.google.android.play.deku.e.c(parcel);
                x(wVar2, readString, bundle7);
                return true;
            case 8:
                android.os.IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    android.os.IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.play.deku.protocol.IGameStateListener");
                    wVar = queryLocalInterface3 instanceof com.google.android.play.deku.w ? (com.google.android.play.deku.w) queryLocalInterface3 : new com.google.android.play.deku.w(readStrongBinder3);
                }
                java.lang.String readString2 = parcel.readString();
                android.os.Bundle bundle8 = (android.os.Bundle) com.google.android.play.deku.e.a(parcel, android.os.Bundle.CREATOR);
                com.google.android.play.deku.e.c(parcel);
                n(wVar, readString2, bundle8);
                return true;
            default:
                return false;
        }
    }
}
