package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class FieldAttributes {
    private final java.lang.reflect.Field field;

    public FieldAttributes(java.lang.reflect.Field field) {
        j$.util.Objects.requireNonNull(field);
        this.field = field;
    }

    public <T extends java.lang.annotation.Annotation> T getAnnotation(java.lang.Class<T> cls) {
        return (T) this.field.getAnnotation(cls);
    }

    public java.util.Collection<java.lang.annotation.Annotation> getAnnotations() {
        return java.util.Arrays.asList(this.field.getAnnotations());
    }

    public java.lang.Class<?> getDeclaredClass() {
        return this.field.getType();
    }

    public java.lang.reflect.Type getDeclaredType() {
        return this.field.getGenericType();
    }

    public java.lang.Class<?> getDeclaringClass() {
        return this.field.getDeclaringClass();
    }

    public java.lang.String getName() {
        return this.field.getName();
    }

    public boolean hasModifier(int i9) {
        return (i9 & this.field.getModifiers()) != 0;
    }

    public java.lang.String toString() {
        return this.field.toString();
    }
}
