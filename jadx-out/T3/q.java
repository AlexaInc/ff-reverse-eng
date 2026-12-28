package T3;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class q extends com.google.android.gms.common.api.a.AbstractC0252a {
    /* synthetic */ q(T3.p pVar) {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0252a
    public final /* bridge */ /* synthetic */ com.google.android.gms.common.api.a.f a(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, java.lang.Object obj, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
        T3.u uVar = (T3.u) obj;
        if (uVar == null) {
            uVar = new T3.s(null).e();
        }
        T3.u uVar2 = uVar;
        U3.c cVar = new U3.c(context, looper, c3512d, uVar2, aVar, bVar, U3.j.a());
        if (uVar2.f4377y.c()) {
            int i9 = U3.p.f4943h;
            cVar.s0(U3.p.b((android.app.Application) context.getApplicationContext()));
        }
        return cVar;
    }
}
