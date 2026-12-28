package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class n0 extends java.util.AbstractList implements com.google.crypto.tink.shaded.protobuf.D, java.util.RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.shaded.protobuf.D f21639a;

    class a implements java.util.ListIterator {

        /* renamed from: a, reason: collision with root package name */
        java.util.ListIterator f21640a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f21641b;

        a(int i9) {
            this.f21641b = i9;
            this.f21640a = com.google.crypto.tink.shaded.protobuf.n0.this.f21639a.listIterator(i9);
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(java.lang.String str) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.lang.String next() {
            return (java.lang.String) this.f21640a.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.lang.String previous() {
            return (java.lang.String) this.f21640a.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(java.lang.String str) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f21640a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f21640a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f21640a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f21640a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    class b implements java.util.Iterator {

        /* renamed from: a, reason: collision with root package name */
        java.util.Iterator f21643a;

        b() {
            this.f21643a = com.google.crypto.tink.shaded.protobuf.n0.this.f21639a.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.String next() {
            return (java.lang.String) this.f21643a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f21643a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public n0(com.google.crypto.tink.shaded.protobuf.D d9) {
        this.f21639a = d9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public void J1(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public java.lang.String get(int i9) {
        return (java.lang.String) this.f21639a.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public java.lang.Object getRaw(int i9) {
        return this.f21639a.getRaw(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public java.util.List getUnderlyingElements() {
        return this.f21639a.getUnderlyingElements();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public com.google.crypto.tink.shaded.protobuf.D getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator iterator() {
        return new com.google.crypto.tink.shaded.protobuf.n0.b();
    }

    @Override // java.util.AbstractList, java.util.List
    public java.util.ListIterator listIterator(int i9) {
        return new com.google.crypto.tink.shaded.protobuf.n0.a(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21639a.size();
    }
}
