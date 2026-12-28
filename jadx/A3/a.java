package A3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: A3.a$a, reason: collision with other inner class name */
    public static class C0007a extends RuntimeException {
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

    public static Double A(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        if (K5 == 0) {
            return null;
        }
        O(parcel, i5, K5, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float B(Parcel parcel, int i5) {
        N(parcel, i5, 4);
        return parcel.readFloat();
    }

    public static Float C(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        if (K5 == 0) {
            return null;
        }
        O(parcel, i5, K5, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int D(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder E(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + K5);
        return readStrongBinder;
    }

    public static int F(Parcel parcel, int i5) {
        N(parcel, i5, 4);
        return parcel.readInt();
    }

    public static Integer G(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        if (K5 == 0) {
            return null;
        }
        O(parcel, i5, K5, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long H(Parcel parcel, int i5) {
        N(parcel, i5, 8);
        return parcel.readLong();
    }

    public static Long I(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        if (K5 == 0) {
            return null;
        }
        O(parcel, i5, K5, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static short J(Parcel parcel, int i5) {
        N(parcel, i5, 4);
        return (short) parcel.readInt();
    }

    public static int K(Parcel parcel, int i5) {
        return (i5 & (-65536)) != -65536 ? (char) (i5 >> 16) : parcel.readInt();
    }

    public static void L(Parcel parcel, int i5) {
        parcel.setDataPosition(parcel.dataPosition() + K(parcel, i5));
    }

    public static int M(Parcel parcel) {
        int D5 = D(parcel);
        int K5 = K(parcel, D5);
        int w5 = w(D5);
        int dataPosition = parcel.dataPosition();
        if (w5 != 20293) {
            throw new C0007a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(D5))), parcel);
        }
        int i5 = K5 + dataPosition;
        if (i5 >= dataPosition && i5 <= parcel.dataSize()) {
            return i5;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataPosition).length() + 32 + String.valueOf(i5).length());
        sb.append("Size read is invalid start=");
        sb.append(dataPosition);
        sb.append(" end=");
        sb.append(i5);
        throw new C0007a(sb.toString(), parcel);
    }

    private static void N(Parcel parcel, int i5, int i6) {
        int K5 = K(parcel, i5);
        if (K5 == i6) {
            return;
        }
        String hexString = Integer.toHexString(K5);
        int length = String.valueOf(i6).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(K5).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i6);
        sb.append(" got ");
        sb.append(K5);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new C0007a(sb.toString(), parcel);
    }

    private static void O(Parcel parcel, int i5, int i6, int i7) {
        if (i6 == i7) {
            return;
        }
        String hexString = Integer.toHexString(i6);
        int length = String.valueOf(i7).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i6).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i7);
        sb.append(" got ");
        sb.append(i6);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new C0007a(sb.toString(), parcel);
    }

    public static BigDecimal a(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + K5);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    public static BigDecimal[] b(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[readInt];
        for (int i6 = 0; i6 < readInt; i6++) {
            byte[] createByteArray = parcel.createByteArray();
            bigDecimalArr[i6] = new BigDecimal(new BigInteger(createByteArray), parcel.readInt());
        }
        parcel.setDataPosition(dataPosition + K5);
        return bigDecimalArr;
    }

    public static BigInteger c(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + K5);
        return new BigInteger(createByteArray);
    }

    public static BigInteger[] d(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[readInt];
        for (int i6 = 0; i6 < readInt; i6++) {
            bigIntegerArr[i6] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(dataPosition + K5);
        return bigIntegerArr;
    }

    public static boolean[] e(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        boolean[] createBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(dataPosition + K5);
        return createBooleanArray;
    }

    public static Bundle f(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + K5);
        return readBundle;
    }

    public static byte[] g(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + K5);
        return createByteArray;
    }

    public static byte[][] h(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt][];
        for (int i6 = 0; i6 < readInt; i6++) {
            bArr[i6] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + K5);
        return bArr;
    }

    public static double[] i(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        double[] createDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(dataPosition + K5);
        return createDoubleArray;
    }

    public static float[] j(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        float[] createFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(dataPosition + K5);
        return createFloatArray;
    }

    public static int[] k(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + K5);
        return createIntArray;
    }

    public static ArrayList l(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int readInt = parcel.readInt();
        for (int i6 = 0; i6 < readInt; i6++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(dataPosition + K5);
        return arrayList;
    }

    public static long[] m(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        long[] createLongArray = parcel.createLongArray();
        parcel.setDataPosition(dataPosition + K5);
        return createLongArray;
    }

    public static Parcel n(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.appendFrom(parcel, dataPosition, K5);
        parcel.setDataPosition(dataPosition + K5);
        return obtain;
    }

    public static Parcel[] o(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        Parcel[] parcelArr = new Parcel[readInt];
        for (int i6 = 0; i6 < readInt; i6++) {
            int readInt2 = parcel.readInt();
            if (readInt2 != 0) {
                int dataPosition2 = parcel.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(parcel, dataPosition2, readInt2);
                parcelArr[i6] = obtain;
                parcel.setDataPosition(dataPosition2 + readInt2);
            } else {
                parcelArr[i6] = null;
            }
        }
        parcel.setDataPosition(dataPosition + K5);
        return parcelArr;
    }

    public static Parcelable p(Parcel parcel, int i5, Parcelable.Creator creator) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + K5);
        return parcelable;
    }

    public static String q(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + K5);
        return readString;
    }

    public static String[] r(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + K5);
        return createStringArray;
    }

    public static ArrayList s(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + K5);
        return createStringArrayList;
    }

    public static Object[] t(Parcel parcel, int i5, Parcelable.Creator creator) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + K5);
        return createTypedArray;
    }

    public static ArrayList u(Parcel parcel, int i5, Parcelable.Creator creator) {
        int K5 = K(parcel, i5);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + K5);
        return createTypedArrayList;
    }

    public static void v(Parcel parcel, int i5) {
        if (parcel.dataPosition() == i5) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i5);
        throw new C0007a(sb.toString(), parcel);
    }

    public static int w(int i5) {
        return (char) i5;
    }

    public static boolean x(Parcel parcel, int i5) {
        N(parcel, i5, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean y(Parcel parcel, int i5) {
        int K5 = K(parcel, i5);
        if (K5 == 0) {
            return null;
        }
        O(parcel, i5, K5, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static double z(Parcel parcel, int i5) {
        N(parcel, i5, 8);
        return parcel.readDouble();
    }
}
