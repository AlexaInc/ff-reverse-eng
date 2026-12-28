package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a implements DynamiteModule.b {
    a() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0187b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0187b c0187b = new DynamiteModule.b.C0187b();
        int b5 = aVar.b(context, str);
        c0187b.f13218a = b5;
        c0187b.f13220c = b5 != 0 ? -1 : 0;
        return c0187b;
    }
}
