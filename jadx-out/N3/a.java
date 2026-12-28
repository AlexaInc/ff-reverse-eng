package N3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements O3.c {
    @Override // O3.c
    public final /* synthetic */ java.lang.Object d(java.lang.Object obj) {
        return java.lang.String.format("not(%s)", (java.lang.String) obj);
    }

    @Override // O3.c
    public final /* synthetic */ java.lang.Object e() {
        return "all()";
    }

    @Override // O3.c
    public final /* synthetic */ java.lang.Object f(L3.c cVar, java.lang.Object obj) {
        return java.lang.String.format("contains(%s,%s)", cVar.getName(), obj);
    }

    @Override // O3.c
    public final /* synthetic */ java.lang.Object g() {
        return "ownedByMe()";
    }

    @Override // O3.c
    public final /* synthetic */ java.lang.Object h(L3.a aVar, java.lang.Object obj) {
        return java.lang.String.format("has(%s,%s)", aVar.getName(), obj);
    }

    @Override // O3.c
    public final /* synthetic */ java.lang.Object i(com.google.android.gms.drive.query.internal.zzx zzxVar, java.util.List list) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(zzxVar.I2()).concat("("));
        java.util.Iterator it = list.iterator();
        java.lang.String str = "";
        while (it.hasNext()) {
            java.lang.String str2 = (java.lang.String) it.next();
            sb.append(str);
            sb.append(str2);
            str = ",";
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // O3.c
    public final /* synthetic */ java.lang.Object j(com.google.android.gms.drive.query.internal.zzx zzxVar, L3.a aVar, java.lang.Object obj) {
        return java.lang.String.format("cmp(%s,%s,%s)", zzxVar.I2(), aVar.getName(), obj);
    }

    @Override // O3.c
    public final /* synthetic */ java.lang.Object k(L3.a aVar) {
        return java.lang.String.format("fieldOnly(%s)", aVar.getName());
    }

    @Override // O3.c
    public final /* synthetic */ java.lang.Object l(java.lang.String str) {
        return java.lang.String.format("fullTextSearch(%s)", str);
    }
}
