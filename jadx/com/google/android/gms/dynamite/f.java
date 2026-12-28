package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class f implements DynamiteModule.b {
    f() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0187b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0187b c0187b = new DynamiteModule.b.C0187b();
        int b5 = aVar.b(context, str);
        c0187b.f13218a = b5;
        if (b5 != 0) {
            c0187b.f13220c = -1;
            return c0187b;
        }
        int a5 = aVar.a(context, str, true);
        c0187b.f13219b = a5;
        if (a5 != 0) {
            c0187b.f13220c = 1;
        }
        return c0187b;
    }
}
