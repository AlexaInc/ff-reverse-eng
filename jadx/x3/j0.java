package x3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class j0 {

    /* renamed from: a, reason: collision with root package name */
    private final Map f23985a = DesugarCollections.synchronizedMap(new C2504a());

    /* renamed from: b, reason: collision with root package name */
    private int f23986b = 0;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f23987c;

    j0() {
    }

    final AbstractC2481h a(String str, Class cls) {
        return (AbstractC2481h) cls.cast(this.f23985a.get(str));
    }

    final void b(String str, AbstractC2481h abstractC2481h) {
        Map map = this.f23985a;
        if (map.containsKey(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
            sb.append("LifecycleCallback with tag ");
            sb.append(str);
            sb.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb.toString());
        }
        map.put(str, abstractC2481h);
        if (this.f23986b > 0) {
            new f4.p(Looper.getMainLooper()).post(new i0(this, abstractC2481h, str));
        }
    }

    final void c(Bundle bundle) {
        this.f23986b = 1;
        this.f23987c = bundle;
        for (Map.Entry entry : this.f23985a.entrySet()) {
            ((AbstractC2481h) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    final void d() {
        this.f23986b = 2;
        Iterator it = this.f23985a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2481h) it.next()).j();
        }
    }

    final void e() {
        this.f23986b = 3;
        Iterator it = this.f23985a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2481h) it.next()).h();
        }
    }

    final void f(int i5, int i6, Intent intent) {
        Iterator it = this.f23985a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2481h) it.next()).e(i5, i6, intent);
        }
    }

    final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f23985a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((AbstractC2481h) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    final void h() {
        this.f23986b = 4;
        Iterator it = this.f23985a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2481h) it.next()).k();
        }
    }

    final void i() {
        this.f23986b = 5;
        Iterator it = this.f23985a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2481h) it.next()).g();
        }
    }

    final void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.f23985a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2481h) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    final /* synthetic */ int k() {
        return this.f23986b;
    }

    final /* synthetic */ Bundle l() {
        return this.f23987c;
    }
}
