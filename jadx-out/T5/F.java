package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class F implements T5.E {

    /* renamed from: b, reason: collision with root package name */
    private static final T5.F.a f4454b = new T5.F.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f4455a;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public F(android.content.Context appContext) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f4455a = appContext;
    }

    private final java.lang.Object b(android.content.Context context, android.content.ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
            return kotlin.Unit.f27331a;
        } catch (java.lang.IllegalArgumentException e9) {
            return java.lang.Integer.valueOf(android.util.Log.w("LifecycleServiceBinder", "Session lifecycle service binding failed.", e9));
        }
    }

    @Override // T5.E
    public void a(android.os.Messenger callback, android.content.ServiceConnection serviceConnection) {
        boolean z9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceConnection, "serviceConnection");
        android.content.Intent intent = new android.content.Intent(this.f4455a, (java.lang.Class<?>) com.google.firebase.sessions.SessionLifecycleService.class);
        android.util.Log.d("LifecycleServiceBinder", "Binding service to application.");
        intent.setAction(java.lang.String.valueOf(android.os.Process.myPid()));
        intent.putExtra("ClientCallbackMessenger", callback);
        intent.setPackage(this.f4455a.getPackageName());
        try {
            z9 = this.f4455a.bindService(intent, serviceConnection, 65);
        } catch (java.lang.SecurityException e9) {
            android.util.Log.w("LifecycleServiceBinder", "Failed to bind session lifecycle service to application.", e9);
            z9 = false;
        }
        if (z9) {
            return;
        }
        b(this.f4455a, serviceConnection);
        android.util.Log.i("LifecycleServiceBinder", "Session lifecycle service binding failed.");
    }
}
