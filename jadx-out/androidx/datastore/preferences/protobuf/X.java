package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
interface X {
    void a(java.lang.Object obj, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m);

    void b(java.util.Map map, androidx.datastore.preferences.protobuf.C.a aVar, androidx.datastore.preferences.protobuf.C0822m c0822m);

    void c(java.lang.Object obj, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m);

    void d(java.util.List list, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m);

    void e(java.util.List list, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m);

    int getFieldNumber();

    int getTag();

    boolean readBool();

    void readBoolList(java.util.List list);

    androidx.datastore.preferences.protobuf.AbstractC0815f readBytes();

    void readBytesList(java.util.List list);

    double readDouble();

    void readDoubleList(java.util.List list);

    int readEnum();

    void readEnumList(java.util.List list);

    int readFixed32();

    void readFixed32List(java.util.List list);

    long readFixed64();

    void readFixed64List(java.util.List list);

    float readFloat();

    void readFloatList(java.util.List list);

    int readInt32();

    void readInt32List(java.util.List list);

    long readInt64();

    void readInt64List(java.util.List list);

    int readSFixed32();

    void readSFixed32List(java.util.List list);

    long readSFixed64();

    void readSFixed64List(java.util.List list);

    int readSInt32();

    void readSInt32List(java.util.List list);

    long readSInt64();

    void readSInt64List(java.util.List list);

    java.lang.String readString();

    void readStringList(java.util.List list);

    void readStringListRequireUtf8(java.util.List list);

    java.lang.String readStringRequireUtf8();

    int readUInt32();

    void readUInt32List(java.util.List list);

    long readUInt64();

    void readUInt64List(java.util.List list);

    boolean skipField();
}
