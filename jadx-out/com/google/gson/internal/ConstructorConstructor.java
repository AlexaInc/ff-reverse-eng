package com.google.gson.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class ConstructorConstructor {
    private final java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> instanceCreators;
    private final java.util.List<com.google.gson.ReflectionAccessFilter> reflectionFilters;
    private final boolean useJdkUnsafe;

    public ConstructorConstructor(java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> map, boolean z9, java.util.List<com.google.gson.ReflectionAccessFilter> list) {
        this.instanceCreators = map;
        this.useJdkUnsafe = z9;
        this.reflectionFilters = list;
    }

    static java.lang.String checkInstantiable(java.lang.Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (java.lang.reflect.Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!java.lang.reflect.Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + com.google.gson.internal.TroubleshootingGuide.createUrl("r8-abstract-class");
    }

    private static <T> com.google.gson.internal.ObjectConstructor<T> newDefaultConstructor(java.lang.Class<? super T> cls, com.google.gson.ReflectionAccessFilter.FilterResult filterResult) {
        final java.lang.String tryMakeAccessible;
        if (java.lang.reflect.Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            final java.lang.reflect.Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            com.google.gson.ReflectionAccessFilter.FilterResult filterResult2 = com.google.gson.ReflectionAccessFilter.FilterResult.ALLOW;
            if (filterResult == filterResult2 || (com.google.gson.internal.ReflectionAccessFilterHelper.canAccess(declaredConstructor, null) && (filterResult != com.google.gson.ReflectionAccessFilter.FilterResult.BLOCK_ALL || java.lang.reflect.Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (filterResult != filterResult2 || (tryMakeAccessible = com.google.gson.internal.reflect.ReflectionHelper.tryMakeAccessible(declaredConstructor)) == null) ? new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.9
                    @Override // com.google.gson.internal.ObjectConstructor
                    public T construct() {
                        try {
                            return (T) declaredConstructor.newInstance(null);
                        } catch (java.lang.IllegalAccessException e9) {
                            throw com.google.gson.internal.reflect.ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e9);
                        } catch (java.lang.InstantiationException e10) {
                            throw new java.lang.RuntimeException("Failed to invoke constructor '" + com.google.gson.internal.reflect.ReflectionHelper.constructorToString(declaredConstructor) + "' with no args", e10);
                        } catch (java.lang.reflect.InvocationTargetException e11) {
                            throw new java.lang.RuntimeException("Failed to invoke constructor '" + com.google.gson.internal.reflect.ReflectionHelper.constructorToString(declaredConstructor) + "' with no args", e11.getCause());
                        }
                    }
                } : new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.8
                    @Override // com.google.gson.internal.ObjectConstructor
                    public T construct() {
                        throw new com.google.gson.JsonIOException(tryMakeAccessible);
                    }
                };
            }
            final java.lang.String str = "Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.";
            return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.7
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    throw new com.google.gson.JsonIOException(str);
                }
            };
        } catch (java.lang.NoSuchMethodException unused) {
            return null;
        }
    }

    private static <T> com.google.gson.internal.ObjectConstructor<T> newDefaultImplementationConstructor(java.lang.reflect.Type type, java.lang.Class<? super T> cls) {
        if (java.util.Collection.class.isAssignableFrom(cls)) {
            return java.util.SortedSet.class.isAssignableFrom(cls) ? new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.10
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new java.util.TreeSet();
                }
            } : java.util.Set.class.isAssignableFrom(cls) ? new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.11
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new java.util.LinkedHashSet();
                }
            } : java.util.Queue.class.isAssignableFrom(cls) ? new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.12
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new java.util.ArrayDeque();
                }
            } : new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.13
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new java.util.ArrayList();
                }
            };
        }
        if (java.util.Map.class.isAssignableFrom(cls)) {
            return java.util.concurrent.ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.14
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new java.util.concurrent.ConcurrentSkipListMap();
                }
            } : java.util.concurrent.ConcurrentMap.class.isAssignableFrom(cls) ? new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.15
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new j$.util.concurrent.ConcurrentHashMap();
                }
            } : java.util.SortedMap.class.isAssignableFrom(cls) ? new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.16
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new java.util.TreeMap();
                }
            } : (!(type instanceof java.lang.reflect.ParameterizedType) || java.lang.String.class.isAssignableFrom(com.google.gson.reflect.TypeToken.get(((java.lang.reflect.ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.18
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new com.google.gson.internal.LinkedTreeMap();
                }
            } : new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.17
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) new java.util.LinkedHashMap();
                }
            };
        }
        return null;
    }

    private static <T> com.google.gson.internal.ObjectConstructor<T> newSpecialCollectionConstructor(final java.lang.reflect.Type type, java.lang.Class<? super T> cls) {
        if (java.util.EnumSet.class.isAssignableFrom(cls)) {
            return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.5
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    java.lang.reflect.Type type2 = type;
                    if (!(type2 instanceof java.lang.reflect.ParameterizedType)) {
                        throw new com.google.gson.JsonIOException("Invalid EnumSet type: " + type.toString());
                    }
                    java.lang.reflect.Type type3 = ((java.lang.reflect.ParameterizedType) type2).getActualTypeArguments()[0];
                    if (type3 instanceof java.lang.Class) {
                        return (T) java.util.EnumSet.noneOf((java.lang.Class) type3);
                    }
                    throw new com.google.gson.JsonIOException("Invalid EnumSet type: " + type.toString());
                }
            };
        }
        if (cls == java.util.EnumMap.class) {
            return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.6
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    java.lang.reflect.Type type2 = type;
                    if (!(type2 instanceof java.lang.reflect.ParameterizedType)) {
                        throw new com.google.gson.JsonIOException("Invalid EnumMap type: " + type.toString());
                    }
                    java.lang.reflect.Type type3 = ((java.lang.reflect.ParameterizedType) type2).getActualTypeArguments()[0];
                    if (type3 instanceof java.lang.Class) {
                        return (T) new java.util.EnumMap((java.lang.Class) type3);
                    }
                    throw new com.google.gson.JsonIOException("Invalid EnumMap type: " + type.toString());
                }
            };
        }
        return null;
    }

    private <T> com.google.gson.internal.ObjectConstructor<T> newUnsafeAllocator(final java.lang.Class<? super T> cls) {
        if (this.useJdkUnsafe) {
            return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.19
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    try {
                        return (T) com.google.gson.internal.UnsafeAllocator.INSTANCE.newInstance(cls);
                    } catch (java.lang.Exception e9) {
                        throw new java.lang.RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e9);
                    }
                }
            };
        }
        final java.lang.String str = "Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (cls.getDeclaredConstructors().length == 0) {
            str = str + " Or adjust your R8 configuration to keep the no-args constructor of the class.";
        }
        return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.20
            @Override // com.google.gson.internal.ObjectConstructor
            public T construct() {
                throw new com.google.gson.JsonIOException(str);
            }
        };
    }

    public <T> com.google.gson.internal.ObjectConstructor<T> get(com.google.gson.reflect.TypeToken<T> typeToken) {
        final java.lang.reflect.Type type = typeToken.getType();
        java.lang.Class<? super T> rawType = typeToken.getRawType();
        final com.google.gson.InstanceCreator<?> instanceCreator = this.instanceCreators.get(type);
        if (instanceCreator != null) {
            return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.1
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) instanceCreator.createInstance(type);
                }
            };
        }
        final com.google.gson.InstanceCreator<?> instanceCreator2 = this.instanceCreators.get(rawType);
        if (instanceCreator2 != null) {
            return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.2
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    return (T) instanceCreator2.createInstance(type);
                }
            };
        }
        com.google.gson.internal.ObjectConstructor<T> newSpecialCollectionConstructor = newSpecialCollectionConstructor(type, rawType);
        if (newSpecialCollectionConstructor != null) {
            return newSpecialCollectionConstructor;
        }
        com.google.gson.ReflectionAccessFilter.FilterResult filterResult = com.google.gson.internal.ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters, rawType);
        com.google.gson.internal.ObjectConstructor<T> newDefaultConstructor = newDefaultConstructor(rawType, filterResult);
        if (newDefaultConstructor != null) {
            return newDefaultConstructor;
        }
        com.google.gson.internal.ObjectConstructor<T> newDefaultImplementationConstructor = newDefaultImplementationConstructor(type, rawType);
        if (newDefaultImplementationConstructor != null) {
            return newDefaultImplementationConstructor;
        }
        final java.lang.String checkInstantiable = checkInstantiable(rawType);
        if (checkInstantiable != null) {
            return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.3
                @Override // com.google.gson.internal.ObjectConstructor
                public T construct() {
                    throw new com.google.gson.JsonIOException(checkInstantiable);
                }
            };
        }
        if (filterResult == com.google.gson.ReflectionAccessFilter.FilterResult.ALLOW) {
            return newUnsafeAllocator(rawType);
        }
        final java.lang.String str = "Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.";
        return new com.google.gson.internal.ObjectConstructor<T>() { // from class: com.google.gson.internal.ConstructorConstructor.4
            @Override // com.google.gson.internal.ObjectConstructor
            public T construct() {
                throw new com.google.gson.JsonIOException(str);
            }
        };
    }

    public java.lang.String toString() {
        return this.instanceCreators.toString();
    }
}
