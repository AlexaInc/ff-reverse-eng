package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
class m implements android.content.DialogInterface.OnShowListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.gamesafe.ano.k f14682a;

    m(com.gamesafe.ano.k kVar) {
        this.f14682a = kVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(android.content.DialogInterface dialogInterface) {
        android.widget.Button button = this.f14682a.f14674a.getButton(-3);
        if (button != null) {
            button.setTextSize(2, 18.0f);
        }
    }
}
