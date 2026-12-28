package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class m {
    public static Z4.l a(java.lang.String str) {
        Z4.l lVar = (Z4.l) Z4.x.i().get(str);
        if (lVar != null) {
            return lVar;
        }
        throw new java.security.GeneralSecurityException("cannot find key template: " + str);
    }
}
