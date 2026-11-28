package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: Ip0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0895Ip0 implements Closeable {
    public static final Logger T = Logger.getLogger(AbstractC5919mp0.class.getName());
    public final InterfaceC5183jt N;
    public final boolean O;
    public final C1945Ss P;
    public int Q;
    public boolean R;
    public final C3414cp0 S;

    /* JADX WARN: Type inference failed for: r1v1, types: [Ss, java.lang.Object] */
    public C0895Ip0(InterfaceC5183jt interfaceC5183jt, boolean z) {
        this.N = interfaceC5183jt;
        this.O = z;
        ?? obj = new Object();
        this.P = obj;
        this.Q = 16384;
        this.S = new C3414cp0(obj);
    }

    public final void D(int i, long j) {
        while (j > 0) {
            long min = Math.min(this.Q, j);
            j -= min;
            g(i, (int) min, 9, j == 0 ? 4 : 0);
            this.N.j(this.P, min);
        }
    }

    public final synchronized void c(C8585xU1 c8585xU1) {
        try {
            if (this.R) {
                throw new IOException("closed");
            }
            int i = this.Q;
            int i2 = c8585xU1.a;
            if ((i2 & 32) != 0) {
                i = c8585xU1.b[5];
            }
            this.Q = i;
            if (((i2 & 2) != 0 ? c8585xU1.b[1] : -1) != -1) {
                C3414cp0 c3414cp0 = this.S;
                int i3 = (i2 & 2) != 0 ? c8585xU1.b[1] : -1;
                c3414cp0.getClass();
                int min = Math.min(i3, 16384);
                int i4 = c3414cp0.e;
                if (i4 != min) {
                    if (min < i4) {
                        c3414cp0.c = Math.min(c3414cp0.c, min);
                    }
                    c3414cp0.d = true;
                    c3414cp0.e = min;
                    int i5 = c3414cp0.i;
                    if (min < i5) {
                        if (min == 0) {
                            AbstractC6140ni.t(c3414cp0.f, null);
                            c3414cp0.g = c3414cp0.f.length - 1;
                            c3414cp0.h = 0;
                            c3414cp0.i = 0;
                        } else {
                            c3414cp0.a(i5 - min);
                        }
                    }
                }
            }
            g(0, 0, 4, 1);
            this.N.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.R = true;
        this.N.close();
    }

    public final synchronized void d(boolean z, int i, C1945Ss c1945Ss, int i2) {
        if (this.R) {
            throw new IOException("closed");
        }
        g(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            this.N.j(c1945Ss, i2);
        }
    }

    public final synchronized void flush() {
        if (this.R) {
            throw new IOException("closed");
        }
        this.N.flush();
    }

    public final void g(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = T;
        if (logger.isLoggable(level)) {
            logger.fine(AbstractC5919mp0.a(false, i, i2, i3, i4));
        }
        if (i2 > this.Q) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.Q + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("reserved bit set: ", i).toString());
        }
        byte[] bArr = AbstractC1013Js2.a;
        InterfaceC5183jt interfaceC5183jt = this.N;
        interfaceC5183jt.L((i2 >>> 16) & 255);
        interfaceC5183jt.L((i2 >>> 8) & 255);
        interfaceC5183jt.L(i2 & 255);
        interfaceC5183jt.L(i3 & 255);
        interfaceC5183jt.L(i4 & 255);
        interfaceC5183jt.x(i & Reader.READ_DONE);
    }

    public final synchronized void m(byte[] bArr, int i, int i2) {
        try {
            if (this.R) {
                throw new IOException("closed");
            }
            if (AbstractC8195vw.C(i2) == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
            g(0, bArr.length + 8, 7, 0);
            this.N.x(i);
            this.N.x(AbstractC8195vw.C(i2));
            if (!(bArr.length == 0)) {
                this.N.O(bArr);
            }
            this.N.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void w(int i, int i2, boolean z) {
        if (this.R) {
            throw new IOException("closed");
        }
        g(0, 8, 6, z ? 1 : 0);
        this.N.x(i);
        this.N.x(i2);
        this.N.flush();
    }

    public final synchronized void y(int i, int i2) {
        if (this.R) {
            throw new IOException("closed");
        }
        if (AbstractC8195vw.C(i2) == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        g(i, 4, 3, 0);
        this.N.x(AbstractC8195vw.C(i2));
        this.N.flush();
    }

    public final synchronized void z(int i, long j) {
        if (this.R) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        g(i, 4, 8, 0);
        this.N.x((int) j);
        this.N.flush();
    }
}
