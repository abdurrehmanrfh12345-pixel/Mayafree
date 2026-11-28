package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class QE1 implements Runnable {
    public final InterfaceC1853Rv N;
    public volatile AtomicInteger O = new AtomicInteger(0);
    public final /* synthetic */ TE1 P;

    public QE1(TE1 te1, InterfaceC1853Rv interfaceC1853Rv) {
        this.P = te1;
        this.N = interfaceC1853Rv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8861yb c8861yb;
        String str = "OkHttp " + this.P.O.a.f();
        TE1 te1 = this.P;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(str);
        try {
            te1.S.i();
            boolean z = false;
            try {
                try {
                    try {
                        this.N.l(te1.h());
                        c8861yb = te1.N.N;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            C6948qw1 c6948qw1 = C6948qw1.a;
                            C6948qw1 c6948qw12 = C6948qw1.a;
                            String str2 = "Callback failure for " + TE1.a(te1);
                            c6948qw12.getClass();
                            C6948qw1.i(4, str2, e);
                        } else {
                            this.N.h(e);
                        }
                        c8861yb = te1.N.N;
                        c8861yb.e(this);
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        te1.d();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            AbstractC4817iP2.c(iOException, th);
                            this.N.h(iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    te1.N.N.e(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            c8861yb.e(this);
        } finally {
            currentThread.setName(name);
        }
    }
}
