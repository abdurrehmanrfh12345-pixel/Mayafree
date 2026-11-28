package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* renamed from: kp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5419kp0 extends AbstractC4668hp0 {
    public long Q;
    public final /* synthetic */ C2872af R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5419kp0(C2872af c2872af, long j) {
        super(c2872af);
        this.R = c2872af;
        this.Q = j;
        if (j == 0) {
            c();
        }
    }

    @Override // defpackage.AbstractC4668hp0, defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        if (!(!this.O)) {
            throw new IllegalStateException("closed".toString());
        }
        long j2 = this.Q;
        if (j2 == 0) {
            return -1L;
        }
        long X = super.X(c1945Ss, Math.min(j2, j));
        if (X == -1) {
            ((WE1) this.R.c).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            c();
            throw protocolException;
        }
        long j3 = this.Q - X;
        this.Q = j3;
        if (j3 == 0) {
            c();
        }
        return X;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.O) {
            return;
        }
        if (this.Q != 0) {
            try {
                z = AbstractC1013Js2.u(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                ((WE1) this.R.c).k();
                c();
            }
        }
        this.O = true;
    }
}
