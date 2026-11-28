package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* renamed from: Ap0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0063Ap0 implements Closeable {
    public static final C8585xU1 o0;
    public final AbstractC6669pp0 O;
    public final String Q;
    public int R;
    public int S;
    public boolean T;
    public final C6885qg2 U;
    public final C6635pg2 V;
    public final C6635pg2 W;
    public final C6635pg2 X;
    public final C7562tO2 Y;
    public long Z;
    public long a0;
    public long b0;
    public long c0;
    public long d0;
    public final C8585xU1 e0;
    public C8585xU1 f0;
    public long g0;
    public long h0;
    public long i0;
    public long j0;
    public final Socket k0;
    public final C0895Ip0 l0;
    public final C7668tp0 m0;
    public final LinkedHashSet n0;
    public final boolean N = true;
    public final LinkedHashMap P = new LinkedHashMap();

    static {
        C8585xU1 c8585xU1 = new C8585xU1();
        c8585xU1.b(7, 65535);
        c8585xU1.b(5, 16384);
        o0 = c8585xU1;
    }

    public C0063Ap0(C6169np0 c6169np0) {
        this.O = (AbstractC6669pp0) c6169np0.T;
        String str = (String) c6169np0.Q;
        str = str == null ? null : str;
        this.Q = str;
        this.S = 3;
        C6885qg2 c6885qg2 = (C6885qg2) c6169np0.O;
        this.U = c6885qg2;
        C6635pg2 f = c6885qg2.f();
        this.V = f;
        this.W = c6885qg2.f();
        this.X = c6885qg2.f();
        this.Y = C7562tO2.V;
        C8585xU1 c8585xU1 = new C8585xU1();
        c8585xU1.b(7, 16777216);
        this.e0 = c8585xU1;
        this.f0 = o0;
        this.j0 = r3.a();
        Socket socket = (Socket) c6169np0.P;
        this.k0 = socket == null ? null : socket;
        InterfaceC5183jt interfaceC5183jt = (InterfaceC5183jt) c6169np0.S;
        this.l0 = new C0895Ip0(interfaceC5183jt == null ? null : interfaceC5183jt, true);
        InterfaceC5434kt interfaceC5434kt = (InterfaceC5434kt) c6169np0.R;
        this.m0 = new C7668tp0(this, new C0375Dp0(interfaceC5434kt != null ? interfaceC5434kt : null, true));
        this.n0 = new LinkedHashSet();
        int i = c6169np0.N;
        if (i != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            f.c(new C8918yp0(AbstractC5894mj.j(str, " ping"), this, nanos, 0), nanos);
        }
    }

    public final void D(int i, int i2) {
        this.V.c(new C7168rp0(this.Q + '[' + i + "] writeSynReset", this, i, i2, 1), 0L);
    }

    public final void G(int i, long j) {
        this.V.c(new C9168zp0(this.Q + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    public final void c(int i, int i2, IOException iOException) {
        int i3;
        Object[] objArr;
        byte[] bArr = AbstractC1013Js2.a;
        try {
            w(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.P.isEmpty()) {
                objArr = this.P.values().toArray(new C0791Hp0[0]);
                this.P.clear();
            } else {
                objArr = null;
            }
        }
        C0791Hp0[] c0791Hp0Arr = (C0791Hp0[]) objArr;
        if (c0791Hp0Arr != null) {
            for (C0791Hp0 c0791Hp0 : c0791Hp0Arr) {
                try {
                    c0791Hp0.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.l0.close();
        } catch (IOException unused3) {
        }
        try {
            this.k0.close();
        } catch (IOException unused4) {
        }
        this.V.e();
        this.W.e();
        this.X.e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c(1, 9, null);
    }

    public final void d(IOException iOException) {
        c(2, 2, iOException);
    }

    public final void flush() {
        this.l0.flush();
    }

    public final synchronized C0791Hp0 g(int i) {
        return (C0791Hp0) this.P.get(Integer.valueOf(i));
    }

    public final synchronized C0791Hp0 m(int i) {
        C0791Hp0 c0791Hp0;
        c0791Hp0 = (C0791Hp0) this.P.remove(Integer.valueOf(i));
        notifyAll();
        return c0791Hp0;
    }

    public final void w(int i) {
        synchronized (this.l0) {
            synchronized (this) {
                if (this.T) {
                    return;
                }
                this.T = true;
                this.l0.m(AbstractC1013Js2.a, this.R, i);
            }
        }
    }

    public final synchronized void y(long j) {
        long j2 = this.g0 + j;
        this.g0 = j2;
        long j3 = j2 - this.h0;
        if (j3 >= this.e0.a() / 2) {
            G(0, j3);
            this.h0 += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.l0.Q);
        r6 = r2;
        r8.i0 += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(int i, boolean z, C1945Ss c1945Ss, long j) {
        int min;
        long j2;
        if (j == 0) {
            this.l0.d(z, i, c1945Ss, 0);
            return;
        }
        loop0: while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j3 = this.i0;
                            long j4 = this.j0;
                            if (j3 < j4) {
                                break;
                            } else if (!this.P.containsKey(Integer.valueOf(i))) {
                                break loop0;
                            } else {
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j -= j2;
            this.l0.d(z && j == 0, i, c1945Ss, min);
        }
    }
}
