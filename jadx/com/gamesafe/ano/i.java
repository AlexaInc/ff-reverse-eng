package com.gamesafe.ano;

import com.gamesafe.ano.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class i implements g.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f11590a;

    i(h hVar) {
        this.f11590a = hVar;
    }

    @Override // com.gamesafe.ano.g.a
    public void a(int i5) {
        String str;
        String str2;
        g gVar;
        str = this.f11590a.f11589c;
        str2 = this.f11590a.f11589c;
        if (str2 == null) {
            this.f11590a.f11589c = "0";
        }
        gVar = this.f11590a.f11588b;
        if (gVar != null) {
            this.f11590a.f11588b = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(a.a("hnb_wjs_ydnhdnn:ntn:"));
        sb.append(a.a("|hnb_wjs_dy=") + str);
        sb.append(a.a("|woi_dy=") + i5);
        b.a(sb.toString());
    }
}
