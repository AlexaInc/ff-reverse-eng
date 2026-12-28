package t3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import c4.AbstractC0632a;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* renamed from: t3.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2394s extends AbstractC0632a implements IInterface {
    C2394s(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void M1(InterfaceC2393r interfaceC2393r, GoogleSignInOptions googleSignInOptions) {
        Parcel f5 = f();
        c4.d.d(f5, interfaceC2393r);
        c4.d.c(f5, googleSignInOptions);
        g(102, f5);
    }

    public final void k(InterfaceC2393r interfaceC2393r, GoogleSignInOptions googleSignInOptions) {
        Parcel f5 = f();
        c4.d.d(f5, interfaceC2393r);
        c4.d.c(f5, googleSignInOptions);
        g(103, f5);
    }
}
