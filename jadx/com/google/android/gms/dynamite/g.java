package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g implements DynamiteModule.b {
    g() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0187b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0187b c0187b = new DynamiteModule.b.C0187b();
        int a5 = aVar.a(context, str, false);
        c0187b.f13219b = a5;
        c0187b.f13220c = a5 != 0 ? 1 : 0;
        return c0187b;
    }
}
