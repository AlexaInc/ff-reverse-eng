package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i implements DynamiteModule.b {
    i() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0187b a(Context context, String str, DynamiteModule.b.a aVar) {
        int a5;
        DynamiteModule.b.C0187b c0187b = new DynamiteModule.b.C0187b();
        int b5 = aVar.b(context, str);
        c0187b.f13218a = b5;
        int i5 = 1;
        int i6 = 0;
        if (b5 != 0) {
            a5 = aVar.a(context, str, false);
            c0187b.f13219b = a5;
        } else {
            a5 = aVar.a(context, str, true);
            c0187b.f13219b = a5;
        }
        int i7 = c0187b.f13218a;
        if (i7 != 0) {
            i6 = i7;
        } else if (a5 == 0) {
            i5 = 0;
            c0187b.f13220c = i5;
            return c0187b;
        }
        if (i6 >= a5) {
            i5 = -1;
        }
        c0187b.f13220c = i5;
        return c0187b;
    }
}
