package com.google.gson.internal.reflect;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ReflectionHelper {
    private static final com.google.gson.internal.reflect.ReflectionHelper.RecordHelper RECORD_HELPER;

    private static abstract class RecordHelper {
        private RecordHelper() {
        }

        public abstract java.lang.reflect.Method getAccessor(java.lang.Class<?> cls, java.lang.reflect.Field field);

        abstract <T> java.lang.reflect.Constructor<T> getCanonicalRecordConstructor(java.lang.Class<T> cls);

        abstract java.lang.String[] getRecordComponentNames(java.lang.Class<?> cls);

        abstract boolean isRecord(java.lang.Class<?> cls);
    }

    private static class RecordNotSupportedHelper extends com.google.gson.internal.reflect.ReflectionHelper.RecordHelper {
        private RecordNotSupportedHelper() {
            super();
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public java.lang.reflect.Method getAccessor(java.lang.Class<?> cls, java.lang.reflect.Field field) {
            throw new java.lang.UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        <T> java.lang.reflect.Constructor<T> getCanonicalRecordConstructor(java.lang.Class<T> cls) {
            throw new java.lang.UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        java.lang.String[] getRecordComponentNames(java.lang.Class<?> cls) {
            throw new java.lang.UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        boolean isRecord(java.lang.Class<?> cls) {
            return false;
        }
    }

    private static class RecordSupportedHelper extends com.google.gson.internal.reflect.ReflectionHelper.RecordHelper {
        private final java.lang.reflect.Method getName;
        private final java.lang.reflect.Method getRecordComponents;
        private final java.lang.reflect.Method getType;
        private final java.lang.reflect.Method isRecord;

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public java.lang.reflect.Method getAccessor(java.lang.Class<?> cls, java.lang.reflect.Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (java.lang.ReflectiveOperationException e9) {
                throw com.google.gson.internal.reflect.ReflectionHelper.createExceptionForRecordReflectionException(e9);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public <T> java.lang.reflect.Constructor<T> getCanonicalRecordConstructor(java.lang.Class<T> cls) {
            try {
                java.lang.Object[] objArr = (java.lang.Object[]) this.getRecordComponents.invoke(cls, null);
                java.lang.Class<?>[] clsArr = new java.lang.Class[objArr.length];
                for (int i9 = 0; i9 < objArr.length; i9++) {
                    clsArr[i9] = (java.lang.Class) this.getType.invoke(objArr[i9], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (java.lang.ReflectiveOperationException e9) {
                throw com.google.gson.internal.reflect.ReflectionHelper.createExceptionForRecordReflectionException(e9);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        java.lang.String[] getRecordComponentNames(java.lang.Class<?> cls) {
            try {
                java.lang.Object[] objArr = (java.lang.Object[]) this.getRecordComponents.invoke(cls, null);
                java.lang.String[] strArr = new java.lang.String[objArr.length];
                for (int i9 = 0; i9 < objArr.length; i9++) {
                    strArr[i9] = (java.lang.String) this.getName.invoke(objArr[i9], null);
                }
                return strArr;
            } catch (java.lang.ReflectiveOperationException e9) {
                throw com.google.gson.internal.reflect.ReflectionHelper.createExceptionForRecordReflectionException(e9);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        boolean isRecord(java.lang.Class<?> cls) {
            try {
                return ((java.lang.Boolean) this.isRecord.invoke(cls, null)).booleanValue();
            } catch (java.lang.ReflectiveOperationException e9) {
                throw com.google.gson.internal.reflect.ReflectionHelper.createExceptionForRecordReflectionException(e9);
            }
        }

        private RecordSupportedHelper() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException {
            super();
            this.isRecord = java.lang.Class.class.getMethod("isRecord", null);
            this.getRecordComponents = java.lang.Class.class.getMethod("getRecordComponents", null);
            java.lang.Class<?> cls = java.lang.Class.forName("java.lang.reflect.RecordComponent");
            this.getName = cls.getMethod("getName", null);
            this.getType = cls.getMethod("getType", null);
        }
    }

    static {
        com.google.gson.internal.reflect.ReflectionHelper.RecordHelper recordNotSupportedHelper;
        try {
            recordNotSupportedHelper = new com.google.gson.internal.reflect.ReflectionHelper.RecordSupportedHelper();
        } catch (java.lang.ReflectiveOperationException unused) {
            recordNotSupportedHelper = new com.google.gson.internal.reflect.ReflectionHelper.RecordNotSupportedHelper();
        }
        RECORD_HELPER = recordNotSupportedHelper;
    }

    private ReflectionHelper() {
    }

    private static void appendExecutableParameters(java.lang.reflect.AccessibleObject accessibleObject, java.lang.StringBuilder sb) {
        sb.append('(');
        java.lang.Class<?>[] parameterTypes = accessibleObject instanceof java.lang.reflect.Method ? ((java.lang.reflect.Method) accessibleObject).getParameterTypes() : ((java.lang.reflect.Constructor) accessibleObject).getParameterTypes();
        for (int i9 = 0; i9 < parameterTypes.length; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i9].getSimpleName());
        }
        sb.append(')');
    }

    public static java.lang.String constructorToString(java.lang.reflect.Constructor<?> constructor) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(constructor.getDeclaringClass().getName());
        appendExecutableParameters(constructor, sb);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.RuntimeException createExceptionForRecordReflectionException(java.lang.ReflectiveOperationException reflectiveOperationException) {
        throw new java.lang.RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.11.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    public static java.lang.RuntimeException createExceptionForUnexpectedIllegalAccess(java.lang.IllegalAccessException illegalAccessException) {
        throw new java.lang.RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    public static java.lang.String fieldToString(java.lang.reflect.Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    public static java.lang.String getAccessibleObjectDescription(java.lang.reflect.AccessibleObject accessibleObject, boolean z9) {
        java.lang.String str;
        if (accessibleObject instanceof java.lang.reflect.Field) {
            str = "field '" + fieldToString((java.lang.reflect.Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof java.lang.reflect.Method) {
            java.lang.reflect.Method method = (java.lang.reflect.Method) accessibleObject;
            java.lang.StringBuilder sb = new java.lang.StringBuilder(method.getName());
            appendExecutableParameters(method, sb);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb.toString() + "'";
        } else if (accessibleObject instanceof java.lang.reflect.Constructor) {
            str = "constructor '" + constructorToString((java.lang.reflect.Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z9 || !java.lang.Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return java.lang.Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static java.lang.reflect.Method getAccessor(java.lang.Class<?> cls, java.lang.reflect.Field field) {
        return RECORD_HELPER.getAccessor(cls, field);
    }

    public static <T> java.lang.reflect.Constructor<T> getCanonicalRecordConstructor(java.lang.Class<T> cls) {
        return RECORD_HELPER.getCanonicalRecordConstructor(cls);
    }

    private static java.lang.String getInaccessibleTroubleshootingSuffix(java.lang.Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        java.lang.String message = exc.getMessage();
        return "\nSee " + com.google.gson.internal.TroubleshootingGuide.createUrl((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson");
    }

    public static java.lang.String[] getRecordComponentNames(java.lang.Class<?> cls) {
        return RECORD_HELPER.getRecordComponentNames(cls);
    }

    public static boolean isAnonymousOrNonStaticLocal(java.lang.Class<?> cls) {
        if (isStatic(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public static boolean isRecord(java.lang.Class<?> cls) {
        return RECORD_HELPER.isRecord(cls);
    }

    public static boolean isStatic(java.lang.Class<?> cls) {
        return java.lang.reflect.Modifier.isStatic(cls.getModifiers());
    }

    public static void makeAccessible(java.lang.reflect.AccessibleObject accessibleObject) throws com.google.gson.JsonIOException {
        try {
            accessibleObject.setAccessible(true);
        } catch (java.lang.Exception e9) {
            throw new com.google.gson.JsonIOException("Failed making " + getAccessibleObjectDescription(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type." + getInaccessibleTroubleshootingSuffix(e9), e9);
        }
    }

    public static java.lang.String tryMakeAccessible(java.lang.reflect.Constructor<?> constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (java.lang.Exception e9) {
            return "Failed making constructor '" + constructorToString(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e9.getMessage() + getInaccessibleTroubleshootingSuffix(e9);
        }
    }
}
