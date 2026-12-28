package C8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d implements C8.b {

    public static class b extends C8.d {

        /* renamed from: g, reason: collision with root package name */
        java.math.BigInteger f509g;

        /* renamed from: h, reason: collision with root package name */
        java.math.BigInteger f510h;

        /* renamed from: i, reason: collision with root package name */
        java.math.BigInteger f511i;

        b(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, java.math.BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                throw new java.lang.IllegalArgumentException("x value invalid in Fp field element");
            }
            this.f509g = bigInteger;
            this.f510h = bigInteger2;
            this.f511i = bigInteger3;
        }

        static java.math.BigInteger s(java.math.BigInteger bigInteger) {
            int bitLength = bigInteger.bitLength();
            if (bitLength < 96 || bigInteger.shiftRight(bitLength - 64).longValue() != -1) {
                return null;
            }
            return C8.b.f481b.shiftLeft(bitLength).subtract(bigInteger);
        }

        private C8.d t(C8.d dVar) {
            if (dVar.n().equals(this)) {
                return dVar;
            }
            return null;
        }

        private java.math.BigInteger[] u(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, java.math.BigInteger bigInteger3) {
            int bitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            java.math.BigInteger bigInteger4 = C8.b.f481b;
            java.math.BigInteger bigInteger5 = bigInteger;
            java.math.BigInteger bigInteger6 = bigInteger4;
            java.math.BigInteger bigInteger7 = C8.b.f482c;
            java.math.BigInteger bigInteger8 = bigInteger6;
            for (int i9 = bitLength - 1; i9 >= lowestSetBit + 1; i9--) {
                bigInteger4 = z(bigInteger4, bigInteger8);
                if (bigInteger3.testBit(i9)) {
                    bigInteger8 = z(bigInteger4, bigInteger2);
                    bigInteger6 = z(bigInteger6, bigInteger5);
                    bigInteger7 = A(bigInteger5.multiply(bigInteger7).subtract(bigInteger.multiply(bigInteger4)));
                    bigInteger5 = A(bigInteger5.multiply(bigInteger5).subtract(bigInteger8.shiftLeft(1)));
                } else {
                    java.math.BigInteger A9 = A(bigInteger6.multiply(bigInteger7).subtract(bigInteger4));
                    java.math.BigInteger A10 = A(bigInteger5.multiply(bigInteger7).subtract(bigInteger.multiply(bigInteger4)));
                    bigInteger7 = A(bigInteger7.multiply(bigInteger7).subtract(bigInteger4.shiftLeft(1)));
                    bigInteger5 = A10;
                    bigInteger6 = A9;
                    bigInteger8 = bigInteger4;
                }
            }
            java.math.BigInteger z9 = z(bigInteger4, bigInteger8);
            java.math.BigInteger z10 = z(z9, bigInteger2);
            java.math.BigInteger A11 = A(bigInteger6.multiply(bigInteger7).subtract(z9));
            java.math.BigInteger A12 = A(bigInteger5.multiply(bigInteger7).subtract(bigInteger.multiply(z9)));
            java.math.BigInteger z11 = z(z9, z10);
            for (int i10 = 1; i10 <= lowestSetBit; i10++) {
                A11 = z(A11, A12);
                A12 = A(A12.multiply(A12).subtract(z11.shiftLeft(1)));
                z11 = z(z11, z11);
            }
            return new java.math.BigInteger[]{A11, A12};
        }

        protected java.math.BigInteger A(java.math.BigInteger bigInteger) {
            if (this.f510h == null) {
                return bigInteger.mod(this.f509g);
            }
            boolean z9 = bigInteger.signum() < 0;
            if (z9) {
                bigInteger = bigInteger.abs();
            }
            int bitLength = this.f509g.bitLength();
            boolean equals = this.f510h.equals(C8.b.f481b);
            while (bigInteger.bitLength() > bitLength + 1) {
                java.math.BigInteger shiftRight = bigInteger.shiftRight(bitLength);
                java.math.BigInteger subtract = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
                if (!equals) {
                    shiftRight = shiftRight.multiply(this.f510h);
                }
                bigInteger = shiftRight.add(subtract);
            }
            while (bigInteger.compareTo(this.f509g) >= 0) {
                bigInteger = bigInteger.subtract(this.f509g);
            }
            return (!z9 || bigInteger.signum() == 0) ? bigInteger : this.f509g.subtract(bigInteger);
        }

        protected java.math.BigInteger B(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
            java.math.BigInteger subtract = bigInteger.subtract(bigInteger2);
            return subtract.signum() < 0 ? subtract.add(this.f509g) : subtract;
        }

        @Override // C8.d
        public C8.d a(C8.d dVar) {
            return new C8.d.b(this.f509g, this.f510h, v(this.f511i, dVar.r()));
        }

        @Override // C8.d
        public C8.d b() {
            java.math.BigInteger add = this.f511i.add(C8.b.f481b);
            if (add.compareTo(this.f509g) == 0) {
                add = C8.b.f480a;
            }
            return new C8.d.b(this.f509g, this.f510h, add);
        }

        @Override // C8.d
        public C8.d d(C8.d dVar) {
            return new C8.d.b(this.f509g, this.f510h, z(this.f511i, y(dVar.r())));
        }

        @Override // C8.d
        public int e() {
            return this.f509g.bitLength();
        }

        public boolean equals(java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C8.d.b)) {
                return false;
            }
            C8.d.b bVar = (C8.d.b) obj;
            return this.f509g.equals(bVar.f509g) && this.f511i.equals(bVar.f511i);
        }

        @Override // C8.d
        public C8.d f() {
            return new C8.d.b(this.f509g, this.f510h, y(this.f511i));
        }

        public int hashCode() {
            return this.f509g.hashCode() ^ this.f511i.hashCode();
        }

        @Override // C8.d
        public C8.d i(C8.d dVar) {
            return new C8.d.b(this.f509g, this.f510h, z(this.f511i, dVar.r()));
        }

        @Override // C8.d
        public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
            java.math.BigInteger bigInteger = this.f511i;
            java.math.BigInteger r9 = dVar.r();
            java.math.BigInteger r10 = dVar2.r();
            java.math.BigInteger r11 = dVar3.r();
            return new C8.d.b(this.f509g, this.f510h, A(bigInteger.multiply(r9).subtract(r10.multiply(r11))));
        }

        @Override // C8.d
        public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
            java.math.BigInteger bigInteger = this.f511i;
            java.math.BigInteger r9 = dVar.r();
            java.math.BigInteger r10 = dVar2.r();
            java.math.BigInteger r11 = dVar3.r();
            return new C8.d.b(this.f509g, this.f510h, A(bigInteger.multiply(r9).add(r10.multiply(r11))));
        }

        @Override // C8.d
        public C8.d l() {
            if (this.f511i.signum() == 0) {
                return this;
            }
            java.math.BigInteger bigInteger = this.f509g;
            return new C8.d.b(bigInteger, this.f510h, bigInteger.subtract(this.f511i));
        }

        @Override // C8.d
        public C8.d m() {
            if (h() || g()) {
                return this;
            }
            if (!this.f509g.testBit(0)) {
                throw new java.lang.RuntimeException("not done yet");
            }
            if (this.f509g.testBit(1)) {
                java.math.BigInteger add = this.f509g.shiftRight(2).add(C8.b.f481b);
                java.math.BigInteger bigInteger = this.f509g;
                return t(new C8.d.b(bigInteger, this.f510h, this.f511i.modPow(add, bigInteger)));
            }
            if (this.f509g.testBit(2)) {
                java.math.BigInteger modPow = this.f511i.modPow(this.f509g.shiftRight(3), this.f509g);
                java.math.BigInteger z9 = z(modPow, this.f511i);
                if (z(z9, modPow).equals(C8.b.f481b)) {
                    return t(new C8.d.b(this.f509g, this.f510h, z9));
                }
                return t(new C8.d.b(this.f509g, this.f510h, z(z9, C8.b.f482c.modPow(this.f509g.shiftRight(2), this.f509g))));
            }
            java.math.BigInteger shiftRight = this.f509g.shiftRight(1);
            java.math.BigInteger modPow2 = this.f511i.modPow(shiftRight, this.f509g);
            java.math.BigInteger bigInteger2 = C8.b.f481b;
            if (!modPow2.equals(bigInteger2)) {
                return null;
            }
            java.math.BigInteger bigInteger3 = this.f511i;
            java.math.BigInteger w9 = w(w(bigInteger3));
            java.math.BigInteger add2 = shiftRight.add(bigInteger2);
            java.math.BigInteger subtract = this.f509g.subtract(bigInteger2);
            java.util.Random random = new java.util.Random();
            while (true) {
                java.math.BigInteger bigInteger4 = new java.math.BigInteger(this.f509g.bitLength(), random);
                if (bigInteger4.compareTo(this.f509g) < 0 && A(bigInteger4.multiply(bigInteger4).subtract(w9)).modPow(shiftRight, this.f509g).equals(subtract)) {
                    java.math.BigInteger[] u9 = u(bigInteger4, bigInteger3, add2);
                    java.math.BigInteger bigInteger5 = u9[0];
                    java.math.BigInteger bigInteger6 = u9[1];
                    if (z(bigInteger6, bigInteger6).equals(w9)) {
                        return new C8.d.b(this.f509g, this.f510h, x(bigInteger6));
                    }
                    if (!bigInteger5.equals(C8.b.f481b) && !bigInteger5.equals(subtract)) {
                        return null;
                    }
                }
            }
        }

        @Override // C8.d
        public C8.d n() {
            java.math.BigInteger bigInteger = this.f509g;
            java.math.BigInteger bigInteger2 = this.f510h;
            java.math.BigInteger bigInteger3 = this.f511i;
            return new C8.d.b(bigInteger, bigInteger2, z(bigInteger3, bigInteger3));
        }

        @Override // C8.d
        public C8.d o(C8.d dVar, C8.d dVar2) {
            java.math.BigInteger bigInteger = this.f511i;
            java.math.BigInteger r9 = dVar.r();
            java.math.BigInteger r10 = dVar2.r();
            return new C8.d.b(this.f509g, this.f510h, A(bigInteger.multiply(bigInteger).add(r9.multiply(r10))));
        }

        @Override // C8.d
        public C8.d p(C8.d dVar) {
            return new C8.d.b(this.f509g, this.f510h, B(this.f511i, dVar.r()));
        }

        @Override // C8.d
        public java.math.BigInteger r() {
            return this.f511i;
        }

        protected java.math.BigInteger v(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
            java.math.BigInteger add = bigInteger.add(bigInteger2);
            return add.compareTo(this.f509g) >= 0 ? add.subtract(this.f509g) : add;
        }

        protected java.math.BigInteger w(java.math.BigInteger bigInteger) {
            java.math.BigInteger shiftLeft = bigInteger.shiftLeft(1);
            return shiftLeft.compareTo(this.f509g) >= 0 ? shiftLeft.subtract(this.f509g) : shiftLeft;
        }

        protected java.math.BigInteger x(java.math.BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f509g.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        protected java.math.BigInteger y(java.math.BigInteger bigInteger) {
            int e9 = e();
            int i9 = (e9 + 31) >> 5;
            int[] n9 = I8.m.n(e9, this.f509g);
            int[] n10 = I8.m.n(e9, bigInteger);
            int[] i10 = I8.m.i(i9);
            I8.b.d(n9, n10, i10);
            return I8.m.O(i9, i10);
        }

        protected java.math.BigInteger z(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
            return A(bigInteger.multiply(bigInteger2));
        }
    }

    public abstract C8.d a(C8.d dVar);

    public abstract C8.d b();

    public int c() {
        return r().bitLength();
    }

    public abstract C8.d d(C8.d dVar);

    public abstract int e();

    public abstract C8.d f();

    public boolean g() {
        return c() == 1;
    }

    public boolean h() {
        return r().signum() == 0;
    }

    public abstract C8.d i(C8.d dVar);

    public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return i(dVar).p(dVar2.i(dVar3));
    }

    public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
        return i(dVar).a(dVar2.i(dVar3));
    }

    public abstract C8.d l();

    public abstract C8.d m();

    public abstract C8.d n();

    public C8.d o(C8.d dVar, C8.d dVar2) {
        return n().a(dVar.i(dVar2));
    }

    public abstract C8.d p(C8.d dVar);

    public boolean q() {
        return r().testBit(0);
    }

    public abstract java.math.BigInteger r();

    public java.lang.String toString() {
        return r().toString(16);
    }

    public static class a extends C8.d {

        /* renamed from: g, reason: collision with root package name */
        private int f505g;

        /* renamed from: h, reason: collision with root package name */
        private int f506h;

        /* renamed from: i, reason: collision with root package name */
        private int[] f507i;

        /* renamed from: j, reason: collision with root package name */
        private C8.h f508j;

        public a(int i9, int i10, int i11, int i12, java.math.BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i9) {
                throw new java.lang.IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i11 == 0 && i12 == 0) {
                this.f505g = 2;
                this.f507i = new int[]{i10};
            } else {
                if (i11 >= i12) {
                    throw new java.lang.IllegalArgumentException("k2 must be smaller than k3");
                }
                if (i11 <= 0) {
                    throw new java.lang.IllegalArgumentException("k2 must be larger than 0");
                }
                this.f505g = 3;
                this.f507i = new int[]{i10, i11, i12};
            }
            this.f506h = i9;
            this.f508j = new C8.h(bigInteger);
        }

        public static void s(C8.d dVar, C8.d dVar2) {
            if (!(dVar instanceof C8.d.a) || !(dVar2 instanceof C8.d.a)) {
                throw new java.lang.IllegalArgumentException("Field elements are not both instances of ECFieldElement.F2m");
            }
            C8.d.a aVar = (C8.d.a) dVar;
            C8.d.a aVar2 = (C8.d.a) dVar2;
            if (aVar.f505g != aVar2.f505g) {
                throw new java.lang.IllegalArgumentException("One of the F2m field elements has incorrect representation");
            }
            if (aVar.f506h != aVar2.f506h || !J8.a.b(aVar.f507i, aVar2.f507i)) {
                throw new java.lang.IllegalArgumentException("Field elements are not elements of the same field F2m");
            }
        }

        @Override // C8.d
        public C8.d a(C8.d dVar) {
            C8.h hVar = (C8.h) this.f508j.clone();
            hVar.g(((C8.d.a) dVar).f508j, 0);
            return new C8.d.a(this.f506h, this.f507i, hVar);
        }

        @Override // C8.d
        public C8.d b() {
            return new C8.d.a(this.f506h, this.f507i, this.f508j.d());
        }

        @Override // C8.d
        public int c() {
            return this.f508j.p();
        }

        @Override // C8.d
        public C8.d d(C8.d dVar) {
            return i(dVar.f());
        }

        @Override // C8.d
        public int e() {
            return this.f506h;
        }

        public boolean equals(java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C8.d.a)) {
                return false;
            }
            C8.d.a aVar = (C8.d.a) obj;
            return this.f506h == aVar.f506h && this.f505g == aVar.f505g && J8.a.b(this.f507i, aVar.f507i) && this.f508j.equals(aVar.f508j);
        }

        @Override // C8.d
        public C8.d f() {
            int i9 = this.f506h;
            int[] iArr = this.f507i;
            return new C8.d.a(i9, iArr, this.f508j.B(i9, iArr));
        }

        @Override // C8.d
        public boolean g() {
            return this.f508j.y();
        }

        @Override // C8.d
        public boolean h() {
            return this.f508j.A();
        }

        public int hashCode() {
            return (this.f508j.hashCode() ^ this.f506h) ^ J8.a.i(this.f507i);
        }

        @Override // C8.d
        public C8.d i(C8.d dVar) {
            int i9 = this.f506h;
            int[] iArr = this.f507i;
            return new C8.d.a(i9, iArr, this.f508j.D(((C8.d.a) dVar).f508j, i9, iArr));
        }

        @Override // C8.d
        public C8.d j(C8.d dVar, C8.d dVar2, C8.d dVar3) {
            return k(dVar, dVar2, dVar3);
        }

        @Override // C8.d
        public C8.d k(C8.d dVar, C8.d dVar2, C8.d dVar3) {
            C8.h hVar = this.f508j;
            C8.h hVar2 = ((C8.d.a) dVar).f508j;
            C8.h hVar3 = ((C8.d.a) dVar2).f508j;
            C8.h hVar4 = ((C8.d.a) dVar3).f508j;
            C8.h H9 = hVar.H(hVar2, this.f506h, this.f507i);
            C8.h H10 = hVar3.H(hVar4, this.f506h, this.f507i);
            if (H9 == hVar || H9 == hVar2) {
                H9 = (C8.h) H9.clone();
            }
            H9.g(H10, 0);
            H9.J(this.f506h, this.f507i);
            return new C8.d.a(this.f506h, this.f507i, H9);
        }

        @Override // C8.d
        public C8.d m() {
            return (this.f508j.A() || this.f508j.y()) ? this : t(this.f506h - 1);
        }

        @Override // C8.d
        public C8.d n() {
            int i9 = this.f506h;
            int[] iArr = this.f507i;
            return new C8.d.a(i9, iArr, this.f508j.F(i9, iArr));
        }

        @Override // C8.d
        public C8.d o(C8.d dVar, C8.d dVar2) {
            C8.h hVar = this.f508j;
            C8.h hVar2 = ((C8.d.a) dVar).f508j;
            C8.h hVar3 = ((C8.d.a) dVar2).f508j;
            C8.h T8 = hVar.T(this.f506h, this.f507i);
            C8.h H9 = hVar2.H(hVar3, this.f506h, this.f507i);
            if (T8 == hVar) {
                T8 = (C8.h) T8.clone();
            }
            T8.g(H9, 0);
            T8.J(this.f506h, this.f507i);
            return new C8.d.a(this.f506h, this.f507i, T8);
        }

        @Override // C8.d
        public C8.d p(C8.d dVar) {
            return a(dVar);
        }

        @Override // C8.d
        public boolean q() {
            return this.f508j.W();
        }

        @Override // C8.d
        public java.math.BigInteger r() {
            return this.f508j.X();
        }

        public C8.d t(int i9) {
            if (i9 < 1) {
                return this;
            }
            int i10 = this.f506h;
            int[] iArr = this.f507i;
            return new C8.d.a(i10, iArr, this.f508j.G(i9, i10, iArr));
        }

        private a(int i9, int[] iArr, C8.h hVar) {
            this.f506h = i9;
            this.f505g = iArr.length == 1 ? 2 : 3;
            this.f507i = iArr;
            this.f508j = hVar;
        }

        @Override // C8.d
        public C8.d l() {
            return this;
        }
    }
}
