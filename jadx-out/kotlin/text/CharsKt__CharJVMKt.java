package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public class CharsKt__CharJVMKt {
    public static final int a(char c9, int i9) {
        return java.lang.Character.digit((int) c9, i9);
    }

    public static final boolean b(char c9) {
        return java.lang.Character.isWhitespace(c9) || java.lang.Character.isSpaceChar(c9);
    }

    public static int checkRadix(int i9) {
        if (2 <= i9 && i9 < 37) {
            return i9;
        }
        throw new java.lang.IllegalArgumentException("radix " + i9 + " was not in valid range " + new kotlin.ranges.IntRange(2, 36));
    }
}
