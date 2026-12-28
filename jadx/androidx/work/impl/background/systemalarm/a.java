package androidx.work.impl.background.systemalarm;

import P0.AbstractC0299u;
import Y0.i;
import Y0.k;
import Y0.n;
import Z0.m;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f8761a = AbstractC0299u.i("Alarms");

    public static void a(Context context, WorkDatabase workDatabase, n nVar) {
        k H5 = workDatabase.H();
        i d5 = H5.d(nVar);
        if (d5 != null) {
            b(context, nVar, d5.f3433c);
            AbstractC0299u.e().a(f8761a, "Removing SystemIdInfo for workSpecId (" + nVar + ")");
            H5.b(nVar);
        }
    }

    private static void b(Context context, n nVar, int i5) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i5, b.c(context, nVar), Build.VERSION.SDK_INT >= 23 ? 603979776 : 536870912);
        if (service == null || alarmManager == null) {
            return;
        }
        AbstractC0299u.e().a(f8761a, "Cancelling existing alarm with (workSpecId, systemId) (" + nVar + ", " + i5 + ")");
        alarmManager.cancel(service);
    }

    public static void c(Context context, WorkDatabase workDatabase, n nVar, long j5) {
        k H5 = workDatabase.H();
        i d5 = H5.d(nVar);
        if (d5 != null) {
            b(context, nVar, d5.f3433c);
            d(context, nVar, d5.f3433c, j5);
        } else {
            int c5 = new m(workDatabase).c();
            H5.c(Y0.m.a(nVar, c5));
            d(context, nVar, c5, j5);
        }
    }

    private static void d(Context context, n nVar, int i5, long j5) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i5, b.c(context, nVar), Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        if (alarmManager != null) {
            alarmManager.setExact(0, j5, service);
        }
    }
}
