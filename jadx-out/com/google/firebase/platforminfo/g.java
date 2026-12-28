package com.google.firebase.platforminfo;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class g {

    public interface a {
        java.lang.String a(java.lang.Object obj);
    }

    public static q5.c b(java.lang.String str, java.lang.String str2) {
        return q5.c.l(com.google.firebase.platforminfo.e.a(str, str2), com.google.firebase.platforminfo.e.class);
    }

    public static q5.c c(final java.lang.String str, final com.google.firebase.platforminfo.g.a aVar) {
        return q5.c.m(com.google.firebase.platforminfo.e.class).b(q5.n.k(android.content.Context.class)).f(new q5.h() { // from class: com.google.firebase.platforminfo.f
            @Override // q5.h
            public final java.lang.Object a(q5.e eVar) {
                com.google.firebase.platforminfo.e a9;
                a9 = com.google.firebase.platforminfo.e.a(str, aVar.a((android.content.Context) eVar.a(android.content.Context.class)));
                return a9;
            }
        }).d();
    }
}
