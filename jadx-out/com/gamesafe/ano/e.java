package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
class e implements android.content.DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.gamesafe.ano.d f14666a;

    e(com.gamesafe.ano.d dVar) {
        this.f14666a = dVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(android.content.DialogInterface dialogInterface) {
        com.gamesafe.ano.g.a aVar;
        com.gamesafe.ano.g.a aVar2;
        aVar = this.f14666a.f14664i;
        if (aVar != null) {
            aVar2 = this.f14666a.f14664i;
            aVar2.a(0);
        }
    }
}
