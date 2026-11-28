package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class P30 implements O30 {
    public final MediaCodec N;
    public final MediaCodec.BufferInfo O;
    public final int P;
    public final ByteBuffer Q;
    public final C2477Xv R;
    public final C2165Uv S;
    public final AtomicBoolean T = new AtomicBoolean(false);

    public P30(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        mediaCodec.getClass();
        this.N = mediaCodec;
        this.P = i;
        this.Q = mediaCodec.getOutputBuffer(i);
        this.O = bufferInfo;
        AtomicReference atomicReference = new AtomicReference();
        this.R = AbstractC4853iY2.b(new C2049Ts(atomicReference, 1));
        C2165Uv c2165Uv = (C2165Uv) atomicReference.get();
        c2165Uv.getClass();
        this.S = c2165Uv;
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
        C2165Uv c2165Uv = this.S;
        if (this.T.getAndSet(true)) {
            return;
        }
        try {
            this.N.releaseOutputBuffer(this.P, false);
            c2165Uv.b(null);
        } catch (IllegalStateException e) {
            c2165Uv.c(e);
        }
    }

    @Override // defpackage.O30
    public final boolean e0() {
        return (this.O.flags & 1) != 0;
    }

    @Override // defpackage.O30
    public final ByteBuffer s() {
        if (this.T.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
        MediaCodec.BufferInfo bufferInfo = this.O;
        int i = bufferInfo.offset;
        ByteBuffer byteBuffer = this.Q;
        byteBuffer.position(i);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return byteBuffer;
    }

    @Override // defpackage.O30
    public final long size() {
        return this.O.size;
    }
}
