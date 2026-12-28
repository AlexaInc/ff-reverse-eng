package android.support.v4.media.session;

/* loaded from: /home/user/ff_apk/classes.dex */
class MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver extends android.os.ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.ref.WeakReference f6955a;

    @Override // android.os.ResultReceiver
    protected void onReceiveResult(int i9, android.os.Bundle bundle) {
        android.support.v4.media.session.b.a(this.f6955a.get());
    }
}
