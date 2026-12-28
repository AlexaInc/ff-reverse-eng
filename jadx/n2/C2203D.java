package n2;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: n2.D, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2203D {

    /* renamed from: a, reason: collision with root package name */
    public static final C2203D f22388a = new C2203D();

    /* renamed from: n2.D$a */
    public interface a {
        void a(String str);
    }

    private C2203D() {
    }

    private final boolean b() {
        return com.facebook.e.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    private final void c(a aVar) {
        InstallReferrerClient build = InstallReferrerClient.newBuilder(com.facebook.e.l()).build();
        try {
            build.startConnection(new b(build, aVar));
        } catch (Exception unused) {
        }
    }

    public static final void d(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "callback");
        C2203D c2203d = f22388a;
        if (c2203d.b()) {
            return;
        }
        c2203d.c(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        com.facebook.e.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }

    /* renamed from: n2.D$b */
    public static final class b implements InstallReferrerStateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InstallReferrerClient f22389a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f22390b;

        b(InstallReferrerClient installReferrerClient, a aVar) {
            this.f22389a = installReferrerClient;
            this.f22390b = aVar;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i5) {
            if (i5 == 0) {
                try {
                    ReferrerDetails installReferrer = this.f22389a.getInstallReferrer();
                    Intrinsics.c(installReferrer);
                    String installReferrer2 = installReferrer.getInstallReferrer();
                    if (installReferrer2 != null && (StringsKt.P(installReferrer2, "fb", false, 2, (Object) null) || StringsKt.P(installReferrer2, "facebook", false, 2, (Object) null))) {
                        this.f22390b.a(installReferrer2);
                    }
                    C2203D.f22388a.e();
                } catch (RemoteException | Exception unused) {
                    return;
                }
            } else if (i5 == 2) {
                C2203D.f22388a.e();
            }
            this.f22389a.endConnection();
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
        }
    }
}
