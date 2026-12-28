package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class UninitializedMessageException extends java.lang.RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    private final java.util.List<java.lang.String> missingFields;

    public UninitializedMessageException(com.google.protobuf.MessageLite messageLite) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.missingFields = null;
    }

    private static java.lang.String buildDescription(java.util.List<java.lang.String> list) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Message missing required fields: ");
        boolean z9 = true;
        for (java.lang.String str : list) {
            if (z9) {
                z9 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public com.google.protobuf.InvalidProtocolBufferException asInvalidProtocolBufferException() {
        return new com.google.protobuf.InvalidProtocolBufferException(getMessage());
    }

    public java.util.List<java.lang.String> getMissingFields() {
        return j$.util.DesugarCollections.unmodifiableList(this.missingFields);
    }

    public UninitializedMessageException(java.util.List<java.lang.String> list) {
        super(buildDescription(list));
        this.missingFields = list;
    }
}
