package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class i0 {

    class a implements com.google.crypto.tink.shaded.protobuf.i0.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.shaded.protobuf.AbstractC1818h f21617a;

        a(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
            this.f21617a = abstractC1818h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i0.b
        public byte byteAt(int i9) {
            return this.f21617a.c(i9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i0.b
        public int size() {
            return this.f21617a.size();
        }
    }

    private interface b {
        byte byteAt(int i9);

        int size();
    }

    static java.lang.String a(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        return b(new com.google.crypto.tink.shaded.protobuf.i0.a(abstractC1818h));
    }

    static java.lang.String b(com.google.crypto.tink.shaded.protobuf.i0.b bVar) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(bVar.size());
        for (int i9 = 0; i9 < bVar.size(); i9++) {
            byte byteAt = bVar.byteAt(i9);
            if (byteAt == 34) {
                sb.append("\\\"");
            } else if (byteAt == 39) {
                sb.append("\\'");
            } else if (byteAt != 92) {
                switch (byteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (byteAt < 32 || byteAt > 126) {
                            sb.append('\\');
                            sb.append((char) (((byteAt >>> 6) & 3) + 48));
                            sb.append((char) (((byteAt >>> 3) & 7) + 48));
                            sb.append((char) ((byteAt & 7) + 48));
                            break;
                        } else {
                            sb.append((char) byteAt);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    static java.lang.String c(java.lang.String str) {
        return a(com.google.crypto.tink.shaded.protobuf.AbstractC1818h.h(str));
    }
}
