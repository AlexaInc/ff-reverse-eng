package X4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j {
    public static java.lang.String a(java.lang.String str, java.lang.Object... objArr) {
        int indexOf;
        java.lang.String valueOf = java.lang.String.valueOf(str);
        int i9 = 0;
        if (objArr == null) {
            objArr = new java.lang.Object[]{"(Object[])null"};
        } else {
            for (int i10 = 0; i10 < objArr.length; i10++) {
                objArr[i10] = b(objArr[i10]);
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + (objArr.length * 16));
        int i11 = 0;
        while (i9 < objArr.length && (indexOf = valueOf.indexOf("%s", i11)) != -1) {
            sb.append((java.lang.CharSequence) valueOf, i11, indexOf);
            sb.append(objArr[i9]);
            i11 = indexOf + 2;
            i9++;
        }
        sb.append((java.lang.CharSequence) valueOf, i11, valueOf.length());
        if (i9 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i9]);
            for (int i12 = i9 + 1; i12 < objArr.length; i12++) {
                sb.append(", ");
                sb.append(objArr[i12]);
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
            sb.append('@');
            sb.append(hexString);
            java.lang.String sb2 = sb.toString();
            java.util.logging.Logger logger = java.util.logging.Logger.getLogger("com.google.common.base.Strings");
            java.util.logging.Level level = java.util.logging.Level.WARNING;
            java.lang.String valueOf = java.lang.String.valueOf(sb2);
            logger.log(level, valueOf.length() != 0 ? "Exception during lenientFormat for ".concat(valueOf) : new java.lang.String("Exception during lenientFormat for "), (java.lang.Throwable) e9);
            java.lang.String name2 = e9.getClass().getName();
            java.lang.StringBuilder sb3 = new java.lang.StringBuilder(java.lang.String.valueOf(sb2).length() + 9 + name2.length());
            sb3.append("<");
            sb3.append(sb2);
            sb3.append(" threw ");
            sb3.append(name2);
            sb3.append(">");
            return sb3.toString();
        }
    }
}
