package X5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b implements q5.j {
    public static /* synthetic */ java.lang.Object b(java.lang.String str, q5.c cVar, q5.e eVar) {
        try {
            X5.c.b(str);
            return cVar.h().a(eVar);
        } finally {
            X5.c.a();
        }
    }

    @Override // q5.j
    public java.util.List a(com.google.firebase.components.ComponentRegistrar componentRegistrar) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (final q5.c cVar : componentRegistrar.getComponents()) {
            final java.lang.String i9 = cVar.i();
            if (i9 != null) {
                cVar = cVar.r(new q5.h() { // from class: X5.a
                    @Override // q5.h
                    public final java.lang.Object a(q5.e eVar) {
                        return X5.b.b(i9, cVar, eVar);
                    }
                });
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
