package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: oa0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6359oa0 implements InterfaceC4856iZ1 {
    public final LA0 N;
    public long O;
    public boolean P;

    public C6359oa0(LA0 la0, long j) {
        this.N = la0;
        this.O = j;
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // defpackage.InterfaceC4856iZ1
    public final C3655dm2 f() {
        return C3655dm2.d;
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Flushable
    public final void flush() {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        LA0 la0 = this.N;
        synchronized (la0) {
            la0.R.getFD().sync();
        }
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final void j(C1945Ss c1945Ss, long j) {
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        LA0 la0 = this.N;
        long j2 = this.O;
        la0.getClass();
        AbstractC6890qi.b(c1945Ss.O, 0L, j);
        long j3 = j2 + j;
        while (j2 < j3) {
            FR1 fr1 = c1945Ss.N;
            int min = (int) Math.min(j3 - j2, fr1.c - fr1.b);
            byte[] bArr = fr1.a;
            int i = fr1.b;
            synchronized (la0) {
                la0.R.seek(j2);
                la0.R.write(bArr, i, min);
            }
            int i2 = fr1.b + min;
            fr1.b = i2;
            long j4 = min;
            j2 += j4;
            c1945Ss.O -= j4;
            if (i2 == fr1.c) {
                c1945Ss.N = fr1.a();
                IR1.a(fr1);
            }
        }
        this.O += j;
    }
}
