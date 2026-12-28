package L8;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class C {

    /* renamed from: a, reason: collision with root package name */
    static final java.lang.reflect.Type[] f2117a = new java.lang.reflect.Type[0];

    private static final class a implements java.lang.reflect.GenericArrayType {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.reflect.Type f2118a;

        a(java.lang.reflect.Type type) {
            this.f2118a = type;
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof java.lang.reflect.GenericArrayType) && L8.C.d(this, (java.lang.reflect.GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public java.lang.reflect.Type getGenericComponentType() {
            return this.f2118a;
        }

        public int hashCode() {
            return this.f2118a.hashCode();
        }

        public java.lang.String toString() {
            return L8.C.t(this.f2118a) + "[]";
        }
    }

    static final class b implements java.lang.reflect.ParameterizedType {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.reflect.Type f2119a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.reflect.Type f2120b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.reflect.Type[] f2121c;

        b(java.lang.reflect.Type type, java.lang.reflect.Type type2, java.lang.reflect.Type... typeArr) {
            if (type2 instanceof java.lang.Class) {
                if ((type == null) != (((java.lang.Class) type2).getEnclosingClass() == null)) {
                    throw new java.lang.IllegalArgumentException();
                }
            }
            for (java.lang.reflect.Type type3 : typeArr) {
                j$.util.Objects.requireNonNull(type3, "typeArgument == null");
                L8.C.b(type3);
            }
            this.f2119a = type;
            this.f2120b = type2;
            this.f2121c = (java.lang.reflect.Type[]) typeArr.clone();
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof java.lang.reflect.ParameterizedType) && L8.C.d(this, (java.lang.reflect.ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public java.lang.reflect.Type[] getActualTypeArguments() {
            return (java.lang.reflect.Type[]) this.f2121c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public java.lang.reflect.Type getOwnerType() {
            return this.f2119a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public java.lang.reflect.Type getRawType() {
            return this.f2120b;
        }

        public int hashCode() {
            int hashCode = java.util.Arrays.hashCode(this.f2121c) ^ this.f2120b.hashCode();
            java.lang.reflect.Type type = this.f2119a;
            return hashCode ^ (type != null ? type.hashCode() : 0);
        }

        public java.lang.String toString() {
            java.lang.reflect.Type[] typeArr = this.f2121c;
            if (typeArr.length == 0) {
                return L8.C.t(this.f2120b);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder((typeArr.length + 1) * 30);
            sb.append(L8.C.t(this.f2120b));
            sb.append("<");
            sb.append(L8.C.t(this.f2121c[0]));
            for (int i9 = 1; i9 < this.f2121c.length; i9++) {
                sb.append(", ");
                sb.append(L8.C.t(this.f2121c[i9]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    private static final class c implements java.lang.reflect.WildcardType {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.reflect.Type f2122a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.reflect.Type f2123b;

        c(java.lang.reflect.Type[] typeArr, java.lang.reflect.Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new java.lang.IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new java.lang.IllegalArgumentException();
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                L8.C.b(typeArr[0]);
                this.f2123b = null;
                this.f2122a = typeArr[0];
                return;
            }
            typeArr2[0].getClass();
            L8.C.b(typeArr2[0]);
            if (typeArr[0] != java.lang.Object.class) {
                throw new java.lang.IllegalArgumentException();
            }
            this.f2123b = typeArr2[0];
            this.f2122a = java.lang.Object.class;
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof java.lang.reflect.WildcardType) && L8.C.d(this, (java.lang.reflect.WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public java.lang.reflect.Type[] getLowerBounds() {
            java.lang.reflect.Type type = this.f2123b;
            return type != null ? new java.lang.reflect.Type[]{type} : L8.C.f2117a;
        }

        @Override // java.lang.reflect.WildcardType
        public java.lang.reflect.Type[] getUpperBounds() {
            return new java.lang.reflect.Type[]{this.f2122a};
        }

        public int hashCode() {
            java.lang.reflect.Type type = this.f2123b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f2122a.hashCode() + 31);
        }

        public java.lang.String toString() {
            if (this.f2123b != null) {
                return "? super " + L8.C.t(this.f2123b);
            }
            if (this.f2122a == java.lang.Object.class) {
                return "?";
            }
            return "? extends " + L8.C.t(this.f2122a);
        }
    }

    static Z7.E a(Z7.E e9) {
        o8.C3065e c3065e = new o8.C3065e();
        e9.h().q1(c3065e);
        return Z7.E.g(e9.f(), e9.e(), c3065e);
    }

    static void b(java.lang.reflect.Type type) {
        if ((type instanceof java.lang.Class) && ((java.lang.Class) type).isPrimitive()) {
            throw new java.lang.IllegalArgumentException();
        }
    }

    private static java.lang.Class c(java.lang.reflect.TypeVariable typeVariable) {
        java.lang.reflect.GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof java.lang.Class) {
            return (java.lang.Class) genericDeclaration;
        }
        return null;
    }

    static boolean d(java.lang.reflect.Type type, java.lang.reflect.Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof java.lang.Class) {
            return type.equals(type2);
        }
        if (type instanceof java.lang.reflect.ParameterizedType) {
            if (!(type2 instanceof java.lang.reflect.ParameterizedType)) {
                return false;
            }
            java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) type;
            java.lang.reflect.ParameterizedType parameterizedType2 = (java.lang.reflect.ParameterizedType) type2;
            java.lang.reflect.Type ownerType = parameterizedType.getOwnerType();
            java.lang.reflect.Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && java.util.Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof java.lang.reflect.GenericArrayType) {
            if (type2 instanceof java.lang.reflect.GenericArrayType) {
                return d(((java.lang.reflect.GenericArrayType) type).getGenericComponentType(), ((java.lang.reflect.GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof java.lang.reflect.WildcardType) {
            if (!(type2 instanceof java.lang.reflect.WildcardType)) {
                return false;
            }
            java.lang.reflect.WildcardType wildcardType = (java.lang.reflect.WildcardType) type;
            java.lang.reflect.WildcardType wildcardType2 = (java.lang.reflect.WildcardType) type2;
            return java.util.Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && java.util.Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof java.lang.reflect.TypeVariable) || !(type2 instanceof java.lang.reflect.TypeVariable)) {
            return false;
        }
        java.lang.reflect.TypeVariable typeVariable = (java.lang.reflect.TypeVariable) type;
        java.lang.reflect.TypeVariable typeVariable2 = (java.lang.reflect.TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    static java.lang.reflect.Type e(java.lang.reflect.Type type, java.lang.Class cls, java.lang.Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            java.lang.Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i9 = 0; i9 < length; i9++) {
                java.lang.Class<?> cls3 = interfaces[i9];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i9];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return e(cls.getGenericInterfaces()[i9], interfaces[i9], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != java.lang.Object.class) {
                java.lang.Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    static java.lang.reflect.Type f(int i9, java.lang.reflect.ParameterizedType parameterizedType) {
        java.lang.reflect.Type type = parameterizedType.getActualTypeArguments()[i9];
        return type instanceof java.lang.reflect.WildcardType ? ((java.lang.reflect.WildcardType) type).getLowerBounds()[0] : type;
    }

    static java.lang.reflect.Type g(int i9, java.lang.reflect.ParameterizedType parameterizedType) {
        java.lang.reflect.Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i9 >= 0 && i9 < actualTypeArguments.length) {
            java.lang.reflect.Type type = actualTypeArguments[i9];
            return type instanceof java.lang.reflect.WildcardType ? ((java.lang.reflect.WildcardType) type).getUpperBounds()[0] : type;
        }
        throw new java.lang.IllegalArgumentException("Index " + i9 + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    static java.lang.Class h(java.lang.reflect.Type type) {
        j$.util.Objects.requireNonNull(type, "type == null");
        if (type instanceof java.lang.Class) {
            return (java.lang.Class) type;
        }
        if (type instanceof java.lang.reflect.ParameterizedType) {
            java.lang.reflect.Type rawType = ((java.lang.reflect.ParameterizedType) type).getRawType();
            if (rawType instanceof java.lang.Class) {
                return (java.lang.Class) rawType;
            }
            throw new java.lang.IllegalArgumentException();
        }
        if (type instanceof java.lang.reflect.GenericArrayType) {
            return java.lang.reflect.Array.newInstance((java.lang.Class<?>) h(((java.lang.reflect.GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof java.lang.reflect.TypeVariable) {
            return java.lang.Object.class;
        }
        if (type instanceof java.lang.reflect.WildcardType) {
            return h(((java.lang.reflect.WildcardType) type).getUpperBounds()[0]);
        }
        throw new java.lang.IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    static java.lang.reflect.Type i(java.lang.reflect.Type type, java.lang.Class cls, java.lang.Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return q(type, cls, e(type, cls, cls2));
        }
        throw new java.lang.IllegalArgumentException();
    }

    static boolean j(java.lang.reflect.Type type) {
        if (type instanceof java.lang.Class) {
            return false;
        }
        if (type instanceof java.lang.reflect.ParameterizedType) {
            for (java.lang.reflect.Type type2 : ((java.lang.reflect.ParameterizedType) type).getActualTypeArguments()) {
                if (j(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof java.lang.reflect.GenericArrayType) {
            return j(((java.lang.reflect.GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof java.lang.reflect.TypeVariable) || (type instanceof java.lang.reflect.WildcardType)) {
            return true;
        }
        throw new java.lang.IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    private static int k(java.lang.Object[] objArr, java.lang.Object obj) {
        for (int i9 = 0; i9 < objArr.length; i9++) {
            if (obj.equals(objArr[i9])) {
                return i9;
            }
        }
        throw new java.util.NoSuchElementException();
    }

    static boolean l(java.lang.annotation.Annotation[] annotationArr, java.lang.Class cls) {
        for (java.lang.annotation.Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    static java.lang.RuntimeException m(java.lang.reflect.Method method, java.lang.String str, java.lang.Object... objArr) {
        return n(method, null, str, objArr);
    }

    static java.lang.RuntimeException n(java.lang.reflect.Method method, java.lang.Throwable th, java.lang.String str, java.lang.Object... objArr) {
        return new java.lang.IllegalArgumentException(java.lang.String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), th);
    }

    static java.lang.RuntimeException o(java.lang.reflect.Method method, int i9, java.lang.String str, java.lang.Object... objArr) {
        return m(method, str + " (parameter #" + (i9 + 1) + ")", objArr);
    }

    static java.lang.RuntimeException p(java.lang.reflect.Method method, java.lang.Throwable th, int i9, java.lang.String str, java.lang.Object... objArr) {
        return n(method, th, str + " (parameter #" + (i9 + 1) + ")", objArr);
    }

    static java.lang.reflect.Type q(java.lang.reflect.Type type, java.lang.Class cls, java.lang.reflect.Type type2) {
        java.lang.reflect.Type type3 = type2;
        while (type3 instanceof java.lang.reflect.TypeVariable) {
            java.lang.reflect.TypeVariable typeVariable = (java.lang.reflect.TypeVariable) type3;
            java.lang.reflect.Type r9 = r(type, cls, typeVariable);
            if (r9 == typeVariable) {
                return r9;
            }
            type3 = r9;
        }
        if (type3 instanceof java.lang.Class) {
            java.lang.Class cls2 = (java.lang.Class) type3;
            if (cls2.isArray()) {
                java.lang.Class<?> componentType = cls2.getComponentType();
                java.lang.reflect.Type q9 = q(type, cls, componentType);
                return componentType == q9 ? cls2 : new L8.C.a(q9);
            }
        }
        if (type3 instanceof java.lang.reflect.GenericArrayType) {
            java.lang.reflect.GenericArrayType genericArrayType = (java.lang.reflect.GenericArrayType) type3;
            java.lang.reflect.Type genericComponentType = genericArrayType.getGenericComponentType();
            java.lang.reflect.Type q10 = q(type, cls, genericComponentType);
            return genericComponentType == q10 ? genericArrayType : new L8.C.a(q10);
        }
        if (type3 instanceof java.lang.reflect.ParameterizedType) {
            java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) type3;
            java.lang.reflect.Type ownerType = parameterizedType.getOwnerType();
            java.lang.reflect.Type q11 = q(type, cls, ownerType);
            boolean z9 = q11 != ownerType;
            java.lang.reflect.Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i9 = 0; i9 < length; i9++) {
                java.lang.reflect.Type q12 = q(type, cls, actualTypeArguments[i9]);
                if (q12 != actualTypeArguments[i9]) {
                    if (!z9) {
                        actualTypeArguments = (java.lang.reflect.Type[]) actualTypeArguments.clone();
                        z9 = true;
                    }
                    actualTypeArguments[i9] = q12;
                }
            }
            return z9 ? new L8.C.b(q11, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z10 = type3 instanceof java.lang.reflect.WildcardType;
        java.lang.reflect.Type type4 = type3;
        if (z10) {
            java.lang.reflect.WildcardType wildcardType = (java.lang.reflect.WildcardType) type3;
            java.lang.reflect.Type[] lowerBounds = wildcardType.getLowerBounds();
            java.lang.reflect.Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                java.lang.reflect.Type q13 = q(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (q13 != lowerBounds[0]) {
                    return new L8.C.c(new java.lang.reflect.Type[]{java.lang.Object.class}, new java.lang.reflect.Type[]{q13});
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    java.lang.reflect.Type q14 = q(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (q14 != upperBounds[0]) {
                        return new L8.C.c(new java.lang.reflect.Type[]{q14}, f2117a);
                    }
                }
            }
        }
        return type4;
    }

    private static java.lang.reflect.Type r(java.lang.reflect.Type type, java.lang.Class cls, java.lang.reflect.TypeVariable typeVariable) {
        java.lang.Class c9 = c(typeVariable);
        if (c9 != null) {
            java.lang.reflect.Type e9 = e(type, cls, c9);
            if (e9 instanceof java.lang.reflect.ParameterizedType) {
                return ((java.lang.reflect.ParameterizedType) e9).getActualTypeArguments()[k(c9.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    static void s(java.lang.Throwable th) {
        if (th instanceof java.lang.VirtualMachineError) {
            throw ((java.lang.VirtualMachineError) th);
        }
        if (th instanceof java.lang.ThreadDeath) {
            throw ((java.lang.ThreadDeath) th);
        }
        if (th instanceof java.lang.LinkageError) {
            throw ((java.lang.LinkageError) th);
        }
    }

    static java.lang.String t(java.lang.reflect.Type type) {
        return type instanceof java.lang.Class ? ((java.lang.Class) type).getName() : type.toString();
    }
}
