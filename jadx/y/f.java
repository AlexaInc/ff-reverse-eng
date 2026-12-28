package y;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC2517a;
import z.AbstractC2520d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f24040a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f24041b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f24042c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f24043d;

    public f() {
        this(0, 1, null);
    }

    public void a(long j5, Object obj) {
        Object obj2;
        int i5 = this.f24043d;
        if (i5 != 0 && j5 <= this.f24041b[i5 - 1]) {
            j(j5, obj);
            return;
        }
        if (this.f24040a) {
            long[] jArr = this.f24041b;
            if (i5 >= jArr.length) {
                Object[] objArr = this.f24042c;
                int i6 = 0;
                for (int i7 = 0; i7 < i5; i7++) {
                    Object obj3 = objArr[i7];
                    obj2 = g.f24044a;
                    if (obj3 != obj2) {
                        if (i7 != i6) {
                            jArr[i6] = jArr[i7];
                            objArr[i6] = obj3;
                            objArr[i7] = null;
                        }
                        i6++;
                    }
                }
                this.f24040a = false;
                this.f24043d = i6;
            }
        }
        int i8 = this.f24043d;
        if (i8 >= this.f24041b.length) {
            int f5 = AbstractC2517a.f(i8 + 1);
            long[] copyOf = Arrays.copyOf(this.f24041b, f5);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f24041b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f24042c, f5);
            Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f24042c = copyOf2;
        }
        this.f24041b[i8] = j5;
        this.f24042c[i8] = obj;
        this.f24043d = i8 + 1;
    }

    public void b() {
        int i5 = this.f24043d;
        Object[] objArr = this.f24042c;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = null;
        }
        this.f24043d = 0;
        this.f24040a = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public f clone() {
        Object clone = super.clone();
        Intrinsics.d(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        f fVar = (f) clone;
        fVar.f24041b = (long[]) this.f24041b.clone();
        fVar.f24042c = (Object[]) this.f24042c.clone();
        return fVar;
    }

    public Object d(long j5) {
        Object obj;
        int b5 = AbstractC2517a.b(this.f24041b, this.f24043d, j5);
        if (b5 < 0) {
            return null;
        }
        Object obj2 = this.f24042c[b5];
        obj = g.f24044a;
        if (obj2 == obj) {
            return null;
        }
        return this.f24042c[b5];
    }

    public Object f(long j5, Object obj) {
        Object obj2;
        int b5 = AbstractC2517a.b(this.f24041b, this.f24043d, j5);
        if (b5 >= 0) {
            Object obj3 = this.f24042c[b5];
            obj2 = g.f24044a;
            if (obj3 != obj2) {
                return this.f24042c[b5];
            }
        }
        return obj;
    }

    public int g(long j5) {
        Object obj;
        if (this.f24040a) {
            int i5 = this.f24043d;
            long[] jArr = this.f24041b;
            Object[] objArr = this.f24042c;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj2 = objArr[i7];
                obj = g.f24044a;
                if (obj2 != obj) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj2;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f24040a = false;
            this.f24043d = i6;
        }
        return AbstractC2517a.b(this.f24041b, this.f24043d, j5);
    }

    public long h(int i5) {
        Object obj;
        if (!(i5 >= 0 && i5 < this.f24043d)) {
            AbstractC2520d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        if (this.f24040a) {
            int i6 = this.f24043d;
            long[] jArr = this.f24041b;
            Object[] objArr = this.f24042c;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj2 = objArr[i8];
                obj = g.f24044a;
                if (obj2 != obj) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj2;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f24040a = false;
            this.f24043d = i7;
        }
        return this.f24041b[i5];
    }

    public void j(long j5, Object obj) {
        Object obj2;
        Object obj3;
        int b5 = AbstractC2517a.b(this.f24041b, this.f24043d, j5);
        if (b5 >= 0) {
            this.f24042c[b5] = obj;
            return;
        }
        int i5 = ~b5;
        if (i5 < this.f24043d) {
            Object obj4 = this.f24042c[i5];
            obj3 = g.f24044a;
            if (obj4 == obj3) {
                this.f24041b[i5] = j5;
                this.f24042c[i5] = obj;
                return;
            }
        }
        if (this.f24040a) {
            int i6 = this.f24043d;
            long[] jArr = this.f24041b;
            if (i6 >= jArr.length) {
                Object[] objArr = this.f24042c;
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    Object obj5 = objArr[i8];
                    obj2 = g.f24044a;
                    if (obj5 != obj2) {
                        if (i8 != i7) {
                            jArr[i7] = jArr[i8];
                            objArr[i7] = obj5;
                            objArr[i8] = null;
                        }
                        i7++;
                    }
                }
                this.f24040a = false;
                this.f24043d = i7;
                i5 = ~AbstractC2517a.b(this.f24041b, i7, j5);
            }
        }
        int i9 = this.f24043d;
        if (i9 >= this.f24041b.length) {
            int f5 = AbstractC2517a.f(i9 + 1);
            long[] copyOf = Arrays.copyOf(this.f24041b, f5);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f24041b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f24042c, f5);
            Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f24042c = copyOf2;
        }
        int i10 = this.f24043d;
        if (i10 - i5 != 0) {
            long[] jArr2 = this.f24041b;
            int i11 = i5 + 1;
            kotlin.collections.j.h(jArr2, jArr2, i11, i5, i10);
            Object[] objArr2 = this.f24042c;
            kotlin.collections.j.i(objArr2, objArr2, i11, i5, this.f24043d);
        }
        this.f24041b[i5] = j5;
        this.f24042c[i5] = obj;
        this.f24043d++;
    }

    public void k(long j5) {
        Object obj;
        Object obj2;
        int b5 = AbstractC2517a.b(this.f24041b, this.f24043d, j5);
        if (b5 >= 0) {
            Object obj3 = this.f24042c[b5];
            obj = g.f24044a;
            if (obj3 != obj) {
                Object[] objArr = this.f24042c;
                obj2 = g.f24044a;
                objArr[b5] = obj2;
                this.f24040a = true;
            }
        }
    }

    public void p(int i5) {
        Object obj;
        Object obj2;
        Object obj3 = this.f24042c[i5];
        obj = g.f24044a;
        if (obj3 != obj) {
            Object[] objArr = this.f24042c;
            obj2 = g.f24044a;
            objArr[i5] = obj2;
            this.f24040a = true;
        }
    }

    public int q() {
        Object obj;
        if (this.f24040a) {
            int i5 = this.f24043d;
            long[] jArr = this.f24041b;
            Object[] objArr = this.f24042c;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj2 = objArr[i7];
                obj = g.f24044a;
                if (obj2 != obj) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj2;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f24040a = false;
            this.f24043d = i6;
        }
        return this.f24043d;
    }

    public Object s(int i5) {
        Object obj;
        if (!(i5 >= 0 && i5 < this.f24043d)) {
            AbstractC2520d.a("Expected index to be within 0..size()-1, but was " + i5);
        }
        if (this.f24040a) {
            int i6 = this.f24043d;
            long[] jArr = this.f24041b;
            Object[] objArr = this.f24042c;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj2 = objArr[i8];
                obj = g.f24044a;
                if (obj2 != obj) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj2;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f24040a = false;
            this.f24043d = i7;
        }
        return this.f24042c[i5];
    }

    public String toString() {
        if (q() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f24043d * 28);
        sb.append('{');
        int i5 = this.f24043d;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(h(i6));
            sb.append('=');
            Object s5 = s(i6);
            if (s5 != sb) {
                sb.append(s5);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public f(int i5) {
        if (i5 == 0) {
            this.f24041b = AbstractC2517a.f24074b;
            this.f24042c = AbstractC2517a.f24075c;
        } else {
            int f5 = AbstractC2517a.f(i5);
            this.f24041b = new long[f5];
            this.f24042c = new Object[f5];
        }
    }

    public /* synthetic */ f(int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 10 : i5);
    }
}
