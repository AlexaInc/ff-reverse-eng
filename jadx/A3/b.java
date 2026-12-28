package A3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {
    public static void A(Parcel parcel, int i5, List list, boolean z5) {
        if (list == null) {
            if (z5) {
                B(parcel, i5, 0);
                return;
            }
            return;
        }
        int C5 = C(parcel, i5);
        int size = list.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            Parcelable parcelable = (Parcelable) list.get(i6);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                E(parcel, parcelable, 0);
            }
        }
        D(parcel, C5);
    }

    private static void B(Parcel parcel, int i5, int i6) {
        parcel.writeInt(i5 | (i6 << 16));
    }

    private static int C(Parcel parcel, int i5) {
        parcel.writeInt(i5 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void D(Parcel parcel, int i5) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i5 - 4);
        parcel.writeInt(dataPosition - i5);
        parcel.setDataPosition(dataPosition);
    }

    private static void E(Parcel parcel, Parcelable parcelable, int i5) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int dataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i5);
        int dataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition3 - dataPosition2);
        parcel.setDataPosition(dataPosition3);
    }

    public static int a(Parcel parcel) {
        return C(parcel, 20293);
    }

    public static void b(Parcel parcel, int i5) {
        D(parcel, i5);
    }

    public static void c(Parcel parcel, int i5, boolean z5) {
        B(parcel, i5, 4);
        parcel.writeInt(z5 ? 1 : 0);
    }

    public static void d(Parcel parcel, int i5, boolean[] zArr, boolean z5) {
        if (zArr == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.writeBooleanArray(zArr);
            D(parcel, C5);
        }
    }

    public static void e(Parcel parcel, int i5, Boolean bool, boolean z5) {
        if (bool != null) {
            B(parcel, i5, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z5) {
            B(parcel, i5, 0);
        }
    }

    public static void f(Parcel parcel, int i5, Bundle bundle, boolean z5) {
        if (bundle == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.writeBundle(bundle);
            D(parcel, C5);
        }
    }

    public static void g(Parcel parcel, int i5, byte[] bArr, boolean z5) {
        if (bArr == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.writeByteArray(bArr);
            D(parcel, C5);
        }
    }

    public static void h(Parcel parcel, int i5, byte[][] bArr, boolean z5) {
        if (bArr == null) {
            if (z5) {
                B(parcel, i5, 0);
                return;
            }
            return;
        }
        int C5 = C(parcel, i5);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        D(parcel, C5);
    }

    public static void i(Parcel parcel, int i5, double d5) {
        B(parcel, i5, 8);
        parcel.writeDouble(d5);
    }

    public static void j(Parcel parcel, int i5, Double d5, boolean z5) {
        if (d5 != null) {
            B(parcel, i5, 8);
            parcel.writeDouble(d5.doubleValue());
        } else if (z5) {
            B(parcel, i5, 0);
        }
    }

    public static void k(Parcel parcel, int i5, float f5) {
        B(parcel, i5, 4);
        parcel.writeFloat(f5);
    }

    public static void l(Parcel parcel, int i5, Float f5, boolean z5) {
        if (f5 != null) {
            B(parcel, i5, 4);
            parcel.writeFloat(f5.floatValue());
        } else if (z5) {
            B(parcel, i5, 0);
        }
    }

    public static void m(Parcel parcel, int i5, IBinder iBinder, boolean z5) {
        if (iBinder == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.writeStrongBinder(iBinder);
            D(parcel, C5);
        }
    }

    public static void n(Parcel parcel, int i5, int i6) {
        B(parcel, i5, 4);
        parcel.writeInt(i6);
    }

    public static void o(Parcel parcel, int i5, int[] iArr, boolean z5) {
        if (iArr == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.writeIntArray(iArr);
            D(parcel, C5);
        }
    }

    public static void p(Parcel parcel, int i5, List list, boolean z5) {
        if (list == null) {
            if (z5) {
                B(parcel, i5, 0);
                return;
            }
            return;
        }
        int C5 = C(parcel, i5);
        int size = list.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            parcel.writeInt(((Integer) list.get(i6)).intValue());
        }
        D(parcel, C5);
    }

    public static void q(Parcel parcel, int i5, Integer num, boolean z5) {
        if (num != null) {
            B(parcel, i5, 4);
            parcel.writeInt(num.intValue());
        } else if (z5) {
            B(parcel, i5, 0);
        }
    }

    public static void r(Parcel parcel, int i5, long j5) {
        B(parcel, i5, 8);
        parcel.writeLong(j5);
    }

    public static void s(Parcel parcel, int i5, Long l5, boolean z5) {
        if (l5 != null) {
            B(parcel, i5, 8);
            parcel.writeLong(l5.longValue());
        } else if (z5) {
            B(parcel, i5, 0);
        }
    }

    public static void t(Parcel parcel, int i5, Parcel parcel2, boolean z5) {
        if (parcel2 == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            D(parcel, C5);
        }
    }

    public static void u(Parcel parcel, int i5, Parcelable parcelable, int i6, boolean z5) {
        if (parcelable == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcelable.writeToParcel(parcel, i6);
            D(parcel, C5);
        }
    }

    public static void v(Parcel parcel, int i5, short s5) {
        B(parcel, i5, 4);
        parcel.writeInt(s5);
    }

    public static void w(Parcel parcel, int i5, String str, boolean z5) {
        if (str == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.writeString(str);
            D(parcel, C5);
        }
    }

    public static void x(Parcel parcel, int i5, String[] strArr, boolean z5) {
        if (strArr == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.writeStringArray(strArr);
            D(parcel, C5);
        }
    }

    public static void y(Parcel parcel, int i5, List list, boolean z5) {
        if (list == null) {
            if (z5) {
                B(parcel, i5, 0);
            }
        } else {
            int C5 = C(parcel, i5);
            parcel.writeStringList(list);
            D(parcel, C5);
        }
    }

    public static void z(Parcel parcel, int i5, Parcelable[] parcelableArr, int i6, boolean z5) {
        if (parcelableArr == null) {
            if (z5) {
                B(parcel, i5, 0);
                return;
            }
            return;
        }
        int C5 = C(parcel, i5);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                E(parcel, parcelable, i6);
            }
        }
        D(parcel, C5);
    }
}
