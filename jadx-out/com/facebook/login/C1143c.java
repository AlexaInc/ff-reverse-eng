package com.facebook.login;

/* renamed from: com.facebook.login.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1143c extends androidx.browser.customtabs.e {

    /* renamed from: b, reason: collision with root package name */
    private static androidx.browser.customtabs.c f14404b;

    /* renamed from: c, reason: collision with root package name */
    private static androidx.browser.customtabs.f f14405c;

    /* renamed from: a, reason: collision with root package name */
    public static final com.facebook.login.C1143c.a f14403a = new com.facebook.login.C1143c.a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.concurrent.locks.ReentrantLock f14406d = new java.util.concurrent.locks.ReentrantLock();

    /* renamed from: com.facebook.login.c$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d() {
            androidx.browser.customtabs.c cVar;
            com.facebook.login.C1143c.f14406d.lock();
            if (com.facebook.login.C1143c.f14405c == null && (cVar = com.facebook.login.C1143c.f14404b) != null) {
                com.facebook.login.C1143c.f14405c = cVar.f(null);
            }
            com.facebook.login.C1143c.f14406d.unlock();
        }

        public final androidx.browser.customtabs.f b() {
            com.facebook.login.C1143c.f14406d.lock();
            androidx.browser.customtabs.f fVar = com.facebook.login.C1143c.f14405c;
            com.facebook.login.C1143c.f14405c = null;
            com.facebook.login.C1143c.f14406d.unlock();
            return fVar;
        }

        public final void c(android.net.Uri url) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            d();
            com.facebook.login.C1143c.f14406d.lock();
            androidx.browser.customtabs.f fVar = com.facebook.login.C1143c.f14405c;
            if (fVar != null) {
                fVar.f(url, null, null);
            }
            com.facebook.login.C1143c.f14406d.unlock();
        }

        private a() {
        }
    }

    @Override // androidx.browser.customtabs.e
    public void onCustomTabsServiceConnected(android.content.ComponentName name, androidx.browser.customtabs.c newClient) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newClient, "newClient");
        newClient.h(0L);
        f14404b = newClient;
        f14403a.d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(android.content.ComponentName componentName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(componentName, "componentName");
    }
}
