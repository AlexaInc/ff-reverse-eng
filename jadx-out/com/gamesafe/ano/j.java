package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class j {
    public static java.lang.Object a(java.lang.Class cls, java.lang.String str, java.lang.Object obj, java.lang.Class[] clsArr, java.lang.Object[] objArr) throws java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException, java.lang.ClassNotFoundException, java.lang.IllegalAccessException {
        return cls.getMethod(str, clsArr).invoke(obj, objArr);
    }

    public static java.lang.Object a(java.lang.String str, java.lang.Object obj, java.lang.String str2) throws java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        java.lang.reflect.Field declaredField = java.lang.Class.forName(str).getDeclaredField(str2);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static java.lang.Object a(java.lang.String str, java.lang.String str2) throws java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        java.lang.reflect.Field declaredField = java.lang.Class.forName(str).getDeclaredField(str2);
        declaredField.setAccessible(true);
        return declaredField.get(null);
    }

    public static java.lang.Object a(java.lang.String str, java.lang.String str2, java.lang.Object obj, java.lang.Class[] clsArr, java.lang.Object[] objArr) throws java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException, java.lang.ClassNotFoundException, java.lang.IllegalAccessException {
        return java.lang.Class.forName(str).getMethod(str2, clsArr).invoke(obj, objArr);
    }

    public static java.lang.Object a(java.lang.String str, java.lang.String str2, java.lang.Class[] clsArr, java.lang.Object[] objArr) throws java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException, java.lang.ClassNotFoundException, java.lang.IllegalAccessException {
        return java.lang.Class.forName(str).getMethod(str2, clsArr).invoke(null, objArr);
    }

    public static void a(java.lang.String str, java.lang.String str2, java.lang.Object obj) throws java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        java.lang.reflect.Field declaredField = java.lang.Class.forName(str).getDeclaredField(str2);
        declaredField.setAccessible(true);
        declaredField.set(null, obj);
    }

    public static void a(java.lang.String str, java.lang.String str2, java.lang.Object obj, java.lang.Object obj2) throws java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        java.lang.reflect.Field declaredField = java.lang.Class.forName(str).getDeclaredField(str2);
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }
}
