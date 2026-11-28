package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: k40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5231k40 extends MediaCodec.Callback {
    public final XB a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public long e = 0;
    public long f = 0;
    public boolean g = false;
    public boolean h = false;
    public boolean i = false;
    public final /* synthetic */ C5731m40 j;

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, XB] */
    public C5231k40(C5731m40 c5731m40) {
        this.j = c5731m40;
        if (!c5731m40.c) {
            this.a = null;
            return;
        }
        int i = KX.a.b(C0410Dy.class) == null ? c5731m40.B : 0;
        C0779Hm0 c0779Hm0 = c5731m40.p;
        ?? obj = new Object();
        obj.b = -1L;
        obj.c = c0779Hm0;
        obj.a = i;
        this.a = obj;
    }

    public final void a(P30 p30, W30 w30, Executor executor) {
        C5731m40 c5731m40 = this.j;
        c5731m40.n.add(p30);
        OJ2.a(OJ2.g(p30.R), new WW(this, p30), c5731m40.h);
        try {
            executor.execute(new RunnableC4731i40(2, w30, p30));
        } catch (RejectedExecutionException unused) {
            p30.close();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        this.j.h.execute(new D7(29, this, codecException));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        this.j.h.execute(new RunnableC3369ce(this, i, 2));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        this.j.h.execute(new RunnableC2976b40(this, bufferInfo, mediaCodec, i));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        this.j.h.execute(new RunnableC4731i40(0, this, mediaFormat));
    }
}
