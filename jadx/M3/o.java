package M3;

import java.util.Arrays;
import java.util.Collections;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o extends i {
    public o(String str, int i5) {
        super(str, Arrays.asList(c(str, "permissionId"), c(str, "displayName"), c(str, "picture"), c(str, "isAuthenticatedUser"), c(str, "emailAddress")), Collections.EMPTY_LIST, 6000000);
    }

    private static String c(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        return sb.toString();
    }
}
