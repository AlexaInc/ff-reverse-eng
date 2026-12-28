package com.gamesafe.ano;

import android.app.Activity;
import android.content.Context;
import com.gamesafe.ano.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h {

    /* renamed from: d, reason: collision with root package name */
    private static volatile h f11586d;

    /* renamed from: a, reason: collision with root package name */
    public g.a f11587a = new i(this);

    /* renamed from: b, reason: collision with root package name */
    private g f11588b;

    /* renamed from: c, reason: collision with root package name */
    private String f11589c;

    private void c(String str) {
        try {
            d(str);
        } catch (Throwable unused) {
        }
    }

    private void d(String str) {
        if (str.startsWith(a.a("hnbwjs:"))) {
            String[] split = str.substring(7).split("\\|");
            if (split == null || split.length < 8) {
                b.a(a.a("*#07#:OnnNyfHznnvbzWjs.kvmnzViyNcjr xhy zmm"));
                return;
            }
            String str2 = split[0];
            String str3 = split[1];
            String str4 = split[2];
            String str5 = split[3];
            String str6 = split[4];
            String str7 = split[5];
            String str8 = split[6];
            String str9 = split[7];
            String str10 = split.length >= 9 ? split[8] : null;
            Activity d5 = c.d();
            if (d5 == null) {
                b.a(a.a("*#07#:bzoXpmmzioVxodqdot avdgzy"));
                return;
            }
            if (this.f11588b != null) {
                if (!str9.equals("1")) {
                    return;
                } else {
                    a(this.f11588b, (String) null);
                }
            }
            this.f11589c = str2;
            if (str2.equals("1010")) {
                a(d5, str3, str4, str6, this.f11587a);
                return;
            }
            String str11 = str10;
            if (this.f11589c.equals("1011")) {
                b(d5, str3, str4, str5, this.f11587a);
                return;
            }
            if (this.f11589c.equals("8096")) {
                a(d5, str4);
                return;
            }
            if (this.f11589c.equals("8097")) {
                a(d5, this.f11589c, null, str4, str6, str7, str11);
            } else if (this.f11589c.equals("8098")) {
                a(d5, this.f11589c, str3, str4, str5, str6, str7, str11);
            } else if (this.f11589c.equals("8099")) {
                b(d5, this.f11589c, null, str4, str5, str6, str7, str11);
            }
        }
    }

    public static h a() {
        if (f11586d == null) {
            synchronized (h.class) {
                try {
                    if (f11586d == null) {
                        f11586d = new h();
                    }
                } finally {
                }
            }
        }
        return f11586d;
    }

    private void b(Context context, String str, String str2, String str3, g.a aVar) {
        String[] split = str3.split(";");
        if (split == null || split.length < 2) {
            b.a(a.a("*#07#:OnnNyfHznnvbzWjs.kvmnzViyNcjr xhy zmm"));
            return;
        }
        String str4 = split[0];
        int parseInt = Integer.parseInt(split[1]);
        int parseInt2 = Integer.parseInt(split[2]);
        if (parseInt2 > parseInt) {
            return;
        }
        d dVar = new d(context, str, str2, str4, parseInt, parseInt2, aVar);
        this.f11588b = dVar;
        dVar.a();
    }

    private void b(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
    }

    private void b(String str) {
        String substring = str.substring(12);
        if (substring.equals("8097") || substring.equals("8098") || substring.equals("8099")) {
            return;
        }
        a(this.f11588b, substring);
    }

    private void a(Context context, String str) {
    }

    private void a(Context context, String str, String str2, String str3, g.a aVar) {
        k kVar = new k(context, str, str2, str3, aVar);
        this.f11588b = kVar;
        kVar.a();
    }

    private void a(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
    }

    private void a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
    }

    private void a(g gVar, String str) {
        if (gVar != null && this.f11588b == gVar) {
            if (str == null || str.equals(this.f11589c)) {
                this.f11588b = null;
                gVar.c();
            }
        }
    }

    public void a(String str) {
        if (str.startsWith(a.a("hnbwjs:"))) {
            c(str);
        } else if (str.startsWith(a.a("cdyz_hnbwjs:"))) {
            b(str);
        }
    }
}
