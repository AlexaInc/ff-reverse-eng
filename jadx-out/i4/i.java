package i4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i {
    public static java.lang.String a(java.lang.String str, java.lang.Object... objArr) {
        int length;
        int length2;
        int indexOf;
        java.lang.String sb;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            length = objArr.length;
            if (i10 >= length) {
                break;
            }
            java.lang.Object obj = objArr[i10];
            if (obj == null) {
                sb = "null";
            } else {
                try {
                    sb = obj.toString();
                } catch (java.lang.Exception e9) {
                    java.lang.String name = obj.getClass().getName();
                    java.lang.String hexString = java.lang.Integer.toHexString(java.lang.System.identityHashCode(obj));
                    java.lang.StringBuilder sb2 = new java.lang.StringBuilder(name.length() + 1 + java.lang.String.valueOf(hexString).length());
                    sb2.append(name);
                    sb2.append('@');
                    sb2.append(hexString);
                    java.lang.String sb3 = sb2.toString();
                    java.util.logging.Logger logger = java.util.logging.Logger.getLogger("com.google.common.base.Strings");
                    java.util.logging.Level level = java.util.logging.Level.WARNING;
                    java.lang.String valueOf = java.lang.String.valueOf(sb3);
                    logger.logp(level, "com.google.common.base.Strings", "lenientToString", valueOf.length() != 0 ? "Exception during lenientFormat for ".concat(valueOf) : new java.lang.String("Exception during lenientFormat for "), (java.lang.Throwable) e9);
                    java.lang.String name2 = e9.getClass().getName();
                    java.lang.StringBuilder sb4 = new java.lang.StringBuilder(java.lang.String.valueOf(sb3).length() + 9 + name2.length());
                    sb4.append("<");
                    sb4.append(sb3);
                    sb4.append(" threw ");
                    sb4.append(name2);
                    sb4.append(">");
                    sb = sb4.toString();
                }
            }
            objArr[i10] = sb;
            i10++;
        }
        java.lang.StringBuilder sb5 = new java.lang.StringBuilder(str.length() + (length * 16));
        int i11 = 0;
        while (true) {
            length2 = objArr.length;
            if (i9 >= length2 || (indexOf = str.indexOf("%s", i11)) == -1) {
                break;
            }
            sb5.append((java.lang.CharSequence) str, i11, indexOf);
            sb5.append(objArr[i9]);
            i9++;
            i11 = indexOf + 2;
        }
        sb5.append((java.lang.CharSequence) str, i11, str.length());
        if (i9 < length2) {
            sb5.append(" [");
            sb5.append(objArr[i9]);
            for (int i12 = i9 + 1; i12 < objArr.length; i12++) {
                sb5.append(", ");
                sb5.append(objArr[i12]);
            }
            sb5.append(']');
        }
        return sb5.toString();
    }
}
