package Y0;

import P0.C0283d;
import P0.EnumC0280a;
import P0.EnumC0300v;
import P0.L;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public static final E f3416a = new E();

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3417a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3418b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f3419c;

        /* renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f3420d;

        static {
            int[] iArr = new int[L.values().length];
            try {
                iArr[L.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[L.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[L.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[L.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f3417a = iArr;
            int[] iArr2 = new int[EnumC0280a.values().length];
            try {
                iArr2[EnumC0280a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC0280a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f3418b = iArr2;
            int[] iArr3 = new int[EnumC0300v.values().length];
            try {
                iArr3[EnumC0300v.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC0300v.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC0300v.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC0300v.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC0300v.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f3419c = iArr3;
            int[] iArr4 = new int[P0.D.values().length];
            try {
                iArr4[P0.D.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[P0.D.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f3420d = iArr4;
        }
    }

    private E() {
    }

    public static final int a(EnumC0280a enumC0280a) {
        Intrinsics.checkNotNullParameter(enumC0280a, "backoffPolicy");
        int i5 = a.f3418b[enumC0280a.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 1;
        }
        throw new s7.n();
    }

    public static final Set b(byte[] bArr) {
        ObjectInputStream objectInputStream;
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            try {
                int readInt = objectInputStream.readInt();
                for (int i5 = 0; i5 < readInt; i5++) {
                    Uri parse = Uri.parse(objectInputStream.readUTF());
                    boolean readBoolean = objectInputStream.readBoolean();
                    Intrinsics.checkNotNullExpressionValue(parse, "uri");
                    linkedHashSet.add(new C0283d.b(parse, readBoolean));
                }
                Unit unit = Unit.a;
                C7.b.a(objectInputStream, (Throwable) null);
                Unit unit2 = Unit.a;
                C7.b.a(byteArrayInputStream, (Throwable) null);
                return linkedHashSet;
            } finally {
            }
        } finally {
        }
    }

    public static final byte[] c(Z0.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest b5 = xVar.b();
        if (b5 == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] c5 = Z0.y.c(b5);
                int[] b6 = Z0.y.b(b5);
                objectOutputStream.writeInt(c5.length);
                for (int i5 : c5) {
                    objectOutputStream.writeInt(i5);
                }
                objectOutputStream.writeInt(b6.length);
                for (int i6 : b6) {
                    objectOutputStream.writeInt(i6);
                }
                Unit unit = Unit.a;
                C7.b.a(objectOutputStream, (Throwable) null);
                C7.b.a(byteArrayOutputStream, (Throwable) null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final EnumC0280a d(int i5) {
        if (i5 == 0) {
            return EnumC0280a.EXPONENTIAL;
        }
        if (i5 == 1) {
            return EnumC0280a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + i5 + " to BackoffPolicy");
    }

    public static final EnumC0300v e(int i5) {
        if (i5 == 0) {
            return EnumC0300v.NOT_REQUIRED;
        }
        if (i5 == 1) {
            return EnumC0300v.CONNECTED;
        }
        if (i5 == 2) {
            return EnumC0300v.UNMETERED;
        }
        if (i5 == 3) {
            return EnumC0300v.NOT_ROAMING;
        }
        if (i5 == 4) {
            return EnumC0300v.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i5 == 5) {
            return EnumC0300v.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + i5 + " to NetworkType");
    }

    public static final P0.D f(int i5) {
        if (i5 == 0) {
            return P0.D.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i5 == 1) {
            return P0.D.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + i5 + " to OutOfQuotaPolicy");
    }

    public static final L g(int i5) {
        if (i5 == 0) {
            return L.ENQUEUED;
        }
        if (i5 == 1) {
            return L.RUNNING;
        }
        if (i5 == 2) {
            return L.SUCCEEDED;
        }
        if (i5 == 3) {
            return L.FAILED;
        }
        if (i5 == 4) {
            return L.BLOCKED;
        }
        if (i5 == 5) {
            return L.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + i5 + " to State");
    }

    public static final int h(EnumC0300v enumC0300v) {
        Intrinsics.checkNotNullParameter(enumC0300v, "networkType");
        int i5 = a.f3419c[enumC0300v.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 1;
        }
        if (i5 == 3) {
            return 2;
        }
        if (i5 == 4) {
            return 3;
        }
        if (i5 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && enumC0300v == EnumC0300v.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + enumC0300v + " to int");
    }

    public static final int i(P0.D d5) {
        Intrinsics.checkNotNullParameter(d5, "policy");
        int i5 = a.f3420d[d5.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 1;
        }
        throw new s7.n();
    }

    public static final byte[] j(Set set) {
        Intrinsics.checkNotNullParameter(set, "triggers");
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C0283d.b bVar = (C0283d.b) it.next();
                    objectOutputStream.writeUTF(bVar.a().toString());
                    objectOutputStream.writeBoolean(bVar.b());
                }
                Unit unit = Unit.a;
                C7.b.a(objectOutputStream, (Throwable) null);
                C7.b.a(byteArrayOutputStream, (Throwable) null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final int k(L l5) {
        Intrinsics.checkNotNullParameter(l5, "state");
        switch (a.f3417a[l5.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new s7.n();
        }
    }

    public static final Z0.x l(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bArr.length == 0) {
            return new Z0.x(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int readInt = objectInputStream.readInt();
                int[] iArr = new int[readInt];
                for (int i5 = 0; i5 < readInt; i5++) {
                    iArr[i5] = objectInputStream.readInt();
                }
                int readInt2 = objectInputStream.readInt();
                int[] iArr2 = new int[readInt2];
                for (int i6 = 0; i6 < readInt2; i6++) {
                    iArr2[i6] = objectInputStream.readInt();
                }
                Z0.x b5 = Z0.t.f3649a.b(iArr2, iArr);
                C7.b.a(objectInputStream, (Throwable) null);
                C7.b.a(byteArrayInputStream, (Throwable) null);
                return b5;
            } finally {
            }
        } finally {
        }
    }
}
