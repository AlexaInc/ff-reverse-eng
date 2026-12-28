package androidx.appcompat.app;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class A {
    private static R.i a(R.i iVar, R.i iVar2) {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        int i9 = 0;
        while (i9 < iVar.g() + iVar2.g()) {
            java.util.Locale d9 = i9 < iVar.g() ? iVar.d(i9) : iVar2.d(i9 - iVar.g());
            if (d9 != null) {
                linkedHashSet.add(d9);
            }
            i9++;
        }
        return R.i.a((java.util.Locale[]) linkedHashSet.toArray(new java.util.Locale[linkedHashSet.size()]));
    }

    static R.i b(R.i iVar, R.i iVar2) {
        return (iVar == null || iVar.f()) ? R.i.e() : a(iVar, iVar2);
    }
}
