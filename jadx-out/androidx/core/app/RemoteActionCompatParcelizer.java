package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public class RemoteActionCompatParcelizer {
    public static androidx.core.app.RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        androidx.core.app.RemoteActionCompat remoteActionCompat = new androidx.core.app.RemoteActionCompat();
        remoteActionCompat.f9073a = (androidx.core.graphics.drawable.IconCompat) aVar.v(remoteActionCompat.f9073a, 1);
        remoteActionCompat.f9074b = aVar.l(remoteActionCompat.f9074b, 2);
        remoteActionCompat.f9075c = aVar.l(remoteActionCompat.f9075c, 3);
        remoteActionCompat.f9076d = (android.app.PendingIntent) aVar.r(remoteActionCompat.f9076d, 4);
        remoteActionCompat.f9077e = aVar.h(remoteActionCompat.f9077e, 5);
        remoteActionCompat.f9078f = aVar.h(remoteActionCompat.f9078f, 6);
        return remoteActionCompat;
    }

    public static void write(androidx.core.app.RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f9073a, 1);
        aVar.D(remoteActionCompat.f9074b, 2);
        aVar.D(remoteActionCompat.f9075c, 3);
        aVar.H(remoteActionCompat.f9076d, 4);
        aVar.z(remoteActionCompat.f9077e, 5);
        aVar.z(remoteActionCompat.f9078f, 6);
    }
}
