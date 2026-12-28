package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class FieldType {
    private static final /* synthetic */ com.google.protobuf.FieldType[] $VALUES;
    public static final com.google.protobuf.FieldType BOOL;
    public static final com.google.protobuf.FieldType BOOL_LIST;
    public static final com.google.protobuf.FieldType BOOL_LIST_PACKED;
    public static final com.google.protobuf.FieldType BYTES;
    public static final com.google.protobuf.FieldType BYTES_LIST;
    public static final com.google.protobuf.FieldType DOUBLE;
    public static final com.google.protobuf.FieldType DOUBLE_LIST;
    public static final com.google.protobuf.FieldType DOUBLE_LIST_PACKED;
    private static final java.lang.reflect.Type[] EMPTY_TYPES;
    public static final com.google.protobuf.FieldType ENUM;
    public static final com.google.protobuf.FieldType ENUM_LIST;
    public static final com.google.protobuf.FieldType ENUM_LIST_PACKED;
    public static final com.google.protobuf.FieldType FIXED32;
    public static final com.google.protobuf.FieldType FIXED32_LIST;
    public static final com.google.protobuf.FieldType FIXED32_LIST_PACKED;
    public static final com.google.protobuf.FieldType FIXED64;
    public static final com.google.protobuf.FieldType FIXED64_LIST;
    public static final com.google.protobuf.FieldType FIXED64_LIST_PACKED;
    public static final com.google.protobuf.FieldType FLOAT;
    public static final com.google.protobuf.FieldType FLOAT_LIST;
    public static final com.google.protobuf.FieldType FLOAT_LIST_PACKED;
    public static final com.google.protobuf.FieldType GROUP;
    public static final com.google.protobuf.FieldType GROUP_LIST;
    public static final com.google.protobuf.FieldType INT32;
    public static final com.google.protobuf.FieldType INT32_LIST;
    public static final com.google.protobuf.FieldType INT32_LIST_PACKED;
    public static final com.google.protobuf.FieldType INT64;
    public static final com.google.protobuf.FieldType INT64_LIST;
    public static final com.google.protobuf.FieldType INT64_LIST_PACKED;
    public static final com.google.protobuf.FieldType MAP;
    public static final com.google.protobuf.FieldType MESSAGE;
    public static final com.google.protobuf.FieldType MESSAGE_LIST;
    public static final com.google.protobuf.FieldType SFIXED32;
    public static final com.google.protobuf.FieldType SFIXED32_LIST;
    public static final com.google.protobuf.FieldType SFIXED32_LIST_PACKED;
    public static final com.google.protobuf.FieldType SFIXED64;
    public static final com.google.protobuf.FieldType SFIXED64_LIST;
    public static final com.google.protobuf.FieldType SFIXED64_LIST_PACKED;
    public static final com.google.protobuf.FieldType SINT32;
    public static final com.google.protobuf.FieldType SINT32_LIST;
    public static final com.google.protobuf.FieldType SINT32_LIST_PACKED;
    public static final com.google.protobuf.FieldType SINT64;
    public static final com.google.protobuf.FieldType SINT64_LIST;
    public static final com.google.protobuf.FieldType SINT64_LIST_PACKED;
    public static final com.google.protobuf.FieldType STRING;
    public static final com.google.protobuf.FieldType STRING_LIST;
    public static final com.google.protobuf.FieldType UINT32;
    public static final com.google.protobuf.FieldType UINT32_LIST;
    public static final com.google.protobuf.FieldType UINT32_LIST_PACKED;
    public static final com.google.protobuf.FieldType UINT64;
    public static final com.google.protobuf.FieldType UINT64_LIST;
    public static final com.google.protobuf.FieldType UINT64_LIST_PACKED;
    private static final com.google.protobuf.FieldType[] VALUES;
    private final com.google.protobuf.FieldType.Collection collection;
    private final java.lang.Class<?> elementType;
    private final int id;
    private final com.google.protobuf.JavaType javaType;
    private final boolean primitiveScalar;

    /* renamed from: com.google.protobuf.FieldType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$FieldType$Collection;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$JavaType;

        static {
            int[] iArr = new int[com.google.protobuf.JavaType.values().length];
            $SwitchMap$com$google$protobuf$JavaType = iArr;
            try {
                iArr[com.google.protobuf.JavaType.BYTE_STRING.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.MESSAGE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.protobuf.JavaType.STRING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[com.google.protobuf.FieldType.Collection.values().length];
            $SwitchMap$com$google$protobuf$FieldType$Collection = iArr2;
            try {
                iArr2[com.google.protobuf.FieldType.Collection.MAP.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType$Collection[com.google.protobuf.FieldType.Collection.VECTOR.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType$Collection[com.google.protobuf.FieldType.Collection.SCALAR.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
        }
    }

    enum Collection {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        Collection(boolean z9) {
            this.isList = z9;
        }

        public boolean isList() {
            return this.isList;
        }
    }

    static {
        com.google.protobuf.FieldType.Collection collection = com.google.protobuf.FieldType.Collection.SCALAR;
        com.google.protobuf.JavaType javaType = com.google.protobuf.JavaType.DOUBLE;
        com.google.protobuf.FieldType fieldType = new com.google.protobuf.FieldType("DOUBLE", 0, 0, collection, javaType);
        DOUBLE = fieldType;
        com.google.protobuf.JavaType javaType2 = com.google.protobuf.JavaType.FLOAT;
        com.google.protobuf.FieldType fieldType2 = new com.google.protobuf.FieldType("FLOAT", 1, 1, collection, javaType2);
        FLOAT = fieldType2;
        com.google.protobuf.JavaType javaType3 = com.google.protobuf.JavaType.LONG;
        com.google.protobuf.FieldType fieldType3 = new com.google.protobuf.FieldType("INT64", 2, 2, collection, javaType3);
        INT64 = fieldType3;
        com.google.protobuf.FieldType fieldType4 = new com.google.protobuf.FieldType("UINT64", 3, 3, collection, javaType3);
        UINT64 = fieldType4;
        com.google.protobuf.JavaType javaType4 = com.google.protobuf.JavaType.INT;
        com.google.protobuf.FieldType fieldType5 = new com.google.protobuf.FieldType("INT32", 4, 4, collection, javaType4);
        INT32 = fieldType5;
        com.google.protobuf.FieldType fieldType6 = new com.google.protobuf.FieldType("FIXED64", 5, 5, collection, javaType3);
        FIXED64 = fieldType6;
        com.google.protobuf.FieldType fieldType7 = new com.google.protobuf.FieldType("FIXED32", 6, 6, collection, javaType4);
        FIXED32 = fieldType7;
        com.google.protobuf.JavaType javaType5 = com.google.protobuf.JavaType.BOOLEAN;
        com.google.protobuf.FieldType fieldType8 = new com.google.protobuf.FieldType("BOOL", 7, 7, collection, javaType5);
        BOOL = fieldType8;
        com.google.protobuf.JavaType javaType6 = com.google.protobuf.JavaType.STRING;
        com.google.protobuf.FieldType fieldType9 = new com.google.protobuf.FieldType("STRING", 8, 8, collection, javaType6);
        STRING = fieldType9;
        com.google.protobuf.JavaType javaType7 = com.google.protobuf.JavaType.MESSAGE;
        com.google.protobuf.FieldType fieldType10 = new com.google.protobuf.FieldType("MESSAGE", 9, 9, collection, javaType7);
        MESSAGE = fieldType10;
        com.google.protobuf.JavaType javaType8 = com.google.protobuf.JavaType.BYTE_STRING;
        com.google.protobuf.FieldType fieldType11 = new com.google.protobuf.FieldType("BYTES", 10, 10, collection, javaType8);
        BYTES = fieldType11;
        com.google.protobuf.FieldType fieldType12 = new com.google.protobuf.FieldType("UINT32", 11, 11, collection, javaType4);
        UINT32 = fieldType12;
        com.google.protobuf.JavaType javaType9 = com.google.protobuf.JavaType.ENUM;
        com.google.protobuf.FieldType fieldType13 = new com.google.protobuf.FieldType("ENUM", 12, 12, collection, javaType9);
        ENUM = fieldType13;
        com.google.protobuf.FieldType fieldType14 = new com.google.protobuf.FieldType("SFIXED32", 13, 13, collection, javaType4);
        SFIXED32 = fieldType14;
        com.google.protobuf.FieldType fieldType15 = new com.google.protobuf.FieldType("SFIXED64", 14, 14, collection, javaType3);
        SFIXED64 = fieldType15;
        com.google.protobuf.FieldType fieldType16 = new com.google.protobuf.FieldType("SINT32", 15, 15, collection, javaType4);
        SINT32 = fieldType16;
        com.google.protobuf.FieldType fieldType17 = new com.google.protobuf.FieldType("SINT64", 16, 16, collection, javaType3);
        SINT64 = fieldType17;
        com.google.protobuf.FieldType fieldType18 = new com.google.protobuf.FieldType("GROUP", 17, 17, collection, javaType7);
        GROUP = fieldType18;
        com.google.protobuf.FieldType.Collection collection2 = com.google.protobuf.FieldType.Collection.VECTOR;
        com.google.protobuf.FieldType fieldType19 = new com.google.protobuf.FieldType("DOUBLE_LIST", 18, 18, collection2, javaType);
        DOUBLE_LIST = fieldType19;
        com.google.protobuf.FieldType fieldType20 = new com.google.protobuf.FieldType("FLOAT_LIST", 19, 19, collection2, javaType2);
        FLOAT_LIST = fieldType20;
        com.google.protobuf.FieldType fieldType21 = new com.google.protobuf.FieldType("INT64_LIST", 20, 20, collection2, javaType3);
        INT64_LIST = fieldType21;
        com.google.protobuf.FieldType fieldType22 = new com.google.protobuf.FieldType("UINT64_LIST", 21, 21, collection2, javaType3);
        UINT64_LIST = fieldType22;
        com.google.protobuf.FieldType fieldType23 = new com.google.protobuf.FieldType("INT32_LIST", 22, 22, collection2, javaType4);
        INT32_LIST = fieldType23;
        com.google.protobuf.FieldType fieldType24 = new com.google.protobuf.FieldType("FIXED64_LIST", 23, 23, collection2, javaType3);
        FIXED64_LIST = fieldType24;
        com.google.protobuf.FieldType fieldType25 = new com.google.protobuf.FieldType("FIXED32_LIST", 24, 24, collection2, javaType4);
        FIXED32_LIST = fieldType25;
        com.google.protobuf.FieldType fieldType26 = new com.google.protobuf.FieldType("BOOL_LIST", 25, 25, collection2, javaType5);
        BOOL_LIST = fieldType26;
        com.google.protobuf.FieldType fieldType27 = new com.google.protobuf.FieldType("STRING_LIST", 26, 26, collection2, javaType6);
        STRING_LIST = fieldType27;
        com.google.protobuf.FieldType fieldType28 = new com.google.protobuf.FieldType("MESSAGE_LIST", 27, 27, collection2, javaType7);
        MESSAGE_LIST = fieldType28;
        com.google.protobuf.FieldType fieldType29 = new com.google.protobuf.FieldType("BYTES_LIST", 28, 28, collection2, javaType8);
        BYTES_LIST = fieldType29;
        com.google.protobuf.FieldType fieldType30 = new com.google.protobuf.FieldType("UINT32_LIST", 29, 29, collection2, javaType4);
        UINT32_LIST = fieldType30;
        com.google.protobuf.FieldType fieldType31 = new com.google.protobuf.FieldType("ENUM_LIST", 30, 30, collection2, javaType9);
        ENUM_LIST = fieldType31;
        com.google.protobuf.FieldType fieldType32 = new com.google.protobuf.FieldType("SFIXED32_LIST", 31, 31, collection2, javaType4);
        SFIXED32_LIST = fieldType32;
        com.google.protobuf.FieldType fieldType33 = new com.google.protobuf.FieldType("SFIXED64_LIST", 32, 32, collection2, javaType3);
        SFIXED64_LIST = fieldType33;
        com.google.protobuf.FieldType fieldType34 = new com.google.protobuf.FieldType("SINT32_LIST", 33, 33, collection2, javaType4);
        SINT32_LIST = fieldType34;
        com.google.protobuf.FieldType fieldType35 = new com.google.protobuf.FieldType("SINT64_LIST", 34, 34, collection2, javaType3);
        SINT64_LIST = fieldType35;
        com.google.protobuf.FieldType.Collection collection3 = com.google.protobuf.FieldType.Collection.PACKED_VECTOR;
        com.google.protobuf.FieldType fieldType36 = new com.google.protobuf.FieldType("DOUBLE_LIST_PACKED", 35, 35, collection3, javaType);
        DOUBLE_LIST_PACKED = fieldType36;
        com.google.protobuf.FieldType fieldType37 = new com.google.protobuf.FieldType("FLOAT_LIST_PACKED", 36, 36, collection3, javaType2);
        FLOAT_LIST_PACKED = fieldType37;
        com.google.protobuf.FieldType fieldType38 = new com.google.protobuf.FieldType("INT64_LIST_PACKED", 37, 37, collection3, javaType3);
        INT64_LIST_PACKED = fieldType38;
        com.google.protobuf.FieldType fieldType39 = new com.google.protobuf.FieldType("UINT64_LIST_PACKED", 38, 38, collection3, javaType3);
        UINT64_LIST_PACKED = fieldType39;
        com.google.protobuf.FieldType fieldType40 = new com.google.protobuf.FieldType("INT32_LIST_PACKED", 39, 39, collection3, javaType4);
        INT32_LIST_PACKED = fieldType40;
        com.google.protobuf.FieldType fieldType41 = new com.google.protobuf.FieldType("FIXED64_LIST_PACKED", 40, 40, collection3, javaType3);
        FIXED64_LIST_PACKED = fieldType41;
        com.google.protobuf.FieldType fieldType42 = new com.google.protobuf.FieldType("FIXED32_LIST_PACKED", 41, 41, collection3, javaType4);
        FIXED32_LIST_PACKED = fieldType42;
        com.google.protobuf.FieldType fieldType43 = new com.google.protobuf.FieldType("BOOL_LIST_PACKED", 42, 42, collection3, javaType5);
        BOOL_LIST_PACKED = fieldType43;
        com.google.protobuf.FieldType fieldType44 = new com.google.protobuf.FieldType("UINT32_LIST_PACKED", 43, 43, collection3, javaType4);
        UINT32_LIST_PACKED = fieldType44;
        com.google.protobuf.FieldType fieldType45 = new com.google.protobuf.FieldType("ENUM_LIST_PACKED", 44, 44, collection3, javaType9);
        ENUM_LIST_PACKED = fieldType45;
        com.google.protobuf.FieldType fieldType46 = new com.google.protobuf.FieldType("SFIXED32_LIST_PACKED", 45, 45, collection3, javaType4);
        SFIXED32_LIST_PACKED = fieldType46;
        com.google.protobuf.FieldType fieldType47 = new com.google.protobuf.FieldType("SFIXED64_LIST_PACKED", 46, 46, collection3, javaType3);
        SFIXED64_LIST_PACKED = fieldType47;
        com.google.protobuf.FieldType fieldType48 = new com.google.protobuf.FieldType("SINT32_LIST_PACKED", 47, 47, collection3, javaType4);
        SINT32_LIST_PACKED = fieldType48;
        com.google.protobuf.FieldType fieldType49 = new com.google.protobuf.FieldType("SINT64_LIST_PACKED", 48, 48, collection3, javaType3);
        SINT64_LIST_PACKED = fieldType49;
        com.google.protobuf.FieldType fieldType50 = new com.google.protobuf.FieldType("GROUP_LIST", 49, 49, collection2, javaType7);
        GROUP_LIST = fieldType50;
        com.google.protobuf.FieldType fieldType51 = new com.google.protobuf.FieldType("MAP", 50, 50, com.google.protobuf.FieldType.Collection.MAP, com.google.protobuf.JavaType.VOID);
        MAP = fieldType51;
        $VALUES = new com.google.protobuf.FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18, fieldType19, fieldType20, fieldType21, fieldType22, fieldType23, fieldType24, fieldType25, fieldType26, fieldType27, fieldType28, fieldType29, fieldType30, fieldType31, fieldType32, fieldType33, fieldType34, fieldType35, fieldType36, fieldType37, fieldType38, fieldType39, fieldType40, fieldType41, fieldType42, fieldType43, fieldType44, fieldType45, fieldType46, fieldType47, fieldType48, fieldType49, fieldType50, fieldType51};
        EMPTY_TYPES = new java.lang.reflect.Type[0];
        com.google.protobuf.FieldType[] values = values();
        VALUES = new com.google.protobuf.FieldType[values.length];
        for (com.google.protobuf.FieldType fieldType52 : values) {
            VALUES[fieldType52.id] = fieldType52;
        }
    }

    private FieldType(java.lang.String str, int i9, int i10, com.google.protobuf.FieldType.Collection collection, com.google.protobuf.JavaType javaType) {
        int i11;
        this.id = i10;
        this.collection = collection;
        this.javaType = javaType;
        int i12 = com.google.protobuf.FieldType.AnonymousClass1.$SwitchMap$com$google$protobuf$FieldType$Collection[collection.ordinal()];
        if (i12 == 1) {
            this.elementType = javaType.getBoxedType();
        } else if (i12 != 2) {
            this.elementType = null;
        } else {
            this.elementType = javaType.getBoxedType();
        }
        this.primitiveScalar = (collection != com.google.protobuf.FieldType.Collection.SCALAR || (i11 = com.google.protobuf.FieldType.AnonymousClass1.$SwitchMap$com$google$protobuf$JavaType[javaType.ordinal()]) == 1 || i11 == 2 || i11 == 3) ? false : true;
    }

    public static com.google.protobuf.FieldType forId(int i9) {
        if (i9 < 0) {
            return null;
        }
        com.google.protobuf.FieldType[] fieldTypeArr = VALUES;
        if (i9 >= fieldTypeArr.length) {
            return null;
        }
        return fieldTypeArr[i9];
    }

    private static java.lang.reflect.Type getGenericSuperList(java.lang.Class<?> cls) {
        for (java.lang.reflect.Type type : cls.getGenericInterfaces()) {
            if ((type instanceof java.lang.reflect.ParameterizedType) && java.util.List.class.isAssignableFrom((java.lang.Class) ((java.lang.reflect.ParameterizedType) type).getRawType())) {
                return type;
            }
        }
        java.lang.reflect.Type genericSuperclass = cls.getGenericSuperclass();
        if ((genericSuperclass instanceof java.lang.reflect.ParameterizedType) && java.util.List.class.isAssignableFrom((java.lang.Class) ((java.lang.reflect.ParameterizedType) genericSuperclass).getRawType())) {
            return genericSuperclass;
        }
        return null;
    }

    private static java.lang.reflect.Type getListParameter(java.lang.Class<?> cls, java.lang.reflect.Type[] typeArr) {
        while (true) {
            int i9 = 0;
            if (cls == java.util.List.class) {
                if (typeArr.length == 1) {
                    return typeArr[0];
                }
                throw new java.lang.RuntimeException("Unable to identify parameter type for List<T>");
            }
            java.lang.reflect.Type genericSuperList = getGenericSuperList(cls);
            if (!(genericSuperList instanceof java.lang.reflect.ParameterizedType)) {
                typeArr = EMPTY_TYPES;
                java.lang.Class<?>[] interfaces = cls.getInterfaces();
                int length = interfaces.length;
                while (true) {
                    if (i9 >= length) {
                        cls = cls.getSuperclass();
                        break;
                    }
                    java.lang.Class<?> cls2 = interfaces[i9];
                    if (java.util.List.class.isAssignableFrom(cls2)) {
                        cls = cls2;
                        break;
                    }
                    i9++;
                }
            } else {
                java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) genericSuperList;
                java.lang.reflect.Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
                    java.lang.reflect.Type type = actualTypeArguments[i10];
                    if (type instanceof java.lang.reflect.TypeVariable) {
                        java.lang.reflect.TypeVariable<java.lang.Class<?>>[] typeParameters = cls.getTypeParameters();
                        if (typeArr.length != typeParameters.length) {
                            throw new java.lang.RuntimeException("Type array mismatch");
                        }
                        for (int i11 = 0; i11 < typeParameters.length; i11++) {
                            if (type == typeParameters[i11]) {
                                actualTypeArguments[i10] = typeArr[i11];
                            }
                        }
                        throw new java.lang.RuntimeException("Unable to find replacement for " + type);
                    }
                }
                cls = (java.lang.Class) parameterizedType.getRawType();
                typeArr = actualTypeArguments;
            }
        }
    }

    private boolean isValidForList(java.lang.reflect.Field field) {
        java.lang.Class<?> type = field.getType();
        if (!this.javaType.getType().isAssignableFrom(type)) {
            return false;
        }
        java.lang.reflect.Type[] typeArr = EMPTY_TYPES;
        if (field.getGenericType() instanceof java.lang.reflect.ParameterizedType) {
            typeArr = ((java.lang.reflect.ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        java.lang.reflect.Type listParameter = getListParameter(type, typeArr);
        if (listParameter instanceof java.lang.Class) {
            return this.elementType.isAssignableFrom((java.lang.Class) listParameter);
        }
        return true;
    }

    public static com.google.protobuf.FieldType valueOf(java.lang.String str) {
        return (com.google.protobuf.FieldType) java.lang.Enum.valueOf(com.google.protobuf.FieldType.class, str);
    }

    public static com.google.protobuf.FieldType[] values() {
        return (com.google.protobuf.FieldType[]) $VALUES.clone();
    }

    public com.google.protobuf.JavaType getJavaType() {
        return this.javaType;
    }

    public int id() {
        return this.id;
    }

    public boolean isList() {
        return this.collection.isList();
    }

    public boolean isMap() {
        return this.collection == com.google.protobuf.FieldType.Collection.MAP;
    }

    public boolean isPacked() {
        return com.google.protobuf.FieldType.Collection.PACKED_VECTOR.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        return this.collection == com.google.protobuf.FieldType.Collection.SCALAR;
    }

    public boolean isValidForField(java.lang.reflect.Field field) {
        return com.google.protobuf.FieldType.Collection.VECTOR.equals(this.collection) ? isValidForList(field) : this.javaType.getType().isAssignableFrom(field.getType());
    }
}
