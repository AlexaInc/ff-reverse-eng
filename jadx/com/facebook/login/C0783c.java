package com.facebook.login;

import android.content.ComponentName;
import android.net.Uri;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.facebook.login.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0783c extends androidx.browser.customtabs.e {

    /* renamed from: b, reason: collision with root package name */
    private static androidx.browser.customtabs.c f11321b;

    /* renamed from: c, reason: collision with root package name */
    private static androidx.browser.customtabs.f f11322c;

    /* renamed from: a, reason: collision with root package name */
    public static final a f11320a = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final ReentrantLock f11323d = new ReentrantLock();

    /* renamed from: com.facebook.login.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d() {
            androidx.browser.customtabs.c cVar;
            C0783c.f11323d.lock();
            if (C0783c.f11322c == null && (cVar = C0783c.f11321b) != null) {
                C0783c.f11322c = cVar.f(null);
            }
            C0783c.f11323d.unlock();
        }

        public final androidx.browser.customtabs.f b() {
            C0783c.f11323d.lock();
            androidx.browser.customtabs.f fVar = C0783c.f11322c;
            C0783c.f11322c = null;
            C0783c.f11323d.unlock();
            return fVar;
        }

        public final void c(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "url");
            d();
            C0783c.f11323d.lock();
            androidx.browser.customtabs.f fVar = C0783c.f11322c;
            if (fVar != null) {
                fVar.f(uri, null, null);
            }
            C0783c.f11323d.unlock();
        }

        private a() {
        }
    }

    @Override // androidx.browser.customtabs.e
    public void onCustomTabsServiceConnected(ComponentName componentName, androidx.browser.customtabs.c cVar) {
        Intrinsics.checkNotNullParameter(componentName, "name");
        Intrinsics.checkNotNullParameter(cVar, "newClient");
        cVar.h(0L);
        f11321b = cVar;
        f11320a.d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
    }
}
