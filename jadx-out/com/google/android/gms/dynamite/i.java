package com.google.android.gms.dynamite;

/* loaded from: /home/user/ff_apk/classes.dex */
final class i implements com.google.android.gms.dynamite.DynamiteModule.b {
    i() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final com.google.android.gms.dynamite.DynamiteModule.b.C0255b a(android.content.Context context, java.lang.String str, com.google.android.gms.dynamite.DynamiteModule.b.a aVar) {
        int a9;
        com.google.android.gms.dynamite.DynamiteModule.b.C0255b c0255b = new com.google.android.gms.dynamite.DynamiteModule.b.C0255b();
        int b9 = aVar.b(context, str);
        c0255b.f16301a = b9;
        int i9 = 1;
        int i10 = 0;
        if (b9 != 0) {
            a9 = aVar.a(context, str, false);
            c0255b.f16302b = a9;
        } else {
            a9 = aVar.a(context, str, true);
            c0255b.f16302b = a9;
        }
        int i11 = c0255b.f16301a;
        if (i11 != 0) {
            i10 = i11;
        } else if (a9 == 0) {
            i9 = 0;
            c0255b.f16303c = i9;
            return c0255b;
        }
        if (i10 >= a9) {
            i9 = -1;
        }
        c0255b.f16303c = i9;
        return c0255b;
    }
}
