package com.google.android.gms.dynamite;

/* loaded from: /home/user/ff_apk/classes.dex */
final class f implements com.google.android.gms.dynamite.DynamiteModule.b {
    f() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final com.google.android.gms.dynamite.DynamiteModule.b.C0255b a(android.content.Context context, java.lang.String str, com.google.android.gms.dynamite.DynamiteModule.b.a aVar) {
        com.google.android.gms.dynamite.DynamiteModule.b.C0255b c0255b = new com.google.android.gms.dynamite.DynamiteModule.b.C0255b();
        int b9 = aVar.b(context, str);
        c0255b.f16301a = b9;
        if (b9 != 0) {
            c0255b.f16303c = -1;
            return c0255b;
        }
        int a9 = aVar.a(context, str, true);
        c0255b.f16302b = a9;
        if (a9 != 0) {
            c0255b.f16303c = 1;
        }
        return c0255b;
    }
}
