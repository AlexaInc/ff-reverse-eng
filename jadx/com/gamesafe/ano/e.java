package com.gamesafe.ano;

import android.content.DialogInterface;
import com.gamesafe.ano.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class e implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f11583a;

    e(d dVar) {
        this.f11583a = dVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        g.a aVar;
        g.a aVar2;
        aVar = this.f11583a.f11581i;
        if (aVar != null) {
            aVar2 = this.f11583a.f11581i;
            aVar2.a(0);
        }
    }
}
