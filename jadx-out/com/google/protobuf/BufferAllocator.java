package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class BufferAllocator {
    private static final com.google.protobuf.BufferAllocator UNPOOLED = new com.google.protobuf.BufferAllocator() { // from class: com.google.protobuf.BufferAllocator.1
        @Override // com.google.protobuf.BufferAllocator
        public com.google.protobuf.AllocatedBuffer allocateDirectBuffer(int i9) {
            return com.google.protobuf.AllocatedBuffer.wrap(java.nio.ByteBuffer.allocateDirect(i9));
        }

        @Override // com.google.protobuf.BufferAllocator
        public com.google.protobuf.AllocatedBuffer allocateHeapBuffer(int i9) {
            return com.google.protobuf.AllocatedBuffer.wrap(new byte[i9]);
        }
    };

    BufferAllocator() {
    }

    public static com.google.protobuf.BufferAllocator unpooled() {
        return UNPOOLED;
    }

    public abstract com.google.protobuf.AllocatedBuffer allocateDirectBuffer(int i9);

    public abstract com.google.protobuf.AllocatedBuffer allocateHeapBuffer(int i9);
}
