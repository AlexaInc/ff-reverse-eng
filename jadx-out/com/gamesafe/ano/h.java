package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class h {

    /* renamed from: d, reason: collision with root package name */
    private static volatile com.gamesafe.ano.h f14669d;

    /* renamed from: a, reason: collision with root package name */
    public com.gamesafe.ano.g.a f14670a = new com.gamesafe.ano.i(this);

    /* renamed from: b, reason: collision with root package name */
    private com.gamesafe.ano.g f14671b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f14672c;

    private void c(java.lang.String str) {
        try {
            d(str);
        } catch (java.lang.Throwable unused) {
        }
    }

    private void d(java.lang.String str) {
        if (str.startsWith(com.gamesafe.ano.a.a("hnbwjs:"))) {
            java.lang.String[] split = str.substring(7).split("\\|");
            if (split == null || split.length < 8) {
                com.gamesafe.ano.b.a(com.gamesafe.ano.a.a("*#07#:OnnNyfHznnvbzWjs.kvmnzViyNcjr xhy zmm"));
                return;
            }
            java.lang.String str2 = split[0];
            java.lang.String str3 = split[1];
            java.lang.String str4 = split[2];
            java.lang.String str5 = split[3];
            java.lang.String str6 = split[4];
            java.lang.String str7 = split[5];
            java.lang.String str8 = split[6];
            java.lang.String str9 = split[7];
            java.lang.String str10 = split.length >= 9 ? split[8] : null;
            android.app.Activity d9 = com.gamesafe.ano.c.d();
            if (d9 == null) {
                com.gamesafe.ano.b.a(com.gamesafe.ano.a.a("*#07#:bzoXpmmzioVxodqdot avdgzy"));
                return;
            }
            if (this.f14671b != null) {
                if (!str9.equals("1")) {
                    return;
                } else {
                    a(this.f14671b, (java.lang.String) null);
                }
            }
            this.f14672c = str2;
            if (str2.equals("1010")) {
                a(d9, str3, str4, str6, this.f14670a);
                return;
            }
            java.lang.String str11 = str10;
            if (this.f14672c.equals("1011")) {
                b(d9, str3, str4, str5, this.f14670a);
                return;
            }
            if (this.f14672c.equals("8096")) {
                a(d9, str4);
                return;
            }
            if (this.f14672c.equals("8097")) {
                a(d9, this.f14672c, null, str4, str6, str7, str11);
            } else if (this.f14672c.equals("8098")) {
                a(d9, this.f14672c, str3, str4, str5, str6, str7, str11);
            } else if (this.f14672c.equals("8099")) {
                b(d9, this.f14672c, null, str4, str5, str6, str7, str11);
            }
        }
    }

    public static com.gamesafe.ano.h a() {
        if (f14669d == null) {
            synchronized (com.gamesafe.ano.h.class) {
                try {
                    if (f14669d == null) {
                        f14669d = new com.gamesafe.ano.h();
                    }
                } finally {
                }
            }
        }
        return f14669d;
    }

    private void b(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, com.gamesafe.ano.g.a aVar) {
        java.lang.String[] split = str3.split(";");
        if (split == null || split.length < 2) {
            com.gamesafe.ano.b.a(com.gamesafe.ano.a.a("*#07#:OnnNyfHznnvbzWjs.kvmnzViyNcjr xhy zmm"));
            return;
        }
        java.lang.String str4 = split[0];
        int parseInt = java.lang.Integer.parseInt(split[1]);
        int parseInt2 = java.lang.Integer.parseInt(split[2]);
        if (parseInt2 > parseInt) {
            return;
        }
        com.gamesafe.ano.d dVar = new com.gamesafe.ano.d(context, str, str2, str4, parseInt, parseInt2, aVar);
        this.f14671b = dVar;
        dVar.a();
    }

    private void b(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7) {
    }

    private void b(java.lang.String str) {
        java.lang.String substring = str.substring(12);
        if (substring.equals("8097") || substring.equals("8098") || substring.equals("8099")) {
            return;
        }
        a(this.f14671b, substring);
    }

    private void a(android.content.Context context, java.lang.String str) {
    }

    private void a(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, com.gamesafe.ano.g.a aVar) {
        com.gamesafe.ano.k kVar = new com.gamesafe.ano.k(context, str, str2, str3, aVar);
        this.f14671b = kVar;
        kVar.a();
    }

    private void a(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6) {
    }

    private void a(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7) {
    }

    private void a(com.gamesafe.ano.g gVar, java.lang.String str) {
        if (gVar != null && this.f14671b == gVar) {
            if (str == null || str.equals(this.f14672c)) {
                this.f14671b = null;
                gVar.c();
            }
        }
    }

    public void a(java.lang.String str) {
        if (str.startsWith(com.gamesafe.ano.a.a("hnbwjs:"))) {
            c(str);
        } else if (str.startsWith(com.gamesafe.ano.a.a("cdyz_hnbwjs:"))) {
            b(str);
        }
    }
}
