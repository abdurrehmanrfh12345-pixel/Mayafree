package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Us, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2153Us implements O30 {
    public final ByteBuffer N;
    public final MediaCodec.BufferInfo O;
    public final C2165Uv P;

    public C2153Us(O30 o30) {
        MediaCodec.BufferInfo Z = o30.Z();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, Z.size, Z.presentationTimeUs, Z.flags);
        this.O = bufferInfo;
        ByteBuffer s = o30.s();
        MediaCodec.BufferInfo Z2 = o30.Z();
        s.position(Z2.offset);
        s.limit(Z2.offset + Z2.size);
        ByteBuffer allocate = ByteBuffer.allocate(Z2.size);
        allocate.order(s.order());
        allocate.put(s);
        allocate.flip();
        this.N = allocate;
        AtomicReference atomicReference = new AtomicReference();
        AbstractC4853iY2.b(new C2049Ts(atomicReference, 0));
        C2165Uv c2165Uv = (C2165Uv) atomicReference.get();
        c2165Uv.getClass();
        this.P = c2165Uv;
    }

    @Override // defpackage.O30
    public final long M() {
        return this.O.presentationTimeUs;
    }

    @Override // defpackage.O30
    public final MediaCodec.BufferInfo Z() {
        return this.O;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.P.b(null);
    }

    @Override // defpackage.O30
    public final boolean e0() {
        return (this.O.flags & 1) != 0;
    }

    @Override // defpackage.O30
    public final ByteBuffer s() {
        return this.N;
    }

    @Override // defpackage.O30
    public final long size() {
        return this.O.size;
    }
}
