package A3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: A3.a$a, reason: collision with other inner class name */
    public static class C0007a extends java.lang.RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public C0007a(java.lang.String r5, android.os.Parcel r6) {
            /*
                r4 = this;
                int r0 = r6.dataPosition()
                int r6 = r6.dataSize()
                java.lang.String r1 = java.lang.String.valueOf(r5)
                int r1 = r1.length()
                java.lang.String r2 = java.lang.String.valueOf(r0)
                int r2 = r2.length()
                java.lang.String r3 = java.lang.String.valueOf(r6)
                int r3 = r3.length()
                int r1 = r1 + 13
                int r1 = r1 + r2
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                int r1 = r1 + 6
                int r1 = r1 + r3
                r2.<init>(r1)
                r2.append(r5)
                java.lang.String r5 = " Parcel: pos="
                r2.append(r5)
                r2.append(r0)
                java.lang.String r5 = " size="
                r2.append(r5)
                r2.append(r6)
                java.lang.String r5 = r2.toString()
                r4.<init>(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: A3.a.C0007a.<init>(java.lang.String, android.os.Parcel):void");
        }
    }

    public static java.lang.Double A(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        if (K9 == 0) {
            return null;
        }
        O(parcel, i9, K9, 8);
        return java.lang.Double.valueOf(parcel.readDouble());
    }

    public static float B(android.os.Parcel parcel, int i9) {
        N(parcel, i9, 4);
        return parcel.readFloat();
    }

    public static java.lang.Float C(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        if (K9 == 0) {
            return null;
        }
        O(parcel, i9, K9, 4);
        return java.lang.Float.valueOf(parcel.readFloat());
    }

    public static int D(android.os.Parcel parcel) {
        return parcel.readInt();
    }

    public static android.os.IBinder E(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        android.os.IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + K9);
        return readStrongBinder;
    }

    public static int F(android.os.Parcel parcel, int i9) {
        N(parcel, i9, 4);
        return parcel.readInt();
    }

    public static java.lang.Integer G(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        if (K9 == 0) {
            return null;
        }
        O(parcel, i9, K9, 4);
        return java.lang.Integer.valueOf(parcel.readInt());
    }

    public static long H(android.os.Parcel parcel, int i9) {
        N(parcel, i9, 8);
        return parcel.readLong();
    }

    public static java.lang.Long I(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        if (K9 == 0) {
            return null;
        }
        O(parcel, i9, K9, 8);
        return java.lang.Long.valueOf(parcel.readLong());
    }

    public static short J(android.os.Parcel parcel, int i9) {
        N(parcel, i9, 4);
        return (short) parcel.readInt();
    }

    public static int K(android.os.Parcel parcel, int i9) {
        return (i9 & (-65536)) != -65536 ? (char) (i9 >> 16) : parcel.readInt();
    }

    public static void L(android.os.Parcel parcel, int i9) {
        parcel.setDataPosition(parcel.dataPosition() + K(parcel, i9));
    }

    public static int M(android.os.Parcel parcel) {
        int D9 = D(parcel);
        int K9 = K(parcel, D9);
        int w9 = w(D9);
        int dataPosition = parcel.dataPosition();
        if (w9 != 20293) {
            throw new A3.a.C0007a("Expected object header. Got 0x".concat(java.lang.String.valueOf(java.lang.Integer.toHexString(D9))), parcel);
        }
        int i9 = K9 + dataPosition;
        if (i9 >= dataPosition && i9 <= parcel.dataSize()) {
            return i9;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(dataPosition).length() + 32 + java.lang.String.valueOf(i9).length());
        sb.append("Size read is invalid start=");
        sb.append(dataPosition);
        sb.append(" end=");
        sb.append(i9);
        throw new A3.a.C0007a(sb.toString(), parcel);
    }

    private static void N(android.os.Parcel parcel, int i9, int i10) {
        int K9 = K(parcel, i9);
        if (K9 == i10) {
            return;
        }
        java.lang.String hexString = java.lang.Integer.toHexString(K9);
        int length = java.lang.String.valueOf(i10).length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 19 + java.lang.String.valueOf(K9).length() + 4 + java.lang.String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i10);
        sb.append(" got ");
        sb.append(K9);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new A3.a.C0007a(sb.toString(), parcel);
    }

    private static void O(android.os.Parcel parcel, int i9, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        java.lang.String hexString = java.lang.Integer.toHexString(i10);
        int length = java.lang.String.valueOf(i11).length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 19 + java.lang.String.valueOf(i10).length() + 4 + java.lang.String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i11);
        sb.append(" got ");
        sb.append(i10);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new A3.a.C0007a(sb.toString(), parcel);
    }

    public static java.math.BigDecimal a(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + K9);
        return new java.math.BigDecimal(new java.math.BigInteger(createByteArray), readInt);
    }

    public static java.math.BigDecimal[] b(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        java.math.BigDecimal[] bigDecimalArr = new java.math.BigDecimal[readInt];
        for (int i10 = 0; i10 < readInt; i10++) {
            byte[] createByteArray = parcel.createByteArray();
            bigDecimalArr[i10] = new java.math.BigDecimal(new java.math.BigInteger(createByteArray), parcel.readInt());
        }
        parcel.setDataPosition(dataPosition + K9);
        return bigDecimalArr;
    }

    public static java.math.BigInteger c(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + K9);
        return new java.math.BigInteger(createByteArray);
    }

    public static java.math.BigInteger[] d(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        java.math.BigInteger[] bigIntegerArr = new java.math.BigInteger[readInt];
        for (int i10 = 0; i10 < readInt; i10++) {
            bigIntegerArr[i10] = new java.math.BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(dataPosition + K9);
        return bigIntegerArr;
    }

    public static boolean[] e(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        boolean[] createBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(dataPosition + K9);
        return createBooleanArray;
    }

    public static android.os.Bundle f(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        android.os.Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + K9);
        return readBundle;
    }

    public static byte[] g(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + K9);
        return createByteArray;
    }

    public static byte[][] h(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt][];
        for (int i10 = 0; i10 < readInt; i10++) {
            bArr[i10] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + K9);
        return bArr;
    }

    public static double[] i(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        double[] createDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(dataPosition + K9);
        return createDoubleArray;
    }

    public static float[] j(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        float[] createFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(dataPosition + K9);
        return createFloatArray;
    }

    public static int[] k(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + K9);
        return createIntArray;
    }

    public static java.util.ArrayList l(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int readInt = parcel.readInt();
        for (int i10 = 0; i10 < readInt; i10++) {
            arrayList.add(java.lang.Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(dataPosition + K9);
        return arrayList;
    }

    public static long[] m(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        long[] createLongArray = parcel.createLongArray();
        parcel.setDataPosition(dataPosition + K9);
        return createLongArray;
    }

    public static android.os.Parcel n(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        android.os.Parcel obtain = android.os.Parcel.obtain();
        obtain.appendFrom(parcel, dataPosition, K9);
        parcel.setDataPosition(dataPosition + K9);
        return obtain;
    }

    public static android.os.Parcel[] o(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        android.os.Parcel[] parcelArr = new android.os.Parcel[readInt];
        for (int i10 = 0; i10 < readInt; i10++) {
            int readInt2 = parcel.readInt();
            if (readInt2 != 0) {
                int dataPosition2 = parcel.dataPosition();
                android.os.Parcel obtain = android.os.Parcel.obtain();
                obtain.appendFrom(parcel, dataPosition2, readInt2);
                parcelArr[i10] = obtain;
                parcel.setDataPosition(dataPosition2 + readInt2);
            } else {
                parcelArr[i10] = null;
            }
        }
        parcel.setDataPosition(dataPosition + K9);
        return parcelArr;
    }

    public static android.os.Parcelable p(android.os.Parcel parcel, int i9, android.os.Parcelable.Creator creator) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        android.os.Parcelable parcelable = (android.os.Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + K9);
        return parcelable;
    }

    public static java.lang.String q(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        java.lang.String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + K9);
        return readString;
    }

    public static java.lang.String[] r(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        java.lang.String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + K9);
        return createStringArray;
    }

    public static java.util.ArrayList s(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        java.util.ArrayList<java.lang.String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + K9);
        return createStringArrayList;
    }

    public static java.lang.Object[] t(android.os.Parcel parcel, int i9, android.os.Parcelable.Creator creator) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        java.lang.Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + K9);
        return createTypedArray;
    }

    public static java.util.ArrayList u(android.os.Parcel parcel, int i9, android.os.Parcelable.Creator creator) {
        int K9 = K(parcel, i9);
        int dataPosition = parcel.dataPosition();
        if (K9 == 0) {
            return null;
        }
        java.util.ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + K9);
        return createTypedArrayList;
    }

    public static void v(android.os.Parcel parcel, int i9) {
        if (parcel.dataPosition() == i9) {
            return;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i9).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i9);
        throw new A3.a.C0007a(sb.toString(), parcel);
    }

    public static int w(int i9) {
        return (char) i9;
    }

    public static boolean x(android.os.Parcel parcel, int i9) {
        N(parcel, i9, 4);
        return parcel.readInt() != 0;
    }

    public static java.lang.Boolean y(android.os.Parcel parcel, int i9) {
        int K9 = K(parcel, i9);
        if (K9 == 0) {
            return null;
        }
        O(parcel, i9, K9, 4);
        return java.lang.Boolean.valueOf(parcel.readInt() != 0);
    }

    public static double z(android.os.Parcel parcel, int i9) {
        N(parcel, i9, 8);
        return parcel.readDouble();
    }
}
