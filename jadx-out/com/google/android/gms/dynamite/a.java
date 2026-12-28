package com.google.android.gms.dynamite;

/* loaded from: /home/user/ff_apk/classes.dex */
final class a implements com.google.android.gms.dynamite.DynamiteModule.b {
    a() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final com.google.android.gms.dynamite.DynamiteModule.b.C0255b a(android.content.Context context, java.lang.String str, com.google.android.gms.dynamite.DynamiteModule.b.a aVar) {
        com.google.android.gms.dynamite.DynamiteModule.b.C0255b c0255b = new com.google.android.gms.dynamite.DynamiteModule.b.C0255b();
        int b9 = aVar.b(context, str);
        c0255b.f16301a = b9;
        c0255b.f16303c = b9 != 0 ? -1 : 0;
        return c0255b;
    }
}
