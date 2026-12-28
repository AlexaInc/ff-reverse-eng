package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class L {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f9397a;

    static {
        char[] cArr = new char[80];
        f9397a = cArr;
        java.util.Arrays.fill(cArr, ' ');
    }

    private static void a(int i9, java.lang.StringBuilder sb) {
        while (i9 > 0) {
            char[] cArr = f9397a;
            int length = i9 > cArr.length ? cArr.length : i9;
            sb.append(cArr, 0, length);
            i9 -= length;
        }
    }

    private static boolean b(java.lang.Object obj) {
        return obj instanceof java.lang.Boolean ? !((java.lang.Boolean) obj).booleanValue() : obj instanceof java.lang.Integer ? ((java.lang.Integer) obj).intValue() == 0 : obj instanceof java.lang.Float ? java.lang.Float.floatToRawIntBits(((java.lang.Float) obj).floatValue()) == 0 : obj instanceof java.lang.Double ? java.lang.Double.doubleToRawLongBits(((java.lang.Double) obj).doubleValue()) == 0 : obj instanceof java.lang.String ? obj.equals("") : obj instanceof androidx.datastore.preferences.protobuf.AbstractC0815f ? obj.equals(androidx.datastore.preferences.protobuf.AbstractC0815f.f9466b) : obj instanceof androidx.datastore.preferences.protobuf.J ? obj == ((androidx.datastore.preferences.protobuf.J) obj).getDefaultInstanceForType() : (obj instanceof java.lang.Enum) && ((java.lang.Enum) obj).ordinal() == 0;
    }

    private static java.lang.String c(java.lang.String str) {
        if (str.isEmpty()) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(java.lang.Character.toLowerCase(str.charAt(0)));
        for (int i9 = 1; i9 < str.length(); i9++) {
            char charAt = str.charAt(i9);
            if (java.lang.Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(java.lang.Character.toLowerCase(charAt));
        }
        return sb.toString();
    }

    static void d(java.lang.StringBuilder sb, int i9, java.lang.String str, java.lang.Object obj) {
        if (obj instanceof java.util.List) {
            java.util.Iterator it = ((java.util.List) obj).iterator();
            while (it.hasNext()) {
                d(sb, i9, str, it.next());
            }
            return;
        }
        if (obj instanceof java.util.Map) {
            java.util.Iterator it2 = ((java.util.Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                d(sb, i9, str, (java.util.Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        a(i9, sb);
        sb.append(c(str));
        if (obj instanceof java.lang.String) {
            sb.append(": \"");
            sb.append(androidx.datastore.preferences.protobuf.d0.c((java.lang.String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof androidx.datastore.preferences.protobuf.AbstractC0815f) {
            sb.append(": \"");
            sb.append(androidx.datastore.preferences.protobuf.d0.a((androidx.datastore.preferences.protobuf.AbstractC0815f) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof androidx.datastore.preferences.protobuf.AbstractC0828t) {
            sb.append(" {");
            e((androidx.datastore.preferences.protobuf.AbstractC0828t) obj, sb, i9 + 2);
            sb.append("\n");
            a(i9, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof java.util.Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        java.util.Map.Entry entry = (java.util.Map.Entry) obj;
        int i10 = i9 + 2;
        d(sb, i10, "key", entry.getKey());
        d(sb, i10, "value", entry.getValue());
        sb.append("\n");
        a(i9, sb);
        sb.append("}");
    }

    private static void e(androidx.datastore.preferences.protobuf.J j9, java.lang.StringBuilder sb, int i9) {
        int i10;
        java.lang.reflect.Method method;
        java.lang.reflect.Method method2;
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.HashMap hashMap = new java.util.HashMap();
        java.util.TreeMap treeMap = new java.util.TreeMap();
        java.lang.reflect.Method[] declaredMethods = j9.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i11 = 0;
        while (true) {
            i10 = 3;
            if (i11 >= length) {
                break;
            }
            java.lang.reflect.Method method3 = declaredMethods[i11];
            if (!java.lang.reflect.Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (java.lang.reflect.Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i11++;
        }
        for (java.util.Map.Entry entry : treeMap.entrySet()) {
            java.lang.String substring = ((java.lang.String) entry.getKey()).substring(i10);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (java.lang.reflect.Method) entry.getValue()) != null) {
                if (method2.getReturnType().equals(java.util.List.class)) {
                    d(sb, i9, substring.substring(0, substring.length() - 4), androidx.datastore.preferences.protobuf.AbstractC0828t.v(method2, j9, new java.lang.Object[0]));
                    i10 = 3;
                }
            }
            if (!substring.endsWith("Map") || substring.equals("Map") || (method = (java.lang.reflect.Method) entry.getValue()) == null || !method.getReturnType().equals(java.util.Map.class) || method.isAnnotationPresent(java.lang.Deprecated.class) || !java.lang.reflect.Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set" + substring)) {
                    if (substring.endsWith("Bytes")) {
                        if (treeMap.containsKey("get" + substring.substring(0, substring.length() - 5))) {
                        }
                    }
                    java.lang.reflect.Method method4 = (java.lang.reflect.Method) entry.getValue();
                    java.lang.reflect.Method method5 = (java.lang.reflect.Method) hashMap.get("has" + substring);
                    if (method4 != null) {
                        java.lang.Object v9 = androidx.datastore.preferences.protobuf.AbstractC0828t.v(method4, j9, new java.lang.Object[0]);
                        if (method5 == null ? !b(v9) : ((java.lang.Boolean) androidx.datastore.preferences.protobuf.AbstractC0828t.v(method5, j9, new java.lang.Object[0])).booleanValue()) {
                            d(sb, i9, substring, v9);
                        }
                    }
                }
            } else {
                d(sb, i9, substring.substring(0, substring.length() - 3), androidx.datastore.preferences.protobuf.AbstractC0828t.v(method, j9, new java.lang.Object[0]));
            }
            i10 = 3;
        }
        androidx.datastore.preferences.protobuf.g0 g0Var = ((androidx.datastore.preferences.protobuf.AbstractC0828t) j9).unknownFields;
        if (g0Var != null) {
            g0Var.m(sb, i9);
        }
    }

    static java.lang.String f(androidx.datastore.preferences.protobuf.J j9, java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("# ");
        sb.append(str);
        e(j9, sb, 0);
        return sb.toString();
    }
}
