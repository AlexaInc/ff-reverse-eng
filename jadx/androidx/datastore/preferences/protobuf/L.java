package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class L {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f6431a;

    static {
        char[] cArr = new char[80];
        f6431a = cArr;
        Arrays.fill(cArr, ' ');
    }

    private static void a(int i5, StringBuilder sb) {
        while (i5 > 0) {
            char[] cArr = f6431a;
            int length = i5 > cArr.length ? cArr.length : i5;
            sb.append(cArr, 0, length);
            i5 -= length;
        }
    }

    private static boolean b(Object obj) {
        return obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Integer ? ((Integer) obj).intValue() == 0 : obj instanceof Float ? Float.floatToRawIntBits(((Float) obj).floatValue()) == 0 : obj instanceof Double ? Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0 : obj instanceof String ? obj.equals("") : obj instanceof AbstractC0477f ? obj.equals(AbstractC0477f.f6500b) : obj instanceof J ? obj == ((J) obj).getDefaultInstanceForType() : (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    private static String c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(str.charAt(0)));
        for (int i5 = 1; i5 < str.length(); i5++) {
            char charAt = str.charAt(i5);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }

    static void d(StringBuilder sb, int i5, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                d(sb, i5, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                d(sb, i5, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        a(i5, sb);
        sb.append(c(str));
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(d0.c((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0477f) {
            sb.append(": \"");
            sb.append(d0.a((AbstractC0477f) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0490t) {
            sb.append(" {");
            e((AbstractC0490t) obj, sb, i5 + 2);
            sb.append("\n");
            a(i5, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i6 = i5 + 2;
        d(sb, i6, "key", entry.getKey());
        d(sb, i6, "value", entry.getValue());
        sb.append("\n");
        a(i5, sb);
        sb.append("}");
    }

    private static void e(J j5, StringBuilder sb, int i5) {
        int i6;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = j5.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i7 = 0;
        while (true) {
            i6 = 3;
            if (i7 >= length) {
                break;
            }
            Method method3 = declaredMethods[i7];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i7++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i6);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null) {
                if (method2.getReturnType().equals(List.class)) {
                    d(sb, i5, substring.substring(0, substring.length() - 4), AbstractC0490t.v(method2, j5, new Object[0]));
                    i6 = 3;
                }
            }
            if (!substring.endsWith("Map") || substring.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set" + substring)) {
                    if (substring.endsWith("Bytes")) {
                        if (treeMap.containsKey("get" + substring.substring(0, substring.length() - 5))) {
                        }
                    }
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has" + substring);
                    if (method4 != null) {
                        Object v5 = AbstractC0490t.v(method4, j5, new Object[0]);
                        if (method5 == null ? !b(v5) : ((Boolean) AbstractC0490t.v(method5, j5, new Object[0])).booleanValue()) {
                            d(sb, i5, substring, v5);
                        }
                    }
                }
            } else {
                d(sb, i5, substring.substring(0, substring.length() - 3), AbstractC0490t.v(method, j5, new Object[0]));
            }
            i6 = 3;
        }
        g0 g0Var = ((AbstractC0490t) j5).unknownFields;
        if (g0Var != null) {
            g0Var.m(sb, i5);
        }
    }

    static String f(J j5, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        e(j5, sb, 0);
        return sb.toString();
    }
}
