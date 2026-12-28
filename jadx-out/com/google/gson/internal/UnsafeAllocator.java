package com.google.gson.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class UnsafeAllocator {
    public static final com.google.gson.internal.UnsafeAllocator INSTANCE = create();

    /* JADX INFO: Access modifiers changed from: private */
    public static void assertInstantiable(java.lang.Class<?> cls) {
        java.lang.String checkInstantiable = com.google.gson.internal.ConstructorConstructor.checkInstantiable(cls);
        if (checkInstantiable == null) {
            return;
        }
        throw new java.lang.AssertionError("UnsafeAllocator is used for non-instantiable type: " + checkInstantiable);
    }

    private static com.google.gson.internal.UnsafeAllocator create() {
        try {
            try {
                try {
                    java.lang.Class<?> cls = java.lang.Class.forName("sun.misc.Unsafe");
                    java.lang.reflect.Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    final java.lang.Object obj = declaredField.get(null);
                    final java.lang.reflect.Method method = cls.getMethod("allocateInstance", java.lang.Class.class);
                    return new com.google.gson.internal.UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.1
                        @Override // com.google.gson.internal.UnsafeAllocator
                        public <T> T newInstance(java.lang.Class<T> cls2) throws java.lang.Exception {
                            com.google.gson.internal.UnsafeAllocator.assertInstantiable(cls2);
                            return (T) method.invoke(obj, cls2);
                        }
                    };
                } catch (java.lang.Exception unused) {
                    final java.lang.reflect.Method declaredMethod = java.io.ObjectInputStream.class.getDeclaredMethod("newInstance", java.lang.Class.class, java.lang.Class.class);
                    declaredMethod.setAccessible(true);
                    return new com.google.gson.internal.UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.3
                        @Override // com.google.gson.internal.UnsafeAllocator
                        public <T> T newInstance(java.lang.Class<T> cls2) throws java.lang.Exception {
                            com.google.gson.internal.UnsafeAllocator.assertInstantiable(cls2);
                            return (T) declaredMethod.invoke(null, cls2, java.lang.Object.class);
                        }
                    };
                }
            } catch (java.lang.Exception unused2) {
                java.lang.reflect.Method declaredMethod2 = java.io.ObjectStreamClass.class.getDeclaredMethod("getConstructorId", java.lang.Class.class);
                declaredMethod2.setAccessible(true);
                final int intValue = ((java.lang.Integer) declaredMethod2.invoke(null, java.lang.Object.class)).intValue();
                final java.lang.reflect.Method declaredMethod3 = java.io.ObjectStreamClass.class.getDeclaredMethod("newInstance", java.lang.Class.class, java.lang.Integer.TYPE);
                declaredMethod3.setAccessible(true);
                return new com.google.gson.internal.UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.2
                    @Override // com.google.gson.internal.UnsafeAllocator
                    public <T> T newInstance(java.lang.Class<T> cls2) throws java.lang.Exception {
                        com.google.gson.internal.UnsafeAllocator.assertInstantiable(cls2);
                        return (T) declaredMethod3.invoke(null, cls2, java.lang.Integer.valueOf(intValue));
                    }
                };
            }
        } catch (java.lang.Exception unused3) {
            return new com.google.gson.internal.UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.4
                @Override // com.google.gson.internal.UnsafeAllocator
                public <T> T newInstance(java.lang.Class<T> cls2) {
                    throw new java.lang.UnsupportedOperationException("Cannot allocate " + cls2 + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
                }
            };
        }
    }

    public abstract <T> T newInstance(java.lang.Class<T> cls) throws java.lang.Exception;
}
