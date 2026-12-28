package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f6107a = (IconCompat) aVar.v(remoteActionCompat.f6107a, 1);
        remoteActionCompat.f6108b = aVar.l(remoteActionCompat.f6108b, 2);
        remoteActionCompat.f6109c = aVar.l(remoteActionCompat.f6109c, 3);
        remoteActionCompat.f6110d = (PendingIntent) aVar.r(remoteActionCompat.f6110d, 4);
        remoteActionCompat.f6111e = aVar.h(remoteActionCompat.f6111e, 5);
        remoteActionCompat.f6112f = aVar.h(remoteActionCompat.f6112f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f6107a, 1);
        aVar.D(remoteActionCompat.f6108b, 2);
        aVar.D(remoteActionCompat.f6109c, 3);
        aVar.H(remoteActionCompat.f6110d, 4);
        aVar.z(remoteActionCompat.f6111e, 5);
        aVar.z(remoteActionCompat.f6112f, 6);
    }
}
