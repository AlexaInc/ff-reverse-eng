package I1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a implements L1.b {
    @Override // L1.b
    public boolean a(int i9, android.os.Bundle bundle, L1.a aVar) {
        if (bundle != null && aVar != null) {
            if (i9 == 1) {
                J1.a aVar2 = new J1.a(bundle);
                if (!aVar2.a()) {
                    return false;
                }
                java.lang.String str = aVar2.f1774h;
                if (str != null) {
                    aVar2.f1774h = str.replace(" ", "");
                }
                java.lang.String str2 = aVar2.f1776j;
                if (str2 != null) {
                    aVar2.f1776j = str2.replace(" ", "");
                }
                java.lang.String str3 = aVar2.f1775i;
                if (str3 != null) {
                    aVar2.f1775i = str3.replace(" ", "");
                }
                aVar.b(aVar2);
                return true;
            }
            if (i9 == 2) {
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
