package com.google.firebase.platforminfo;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class c implements com.google.firebase.platforminfo.h {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22483a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar f22484b;

    c(java.util.Set set, com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar) {
        this.f22483a = d(set);
        this.f22484b = globalLibraryVersionRegistrar;
    }

    public static /* synthetic */ com.google.firebase.platforminfo.h b(q5.e eVar) {
        return new com.google.firebase.platforminfo.c(eVar.h(com.google.firebase.platforminfo.e.class), com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.getInstance());
    }

    public static q5.c c() {
        return q5.c.c(com.google.firebase.platforminfo.h.class).b(q5.n.o(com.google.firebase.platforminfo.e.class)).f(new q5.h() { // from class: com.google.firebase.platforminfo.b
            @Override // q5.h
            public final java.lang.Object a(q5.e eVar) {
                return com.google.firebase.platforminfo.c.b(eVar);
            }
        }).d();
    }

    private static java.lang.String d(java.util.Set set) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator it = set.iterator();
        while (it.hasNext()) {
            com.google.firebase.platforminfo.e eVar = (com.google.firebase.platforminfo.e) it.next();
            sb.append(eVar.b());
            sb.append('/');
            sb.append(eVar.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // com.google.firebase.platforminfo.h
    public java.lang.String a() {
        if (this.f22484b.getRegisteredVersions().isEmpty()) {
            return this.f22483a;
        }
        return this.f22483a + ' ' + d(this.f22484b.getRegisteredVersions());
    }
}
