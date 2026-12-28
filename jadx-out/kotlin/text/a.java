package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class a extends kotlin.text.CharsKt__CharJVMKt {
    public static int c(char c9) {
        int a9 = kotlin.text.CharsKt__CharJVMKt.a(c9, 10);
        if (a9 >= 0) {
            return a9;
        }
        throw new java.lang.IllegalArgumentException("Char " + c9 + " is not a decimal digit");
    }

    public static final boolean d(char c9, char c10, boolean z9) {
        if (c9 == c10) {
            return true;
        }
        if (!z9) {
            return false;
        }
        char upperCase = java.lang.Character.toUpperCase(c9);
        char upperCase2 = java.lang.Character.toUpperCase(c10);
        return upperCase == upperCase2 || java.lang.Character.toLowerCase(upperCase) == java.lang.Character.toLowerCase(upperCase2);
    }
}
