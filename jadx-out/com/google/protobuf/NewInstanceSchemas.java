package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
final class NewInstanceSchemas {
    private static final com.google.protobuf.NewInstanceSchema FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final com.google.protobuf.NewInstanceSchema LITE_SCHEMA = new com.google.protobuf.NewInstanceSchemaLite();

    NewInstanceSchemas() {
    }

    static com.google.protobuf.NewInstanceSchema full() {
        return FULL_SCHEMA;
    }

    static com.google.protobuf.NewInstanceSchema lite() {
        return LITE_SCHEMA;
    }

    private static com.google.protobuf.NewInstanceSchema loadSchemaForFullRuntime() {
        try {
            return (com.google.protobuf.NewInstanceSchema) java.lang.Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
