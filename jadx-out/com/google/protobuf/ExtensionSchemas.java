package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
final class ExtensionSchemas {
    private static final com.google.protobuf.ExtensionSchema<?> LITE_SCHEMA = new com.google.protobuf.ExtensionSchemaLite();
    private static final com.google.protobuf.ExtensionSchema<?> FULL_SCHEMA = loadSchemaForFullRuntime();

    ExtensionSchemas() {
    }

    static com.google.protobuf.ExtensionSchema<?> full() {
        com.google.protobuf.ExtensionSchema<?> extensionSchema = FULL_SCHEMA;
        if (extensionSchema != null) {
            return extensionSchema;
        }
        throw new java.lang.IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static com.google.protobuf.ExtensionSchema<?> lite() {
        return LITE_SCHEMA;
    }

    private static com.google.protobuf.ExtensionSchema<?> loadSchemaForFullRuntime() {
        try {
            return (com.google.protobuf.ExtensionSchema) java.lang.Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
