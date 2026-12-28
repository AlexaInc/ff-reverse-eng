package com.gamesafe.ano;

import android.content.DialogInterface;
import com.gamesafe.ano.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class l implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f11598a;

    l(k kVar) {
        this.f11598a = kVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        g.a aVar;
        g.a aVar2;
        aVar = this.f11598a.f11596f;
        if (aVar != null) {
            aVar2 = this.f11598a.f11596f;
            aVar2.a(0);
        }
    }
}
