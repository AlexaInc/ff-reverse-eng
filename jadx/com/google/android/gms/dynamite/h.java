package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class h implements DynamiteModule.b {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0187b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0187b c0187b = new DynamiteModule.b.C0187b();
        c0187b.f13218a = aVar.b(context, str);
        int i5 = 1;
        int a5 = aVar.a(context, str, true);
        c0187b.f13219b = a5;
        int i6 = c0187b.f13218a;
        if (i6 == 0) {
            i6 = 0;
            if (a5 == 0) {
                i5 = 0;
                c0187b.f13220c = i5;
                return c0187b;
            }
        }
        if (i6 >= a5) {
            i5 = -1;
        }
        c0187b.f13220c = i5;
        return c0187b;
    }
}
