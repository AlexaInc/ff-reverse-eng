package U3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h extends h4.AbstractC2031a implements android.os.IInterface {
    h(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.IGamesService");
    }

    public final void M1(U3.g gVar, long j9) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, gVar);
        f9.writeLong(j9);
        k(15501, f9);
    }

    public final void N1(U3.e eVar, java.lang.String str, boolean z9) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, eVar);
        f9.writeString(str);
        f9.writeInt(z9 ? 1 : 0);
        k(27003, f9);
    }

    public final void O1(U3.e eVar, java.lang.String str, android.os.IBinder iBinder, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, eVar);
        f9.writeString(str);
        f9.writeStrongBinder(iBinder);
        h4.S.c(f9, bundle);
        k(5023, f9);
    }

    public final void P1(U3.e eVar, java.lang.String str, int i9, android.os.IBinder iBinder, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, eVar);
        f9.writeString(str);
        f9.writeInt(i9);
        f9.writeStrongBinder(iBinder);
        h4.S.c(f9, bundle);
        k(7003, f9);
    }

    public final void Q1(android.os.IBinder iBinder, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeStrongBinder(iBinder);
        h4.S.c(f9, bundle);
        k(5005, f9);
    }

    public final void R1(U3.e eVar) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, eVar);
        k(5002, f9);
    }

    public final void S1(U3.e eVar, java.lang.String str, android.os.IBinder iBinder, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, eVar);
        f9.writeString(str);
        f9.writeStrongBinder(iBinder);
        h4.S.c(f9, bundle);
        k(5024, f9);
    }

    public final android.content.Intent T1() {
        android.os.Parcel g9 = g(9005, f());
        android.content.Intent intent = (android.content.Intent) h4.S.a(g9, android.content.Intent.CREATOR);
        g9.recycle();
        return intent;
    }

    public final java.lang.String U1() {
        android.os.Parcel g9 = g(5012, f());
        java.lang.String readString = g9.readString();
        g9.recycle();
        return readString;
    }

    public final void V1() {
        k(5006, f());
    }

    public final void W1(long j9) {
        android.os.Parcel f9 = f();
        f9.writeLong(j9);
        k(5001, f9);
    }

    public final void X1(U3.e eVar, java.lang.String str, int i9, android.os.IBinder iBinder, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, eVar);
        f9.writeString(str);
        f9.writeInt(i9);
        f9.writeStrongBinder(iBinder);
        h4.S.c(f9, bundle);
        k(5025, f9);
    }

    public final void Y1(U3.e eVar, boolean z9) {
        android.os.Parcel f9 = f();
        h4.S.d(f9, eVar);
        f9.writeInt(z9 ? 1 : 0);
        k(6001, f9);
    }
}
