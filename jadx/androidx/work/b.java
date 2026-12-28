package androidx.work;

import G7.D;
import G7.n;
import P0.AbstractC0285f;
import P0.AbstractC0299u;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final C0133b f8730b = new C0133b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final b f8731c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final Map f8732a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map f8733a = new LinkedHashMap();

        private final a e(String str, Object obj) {
            this.f8733a.put(str, obj);
            return this;
        }

        public final b a() {
            b bVar = new b(this.f8733a);
            b.f8730b.e(bVar);
            return bVar;
        }

        public final a b(String str, Object obj) {
            Intrinsics.checkNotNullParameter(str, "key");
            Map map = this.f8733a;
            if (obj == null) {
                obj = null;
            } else {
                L7.b b5 = D.b(obj.getClass());
                if (!(Intrinsics.a(b5, D.b(Boolean.TYPE)) ? true : Intrinsics.a(b5, D.b(Byte.TYPE)) ? true : Intrinsics.a(b5, D.b(Integer.TYPE)) ? true : Intrinsics.a(b5, D.b(Long.TYPE)) ? true : Intrinsics.a(b5, D.b(Float.TYPE)) ? true : Intrinsics.a(b5, D.b(Double.TYPE)) ? true : Intrinsics.a(b5, D.b(String.class)) ? true : Intrinsics.a(b5, D.b(Boolean[].class)) ? true : Intrinsics.a(b5, D.b(Byte[].class)) ? true : Intrinsics.a(b5, D.b(Integer[].class)) ? true : Intrinsics.a(b5, D.b(Long[].class)) ? true : Intrinsics.a(b5, D.b(Float[].class)) ? true : Intrinsics.a(b5, D.b(Double[].class)) ? true : Intrinsics.a(b5, D.b(String[].class)))) {
                    if (Intrinsics.a(b5, D.b(boolean[].class))) {
                        obj = AbstractC0285f.h((boolean[]) obj);
                    } else if (Intrinsics.a(b5, D.b(byte[].class))) {
                        obj = AbstractC0285f.i((byte[]) obj);
                    } else if (Intrinsics.a(b5, D.b(int[].class))) {
                        obj = AbstractC0285f.l((int[]) obj);
                    } else if (Intrinsics.a(b5, D.b(long[].class))) {
                        obj = AbstractC0285f.m((long[]) obj);
                    } else if (Intrinsics.a(b5, D.b(float[].class))) {
                        obj = AbstractC0285f.k((float[]) obj);
                    } else {
                        if (!Intrinsics.a(b5, D.b(double[].class))) {
                            throw new IllegalArgumentException("Key " + str + " has invalid type " + b5);
                        }
                        obj = AbstractC0285f.j((double[]) obj);
                    }
                }
            }
            map.put(str, obj);
            return this;
        }

        public final a c(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "data");
            d(bVar.f8732a);
            return this;
        }

        public final a d(Map map) {
            Intrinsics.checkNotNullParameter(map, "values");
            for (Map.Entry entry : map.entrySet()) {
                b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        public final a f(String str, int i5) {
            Intrinsics.checkNotNullParameter(str, "key");
            return e(str, Integer.valueOf(i5));
        }

        public final a g(String str, long j5) {
            Intrinsics.checkNotNullParameter(str, "key");
            return e(str, Long.valueOf(j5));
        }

        public final a h(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "key");
            return e(str, str2);
        }
    }

    /* renamed from: androidx.work.b$b, reason: collision with other inner class name */
    public static final class C0133b {
        public /* synthetic */ C0133b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final boolean b(ByteArrayInputStream byteArrayInputStream) {
            byte[] bArr = new byte[2];
            byteArrayInputStream.read(bArr);
            byte b5 = (byte) (-21267);
            boolean z5 = false;
            if (bArr[0] == ((byte) 16777132) && bArr[1] == b5) {
                z5 = true;
            }
            byteArrayInputStream.reset();
            return z5;
        }

        private static final void c(DataInputStream dataInputStream) {
            short readShort = dataInputStream.readShort();
            if (readShort != -21521) {
                throw new IllegalStateException(("Magic number doesn't match: " + ((int) readShort)).toString());
            }
            short readShort2 = dataInputStream.readShort();
            if (readShort2 == 1) {
                return;
            }
            throw new IllegalStateException(("Unsupported version number: " + ((int) readShort2)).toString());
        }

        private static final Object d(DataInputStream dataInputStream, byte b5) {
            if (b5 == 0) {
                return null;
            }
            if (b5 == 1) {
                return Boolean.valueOf(dataInputStream.readBoolean());
            }
            if (b5 == 2) {
                return Byte.valueOf(dataInputStream.readByte());
            }
            if (b5 == 3) {
                return Integer.valueOf(dataInputStream.readInt());
            }
            if (b5 == 4) {
                return Long.valueOf(dataInputStream.readLong());
            }
            if (b5 == 5) {
                return Float.valueOf(dataInputStream.readFloat());
            }
            if (b5 == 6) {
                return Double.valueOf(dataInputStream.readDouble());
            }
            if (b5 == 7) {
                return dataInputStream.readUTF();
            }
            int i5 = 0;
            if (b5 == 8) {
                int readInt = dataInputStream.readInt();
                Boolean[] boolArr = new Boolean[readInt];
                while (i5 < readInt) {
                    boolArr[i5] = Boolean.valueOf(dataInputStream.readBoolean());
                    i5++;
                }
                return boolArr;
            }
            if (b5 == 9) {
                int readInt2 = dataInputStream.readInt();
                Byte[] bArr = new Byte[readInt2];
                while (i5 < readInt2) {
                    bArr[i5] = Byte.valueOf(dataInputStream.readByte());
                    i5++;
                }
                return bArr;
            }
            if (b5 == 10) {
                int readInt3 = dataInputStream.readInt();
                Integer[] numArr = new Integer[readInt3];
                while (i5 < readInt3) {
                    numArr[i5] = Integer.valueOf(dataInputStream.readInt());
                    i5++;
                }
                return numArr;
            }
            if (b5 == 11) {
                int readInt4 = dataInputStream.readInt();
                Long[] lArr = new Long[readInt4];
                while (i5 < readInt4) {
                    lArr[i5] = Long.valueOf(dataInputStream.readLong());
                    i5++;
                }
                return lArr;
            }
            if (b5 == 12) {
                int readInt5 = dataInputStream.readInt();
                Float[] fArr = new Float[readInt5];
                while (i5 < readInt5) {
                    fArr[i5] = Float.valueOf(dataInputStream.readFloat());
                    i5++;
                }
                return fArr;
            }
            if (b5 == 13) {
                int readInt6 = dataInputStream.readInt();
                Double[] dArr = new Double[readInt6];
                while (i5 < readInt6) {
                    dArr[i5] = Double.valueOf(dataInputStream.readDouble());
                    i5++;
                }
                return dArr;
            }
            if (b5 != 14) {
                throw new IllegalStateException("Unsupported type " + ((int) b5));
            }
            int readInt7 = dataInputStream.readInt();
            String[] strArr = new String[readInt7];
            while (i5 < readInt7) {
                String readUTF = dataInputStream.readUTF();
                if (Intrinsics.a(readUTF, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                    readUTF = null;
                }
                strArr[i5] = readUTF;
                i5++;
            }
            return strArr;
        }

        private static final void f(DataOutputStream dataOutputStream, Object[] objArr) {
            int i5;
            L7.b b5 = D.b(objArr.getClass());
            if (Intrinsics.a(b5, D.b(Boolean[].class))) {
                i5 = 8;
            } else if (Intrinsics.a(b5, D.b(Byte[].class))) {
                i5 = 9;
            } else if (Intrinsics.a(b5, D.b(Integer[].class))) {
                i5 = 10;
            } else if (Intrinsics.a(b5, D.b(Long[].class))) {
                i5 = 11;
            } else if (Intrinsics.a(b5, D.b(Float[].class))) {
                i5 = 12;
            } else if (Intrinsics.a(b5, D.b(Double[].class))) {
                i5 = 13;
            } else {
                if (!Intrinsics.a(b5, D.b(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + D.b(objArr.getClass()).a());
                }
                i5 = 14;
            }
            dataOutputStream.writeByte(i5);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj : objArr) {
                if (i5 == 8) {
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i5 == 9) {
                    Byte b6 = obj instanceof Byte ? (Byte) obj : null;
                    dataOutputStream.writeByte(b6 != null ? b6.byteValue() : (byte) 0);
                } else if (i5 == 10) {
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i5 == 11) {
                    Long l5 = obj instanceof Long ? (Long) obj : null;
                    dataOutputStream.writeLong(l5 != null ? l5.longValue() : 0L);
                } else if (i5 == 12) {
                    Float f5 = obj instanceof Float ? (Float) obj : null;
                    dataOutputStream.writeFloat(f5 != null ? f5.floatValue() : 0.0f);
                } else if (i5 == 13) {
                    Double d5 = obj instanceof Double ? (Double) obj : null;
                    dataOutputStream.writeDouble(d5 != null ? d5.doubleValue() : 0.0d);
                } else if (i5 == 14) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str);
                }
            }
        }

        private static final void g(DataOutputStream dataOutputStream, String str, Object obj) {
            if (obj == null) {
                dataOutputStream.writeByte(0);
            } else if (obj instanceof Boolean) {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                dataOutputStream.writeByte(2);
                dataOutputStream.writeByte(((Number) obj).byteValue());
            } else if (obj instanceof Integer) {
                dataOutputStream.writeByte(3);
                dataOutputStream.writeInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                dataOutputStream.writeByte(4);
                dataOutputStream.writeLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                dataOutputStream.writeByte(5);
                dataOutputStream.writeFloat(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                dataOutputStream.writeByte(6);
                dataOutputStream.writeDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                dataOutputStream.writeByte(7);
                dataOutputStream.writeUTF((String) obj);
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Unsupported value type " + D.b(obj.getClass()).b());
                }
                f(dataOutputStream, (Object[]) obj);
            }
            dataOutputStream.writeUTF(str);
        }

        private static final void h(DataOutputStream dataOutputStream) {
            dataOutputStream.writeShort(-21521);
            dataOutputStream.writeShort(1);
        }

        public final b a(byte[] bArr) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(bArr, "bytes");
            if (bArr.length > 10240) {
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            }
            if (bArr.length == 0) {
                return b.f8731c;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                int i5 = 0;
                if (b(byteArrayInputStream)) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int readInt = objectInputStream.readInt();
                        while (i5 < readInt) {
                            String readUTF = objectInputStream.readUTF();
                            Intrinsics.checkNotNullExpressionValue(readUTF, "readUTF()");
                            linkedHashMap.put(readUTF, objectInputStream.readObject());
                            i5++;
                        }
                        C7.b.a(objectInputStream, (Throwable) null);
                    } finally {
                    }
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    try {
                        c(dataInputStream);
                        int readInt2 = dataInputStream.readInt();
                        while (i5 < readInt2) {
                            Object d5 = d(dataInputStream, dataInputStream.readByte());
                            String readUTF2 = dataInputStream.readUTF();
                            Intrinsics.checkNotNullExpressionValue(readUTF2, "key");
                            linkedHashMap.put(readUTF2, d5);
                            i5++;
                        }
                        C7.b.a(dataInputStream, (Throwable) null);
                    } finally {
                    }
                }
            } catch (IOException e5) {
                str2 = AbstractC0285f.f1860a;
                AbstractC0299u.e().d(str2, "Error in Data#fromByteArray: ", e5);
            } catch (ClassNotFoundException e6) {
                str = AbstractC0285f.f1860a;
                AbstractC0299u.e().d(str, "Error in Data#fromByteArray: ", e6);
            }
            return new b(linkedHashMap);
        }

        public final byte[] e(b bVar) {
            String str;
            Intrinsics.checkNotNullParameter(bVar, "data");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    h(dataOutputStream);
                    dataOutputStream.writeInt(bVar.h());
                    for (Map.Entry entry : bVar.f8732a.entrySet()) {
                        g(dataOutputStream, (String) entry.getKey(), entry.getValue());
                    }
                    dataOutputStream.flush();
                    if (dataOutputStream.size() > 10240) {
                        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C7.b.a(dataOutputStream, (Throwable) null);
                    Intrinsics.checkNotNullExpressionValue(byteArray, "{\n                ByteAr…          }\n            }");
                    return byteArray;
                } finally {
                }
            } catch (IOException e5) {
                str = AbstractC0285f.f1860a;
                AbstractC0299u.e().d(str, "Error in Data#toByteArray: ", e5);
                return new byte[0];
            }
        }

        private C0133b() {
        }
    }

    static final class c extends n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final c f8734b = new c();

        c() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" : ");
            if (value instanceof Object[]) {
                value = Arrays.toString((Object[]) value);
                Intrinsics.checkNotNullExpressionValue(value, "toString(this)");
            }
            sb.append(value);
            return sb.toString();
        }
    }

    public b(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "other");
        this.f8732a = new HashMap(bVar.f8732a);
    }

    public static final b b(byte[] bArr) {
        return f8730b.a(bArr);
    }

    public static final byte[] i(b bVar) {
        return f8730b.e(bVar);
    }

    public final int c(String str, int i5) {
        Intrinsics.checkNotNullParameter(str, "key");
        Object valueOf = Integer.valueOf(i5);
        Object obj = this.f8732a.get(str);
        if (obj instanceof Integer) {
            valueOf = obj;
        }
        return ((Number) valueOf).intValue();
    }

    public final Map d() {
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(this.f8732a);
        Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(values)");
        return unmodifiableMap;
    }

    public final long e(String str, long j5) {
        Intrinsics.checkNotNullParameter(str, "key");
        Object valueOf = Long.valueOf(j5);
        Object obj = this.f8732a.get(str);
        if (obj instanceof Long) {
            valueOf = obj;
        }
        return ((Number) valueOf).longValue();
    }

    public boolean equals(Object obj) {
        boolean z5;
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.a(b.class, obj.getClass())) {
            return false;
        }
        b bVar = (b) obj;
        Set<String> keySet = this.f8732a.keySet();
        if (!Intrinsics.a(keySet, bVar.f8732a.keySet())) {
            return false;
        }
        for (String str : keySet) {
            Object obj2 = this.f8732a.get(str);
            Object obj3 = bVar.f8732a.get(str);
            if (obj2 == null || obj3 == null) {
                z5 = obj2 == obj3;
            } else {
                if (obj2 instanceof Object[]) {
                    Object[] objArr = (Object[]) obj2;
                    if (obj3 instanceof Object[]) {
                        z5 = j.d(objArr, (Object[]) obj3);
                    }
                }
                z5 = Intrinsics.a(obj2, obj3);
            }
            if (!z5) {
                return false;
            }
        }
        return true;
    }

    public final String f(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = this.f8732a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean g(String str, Class cls) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(cls, "klass");
        Object obj = this.f8732a.get(str);
        return obj != null && cls.isAssignableFrom(obj.getClass());
    }

    public final int h() {
        return this.f8732a.size();
    }

    public int hashCode() {
        int i5 = 0;
        for (Map.Entry entry : this.f8732a.entrySet()) {
            Object value = entry.getValue();
            i5 += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ j.b((Object[]) value) : entry.hashCode();
        }
        return i5 * 31;
    }

    public String toString() {
        String str = "Data {" + CollectionsKt.V(this.f8732a.entrySet(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, c.f8734b, 31, (Object) null) + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public b(Map map) {
        Intrinsics.checkNotNullParameter(map, "values");
        this.f8732a = new HashMap(map);
    }
}
