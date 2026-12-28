package P1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d implements L1.b {
    @Override // L1.b
    public boolean a(int i9, android.os.Bundle bundle, L1.a aVar) {
        if (bundle != null && aVar != null) {
            if (i9 == 3) {
                P1.b bVar = new P1.b(bundle);
                if (!bVar.a()) {
                    return false;
                }
                aVar.b(bVar);
                return true;
            }
            if (i9 == 4) {
                P1.c cVar = new P1.c(bundle);
                if (cVar.a()) {
                    aVar.a(cVar);
                    return true;
                }
            }
        }
        return false;
    }
}
