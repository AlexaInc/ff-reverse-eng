package x3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class j0 {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f32250a = j$.util.DesugarCollections.synchronizedMap(new y.C3465a());

    /* renamed from: b, reason: collision with root package name */
    private int f32251b = 0;

    /* renamed from: c, reason: collision with root package name */
    private android.os.Bundle f32252c;

    j0() {
    }

    final x3.AbstractC3425h a(java.lang.String str, java.lang.Class cls) {
        return (x3.AbstractC3425h) cls.cast(this.f32250a.get(str));
    }

    final void b(java.lang.String str, x3.AbstractC3425h abstractC3425h) {
        java.util.Map map = this.f32250a;
        if (map.containsKey(str)) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 59);
            sb.append("LifecycleCallback with tag ");
            sb.append(str);
            sb.append(" already added to this fragment.");
            throw new java.lang.IllegalArgumentException(sb.toString());
        }
        map.put(str, abstractC3425h);
        if (this.f32251b > 0) {
            new f4.p(android.os.Looper.getMainLooper()).post(new x3.i0(this, abstractC3425h, str));
        }
    }

    final void c(android.os.Bundle bundle) {
        this.f32251b = 1;
        this.f32252c = bundle;
        for (java.util.Map.Entry entry : this.f32250a.entrySet()) {
            ((x3.AbstractC3425h) entry.getValue()).f(bundle != null ? bundle.getBundle((java.lang.String) entry.getKey()) : null);
        }
    }

    final void d() {
        this.f32251b = 2;
        java.util.Iterator it = this.f32250a.values().iterator();
        while (it.hasNext()) {
            ((x3.AbstractC3425h) it.next()).j();
        }
    }

    final void e() {
        this.f32251b = 3;
        java.util.Iterator it = this.f32250a.values().iterator();
        while (it.hasNext()) {
            ((x3.AbstractC3425h) it.next()).h();
        }
    }

    final void f(int i9, int i10, android.content.Intent intent) {
        java.util.Iterator it = this.f32250a.values().iterator();
        while (it.hasNext()) {
            ((x3.AbstractC3425h) it.next()).e(i9, i10, intent);
        }
    }

    final void g(android.os.Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (java.util.Map.Entry entry : this.f32250a.entrySet()) {
            android.os.Bundle bundle2 = new android.os.Bundle();
            ((x3.AbstractC3425h) entry.getValue()).i(bundle2);
            bundle.putBundle((java.lang.String) entry.getKey(), bundle2);
        }
    }

    final void h() {
        this.f32251b = 4;
        java.util.Iterator it = this.f32250a.values().iterator();
        while (it.hasNext()) {
            ((x3.AbstractC3425h) it.next()).k();
        }
    }

    final void i() {
        this.f32251b = 5;
        java.util.Iterator it = this.f32250a.values().iterator();
        while (it.hasNext()) {
            ((x3.AbstractC3425h) it.next()).g();
        }
    }

    final void j(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        java.util.Iterator it = this.f32250a.values().iterator();
        while (it.hasNext()) {
            ((x3.AbstractC3425h) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    final /* synthetic */ int k() {
        return this.f32251b;
    }

    final /* synthetic */ android.os.Bundle l() {
        return this.f32252c;
    }
}
