package e;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: e.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC1460a extends IInterface {

    /* renamed from: d, reason: collision with root package name */
    public static final String f18379d = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');

    /* renamed from: e.a$b */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static Object c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void d(Parcel parcel, Parcelable parcelable, int i5) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i5);
            }
        }
    }

    void D(int i5, int i6, int i7, int i8, int i9, Bundle bundle);

    void E0(int i5, int i6, Bundle bundle);

    void M0(String str, Bundle bundle);

    void Q0(Bundle bundle);

    void T0(int i5, Bundle bundle);

    Bundle X(String str, Bundle bundle);

    void m1(String str, Bundle bundle);

    void n0(Bundle bundle);

    void t0(Bundle bundle);

    void t1(Bundle bundle);

    void x1(int i5, Uri uri, boolean z5, Bundle bundle);

    /* renamed from: e.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0199a extends Binder implements InterfaceC1460a {
        public AbstractBinderC0199a() {
            attachInterface(this, InterfaceC1460a.f18379d);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
            String str = InterfaceC1460a.f18379d;
            if (i5 >= 1 && i5 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i5 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i5) {
                case 2:
                    T0(parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 3:
                    M0(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 4:
                    t1((Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    m1(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    x1(parcel.readInt(), (Uri) b.c(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 7:
                    Bundle X5 = X(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, X5, 1);
                    return true;
                case 8:
                    E0(parcel.readInt(), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 9:
                    Q0((Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 10:
                    D(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 11:
                    n0((Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                case 12:
                    t0((Bundle) b.c(parcel, Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i5, parcel, parcel2, i6);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
