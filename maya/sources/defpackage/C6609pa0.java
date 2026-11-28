package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: pa0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6609pa0 implements InterfaceC6994r72 {
    public final LA0 N;
    public long O;
    public boolean P;

    public C6609pa0(LA0 la0, long j) {
        this.N = la0;
        this.O = j;
    }

    @Override // defpackage.InterfaceC6994r72
    public final long X(C1945Ss c1945Ss, long j) {
        long j2;
        long j3;
        long j4;
        int i;
        int i2 = 1;
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        LA0 la0 = this.N;
        long j5 = this.O;
        la0.getClass();
        if (j < 0) {
            throw new IllegalArgumentException(AT0.e(j, "byteCount < 0: ").toString());
        }
        long j6 = j + j5;
        long j7 = j5;
        while (true) {
            if (j7 >= j6) {
                j2 = j5;
                break;
            }
            FR1 V = c1945Ss.V(i2);
            byte[] bArr = V.a;
            int i3 = V.c;
            j2 = j5;
            int min = (int) Math.min(j6 - j7, 8192 - i3);
            synchronized (la0) {
                la0.R.seek(j7);
                i = 0;
                while (true) {
                    if (i >= min) {
                        break;
                    }
                    int read = la0.R.read(bArr, i3, min - i);
                    if (read != -1) {
                        i += read;
                    } else if (i == 0) {
                        i = -1;
                    }
                }
            }
            if (i == -1) {
                if (V.b == V.c) {
                    c1945Ss.N = V.a();
                    IR1.a(V);
                }
                if (j2 == j7) {
                    j4 = -1;
                    j3 = -1;
                }
            } else {
                V.c += i;
                long j8 = i;
                j7 += j8;
                c1945Ss.O += j8;
                j5 = j2;
                i2 = 1;
            }
        }
        j3 = j7 - j2;
        j4 = -1;
        if (j3 != j4) {
            this.O += j3;
        }
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.P) {
            return;
        }
        this.P = true;
        LA0 la0 = this.N;
        ReentrantLock reentrantLock = la0.Q;
        reentrantLock.lock();
        try {
            int i = la0.P - 1;
            la0.P = i;
            if (i == 0) {
                if (la0.O) {
                    synchronized (la0) {
                        la0.R.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.InterfaceC6994r72
    public final C3655dm2 f() {
        return C3655dm2.d;
    }
}
