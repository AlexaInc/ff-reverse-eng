package y;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC2517a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f24057a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ int[] f24058b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f24059c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f24060d;

    public j() {
        this(0, 1, null);
    }

    public void a(int i5, Object obj) {
        int i6 = this.f24060d;
        if (i6 != 0 && i5 <= this.f24058b[i6 - 1]) {
            j(i5, obj);
            return;
        }
        if (this.f24057a && i6 >= this.f24058b.length) {
            k.e(this);
        }
        int i7 = this.f24060d;
        if (i7 >= this.f24058b.length) {
            int e5 = AbstractC2517a.e(i7 + 1);
            int[] copyOf = Arrays.copyOf(this.f24058b, e5);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f24058b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f24059c, e5);
            Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f24059c = copyOf2;
        }
        this.f24058b[i7] = i5;
        this.f24059c[i7] = obj;
        this.f24060d = i7 + 1;
    }

    public void b() {
        int i5 = this.f24060d;
        Object[] objArr = this.f24059c;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = null;
        }
        this.f24060d = 0;
        this.f24057a = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public j clone() {
        Object clone = super.clone();
        Intrinsics.d(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        j jVar = (j) clone;
        jVar.f24058b = (int[]) this.f24058b.clone();
        jVar.f24059c = (Object[]) this.f24059c.clone();
        return jVar;
    }

    public Object d(int i5) {
        return k.c(this, i5);
    }

    public Object f(int i5, Object obj) {
        return k.d(this, i5, obj);
    }

    public int g(Object obj) {
        if (this.f24057a) {
            k.e(this);
        }
        int i5 = this.f24060d;
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f24059c[i6] == obj) {
                return i6;
            }
        }
        return -1;
    }

    public int h(int i5) {
        if (this.f24057a) {
            k.e(this);
        }
        return this.f24058b[i5];
    }

    public void j(int i5, Object obj) {
        Object obj2;
        int a5 = AbstractC2517a.a(this.f24058b, this.f24060d, i5);
        if (a5 >= 0) {
            this.f24059c[a5] = obj;
            return;
        }
        int i6 = ~a5;
        if (i6 < this.f24060d) {
            Object obj3 = this.f24059c[i6];
            obj2 = k.f24061a;
            if (obj3 == obj2) {
                this.f24058b[i6] = i5;
                this.f24059c[i6] = obj;
                return;
            }
        }
        if (this.f24057a && this.f24060d >= this.f24058b.length) {
            k.e(this);
            i6 = ~AbstractC2517a.a(this.f24058b, this.f24060d, i5);
        }
        int i7 = this.f24060d;
        if (i7 >= this.f24058b.length) {
            int e5 = AbstractC2517a.e(i7 + 1);
            int[] copyOf = Arrays.copyOf(this.f24058b, e5);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            this.f24058b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f24059c, e5);
            Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, newSize)");
            this.f24059c = copyOf2;
        }
        int i8 = this.f24060d;
        if (i8 - i6 != 0) {
            int[] iArr = this.f24058b;
            int i9 = i6 + 1;
            kotlin.collections.j.g(iArr, iArr, i9, i6, i8);
            Object[] objArr = this.f24059c;
            kotlin.collections.j.i(objArr, objArr, i9, i6, this.f24060d);
        }
        this.f24058b[i6] = i5;
        this.f24059c[i6] = obj;
        this.f24060d++;
    }

    public int k() {
        if (this.f24057a) {
            k.e(this);
        }
        return this.f24060d;
    }

    public Object p(int i5) {
        if (this.f24057a) {
            k.e(this);
        }
        return this.f24059c[i5];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f24060d * 28);
        sb.append('{');
        int i5 = this.f24060d;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(h(i6));
            sb.append('=');
            Object p5 = p(i6);
            if (p5 != this) {
                sb.append(p5);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "buffer.toString()");
        return sb2;
    }

    public j(int i5) {
        if (i5 == 0) {
            this.f24058b = AbstractC2517a.f24073a;
            this.f24059c = AbstractC2517a.f24075c;
        } else {
            int e5 = AbstractC2517a.e(i5);
            this.f24058b = new int[e5];
            this.f24059c = new Object[e5];
        }
    }

    public /* synthetic */ j(int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 10 : i5);
    }
}
