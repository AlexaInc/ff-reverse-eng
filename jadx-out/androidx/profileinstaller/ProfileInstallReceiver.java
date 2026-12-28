package androidx.profileinstaller;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ProfileInstallReceiver extends android.content.BroadcastReceiver {

    class a implements androidx.profileinstaller.i.c {
        a() {
        }

        @Override // androidx.profileinstaller.i.c
        public void a(int i9, java.lang.Object obj) {
            androidx.profileinstaller.i.f10644b.a(i9, obj);
        }

        @Override // androidx.profileinstaller.i.c
        public void b(int i9, java.lang.Object obj) {
            androidx.profileinstaller.i.f10644b.b(i9, obj);
            androidx.profileinstaller.ProfileInstallReceiver.this.setResultCode(i9);
        }
    }

    static void a(androidx.profileinstaller.i.c cVar) {
        if (android.os.Build.VERSION.SDK_INT < 24) {
            cVar.b(13, null);
        } else {
            android.os.Process.sendSignal(android.os.Process.myPid(), 10);
            cVar.b(12, null);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        android.os.Bundle extras;
        if (intent == null) {
            return;
        }
        java.lang.String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            androidx.profileinstaller.i.j(context, new androidx.privacysandbox.ads.adservices.measurement.l(), new androidx.profileinstaller.ProfileInstallReceiver.a(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            android.os.Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                java.lang.String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    androidx.profileinstaller.i.k(context, new androidx.privacysandbox.ads.adservices.measurement.l(), new androidx.profileinstaller.ProfileInstallReceiver.a());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        androidx.profileinstaller.i.c(context, new androidx.privacysandbox.ads.adservices.measurement.l(), new androidx.profileinstaller.ProfileInstallReceiver.a());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            a(new androidx.profileinstaller.ProfileInstallReceiver.a());
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        java.lang.String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        androidx.profileinstaller.ProfileInstallReceiver.a aVar = new androidx.profileinstaller.ProfileInstallReceiver.a();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            androidx.profileinstaller.a.b(context, aVar);
        } else {
            aVar.b(16, null);
        }
    }
}
