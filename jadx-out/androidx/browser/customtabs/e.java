package androidx.browser.customtabs;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e implements android.content.ServiceConnection {
    private android.content.Context mApplicationContext;

    class a extends androidx.browser.customtabs.c {
        a(e.b bVar, android.content.ComponentName componentName, android.content.Context context) {
            super(bVar, componentName, context);
        }
    }

    public abstract void onCustomTabsServiceConnected(android.content.ComponentName componentName, androidx.browser.customtabs.c cVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@androidx.annotation.NonNull android.content.ComponentName componentName, @androidx.annotation.NonNull android.os.IBinder iBinder) {
        if (this.mApplicationContext == null) {
            throw new java.lang.IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        onCustomTabsServiceConnected(componentName, new androidx.browser.customtabs.e.a(e.b.a.f(iBinder), componentName, this.mApplicationContext));
    }

    void setApplicationContext(@androidx.annotation.NonNull android.content.Context context) {
        this.mApplicationContext = context;
    }
}
