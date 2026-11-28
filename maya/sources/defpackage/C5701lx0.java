package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: lx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5701lx0 {
    public final MediaCodec a;
    public final int b;
    public final ByteBuffer c;
    public final C2477Xv d;
    public final C2165Uv e;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public long g = 0;
    public boolean h = false;

    public C5701lx0(MediaCodec mediaCodec, int i) {
        mediaCodec.getClass();
        this.a = mediaCodec;
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        this.b = i;
        this.c = mediaCodec.getInputBuffer(i);
        AtomicReference atomicReference = new AtomicReference();
        this.d = AbstractC4853iY2.b(new C2049Ts(atomicReference, 4));
        C2165Uv c2165Uv = (C2165Uv) atomicReference.get();
        c2165Uv.getClass();
        this.e = c2165Uv;
    }

    public final void a() {
        C2165Uv c2165Uv = this.e;
        if (this.f.getAndSet(true)) {
            return;
        }
        try {
            this.a.queueInputBuffer(this.b, 0, 0, 0L, 0);
            c2165Uv.b(null);
        } catch (IllegalStateException e) {
            c2165Uv.c(e);
        }
    }

    public final void b() {
        C2165Uv c2165Uv = this.e;
        ByteBuffer byteBuffer = this.c;
        if (this.f.getAndSet(true)) {
            return;
        }
        try {
            this.a.queueInputBuffer(this.b, byteBuffer.position(), byteBuffer.limit(), this.g, this.h ? 4 : 0);
            c2165Uv.b(null);
        } catch (IllegalStateException e) {
            c2165Uv.c(e);
        }
    }
}
