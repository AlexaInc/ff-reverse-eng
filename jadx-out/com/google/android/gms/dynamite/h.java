package com.google.android.gms.dynamite;

/* loaded from: /home/user/ff_apk/classes.dex */
final class h implements com.google.android.gms.dynamite.DynamiteModule.b {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final com.google.android.gms.dynamite.DynamiteModule.b.C0255b a(android.content.Context context, java.lang.String str, com.google.android.gms.dynamite.DynamiteModule.b.a aVar) {
        com.google.android.gms.dynamite.DynamiteModule.b.C0255b c0255b = new com.google.android.gms.dynamite.DynamiteModule.b.C0255b();
        c0255b.f16301a = aVar.b(context, str);
        int i9 = 1;
        int a9 = aVar.a(context, str, true);
        c0255b.f16302b = a9;
        int i10 = c0255b.f16301a;
        if (i10 == 0) {
            i10 = 0;
            if (a9 == 0) {
                i9 = 0;
                c0255b.f16303c = i9;
                return c0255b;
            }
        }
        if (i10 >= a9) {
            i9 = -1;
        }
        c0255b.f16303c = i9;
        return c0255b;
    }
}
