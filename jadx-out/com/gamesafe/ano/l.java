package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
class l implements android.content.DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.gamesafe.ano.k f14681a;

    l(com.gamesafe.ano.k kVar) {
        this.f14681a = kVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(android.content.DialogInterface dialogInterface) {
        com.gamesafe.ano.g.a aVar;
        com.gamesafe.ano.g.a aVar2;
        aVar = this.f14681a.f14679f;
        if (aVar != null) {
            aVar2 = this.f14681a.f14679f;
            aVar2.a(0);
        }
    }
}
