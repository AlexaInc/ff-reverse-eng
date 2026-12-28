package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import e.InterfaceC1460a;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5393a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final e.b f5394b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1460a f5395c;

    /* renamed from: d, reason: collision with root package name */
    private final ComponentName f5396d;

    /* renamed from: e, reason: collision with root package name */
    private final PendingIntent f5397e;

    f(e.b bVar, InterfaceC1460a interfaceC1460a, ComponentName componentName, PendingIntent pendingIntent) {
        this.f5394b = bVar;
        this.f5395c = interfaceC1460a;
        this.f5396d = componentName;
        this.f5397e = pendingIntent;
    }

    private void a(Bundle bundle) {
        PendingIntent pendingIntent = this.f5397e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    private Bundle b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    IBinder c() {
        return this.f5395c.asBinder();
    }

    ComponentName d() {
        return this.f5396d;
    }

    PendingIntent e() {
        return this.f5397e;
    }

    public boolean f(Uri uri, Bundle bundle, List list) {
        try {
            return this.f5394b.Y(this.f5395c, uri, b(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
