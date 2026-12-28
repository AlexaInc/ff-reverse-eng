package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class JavaType {
    private static final /* synthetic */ com.google.protobuf.JavaType[] $VALUES;
    public static final com.google.protobuf.JavaType BOOLEAN;
    public static final com.google.protobuf.JavaType BYTE_STRING;
    public static final com.google.protobuf.JavaType DOUBLE;
    public static final com.google.protobuf.JavaType ENUM;
    public static final com.google.protobuf.JavaType FLOAT;
    public static final com.google.protobuf.JavaType INT;
    public static final com.google.protobuf.JavaType LONG;
    public static final com.google.protobuf.JavaType MESSAGE;
    public static final com.google.protobuf.JavaType STRING;
    public static final com.google.protobuf.JavaType VOID;
    private final java.lang.Class<?> boxedType;
    private final java.lang.Object defaultDefault;
    private final java.lang.Class<?> type;

    static {
        com.google.protobuf.JavaType javaType = new com.google.protobuf.JavaType("VOID", 0, java.lang.Void.class, java.lang.Void.class, null);
        VOID = javaType;
        java.lang.Class cls = java.lang.Integer.TYPE;
        com.google.protobuf.JavaType javaType2 = new com.google.protobuf.JavaType("INT", 1, cls, java.lang.Integer.class, 0);
        INT = javaType2;
        com.google.protobuf.JavaType javaType3 = new com.google.protobuf.JavaType("LONG", 2, java.lang.Long.TYPE, java.lang.Long.class, 0L);
        LONG = javaType3;
        com.google.protobuf.JavaType javaType4 = new com.google.protobuf.JavaType("FLOAT", 3, java.lang.Float.TYPE, java.lang.Float.class, java.lang.Float.valueOf(0.0f));
        FLOAT = javaType4;
        com.google.protobuf.JavaType javaType5 = new com.google.protobuf.JavaType("DOUBLE", 4, java.lang.Double.TYPE, java.lang.Double.class, java.lang.Double.valueOf(0.0d));
        DOUBLE = javaType5;
        com.google.protobuf.JavaType javaType6 = new com.google.protobuf.JavaType("BOOLEAN", 5, java.lang.Boolean.TYPE, java.lang.Boolean.class, java.lang.Boolean.FALSE);
        BOOLEAN = javaType6;
        com.google.protobuf.JavaType javaType7 = new com.google.protobuf.JavaType("STRING", 6, java.lang.String.class, java.lang.String.class, "");
        STRING = javaType7;
        com.google.protobuf.JavaType javaType8 = new com.google.protobuf.JavaType("BYTE_STRING", 7, com.google.protobuf.ByteString.class, com.google.protobuf.ByteString.class, com.google.protobuf.ByteString.EMPTY);
        BYTE_STRING = javaType8;
        com.google.protobuf.JavaType javaType9 = new com.google.protobuf.JavaType("ENUM", 8, cls, java.lang.Integer.class, null);
        ENUM = javaType9;
        com.google.protobuf.JavaType javaType10 = new com.google.protobuf.JavaType("MESSAGE", 9, java.lang.Object.class, java.lang.Object.class, null);
        MESSAGE = javaType10;
        $VALUES = new com.google.protobuf.JavaType[]{javaType, javaType2, javaType3, javaType4, javaType5, javaType6, javaType7, javaType8, javaType9, javaType10};
    }

    private JavaType(java.lang.String str, int i9, java.lang.Class cls, java.lang.Class cls2, java.lang.Object obj) {
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static com.google.protobuf.JavaType valueOf(java.lang.String str) {
        return (com.google.protobuf.JavaType) java.lang.Enum.valueOf(com.google.protobuf.JavaType.class, str);
    }

    public static com.google.protobuf.JavaType[] values() {
        return (com.google.protobuf.JavaType[]) $VALUES.clone();
    }

    public java.lang.Class<?> getBoxedType() {
        return this.boxedType;
    }

    public java.lang.Object getDefaultDefault() {
        return this.defaultDefault;
    }

    public java.lang.Class<?> getType() {
        return this.type;
    }

    public boolean isValidType(java.lang.Class<?> cls) {
        return this.type.isAssignableFrom(cls);
    }
}
