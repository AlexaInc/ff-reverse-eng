package I1;

import L1.b;
import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a implements b {
    @Override // L1.b
    public boolean a(int i5, Bundle bundle, L1.a aVar) {
        if (bundle != null && aVar != null) {
            if (i5 == 1) {
                J1.a aVar2 = new J1.a(bundle);
                if (!aVar2.a()) {
                    return false;
                }
                String str = aVar2.f1067h;
                if (str != null) {
                    aVar2.f1067h = str.replace(" ", "");
                }
                String str2 = aVar2.f1069j;
                if (str2 != null) {
                    aVar2.f1069j = str2.replace(" ", "");
                }
                String str3 = aVar2.f1068i;
                if (str3 != null) {
                    aVar2.f1068i = str3.replace(" ", "");
                }
                aVar.b(aVar2);
                return true;
            }
            if (i5 == 2) {
                M1.b bVar = new J1.b(bundle);
                if (bVar.a()) {
                    aVar.a(bVar);
                    return true;
                }
            }
        }
        return false;
    }
}
