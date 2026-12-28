package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class P1 {
    static java.lang.String a(com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0) {
        com.google.android.gms.internal.drive.Q1 q12 = new com.google.android.gms.internal.drive.Q1(abstractC1234p0);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(q12.size());
        for (int i9 = 0; i9 < q12.size(); i9++) {
            byte a9 = q12.a(i9);
            if (a9 == 34) {
                sb.append("\\\"");
            } else if (a9 == 39) {
                sb.append("\\'");
            } else if (a9 != 92) {
                switch (a9) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (a9 < 32 || a9 > 126) {
                            sb.append('\\');
                            sb.append((char) (((a9 >>> 6) & 3) + 48));
                            sb.append((char) (((a9 >>> 3) & 7) + 48));
                            sb.append((char) ((a9 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) a9);
                            break;
                        }
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
