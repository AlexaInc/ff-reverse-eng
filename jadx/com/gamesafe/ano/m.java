package com.gamesafe.ano;

import android.content.DialogInterface;
import android.widget.Button;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class m implements DialogInterface.OnShowListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f11599a;

    m(k kVar) {
        this.f11599a = kVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        Button button = this.f11599a.f11591a.getButton(-3);
        if (button != null) {
            button.setTextSize(2, 18.0f);
        }
    }
}
