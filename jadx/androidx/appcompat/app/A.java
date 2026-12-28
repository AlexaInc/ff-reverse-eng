package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class A {
    private static R.i a(R.i iVar, R.i iVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i5 = 0;
        while (i5 < iVar.g() + iVar2.g()) {
            Locale d5 = i5 < iVar.g() ? iVar.d(i5) : iVar2.d(i5 - iVar.g());
            if (d5 != null) {
                linkedHashSet.add(d5);
            }
            i5++;
        }
        return R.i.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static R.i b(R.i iVar, R.i iVar2) {
        return (iVar == null || iVar.f()) ? R.i.e() : a(iVar, iVar2);
    }
}
