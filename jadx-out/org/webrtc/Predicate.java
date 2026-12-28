package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface Predicate<T> {

    /* renamed from: org.webrtc.Predicate$-CC, reason: invalid class name */
    public abstract /* synthetic */ class CC {
        public static org.webrtc.Predicate a(final org.webrtc.Predicate predicate, final org.webrtc.Predicate predicate2) {
            return new org.webrtc.Predicate() { // from class: org.webrtc.Predicate.2
                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate and(org.webrtc.Predicate predicate3) {
                    return org.webrtc.Predicate.CC.a(this, predicate3);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate negate() {
                    return org.webrtc.Predicate.CC.b(this);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate or(org.webrtc.Predicate predicate3) {
                    return org.webrtc.Predicate.CC.c(this, predicate3);
                }

                @Override // org.webrtc.Predicate
                public boolean test(java.lang.Object obj) {
                    return predicate.test(obj) && predicate2.test(obj);
                }
            };
        }

        public static org.webrtc.Predicate b(final org.webrtc.Predicate predicate) {
            return new org.webrtc.Predicate() { // from class: org.webrtc.Predicate.3
                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate and(org.webrtc.Predicate predicate2) {
                    return org.webrtc.Predicate.CC.a(this, predicate2);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate negate() {
                    return org.webrtc.Predicate.CC.b(this);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate or(org.webrtc.Predicate predicate2) {
                    return org.webrtc.Predicate.CC.c(this, predicate2);
                }

                @Override // org.webrtc.Predicate
                public boolean test(java.lang.Object obj) {
                    return !org.webrtc.Predicate.this.test(obj);
                }
            };
        }

        public static org.webrtc.Predicate c(final org.webrtc.Predicate predicate, final org.webrtc.Predicate predicate2) {
            return new org.webrtc.Predicate() { // from class: org.webrtc.Predicate.1
                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate and(org.webrtc.Predicate predicate3) {
                    return org.webrtc.Predicate.CC.a(this, predicate3);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate negate() {
                    return org.webrtc.Predicate.CC.b(this);
                }

                @Override // org.webrtc.Predicate
                public /* synthetic */ org.webrtc.Predicate or(org.webrtc.Predicate predicate3) {
                    return org.webrtc.Predicate.CC.c(this, predicate3);
                }

                @Override // org.webrtc.Predicate
                public boolean test(java.lang.Object obj) {
                    return predicate.test(obj) || predicate2.test(obj);
                }
            };
        }
    }

    org.webrtc.Predicate<T> and(org.webrtc.Predicate<? super T> predicate);

    org.webrtc.Predicate<T> negate();

    org.webrtc.Predicate<T> or(org.webrtc.Predicate<? super T> predicate);

    boolean test(T t9);
}
