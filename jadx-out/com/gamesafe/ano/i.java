package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
class i implements com.gamesafe.ano.g.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.gamesafe.ano.h f14673a;

    i(com.gamesafe.ano.h hVar) {
        this.f14673a = hVar;
    }

    @Override // com.gamesafe.ano.g.a
    public void a(int i9) {
        java.lang.String str;
        java.lang.String str2;
        com.gamesafe.ano.g gVar;
        str = this.f14673a.f14672c;
        str2 = this.f14673a.f14672c;
        if (str2 == null) {
            this.f14673a.f14672c = "0";
        }
        gVar = this.f14673a.f14671b;
        if (gVar != null) {
            this.f14673a.f14671b = null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(com.gamesafe.ano.a.a("hnb_wjs_ydnhdnn:ntn:"));
        sb.append(com.gamesafe.ano.a.a("|hnb_wjs_dy=") + str);
        sb.append(com.gamesafe.ano.a.a("|woi_dy=") + i9);
        com.gamesafe.ano.b.a(sb.toString());
    }
}
