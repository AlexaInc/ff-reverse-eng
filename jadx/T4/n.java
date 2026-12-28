package T4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class n extends j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f2597b;

    n(t tVar) {
        this.f2597b = tVar;
    }

    @Override // T4.j
    public final void a() {
        IInterface iInterface;
        i iVar;
        Context context;
        ServiceConnection serviceConnection;
        t tVar = this.f2597b;
        iInterface = tVar.f2615m;
        if (iInterface != null) {
            iVar = tVar.f2604b;
            iVar.d("Unbind from service.", new Object[0]);
            t tVar2 = this.f2597b;
            context = tVar2.f2603a;
            serviceConnection = tVar2.f2614l;
            context.unbindService(serviceConnection);
            this.f2597b.f2609g = false;
            this.f2597b.f2615m = null;
            this.f2597b.f2614l = null;
        }
        this.f2597b.t();
    }
}
