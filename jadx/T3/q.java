package T3;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import z3.C2539d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class q extends a.AbstractC0184a {
    /* synthetic */ q(p pVar) {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0184a
    public final /* bridge */ /* synthetic */ a.f a(Context context, Looper looper, C2539d c2539d, Object obj, c.a aVar, c.b bVar) {
        u uVar = (u) obj;
        if (uVar == null) {
            uVar = new s(null).e();
        }
        u uVar2 = uVar;
        U3.c cVar = new U3.c(context, looper, c2539d, uVar2, aVar, bVar, U3.j.a());
        if (uVar2.f2586y.c()) {
            int i5 = U3.p.f2882h;
            cVar.s0(U3.p.b((Application) context.getApplicationContext()));
        }
        return cVar;
    }
}
