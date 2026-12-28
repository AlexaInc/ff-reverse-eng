package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.z5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1124z5 {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f14947a;

    static {
        char[] cArr = new char[80];
        f14947a = cArr;
        Arrays.fill(cArr, ' ');
    }

    static String a(InterfaceC1108x5 interfaceC1108x5, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        d(interfaceC1108x5, sb, 0);
        return sb.toString();
    }

    static void b(StringBuilder sb, int i5, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb, i5, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb, i5, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        c(i5, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i6 = 1; i6 < str.length(); i6++) {
                char charAt = str.charAt(i6);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            E4 e42 = E4.f14257b;
            sb.append(M5.a(new C4(((String) obj).getBytes(AbstractC0965g5.f14633a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof E4) {
            sb.append(": \"");
            sb.append(M5.a((E4) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof Z4) {
            sb.append(" {");
            d((Z4) obj, sb, i5 + 2);
            sb.append("\n");
            c(i5, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i7 = i5 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        b(sb, i7, "key", entry.getKey());
        b(sb, i7, "value", entry.getValue());
        sb.append("\n");
        c(i5, sb);
        sb.append("}");
    }

    private static void c(int i5, StringBuilder sb) {
        while (i5 > 0) {
            int i6 = 80;
            if (i5 <= 80) {
                i6 = i5;
            }
            sb.append(f14947a, 0, i6);
            i5 -= i6;
        }
    }

    private static void d(InterfaceC1108x5 interfaceC1108x5, StringBuilder sb, int i5) {
        int i6;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC1108x5.getClass().getDeclaredMethods();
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
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                b(sb, i5, substring.substring(0, substring.length() - 4), Z4.v(method2, interfaceC1108x5, new Object[0]));
            } else if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                b(sb, i5, substring.substring(0, substring.length() - 3), Z4.v(method, interfaceC1108x5, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object v5 = Z4.v(method4, interfaceC1108x5, new Object[0]);
                    if (method5 != null) {
                        if (!((Boolean) Z4.v(method5, interfaceC1108x5, new Object[0])).booleanValue()) {
                        }
                        b(sb, i5, substring, v5);
                    } else if (v5 instanceof Boolean) {
                        if (!((Boolean) v5).booleanValue()) {
                        }
                        b(sb, i5, substring, v5);
                    } else if (v5 instanceof Integer) {
                        if (((Integer) v5).intValue() == 0) {
                        }
                        b(sb, i5, substring, v5);
                    } else if (v5 instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) v5).floatValue()) == 0) {
                        }
                        b(sb, i5, substring, v5);
                    } else if (v5 instanceof Double) {
                        if (Double.doubleToRawLongBits(((Double) v5).doubleValue()) == 0) {
                        }
                        b(sb, i5, substring, v5);
                    } else {
                        if (v5 instanceof String) {
                            equals = v5.equals("");
                        } else if (v5 instanceof E4) {
                            equals = v5.equals(E4.f14257b);
                        } else if (v5 instanceof InterfaceC1108x5) {
                            if (v5 == ((InterfaceC1108x5) v5).a()) {
                            }
                            b(sb, i5, substring, v5);
                        } else {
                            if ((v5 instanceof Enum) && ((Enum) v5).ordinal() == 0) {
                            }
                            b(sb, i5, substring, v5);
                        }
                        if (equals) {
                        }
                        b(sb, i5, substring, v5);
                    }
                }
            }
            i6 = 3;
        }
        P5 p5 = ((Z4) interfaceC1108x5).zzc;
        if (p5 != null) {
            p5.i(sb, i5);
        }
    }
}
