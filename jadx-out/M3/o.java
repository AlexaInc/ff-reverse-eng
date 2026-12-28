package M3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o extends M3.i {
    public o(java.lang.String str, int i9) {
        super(str, java.util.Arrays.asList(c(str, "permissionId"), c(str, "displayName"), c(str, "picture"), c(str, "isAuthenticatedUser"), c(str, "emailAddress")), java.util.Collections.EMPTY_LIST, 6000000);
    }

    private static java.lang.String c(java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 1 + java.lang.String.valueOf(str2).length());
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        return sb.toString();
    }
}
