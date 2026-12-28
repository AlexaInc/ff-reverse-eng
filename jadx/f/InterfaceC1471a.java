package f;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: f.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface InterfaceC1471a extends IInterface {

    /* renamed from: f, reason: collision with root package name */
    public static final String f18494f = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    /* renamed from: f.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0203a extends Binder implements InterfaceC1471a {

        /* renamed from: f.a$a$a, reason: collision with other inner class name */
        private static class C0204a implements InterfaceC1471a {

            /* renamed from: g, reason: collision with root package name */
            private IBinder f18495g;

            C0204a(IBinder iBinder) {
                this.f18495g = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f18495g;
            }

            @Override // f.InterfaceC1471a
            public void u1(String str, int i5, String str2, Notification notification) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(InterfaceC1471a.f18494f);
                    obtain.writeString(str);
                    obtain.writeInt(i5);
                    obtain.writeString(str2);
                    b.b(obtain, notification, 0);
                    this.f18495g.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static InterfaceC1471a f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC1471a.f18494f);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC1471a)) ? new C0204a(iBinder) : (InterfaceC1471a) queryLocalInterface;
        }
    }

    /* renamed from: f.a$b */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Parcel parcel, Parcelable parcelable, int i5) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i5);
            }
        }
    }

    void u1(String str, int i5, String str2, Notification notification);
}
