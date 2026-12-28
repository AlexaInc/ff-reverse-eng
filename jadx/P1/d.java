package P1;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d implements L1.b {
    @Override // L1.b
    public boolean a(int i5, Bundle bundle, L1.a aVar) {
        if (bundle != null && aVar != null) {
            if (i5 == 3) {
                b bVar = new b(bundle);
                if (!bVar.a()) {
                    return false;
                }
                aVar.b(bVar);
                return true;
            }
            if (i5 == 4) {
                c cVar = new c(bundle);
                if (cVar.a()) {
                    aVar.a(cVar);
                    return true;
                }
            }
        }
        return false;
    }
}
