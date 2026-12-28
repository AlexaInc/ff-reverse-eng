package U3;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import h4.AbstractC1537a;
import h4.S;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h extends AbstractC1537a implements IInterface {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.IGamesService");
    }

    public final void M1(g gVar, long j5) {
        Parcel f5 = f();
        S.d(f5, gVar);
        f5.writeLong(j5);
        k(15501, f5);
    }

    public final void N1(e eVar, String str, boolean z5) {
        Parcel f5 = f();
        S.d(f5, eVar);
        f5.writeString(str);
        f5.writeInt(z5 ? 1 : 0);
        k(27003, f5);
    }

    public final void O1(e eVar, String str, IBinder iBinder, Bundle bundle) {
        Parcel f5 = f();
        S.d(f5, eVar);
        f5.writeString(str);
        f5.writeStrongBinder(iBinder);
        S.c(f5, bundle);
        k(5023, f5);
    }

    public final void P1(e eVar, String str, int i5, IBinder iBinder, Bundle bundle) {
        Parcel f5 = f();
        S.d(f5, eVar);
        f5.writeString(str);
        f5.writeInt(i5);
        f5.writeStrongBinder(iBinder);
        S.c(f5, bundle);
        k(7003, f5);
    }

    public final void Q1(IBinder iBinder, Bundle bundle) {
        Parcel f5 = f();
        f5.writeStrongBinder(iBinder);
        S.c(f5, bundle);
        k(5005, f5);
    }

    public final void R1(e eVar) {
        Parcel f5 = f();
        S.d(f5, eVar);
        k(5002, f5);
    }

    public final void S1(e eVar, String str, IBinder iBinder, Bundle bundle) {
        Parcel f5 = f();
        S.d(f5, eVar);
        f5.writeString(str);
        f5.writeStrongBinder(iBinder);
        S.c(f5, bundle);
        k(5024, f5);
    }

    public final Intent T1() {
        Parcel g5 = g(9005, f());
        Intent intent = (Intent) S.a(g5, Intent.CREATOR);
        g5.recycle();
        return intent;
    }

    public final String U1() {
        Parcel g5 = g(5012, f());
        String readString = g5.readString();
        g5.recycle();
        return readString;
    }

    public final void V1() {
        k(5006, f());
    }

    public final void W1(long j5) {
        Parcel f5 = f();
        f5.writeLong(j5);
        k(5001, f5);
    }

    public final void X1(e eVar, String str, int i5, IBinder iBinder, Bundle bundle) {
        Parcel f5 = f();
        S.d(f5, eVar);
        f5.writeString(str);
        f5.writeInt(i5);
        f5.writeStrongBinder(iBinder);
        S.c(f5, bundle);
        k(5025, f5);
    }

    public final void Y1(e eVar, boolean z5) {
        Parcel f5 = f();
        S.d(f5, eVar);
        f5.writeInt(z5 ? 1 : 0);
        k(6001, f5);
    }
}
