package C0;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u implements G0.i, G0.j, AutoCloseable {

    /* renamed from: i, reason: collision with root package name */
    public static final a f293i = new a(null);

    /* renamed from: j, reason: collision with root package name */
    public static final TreeMap f294j = new TreeMap();

    /* renamed from: a, reason: collision with root package name */
    private final int f295a;

    /* renamed from: b, reason: collision with root package name */
    private volatile String f296b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f297c;

    /* renamed from: d, reason: collision with root package name */
    public final double[] f298d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f299e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[][] f300f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f301g;

    /* renamed from: h, reason: collision with root package name */
    private int f302h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u a(String str, int i5) {
            Intrinsics.checkNotNullParameter(str, "query");
            TreeMap treeMap = u.f294j;
            synchronized (treeMap) {
                Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i5));
                if (ceilingEntry == null) {
                    Unit unit = Unit.a;
                    u uVar = new u(i5, null);
                    uVar.e(str, i5);
                    return uVar;
                }
                treeMap.remove(ceilingEntry.getKey());
                u uVar2 = (u) ceilingEntry.getValue();
                uVar2.e(str, i5);
                Intrinsics.checkNotNullExpressionValue(uVar2, "sqliteQuery");
                return uVar2;
            }
        }

        public final void b() {
            TreeMap treeMap = u.f294j;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator it = treeMap.descendingKeySet().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "queryPool.descendingKeySet().iterator()");
            while (true) {
                int i5 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i5;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ u(int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i5);
    }

    public static final u c(String str, int i5) {
        return f293i.a(str, i5);
    }

    @Override // G0.i
    public void D0(int i5, long j5) {
        this.f301g[i5] = 2;
        this.f297c[i5] = j5;
    }

    @Override // G0.i
    public void K(int i5, String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.f301g[i5] = 4;
        this.f299e[i5] = str;
    }

    @Override // G0.i
    public void K0(int i5, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "value");
        this.f301g[i5] = 5;
        this.f300f[i5] = bArr;
    }

    @Override // G0.j
    public String a() {
        String str = this.f296b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // G0.j
    public void b(G0.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "statement");
        int d5 = d();
        if (1 > d5) {
            return;
        }
        int i5 = 1;
        while (true) {
            int i6 = this.f301g[i5];
            if (i6 == 1) {
                iVar.y1(i5);
            } else if (i6 == 2) {
                iVar.D0(i5, this.f297c[i5]);
            } else if (i6 == 3) {
                iVar.g0(i5, this.f298d[i5]);
            } else if (i6 == 4) {
                String str = this.f299e[i5];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                iVar.K(i5, str);
            } else if (i6 == 5) {
                byte[] bArr = this.f300f[i5];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                iVar.K0(i5, bArr);
            }
            if (i5 == d5) {
                return;
            } else {
                i5++;
            }
        }
    }

    public int d() {
        return this.f302h;
    }

    public final void e(String str, int i5) {
        Intrinsics.checkNotNullParameter(str, "query");
        this.f296b = str;
        this.f302h = i5;
    }

    public final void f() {
        TreeMap treeMap = f294j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f295a), this);
            f293i.b();
            Unit unit = Unit.a;
        }
    }

    @Override // G0.i
    public void g0(int i5, double d5) {
        this.f301g[i5] = 3;
        this.f298d[i5] = d5;
    }

    @Override // G0.i
    public void y1(int i5) {
        this.f301g[i5] = 1;
    }

    private u(int i5) {
        this.f295a = i5;
        int i6 = i5 + 1;
        this.f301g = new int[i6];
        this.f297c = new long[i6];
        this.f298d = new double[i6];
        this.f299e = new String[i6];
        this.f300f = new byte[i6][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
