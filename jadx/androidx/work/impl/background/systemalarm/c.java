package androidx.work.impl.background.systemalarm;

import P0.AbstractC0299u;
import P0.InterfaceC0281b;
import U0.k;
import Y0.w;
import Y0.z;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.e;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class c {

    /* renamed from: f, reason: collision with root package name */
    private static final String f8768f = AbstractC0299u.i("ConstraintsCmdHandler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f8769a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0281b f8770b;

    /* renamed from: c, reason: collision with root package name */
    private final int f8771c;

    /* renamed from: d, reason: collision with root package name */
    private final e f8772d;

    /* renamed from: e, reason: collision with root package name */
    private final k f8773e;

    c(Context context, InterfaceC0281b interfaceC0281b, int i5, e eVar) {
        this.f8769a = context;
        this.f8770b = interfaceC0281b;
        this.f8771c = i5;
        this.f8772d = eVar;
        this.f8773e = new k(eVar.g().p());
    }

    void a() {
        List<w> j5 = this.f8772d.g().q().K().j();
        ConstraintProxy.a(this.f8769a, j5);
        ArrayList arrayList = new ArrayList(j5.size());
        long a5 = this.f8770b.a();
        for (w wVar : j5) {
            if (a5 >= wVar.c() && (!wVar.l() || this.f8773e.a(wVar))) {
                arrayList.add(wVar);
            }
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            w wVar2 = (w) obj;
            String str = wVar2.f3458a;
            Intent c5 = b.c(this.f8769a, z.a(wVar2));
            AbstractC0299u.e().a(f8768f, "Creating a delay_met command for workSpec with id (" + str + ")");
            this.f8772d.f().b().execute(new e.b(this.f8772d, c5, this.f8771c));
        }
    }
}
