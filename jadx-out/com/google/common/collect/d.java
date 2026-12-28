package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class d {
    static void a(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == null) {
            java.lang.String valueOf = java.lang.String.valueOf(obj2);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 24);
            sb.append("null key in entry: null=");
            sb.append(valueOf);
            throw new java.lang.NullPointerException(sb.toString());
        }
        if (obj2 != null) {
            return;
        }
        java.lang.String valueOf2 = java.lang.String.valueOf(obj);
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(valueOf2.length() + 26);
        sb2.append("null value in entry: ");
        sb2.append(valueOf2);
        sb2.append("=null");
        throw new java.lang.NullPointerException(sb2.toString());
    }

    static int b(int i9, java.lang.String str) {
        if (i9 >= 0) {
            return i9;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 40);
        sb.append(str);
        sb.append(" cannot be negative but was: ");
        sb.append(i9);
        throw new java.lang.IllegalArgumentException(sb.toString());
    }
}
