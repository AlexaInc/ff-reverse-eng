package androidx.work.impl.background.systemalarm;

import P0.AbstractC0299u;
import Q0.InterfaceC0321v;
import Y0.w;
import Y0.z;
import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f implements InterfaceC0321v {

    /* renamed from: b, reason: collision with root package name */
    private static final String f8806b = AbstractC0299u.i("SystemAlarmScheduler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f8807a;

    public f(Context context) {
        this.f8807a = context.getApplicationContext();
    }

    private void a(w wVar) {
        AbstractC0299u.e().a(f8806b, "Scheduling work with workSpecId " + wVar.f3458a);
        this.f8807a.startService(b.f(this.f8807a, z.a(wVar)));
    }

    @Override // Q0.InterfaceC0321v
    public boolean b() {
        return true;
    }

    @Override // Q0.InterfaceC0321v
    public void c(String str) {
        this.f8807a.startService(b.h(this.f8807a, str));
    }

    @Override // Q0.InterfaceC0321v
    public void d(w... wVarArr) {
        for (w wVar : wVarArr) {
            a(wVar);
        }
    }
}
