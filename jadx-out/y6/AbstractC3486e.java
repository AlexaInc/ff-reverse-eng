package y6;

/* renamed from: y6.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3486e {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f32871a;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f32872b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.String f32873c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String f32874d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.String f32875e;

    /* renamed from: f, reason: collision with root package name */
    private static final java.security.SecureRandom f32876f;

    static {
        java.lang.String c9 = c('a', 'z');
        f32871a = c9;
        java.lang.String c10 = c('A', 'Z');
        f32872b = c10;
        java.lang.String c11 = c('0', '9');
        f32873c = c11;
        java.lang.String str = c9 + c10;
        f32874d = str;
        f32875e = str + c11;
        f32876f = new java.security.SecureRandom();
    }

    public static java.lang.String a(int i9) {
        return b(f32875e, i9);
    }

    public static java.lang.String b(java.lang.String str, int i9) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i10 = 0; i10 < i9; i10++) {
            sb.append(str.charAt(f32876f.nextInt(str.length())));
        }
        return sb.toString();
    }

    public static java.lang.String c(char c9, char c10) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (c9 <= c10) {
            sb.append(c9);
            c9 = (char) (c9 + 1);
        }
        return sb.toString();
    }
}
