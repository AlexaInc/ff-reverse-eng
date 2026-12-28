package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.AbstractBinderC1103x0;
import com.google.android.gms.internal.measurement.zzdh;
import com.google.android.gms.internal.measurement.zzdj;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.C1342n4;
import java.util.Map;
import y.C2504a;
import z3.AbstractC2546k;

@DynamiteApi
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AppMeasurementDynamiteService extends AbstractBinderC1103x0 {

    /* renamed from: g, reason: collision with root package name */
    X2 f15720g = null;

    /* renamed from: h, reason: collision with root package name */
    private final Map f15721h = new C2504a();

    public static /* synthetic */ void $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.F0 f02) {
        try {
            f02.b();
        } catch (RemoteException e5) {
            ((X2) AbstractC2546k.l(appMeasurementDynamiteService.f15720g)).b().w().b("Failed to call IDynamiteUploadBatchesCallback", e5);
        }
    }

    private final void g() {
        if (this.f15720g == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    private final void k(com.google.android.gms.internal.measurement.B0 b02, String str) {
        g();
        this.f15720g.Q().N(b02, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void beginAdUnitExposure(@NonNull String str, long j5) throws RemoteException {
        g();
        this.f15720g.A().l(str, j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) throws RemoteException {
        g();
        this.f15720g.K().x(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void clearMeasurementEnabled(long j5) throws RemoteException {
        g();
        this.f15720g.K().W(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void endAdUnitExposure(@NonNull String str, long j5) throws RemoteException {
        g();
        this.f15720g.A().m(str, j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void generateEventId(com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        long C02 = this.f15720g.Q().C0();
        g();
        this.f15720g.Q().M(b02, C02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getAppInstanceId(com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        this.f15720g.f().A(new RunnableC1271d3(this, b02));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getCachedAppInstanceId(com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        k(b02, this.f15720g.K().p0());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getConditionalUserProperties(String str, String str2, com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        this.f15720g.f().A(new I4(this, b02, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getCurrentScreenClass(com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        k(b02, this.f15720g.K().q0());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getCurrentScreenName(com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        k(b02, this.f15720g.K().r0());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getGmpAppId(com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        C1342n4 K5 = this.f15720g.K();
        X2 x22 = K5.f16617a;
        String str = null;
        if (x22.B().P(null, AbstractC1298h2.f16303q1) || K5.f16617a.R() == null) {
            try {
                str = r4.b0.b(x22.c(), "google_app_id", K5.f16617a.e());
            } catch (IllegalStateException e5) {
                K5.f16617a.b().r().b("getGoogleAppId failed with exception", e5);
            }
        } else {
            str = K5.f16617a.R();
        }
        k(b02, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getMaxUserProperties(String str, com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        this.f15720g.K().j0(str);
        g();
        this.f15720g.Q().L(b02, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getSessionId(com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        C1342n4 K5 = this.f15720g.K();
        K5.f16617a.f().A(new RunnableC1258b4(K5, b02));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getTestFlag(com.google.android.gms.internal.measurement.B0 b02, int i5) throws RemoteException {
        g();
        if (i5 == 0) {
            this.f15720g.Q().N(b02, this.f15720g.K().s0());
            return;
        }
        if (i5 == 1) {
            this.f15720g.Q().M(b02, this.f15720g.K().o0().longValue());
            return;
        }
        if (i5 != 2) {
            if (i5 == 3) {
                this.f15720g.Q().L(b02, this.f15720g.K().n0().intValue());
                return;
            } else {
                if (i5 != 4) {
                    return;
                }
                this.f15720g.Q().H(b02, this.f15720g.K().l0().booleanValue());
                return;
            }
        }
        f6 Q5 = this.f15720g.Q();
        double doubleValue = this.f15720g.K().m0().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", doubleValue);
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            Q5.f16617a.b().w().b("Error returning double value to wrapper", e5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void getUserProperties(String str, String str2, boolean z5, com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        this.f15720g.f().A(new S3(this, b02, str, str2, z5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void initForTests(@NonNull Map map) throws RemoteException {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void initialize(P3.a aVar, zzdh zzdhVar, long j5) throws RemoteException {
        X2 x22 = this.f15720g;
        if (x22 == null) {
            this.f15720g = X2.J((Context) AbstractC2546k.l((Context) P3.b.k(aVar)), zzdhVar, Long.valueOf(j5));
        } else {
            x22.b().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void isDataCollectionEnabled(com.google.android.gms.internal.measurement.B0 b02) throws RemoteException {
        g();
        this.f15720g.f().A(new RunnableC1315j5(this, b02));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z5, boolean z6, long j5) throws RemoteException {
        g();
        this.f15720g.K().D(str, str2, bundle, z5, z6, j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void logEventAndBundle(String str, String str2, Bundle bundle, com.google.android.gms.internal.measurement.B0 b02, long j5) throws RemoteException {
        g();
        AbstractC2546k.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f15720g.f().A(new RunnableC1424z3(this, b02, new zzbh(str2, new zzbf(bundle), "app", j5), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void logHealthData(int i5, @NonNull String str, @NonNull P3.a aVar, @NonNull P3.a aVar2, @NonNull P3.a aVar3) throws RemoteException {
        g();
        this.f15720g.b().G(i5, true, false, str, aVar == null ? null : P3.b.k(aVar), aVar2 == null ? null : P3.b.k(aVar2), aVar3 != null ? P3.b.k(aVar3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityCreated(@NonNull P3.a aVar, @NonNull Bundle bundle, long j5) throws RemoteException {
        g();
        onActivityCreatedByScionActivityInfo(zzdj.I2((Activity) AbstractC2546k.l((Activity) P3.b.k(aVar))), bundle, j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityCreatedByScionActivityInfo(zzdj zzdjVar, Bundle bundle, long j5) {
        g();
        C1335m4 c1335m4 = this.f15720g.K().f16443c;
        if (c1335m4 != null) {
            this.f15720g.K().y();
            c1335m4.a(zzdjVar, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityDestroyed(@NonNull P3.a aVar, long j5) throws RemoteException {
        g();
        onActivityDestroyedByScionActivityInfo(zzdj.I2((Activity) AbstractC2546k.l((Activity) P3.b.k(aVar))), j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityDestroyedByScionActivityInfo(zzdj zzdjVar, long j5) throws RemoteException {
        g();
        C1335m4 c1335m4 = this.f15720g.K().f16443c;
        if (c1335m4 != null) {
            this.f15720g.K().y();
            c1335m4.c(zzdjVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityPaused(@NonNull P3.a aVar, long j5) throws RemoteException {
        g();
        onActivityPausedByScionActivityInfo(zzdj.I2((Activity) AbstractC2546k.l((Activity) P3.b.k(aVar))), j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityPausedByScionActivityInfo(zzdj zzdjVar, long j5) throws RemoteException {
        g();
        C1335m4 c1335m4 = this.f15720g.K().f16443c;
        if (c1335m4 != null) {
            this.f15720g.K().y();
            c1335m4.b(zzdjVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityResumed(@NonNull P3.a aVar, long j5) throws RemoteException {
        g();
        onActivityResumedByScionActivityInfo(zzdj.I2((Activity) AbstractC2546k.l((Activity) P3.b.k(aVar))), j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityResumedByScionActivityInfo(zzdj zzdjVar, long j5) throws RemoteException {
        g();
        C1335m4 c1335m4 = this.f15720g.K().f16443c;
        if (c1335m4 != null) {
            this.f15720g.K().y();
            c1335m4.e(zzdjVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivitySaveInstanceState(P3.a aVar, com.google.android.gms.internal.measurement.B0 b02, long j5) throws RemoteException {
        g();
        onActivitySaveInstanceStateByScionActivityInfo(zzdj.I2((Activity) AbstractC2546k.l((Activity) P3.b.k(aVar))), b02, j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivitySaveInstanceStateByScionActivityInfo(zzdj zzdjVar, com.google.android.gms.internal.measurement.B0 b02, long j5) throws RemoteException {
        g();
        C1335m4 c1335m4 = this.f15720g.K().f16443c;
        Bundle bundle = new Bundle();
        if (c1335m4 != null) {
            this.f15720g.K().y();
            c1335m4.d(zzdjVar, bundle);
        }
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            this.f15720g.b().w().b("Error returning bundle value to wrapper", e5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityStarted(@NonNull P3.a aVar, long j5) throws RemoteException {
        g();
        onActivityStartedByScionActivityInfo(zzdj.I2((Activity) AbstractC2546k.l((Activity) P3.b.k(aVar))), j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityStartedByScionActivityInfo(zzdj zzdjVar, long j5) throws RemoteException {
        g();
        if (this.f15720g.K().f16443c != null) {
            this.f15720g.K().y();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityStopped(@NonNull P3.a aVar, long j5) throws RemoteException {
        g();
        onActivityStoppedByScionActivityInfo(zzdj.I2((Activity) AbstractC2546k.l((Activity) P3.b.k(aVar))), j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void onActivityStoppedByScionActivityInfo(zzdj zzdjVar, long j5) throws RemoteException {
        g();
        if (this.f15720g.K().f16443c != null) {
            this.f15720g.K().y();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void performAction(Bundle bundle, com.google.android.gms.internal.measurement.B0 b02, long j5) throws RemoteException {
        g();
        b02.d(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.I0 i02) throws RemoteException {
        r4.N n5;
        g();
        Map map = this.f15721h;
        synchronized (map) {
            try {
                n5 = (r4.N) map.get(Integer.valueOf(i02.b()));
                if (n5 == null) {
                    n5 = new a6(this, i02);
                    map.put(Integer.valueOf(i02.b()), n5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f15720g.K().J(n5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void resetAnalyticsData(long j5) throws RemoteException {
        g();
        this.f15720g.K().L(j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void retrieveAndUploadBatches(final com.google.android.gms.internal.measurement.F0 f02) {
        g();
        if (this.f15720g.B().P(null, AbstractC1298h2.f16238S0)) {
            this.f15720g.K().M(new Runnable() { // from class: r4.u
                @Override // java.lang.Runnable
                public final void run() {
                    AppMeasurementDynamiteService.$r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(AppMeasurementDynamiteService.this, f02);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j5) throws RemoteException {
        g();
        if (bundle == null) {
            this.f15720g.b().r().a("Conditional user property must not be null");
        } else {
            this.f15720g.K().S(bundle, j5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setConsent(@NonNull final Bundle bundle, final long j5) throws RemoteException {
        g();
        final C1342n4 K5 = this.f15720g.K();
        K5.f16617a.f().B(new Runnable() { // from class: com.google.android.gms.measurement.internal.G3
            @Override // java.lang.Runnable
            public final void run() {
                C1342n4 c1342n4 = C1342n4.this;
                if (!TextUtils.isEmpty(c1342n4.f16617a.D().v())) {
                    c1342n4.f16617a.b().x().a("Using developer consent only; google app id found");
                } else {
                    c1342n4.T(bundle, 0, j5);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setConsentThirdParty(@NonNull Bundle bundle, long j5) throws RemoteException {
        g();
        this.f15720g.K().T(bundle, -20, j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setCurrentScreen(@NonNull P3.a aVar, @NonNull String str, @NonNull String str2, long j5) throws RemoteException {
        g();
        setCurrentScreenByScionActivityInfo(zzdj.I2((Activity) AbstractC2546k.l((Activity) P3.b.k(aVar))), str, str2, j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setCurrentScreenByScionActivityInfo(zzdj zzdjVar, String str, String str2, long j5) throws RemoteException {
        g();
        this.f15720g.N().E(zzdjVar, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setDataCollectionEnabled(boolean z5) throws RemoteException {
        g();
        C1342n4 K5 = this.f15720g.K();
        K5.i();
        K5.f16617a.f().A(new N3(K5, z5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        g();
        final C1342n4 K5 = this.f15720g.K();
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        K5.f16617a.f().A(new Runnable() { // from class: r4.S
            @Override // java.lang.Runnable
            public final void run() {
                C1342n4.w0(C1342n4.this, bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setEventInterceptor(com.google.android.gms.internal.measurement.I0 i02) throws RemoteException {
        g();
        E5 e5 = new E5(this, i02);
        if (this.f15720g.f().E()) {
            this.f15720g.K().V(e5);
        } else {
            this.f15720g.f().A(new RunnableC1363q4(this, e5));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.K0 k02) throws RemoteException {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setMeasurementEnabled(boolean z5, long j5) throws RemoteException {
        g();
        this.f15720g.K().W(Boolean.valueOf(z5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setMinimumSessionDuration(long j5) throws RemoteException {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setSessionTimeoutDuration(long j5) throws RemoteException {
        g();
        C1342n4 K5 = this.f15720g.K();
        K5.f16617a.f().A(new P3(K5, j5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setSgtmDebugInfo(@NonNull Intent intent) throws RemoteException {
        g();
        C1342n4 K5 = this.f15720g.K();
        Uri data = intent.getData();
        if (data == null) {
            K5.f16617a.b().u().a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            X2 x22 = K5.f16617a;
            x22.b().u().a("[sgtm] Preview Mode was not enabled.");
            x22.B().N(null);
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            X2 x23 = K5.f16617a;
            x23.b().u().b("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            x23.B().N(queryParameter2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setUserId(@NonNull final String str, long j5) throws RemoteException {
        g();
        final C1342n4 K5 = this.f15720g.K();
        if (str != null && TextUtils.isEmpty(str)) {
            K5.f16617a.b().w().a("User ID must be non-empty or null");
        } else {
            K5.f16617a.f().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.C3
                @Override // java.lang.Runnable
                public final void run() {
                    X2 x22 = C1342n4.this.f16617a;
                    if (x22.D().y(str)) {
                        x22.D().x();
                    }
                }
            });
            K5.a0(null, "_id", str, true, j5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull P3.a aVar, boolean z5, long j5) throws RemoteException {
        g();
        this.f15720g.K().a0(str, str2, P3.b.k(aVar), z5, j5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1111y0
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.I0 i02) throws RemoteException {
        r4.N n5;
        g();
        Map map = this.f15721h;
        synchronized (map) {
            n5 = (r4.N) map.remove(Integer.valueOf(i02.b()));
        }
        if (n5 == null) {
            n5 = new a6(this, i02);
        }
        this.f15720g.K().c0(n5);
    }
}
