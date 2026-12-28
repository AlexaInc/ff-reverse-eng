package Y0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public static final Y0.E f5670a = new Y0.E();

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5671a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f5672b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f5673c;

        /* renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f5674d;

        static {
            int[] iArr = new int[P0.L.values().length];
            try {
                iArr[P0.L.ENQUEUED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[P0.L.RUNNING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[P0.L.SUCCEEDED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[P0.L.FAILED.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[P0.L.BLOCKED.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[P0.L.CANCELLED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            f5671a = iArr;
            int[] iArr2 = new int[P0.EnumC0562a.values().length];
            try {
                iArr2[P0.EnumC0562a.EXPONENTIAL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr2[P0.EnumC0562a.LINEAR.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            f5672b = iArr2;
            int[] iArr3 = new int[P0.EnumC0582v.values().length];
            try {
                iArr3[P0.EnumC0582v.NOT_REQUIRED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr3[P0.EnumC0582v.CONNECTED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                iArr3[P0.EnumC0582v.UNMETERED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                iArr3[P0.EnumC0582v.NOT_ROAMING.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                iArr3[P0.EnumC0582v.METERED.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            f5673c = iArr3;
            int[] iArr4 = new int[P0.D.values().length];
            try {
                iArr4[P0.D.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            try {
                iArr4[P0.D.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            f5674d = iArr4;
        }
    }

    private E() {
    }

    public static final int a(P0.EnumC0562a backoffPolicy) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        int i9 = Y0.E.a.f5672b[backoffPolicy.ordinal()];
        if (i9 == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 1;
        }
        throw new s7.C3241n();
    }

    public static final java.util.Set b(byte[] bytes) {
        java.io.ObjectInputStream objectInputStream;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bytes);
        try {
            try {
                objectInputStream = new java.io.ObjectInputStream(byteArrayInputStream);
            } catch (java.io.IOException e9) {
                e9.printStackTrace();
            }
            try {
                int readInt = objectInputStream.readInt();
                for (int i9 = 0; i9 < readInt; i9++) {
                    android.net.Uri uri = android.net.Uri.parse(objectInputStream.readUTF());
                    boolean readBoolean = objectInputStream.readBoolean();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uri, "uri");
                    linkedHashSet.add(new P0.C0565d.b(uri, readBoolean));
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
                C7.b.a(objectInputStream, null);
                kotlin.Unit unit2 = kotlin.Unit.f27331a;
                C7.b.a(byteArrayInputStream, null);
                return linkedHashSet;
            } finally {
            }
        } finally {
        }
    }

    public static final byte[] c(Z0.x requestCompat) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requestCompat, "requestCompat");
        if (android.os.Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        android.net.NetworkRequest b9 = requestCompat.b();
        if (b9 == null) {
            return new byte[0];
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            java.io.ObjectOutputStream objectOutputStream = new java.io.ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] c9 = Z0.y.c(b9);
                int[] b10 = Z0.y.b(b9);
                objectOutputStream.writeInt(c9.length);
                for (int i9 : c9) {
                    objectOutputStream.writeInt(i9);
                }
                objectOutputStream.writeInt(b10.length);
                for (int i10 : b10) {
                    objectOutputStream.writeInt(i10);
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
                C7.b.a(objectOutputStream, null);
                C7.b.a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final P0.EnumC0562a d(int i9) {
        if (i9 == 0) {
            return P0.EnumC0562a.EXPONENTIAL;
        }
        if (i9 == 1) {
            return P0.EnumC0562a.LINEAR;
        }
        throw new java.lang.IllegalArgumentException("Could not convert " + i9 + " to BackoffPolicy");
    }

    public static final P0.EnumC0582v e(int i9) {
        if (i9 == 0) {
            return P0.EnumC0582v.NOT_REQUIRED;
        }
        if (i9 == 1) {
            return P0.EnumC0582v.CONNECTED;
        }
        if (i9 == 2) {
            return P0.EnumC0582v.UNMETERED;
        }
        if (i9 == 3) {
            return P0.EnumC0582v.NOT_ROAMING;
        }
        if (i9 == 4) {
            return P0.EnumC0582v.METERED;
        }
        if (android.os.Build.VERSION.SDK_INT >= 30 && i9 == 5) {
            return P0.EnumC0582v.TEMPORARILY_UNMETERED;
        }
        throw new java.lang.IllegalArgumentException("Could not convert " + i9 + " to NetworkType");
    }

    public static final P0.D f(int i9) {
        if (i9 == 0) {
            return P0.D.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i9 == 1) {
            return P0.D.DROP_WORK_REQUEST;
        }
        throw new java.lang.IllegalArgumentException("Could not convert " + i9 + " to OutOfQuotaPolicy");
    }

    public static final P0.L g(int i9) {
        if (i9 == 0) {
            return P0.L.ENQUEUED;
        }
        if (i9 == 1) {
            return P0.L.RUNNING;
        }
        if (i9 == 2) {
            return P0.L.SUCCEEDED;
        }
        if (i9 == 3) {
            return P0.L.FAILED;
        }
        if (i9 == 4) {
            return P0.L.BLOCKED;
        }
        if (i9 == 5) {
            return P0.L.CANCELLED;
        }
        throw new java.lang.IllegalArgumentException("Could not convert " + i9 + " to State");
    }

    public static final int h(P0.EnumC0582v networkType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkType, "networkType");
        int i9 = Y0.E.a.f5673c[networkType.ordinal()];
        if (i9 == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 1;
        }
        if (i9 == 3) {
            return 2;
        }
        if (i9 == 4) {
            return 3;
        }
        if (i9 == 5) {
            return 4;
        }
        if (android.os.Build.VERSION.SDK_INT >= 30 && networkType == P0.EnumC0582v.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new java.lang.IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    public static final int i(P0.D policy) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(policy, "policy");
        int i9 = Y0.E.a.f5674d[policy.ordinal()];
        if (i9 == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 1;
        }
        throw new s7.C3241n();
    }

    public static final byte[] j(java.util.Set triggers) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            java.io.ObjectOutputStream objectOutputStream = new java.io.ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                java.util.Iterator it = triggers.iterator();
                while (it.hasNext()) {
                    P0.C0565d.b bVar = (P0.C0565d.b) it.next();
                    objectOutputStream.writeUTF(bVar.a().toString());
                    objectOutputStream.writeBoolean(bVar.b());
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
                C7.b.a(objectOutputStream, null);
                C7.b.a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final int k(P0.L state) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        switch (Y0.E.a.f5671a[state.ordinal()]) {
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
                throw new s7.C3241n();
        }
    }

    public static final Z0.x l(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (android.os.Build.VERSION.SDK_INT < 28 || bytes.length == 0) {
            return new Z0.x(null);
        }
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bytes);
        try {
            java.io.ObjectInputStream objectInputStream = new java.io.ObjectInputStream(byteArrayInputStream);
            try {
                int readInt = objectInputStream.readInt();
                int[] iArr = new int[readInt];
                for (int i9 = 0; i9 < readInt; i9++) {
                    iArr[i9] = objectInputStream.readInt();
                }
                int readInt2 = objectInputStream.readInt();
                int[] iArr2 = new int[readInt2];
                for (int i10 = 0; i10 < readInt2; i10++) {
                    iArr2[i10] = objectInputStream.readInt();
                }
                Z0.x b9 = Z0.t.f5933a.b(iArr2, iArr);
                C7.b.a(objectInputStream, null);
                C7.b.a(byteArrayInputStream, null);
                return b9;
            } finally {
            }
        } finally {
        }
    }
}
