package androidx.work;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final androidx.work.b.C0197b f11696b = new androidx.work.b.C0197b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final androidx.work.b f11697c = new androidx.work.b.a().a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f11698a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Map f11699a = new java.util.LinkedHashMap();

        private final androidx.work.b.a e(java.lang.String str, java.lang.Object obj) {
            this.f11699a.put(str, obj);
            return this;
        }

        public final androidx.work.b a() {
            androidx.work.b bVar = new androidx.work.b(this.f11699a);
            androidx.work.b.f11696b.e(bVar);
            return bVar;
        }

        public final androidx.work.b.a b(java.lang.String key, java.lang.Object obj) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            java.util.Map map = this.f11699a;
            if (obj == null) {
                obj = null;
            } else {
                L7.b b9 = G7.D.b(obj.getClass());
                if (!(kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Boolean.TYPE)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Byte.TYPE)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Integer.TYPE)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Long.TYPE)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Float.TYPE)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Double.TYPE)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.String.class)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Boolean[].class)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Byte[].class)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Integer[].class)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Long[].class)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Float[].class)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Double[].class)) ? true : kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.String[].class)))) {
                    if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(boolean[].class))) {
                        obj = P0.AbstractC0567f.h((boolean[]) obj);
                    } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(byte[].class))) {
                        obj = P0.AbstractC0567f.i((byte[]) obj);
                    } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(int[].class))) {
                        obj = P0.AbstractC0567f.l((int[]) obj);
                    } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(long[].class))) {
                        obj = P0.AbstractC0567f.m((long[]) obj);
                    } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(float[].class))) {
                        obj = P0.AbstractC0567f.k((float[]) obj);
                    } else {
                        if (!kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(double[].class))) {
                            throw new java.lang.IllegalArgumentException("Key " + key + " has invalid type " + b9);
                        }
                        obj = P0.AbstractC0567f.j((double[]) obj);
                    }
                }
            }
            map.put(key, obj);
            return this;
        }

        public final androidx.work.b.a c(androidx.work.b data) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
            d(data.f11698a);
            return this;
        }

        public final androidx.work.b.a d(java.util.Map values) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(values, "values");
            for (java.util.Map.Entry entry : values.entrySet()) {
                b((java.lang.String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        public final androidx.work.b.a f(java.lang.String key, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            return e(key, java.lang.Integer.valueOf(i9));
        }

        public final androidx.work.b.a g(java.lang.String key, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            return e(key, java.lang.Long.valueOf(j9));
        }

        public final androidx.work.b.a h(java.lang.String key, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            return e(key, str);
        }
    }

    /* renamed from: androidx.work.b$b, reason: collision with other inner class name */
    public static final class C0197b {
        public /* synthetic */ C0197b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final boolean b(java.io.ByteArrayInputStream byteArrayInputStream) {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b9 = (byte) (-21267);
            boolean z9 = false;
            if (bArr[0] == ((byte) 16777132) && bArr[1] == b9) {
                z9 = true;
            }
            byteArrayInputStream.reset();
            return z9;
        }

        private static final void c(java.io.DataInputStream dataInputStream) {
            short readShort = dataInputStream.readShort();
            if (readShort != -21521) {
                throw new java.lang.IllegalStateException(("Magic number doesn't match: " + ((int) readShort)).toString());
            }
            short readShort2 = dataInputStream.readShort();
            if (readShort2 == 1) {
                return;
            }
            throw new java.lang.IllegalStateException(("Unsupported version number: " + ((int) readShort2)).toString());
        }

        private static final java.lang.Object d(java.io.DataInputStream dataInputStream, byte b9) {
            if (b9 == 0) {
                return null;
            }
            if (b9 == 1) {
                return java.lang.Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b9 == 2) {
                return java.lang.Byte.valueOf(dataInputStream.readByte());
            }
            if (b9 == 3) {
                return java.lang.Integer.valueOf(dataInputStream.readInt());
            }
            if (b9 == 4) {
                return java.lang.Long.valueOf(dataInputStream.readLong());
            }
            if (b9 == 5) {
                return java.lang.Float.valueOf(dataInputStream.readFloat());
            }
            if (b9 == 6) {
                return java.lang.Double.valueOf(dataInputStream.readDouble());
            }
            if (b9 == 7) {
                return dataInputStream.readUTF();
            }
            int i9 = 0;
            if (b9 == 8) {
                int readInt = dataInputStream.readInt();
                java.lang.Boolean[] boolArr = new java.lang.Boolean[readInt];
                while (i9 < readInt) {
                    boolArr[i9] = java.lang.Boolean.valueOf(dataInputStream.readBoolean());
                    i9++;
                }
                return boolArr;
            }
            if (b9 == 9) {
                int readInt2 = dataInputStream.readInt();
                java.lang.Byte[] bArr = new java.lang.Byte[readInt2];
                while (i9 < readInt2) {
                    bArr[i9] = java.lang.Byte.valueOf(dataInputStream.readByte());
                    i9++;
                }
                return bArr;
            }
            if (b9 == 10) {
                int readInt3 = dataInputStream.readInt();
                java.lang.Integer[] numArr = new java.lang.Integer[readInt3];
                while (i9 < readInt3) {
                    numArr[i9] = java.lang.Integer.valueOf(dataInputStream.readInt());
                    i9++;
                }
                return numArr;
            }
            if (b9 == 11) {
                int readInt4 = dataInputStream.readInt();
                java.lang.Long[] lArr = new java.lang.Long[readInt4];
                while (i9 < readInt4) {
                    lArr[i9] = java.lang.Long.valueOf(dataInputStream.readLong());
                    i9++;
                }
                return lArr;
            }
            if (b9 == 12) {
                int readInt5 = dataInputStream.readInt();
                java.lang.Float[] fArr = new java.lang.Float[readInt5];
                while (i9 < readInt5) {
                    fArr[i9] = java.lang.Float.valueOf(dataInputStream.readFloat());
                    i9++;
                }
                return fArr;
            }
            if (b9 == 13) {
                int readInt6 = dataInputStream.readInt();
                java.lang.Double[] dArr = new java.lang.Double[readInt6];
                while (i9 < readInt6) {
                    dArr[i9] = java.lang.Double.valueOf(dataInputStream.readDouble());
                    i9++;
                }
                return dArr;
            }
            if (b9 != 14) {
                throw new java.lang.IllegalStateException("Unsupported type " + ((int) b9));
            }
            int readInt7 = dataInputStream.readInt();
            java.lang.String[] strArr = new java.lang.String[readInt7];
            while (i9 < readInt7) {
                java.lang.String readUTF = dataInputStream.readUTF();
                if (kotlin.jvm.internal.Intrinsics.a(readUTF, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    readUTF = null;
                }
                strArr[i9] = readUTF;
                i9++;
            }
            return strArr;
        }

        private static final void f(java.io.DataOutputStream dataOutputStream, java.lang.Object[] objArr) {
            int i9;
            L7.b b9 = G7.D.b(objArr.getClass());
            if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Boolean[].class))) {
                i9 = 8;
            } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Byte[].class))) {
                i9 = 9;
            } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Integer[].class))) {
                i9 = 10;
            } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Long[].class))) {
                i9 = 11;
            } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Float[].class))) {
                i9 = 12;
            } else if (kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.Double[].class))) {
                i9 = 13;
            } else {
                if (!kotlin.jvm.internal.Intrinsics.a(b9, G7.D.b(java.lang.String[].class))) {
                    throw new java.lang.IllegalArgumentException("Unsupported value type " + G7.D.b(objArr.getClass()).a());
                }
                i9 = 14;
            }
            dataOutputStream.writeByte(i9);
            dataOutputStream.writeInt(objArr.length);
            for (java.lang.Object obj : objArr) {
                if (i9 == 8) {
                    java.lang.Boolean bool = obj instanceof java.lang.Boolean ? (java.lang.Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i9 == 9) {
                    java.lang.Byte b10 = obj instanceof java.lang.Byte ? (java.lang.Byte) obj : null;
                    dataOutputStream.writeByte(b10 != null ? b10.byteValue() : (byte) 0);
                } else if (i9 == 10) {
                    java.lang.Integer num = obj instanceof java.lang.Integer ? (java.lang.Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i9 == 11) {
                    java.lang.Long l9 = obj instanceof java.lang.Long ? (java.lang.Long) obj : null;
                    dataOutputStream.writeLong(l9 != null ? l9.longValue() : 0L);
                } else if (i9 == 12) {
                    java.lang.Float f9 = obj instanceof java.lang.Float ? (java.lang.Float) obj : null;
                    dataOutputStream.writeFloat(f9 != null ? f9.floatValue() : 0.0f);
                } else if (i9 == 13) {
                    java.lang.Double d9 = obj instanceof java.lang.Double ? (java.lang.Double) obj : null;
                    dataOutputStream.writeDouble(d9 != null ? d9.doubleValue() : 0.0d);
                } else if (i9 == 14) {
                    java.lang.String str = obj instanceof java.lang.String ? (java.lang.String) obj : null;
                    if (str == null) {
                        str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str);
                }
            }
        }

        private static final void g(java.io.DataOutputStream dataOutputStream, java.lang.String str, java.lang.Object obj) {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof java.lang.Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((java.lang.Boolean) obj).booleanValue());
            } else if (obj instanceof java.lang.Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((java.lang.Number) obj).byteValue());
            } else if (obj instanceof java.lang.Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((java.lang.Number) obj).intValue());
            } else if (obj instanceof java.lang.Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((java.lang.Number) obj).longValue());
            } else if (obj instanceof java.lang.Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((java.lang.Number) obj).floatValue());
            } else if (obj instanceof java.lang.Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((java.lang.Number) obj).doubleValue());
            } else if (obj instanceof java.lang.String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((java.lang.String) obj);
            } else {
                if (!(obj instanceof java.lang.Object[])) {
                    throw new java.lang.IllegalArgumentException("Unsupported value type " + G7.D.b(obj.getClass()).b());
                }
                f(dataOutputStream, (java.lang.Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        private static final void h(java.io.DataOutputStream dataOutputStream) {
            dataOutputStream.writeShort(-21521);
            dataOutputStream.writeShort(1);
        }

        public final androidx.work.b a(byte[] bytes) {
            java.lang.String str;
            java.lang.String str2;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
            if (bytes.length > 10240) {
                throw new java.lang.IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bytes.length == 0) {
                return androidx.work.b.f11697c;
            }
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            try {
                java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bytes);
                int i9 = 0;
                if (b(byteArrayInputStream)) {
                    java.io.ObjectInputStream objectInputStream = new java.io.ObjectInputStream(byteArrayInputStream);
                    try {
                        int readInt = objectInputStream.readInt();
                        while (i9 < readInt) {
                            java.lang.String readUTF = objectInputStream.readUTF();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(readUTF, "readUTF()");
                            linkedHashMap.put(readUTF, objectInputStream.readObject());
                            i9++;
                        }
                        C7.b.a(objectInputStream, null);
                    } finally {
                    }
                } else {
                    java.io.DataInputStream dataInputStream = new java.io.DataInputStream(byteArrayInputStream);
                    try {
                        c(dataInputStream);
                        int readInt2 = dataInputStream.readInt();
                        while (i9 < readInt2) {
                            java.lang.Object d9 = d(dataInputStream, dataInputStream.readByte());
                            java.lang.String key = dataInputStream.readUTF();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "key");
                            linkedHashMap.put(key, d9);
                            i9++;
                        }
                        C7.b.a(dataInputStream, null);
                    } finally {
                    }
                }
            } catch (java.io.IOException e9) {
                str2 = P0.AbstractC0567f.f3248a;
                P0.AbstractC0581u.e().d(str2, "Error in Data#fromByteArray: ", e9);
            } catch (java.lang.ClassNotFoundException e10) {
                str = P0.AbstractC0567f.f3248a;
                P0.AbstractC0581u.e().d(str, "Error in Data#fromByteArray: ", e10);
            }
            return new androidx.work.b(linkedHashMap);
        }

        public final byte[] e(androidx.work.b data) {
            java.lang.String str;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
            try {
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
                try {
                    h(dataOutputStream);
                    dataOutputStream.writeInt(data.h());
                    for (java.util.Map.Entry entry : data.f11698a.entrySet()) {
                        g(dataOutputStream, (java.lang.String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new java.lang.IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C7.b.a(dataOutputStream, null);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "{\n                ByteAr…          }\n            }");
                    return byteArray;
                } finally {
                }
            } catch (java.io.IOException e9) {
                str = P0.AbstractC0567f.f3248a;
                P0.AbstractC0581u.e().d(str, "Error in Data#toByteArray: ", e9);
                return new byte[0];
            }
        }

        private C0197b() {
        }
    }

    static final class c extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final androidx.work.b.c f11700b = new androidx.work.b.c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.CharSequence invoke(java.util.Map.Entry entry) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
            java.lang.String str = (java.lang.String) entry.getKey();
            java.lang.Object value = entry.getValue();
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(str);
            sb.append(" : ");
            if (value instanceof java.lang.Object[]) {
                value = java.util.Arrays.toString((java.lang.Object[]) value);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "toString(this)");
            }
            sb.append(value);
            return sb.toString();
        }
    }

    public b(androidx.work.b other) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        this.f11698a = new java.util.HashMap(other.f11698a);
    }

    public static final androidx.work.b b(byte[] bArr) {
        return f11696b.a(bArr);
    }

    public static final byte[] i(androidx.work.b bVar) {
        return f11696b.e(bVar);
    }

    public final int c(java.lang.String key, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        java.lang.Object valueOf = java.lang.Integer.valueOf(i9);
        java.lang.Object obj = this.f11698a.get(key);
        if (obj instanceof java.lang.Integer) {
            valueOf = obj;
        }
        return ((java.lang.Number) valueOf).intValue();
    }

    public final java.util.Map d() {
        java.util.Map unmodifiableMap = j$.util.DesugarCollections.unmodifiableMap(this.f11698a);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(values)");
        return unmodifiableMap;
    }

    public final long e(java.lang.String key, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        java.lang.Object valueOf = java.lang.Long.valueOf(j9);
        java.lang.Object obj = this.f11698a.get(key);
        if (obj instanceof java.lang.Long) {
            valueOf = obj;
        }
        return ((java.lang.Number) valueOf).longValue();
    }

    public boolean equals(java.lang.Object obj) {
        boolean z9;
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.Intrinsics.a(androidx.work.b.class, obj.getClass())) {
            return false;
        }
        androidx.work.b bVar = (androidx.work.b) obj;
        java.util.Set<java.lang.String> keySet = this.f11698a.keySet();
        if (!kotlin.jvm.internal.Intrinsics.a(keySet, bVar.f11698a.keySet())) {
            return false;
        }
        for (java.lang.String str : keySet) {
            java.lang.Object obj2 = this.f11698a.get(str);
            java.lang.Object obj3 = bVar.f11698a.get(str);
            if (obj2 == null || obj3 == null) {
                z9 = obj2 == obj3;
            } else {
                if (obj2 instanceof java.lang.Object[]) {
                    java.lang.Object[] objArr = (java.lang.Object[]) obj2;
                    if (obj3 instanceof java.lang.Object[]) {
                        z9 = kotlin.collections.AbstractC2701j.d(objArr, (java.lang.Object[]) obj3);
                    }
                }
                z9 = kotlin.jvm.internal.Intrinsics.a(obj2, obj3);
            }
            if (!z9) {
                return false;
            }
        }
        return true;
    }

    public final java.lang.String f(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        java.lang.Object obj = this.f11698a.get(key);
        if (obj instanceof java.lang.String) {
            return (java.lang.String) obj;
        }
        return null;
    }

    public final boolean g(java.lang.String key, java.lang.Class klass) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(klass, "klass");
        java.lang.Object obj = this.f11698a.get(key);
        return obj != null && klass.isAssignableFrom(obj.getClass());
    }

    public final int h() {
        return this.f11698a.size();
    }

    public int hashCode() {
        int i9 = 0;
        for (java.util.Map.Entry entry : this.f11698a.entrySet()) {
            java.lang.Object value = entry.getValue();
            i9 += value instanceof java.lang.Object[] ? j$.util.Objects.hashCode(entry.getKey()) ^ kotlin.collections.AbstractC2701j.b((java.lang.Object[]) value) : entry.hashCode();
        }
        return i9 * 31;
    }

    public java.lang.String toString() {
        java.lang.String str = "Data {" + kotlin.collections.CollectionsKt.V(this.f11698a.entrySet(), null, null, null, 0, null, androidx.work.b.c.f11700b, 31, null) + "}";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public b(java.util.Map values) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(values, "values");
        this.f11698a = new java.util.HashMap(values);
    }
}
