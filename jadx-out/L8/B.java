package L8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class B implements L8.A {

    /* renamed from: a, reason: collision with root package name */
    private static final L8.A f2116a = new L8.B();

    B() {
    }

    static java.lang.annotation.Annotation[] a(java.lang.annotation.Annotation[] annotationArr) {
        if (L8.C.l(annotationArr, L8.A.class)) {
            return annotationArr;
        }
        java.lang.annotation.Annotation[] annotationArr2 = new java.lang.annotation.Annotation[annotationArr.length + 1];
        annotationArr2[0] = f2116a;
        java.lang.System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public java.lang.Class annotationType() {
        return L8.A.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(java.lang.Object obj) {
        return obj instanceof L8.A;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public java.lang.String toString() {
        return "@" + L8.A.class.getName() + "()";
    }
}
