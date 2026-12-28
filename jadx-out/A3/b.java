package A3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {
    public static void A(android.os.Parcel parcel, int i9, java.util.List list, boolean z9) {
        if (list == null) {
            if (z9) {
                B(parcel, i9, 0);
                return;
            }
            return;
        }
        int C9 = C(parcel, i9);
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            android.os.Parcelable parcelable = (android.os.Parcelable) list.get(i10);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                E(parcel, parcelable, 0);
            }
        }
        D(parcel, C9);
    }

    private static void B(android.os.Parcel parcel, int i9, int i10) {
        parcel.writeInt(i9 | (i10 << 16));
    }

    private static int C(android.os.Parcel parcel, int i9) {
        parcel.writeInt(i9 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void D(android.os.Parcel parcel, int i9) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i9 - 4);
        parcel.writeInt(dataPosition - i9);
        parcel.setDataPosition(dataPosition);
    }

    private static void E(android.os.Parcel parcel, android.os.Parcelable parcelable, int i9) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i9);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }

    public static int a(android.os.Parcel parcel) {
        return C(parcel, 20293);
    }

    public static void b(android.os.Parcel parcel, int i9) {
        D(parcel, i9);
    }

    public static void c(android.os.Parcel parcel, int i9, boolean z9) {
        B(parcel, i9, 4);
        parcel.writeInt(z9 ? 1 : 0);
    }

    public static void d(android.os.Parcel parcel, int i9, boolean[] zArr, boolean z9) {
        if (zArr == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.writeBooleanArray(zArr);
            D(parcel, C9);
        }
    }

    public static void e(android.os.Parcel parcel, int i9, java.lang.Boolean bool, boolean z9) {
        if (bool != null) {
            B(parcel, i9, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z9) {
            B(parcel, i9, 0);
        }
    }

    public static void f(android.os.Parcel parcel, int i9, android.os.Bundle bundle, boolean z9) {
        if (bundle == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.writeBundle(bundle);
            D(parcel, C9);
        }
    }

    public static void g(android.os.Parcel parcel, int i9, byte[] bArr, boolean z9) {
        if (bArr == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.writeByteArray(bArr);
            D(parcel, C9);
        }
    }

    public static void h(android.os.Parcel parcel, int i9, byte[][] bArr, boolean z9) {
        if (bArr == null) {
            if (z9) {
                B(parcel, i9, 0);
                return;
            }
            return;
        }
        int C9 = C(parcel, i9);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        D(parcel, C9);
    }

    public static void i(android.os.Parcel parcel, int i9, double d9) {
        B(parcel, i9, 8);
        parcel.writeDouble(d9);
    }

    public static void j(android.os.Parcel parcel, int i9, java.lang.Double d9, boolean z9) {
        if (d9 != null) {
            B(parcel, i9, 8);
            parcel.writeDouble(d9.doubleValue());
        } else if (z9) {
            B(parcel, i9, 0);
        }
    }

    public static void k(android.os.Parcel parcel, int i9, float f9) {
        B(parcel, i9, 4);
        parcel.writeFloat(f9);
    }

    public static void l(android.os.Parcel parcel, int i9, java.lang.Float f9, boolean z9) {
        if (f9 != null) {
            B(parcel, i9, 4);
            parcel.writeFloat(f9.floatValue());
        } else if (z9) {
            B(parcel, i9, 0);
        }
    }

    public static void m(android.os.Parcel parcel, int i9, android.os.IBinder iBinder, boolean z9) {
        if (iBinder == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.writeStrongBinder(iBinder);
            D(parcel, C9);
        }
    }

    public static void n(android.os.Parcel parcel, int i9, int i10) {
        B(parcel, i9, 4);
        parcel.writeInt(i10);
    }

    public static void o(android.os.Parcel parcel, int i9, int[] iArr, boolean z9) {
        if (iArr == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.writeIntArray(iArr);
            D(parcel, C9);
        }
    }

    public static void p(android.os.Parcel parcel, int i9, java.util.List list, boolean z9) {
        if (list == null) {
            if (z9) {
                B(parcel, i9, 0);
                return;
            }
            return;
        }
        int C9 = C(parcel, i9);
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            parcel.writeInt(((java.lang.Integer) list.get(i10)).intValue());
        }
        D(parcel, C9);
    }

    public static void q(android.os.Parcel parcel, int i9, java.lang.Integer num, boolean z9) {
        if (num != null) {
            B(parcel, i9, 4);
            parcel.writeInt(num.intValue());
        } else if (z9) {
            B(parcel, i9, 0);
        }
    }

    public static void r(android.os.Parcel parcel, int i9, long j9) {
        B(parcel, i9, 8);
        parcel.writeLong(j9);
    }

    public static void s(android.os.Parcel parcel, int i9, java.lang.Long l9, boolean z9) {
        if (l9 != null) {
            B(parcel, i9, 8);
            parcel.writeLong(l9.longValue());
        } else if (z9) {
            B(parcel, i9, 0);
        }
    }

    public static void t(android.os.Parcel parcel, int i9, android.os.Parcel parcel2, boolean z9) {
        if (parcel2 == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            D(parcel, C9);
        }
    }

    public static void u(android.os.Parcel parcel, int i9, android.os.Parcelable parcelable, int i10, boolean z9) {
        if (parcelable == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcelable.writeToParcel(parcel, i10);
            D(parcel, C9);
        }
    }

    public static void v(android.os.Parcel parcel, int i9, short s9) {
        B(parcel, i9, 4);
        parcel.writeInt(s9);
    }

    public static void w(android.os.Parcel parcel, int i9, java.lang.String str, boolean z9) {
        if (str == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.writeString(str);
            D(parcel, C9);
        }
    }

    public static void x(android.os.Parcel parcel, int i9, java.lang.String[] strArr, boolean z9) {
        if (strArr == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.writeStringArray(strArr);
            D(parcel, C9);
        }
    }

    public static void y(android.os.Parcel parcel, int i9, java.util.List list, boolean z9) {
        if (list == null) {
            if (z9) {
                B(parcel, i9, 0);
            }
        } else {
            int C9 = C(parcel, i9);
            parcel.writeStringList(list);
            D(parcel, C9);
        }
    }

    public static void z(android.os.Parcel parcel, int i9, android.os.Parcelable[] parcelableArr, int i10, boolean z9) {
        if (parcelableArr == null) {
            if (z9) {
                B(parcel, i9, 0);
                return;
            }
            return;
        }
        int C9 = C(parcel, i9);
        parcel.writeInt(parcelableArr.length);
        for (android.os.Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                E(parcel, parcelable, i10);
            }
        }
        D(parcel, C9);
    }
}
