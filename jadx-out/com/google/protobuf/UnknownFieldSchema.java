package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class UnknownFieldSchema<T, B> {
    UnknownFieldSchema() {
    }

    abstract void addFixed32(B b9, int i9, int i10);

    abstract void addFixed64(B b9, int i9, long j9);

    abstract void addGroup(B b9, int i9, T t9);

    abstract void addLengthDelimited(B b9, int i9, com.google.protobuf.ByteString byteString);

    abstract void addVarint(B b9, int i9, long j9);

    abstract B getBuilderFromMessage(java.lang.Object obj);

    abstract T getFromMessage(java.lang.Object obj);

    abstract int getSerializedSize(T t9);

    abstract int getSerializedSizeAsMessageSet(T t9);

    abstract void makeImmutable(java.lang.Object obj);

    abstract T merge(T t9, T t10);

    final void mergeFrom(B b9, com.google.protobuf.Reader reader) throws java.io.IOException {
        while (reader.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(b9, reader)) {
        }
    }

    final boolean mergeOneFieldFrom(B b9, com.google.protobuf.Reader reader) throws java.io.IOException {
        int tag = reader.getTag();
        int tagFieldNumber = com.google.protobuf.WireFormat.getTagFieldNumber(tag);
        int tagWireType = com.google.protobuf.WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            addVarint(b9, tagFieldNumber, reader.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            addFixed64(b9, tagFieldNumber, reader.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            addLengthDelimited(b9, tagFieldNumber, reader.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw com.google.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            addFixed32(b9, tagFieldNumber, reader.readFixed32());
            return true;
        }
        B newBuilder = newBuilder();
        int makeTag = com.google.protobuf.WireFormat.makeTag(tagFieldNumber, 4);
        mergeFrom(newBuilder, reader);
        if (makeTag != reader.getTag()) {
            throw com.google.protobuf.InvalidProtocolBufferException.invalidEndTag();
        }
        addGroup(b9, tagFieldNumber, toImmutable(newBuilder));
        return true;
    }

    abstract B newBuilder();

    abstract void setBuilderToMessage(java.lang.Object obj, B b9);

    abstract void setToMessage(java.lang.Object obj, T t9);

    abstract boolean shouldDiscardUnknownFields(com.google.protobuf.Reader reader);

    abstract T toImmutable(B b9);

    abstract void writeAsMessageSetTo(T t9, com.google.protobuf.Writer writer) throws java.io.IOException;

    abstract void writeTo(T t9, com.google.protobuf.Writer writer) throws java.io.IOException;
}
