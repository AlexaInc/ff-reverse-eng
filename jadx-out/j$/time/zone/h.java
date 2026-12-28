package j$.time.zone;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class h implements java.security.PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f25284a;

    public h(java.util.ArrayList arrayList) {
        this.f25284a = arrayList;
    }

    @Override // java.security.PrivilegedAction
    public final java.lang.Object run() {
        java.lang.String property = java.lang.System.getProperty("java.time.zone.DefaultZoneRulesProvider");
        if (property != null) {
            try {
                j$.time.zone.i iVar = (j$.time.zone.i) j$.time.zone.i.class.cast(java.lang.Class.forName(property, true, j$.time.zone.i.class.getClassLoader()).newInstance());
                j$.time.zone.i.b(iVar);
                this.f25284a.add(iVar);
                return null;
            } catch (java.lang.Exception e9) {
                throw new java.lang.Error(e9);
            }
        }
        j$.time.zone.i.b(new j$.time.zone.i());
        return null;
    }
}
