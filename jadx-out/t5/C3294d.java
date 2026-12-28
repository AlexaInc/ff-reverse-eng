package t5;

/* renamed from: t5.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3294d implements com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger {

    /* renamed from: a, reason: collision with root package name */
    private final o5.InterfaceC3044a f30823a;

    public C3294d(o5.InterfaceC3044a interfaceC3044a) {
        this.f30823a = interfaceC3044a;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void a(java.lang.String str, android.os.Bundle bundle) {
        this.f30823a.b("clx", str, bundle);
    }
}
