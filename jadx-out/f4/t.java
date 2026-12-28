package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class t {
    public static java.lang.String a(java.lang.String str, java.lang.Object... objArr) {
        int length;
        int indexOf;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length() + (objArr.length * 16));
        int i9 = 0;
        int i10 = 0;
        while (true) {
            length = objArr.length;
            if (i9 >= length || (indexOf = str.indexOf("%s", i10)) == -1) {
                break;
            }
            sb.append((java.lang.CharSequence) str, i10, indexOf);
            sb.append(b(objArr[i9]));
            i10 = indexOf + 2;
            i9++;
        }
        sb.append((java.lang.CharSequence) str, i10, str.length());
        if (i9 < length) {
            java.lang.String str2 = " [";
            while (i9 < objArr.length) {
                sb.append(str2);
                sb.append(b(objArr[i9]));
                i9++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    private static java.lang.String b(java.lang.Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (java.lang.Exception e9) {
            java.lang.String name = obj.getClass().getName();
            java.lang.String hexString = java.lang.Integer.toHexString(java.lang.System.identityHashCode(obj));
            java.lang.StringBuilder sb = new java.lang.StringBuilder(name.length() + 1 + java.lang.String.valueOf(hexString).length());
            sb.append(name);
            sb.append("@");
            sb.append(hexString);
            java.lang.String sb2 = sb.toString();
            java.util.logging.Logger.getLogger("com.google.common.base.Strings").logp(java.util.logging.Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(sb2), (java.lang.Throwable) e9);
            java.lang.String name2 = e9.getClass().getName();
            java.lang.StringBuilder sb3 = new java.lang.StringBuilder(sb2.length() + 8 + name2.length() + 1);
            sb3.append("<");
            sb3.append(sb2);
            sb3.append(" threw ");
            sb3.append(name2);
            sb3.append(">");
            return sb3.toString();
        }
    }
}
