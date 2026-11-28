package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class TE1 implements Cloneable {
    public final C0868Ii1 N;
    public final PJ1 O;
    public final boolean P;
    public final U00 Q;
    public final C3841eW2 R;
    public final SE1 S;
    public final AtomicBoolean T;
    public Object U;
    public O50 V;
    public WE1 W;
    public boolean X;
    public M50 Y;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public volatile boolean c0;
    public volatile M50 d0;
    public volatile WE1 e0;

    public TE1(C0868Ii1 c0868Ii1, PJ1 pj1, boolean z) {
        this.N = c0868Ii1;
        this.O = pj1;
        this.P = z;
        this.Q = (U00) c0868Ii1.O.O;
        this.R = (C3841eW2) c0868Ii1.R.N;
        SE1 se1 = new SE1(this);
        se1.g(c0868Ii1.j0, TimeUnit.MILLISECONDS);
        this.S = se1;
        this.T = new AtomicBoolean();
        this.b0 = true;
    }

    public static final String a(TE1 te1) {
        StringBuilder sb = new StringBuilder();
        sb.append(te1.c0 ? "canceled " : "");
        sb.append(te1.P ? "web socket" : "call");
        sb.append(" to ");
        sb.append(te1.O.a.f());
        return sb.toString();
    }

    public final void b(WE1 we1) {
        byte[] bArr = AbstractC1013Js2.a;
        if (this.W != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.W = we1;
        we1.p.add(new RE1(this, this.U));
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket k;
        byte[] bArr = AbstractC1013Js2.a;
        WE1 we1 = this.W;
        if (we1 != null) {
            synchronized (we1) {
                k = k();
            }
            if (this.W == null) {
                if (k != null) {
                    AbstractC1013Js2.e(k);
                }
                this.R.getClass();
            } else if (k != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        if (!this.X && this.S.j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            this.R.getClass();
        } else {
            this.R.getClass();
        }
        return interruptedIOException;
    }

    public final Object clone() {
        return new TE1(this.N, this.O, this.P);
    }

    public final void d() {
        Socket socket;
        if (this.c0) {
            return;
        }
        this.c0 = true;
        M50 m50 = this.d0;
        if (m50 != null) {
            ((N50) m50.g).cancel();
        }
        WE1 we1 = this.e0;
        if (we1 != null && (socket = we1.c) != null) {
            AbstractC1013Js2.e(socket);
        }
        this.R.getClass();
    }

    public final void e(InterfaceC1853Rv interfaceC1853Rv) {
        QE1 qe1;
        if (!this.T.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        C6948qw1 c6948qw1 = C6948qw1.a;
        this.U = C6948qw1.a.g();
        this.R.getClass();
        C8861yb c8861yb = this.N.N;
        QE1 qe12 = new QE1(this, interfaceC1853Rv);
        synchronized (c8861yb) {
            ((ArrayDeque) c8861yb.P).add(qe12);
            if (!this.P) {
                String str = this.O.a.d;
                Iterator it = ((ArrayDeque) c8861yb.Q).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) c8861yb.P).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                qe1 = null;
                                break;
                            } else {
                                qe1 = (QE1) it2.next();
                                if (TX2.b(qe1.P.O.a.d, str)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        qe1 = (QE1) it.next();
                        if (TX2.b(qe1.P.O.a.d, str)) {
                            break;
                        }
                    }
                }
                if (qe1 != null) {
                    qe12.O = qe1.O;
                }
            }
        }
        c8861yb.i();
    }

    public final JK1 f() {
        if (!this.T.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        this.S.i();
        C6948qw1 c6948qw1 = C6948qw1.a;
        this.U = C6948qw1.a.g();
        this.R.getClass();
        try {
            C8861yb c8861yb = this.N.N;
            synchronized (c8861yb) {
                ((ArrayDeque) c8861yb.R).add(this);
            }
            return h();
        } finally {
            C8861yb c8861yb2 = this.N.N;
            c8861yb2.d((ArrayDeque) c8861yb2.R, this);
        }
    }

    public final void g(boolean z) {
        M50 m50;
        synchronized (this) {
            if (!this.b0) {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z && (m50 = this.d0) != null) {
            ((N50) m50.g).cancel();
            ((TE1) m50.d).i(m50, true, true, null);
        }
        this.Y = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JK1 h() {
        ArrayList arrayList = new ArrayList();
        YK.w(this.N.P, arrayList);
        arrayList.add(new C2045Tr(this.N, 1));
        arrayList.add(new C2045Tr(this.N.W, 0));
        this.N.getClass();
        arrayList.add(new C4185fu(0));
        arrayList.add(C4185fu.b);
        if (!this.P) {
            YK.w(this.N.Q, arrayList);
        }
        arrayList.add(new C6692pv(this.P));
        PJ1 pj1 = this.O;
        C0868Ii1 c0868Ii1 = this.N;
        boolean z = false;
        try {
            JK1 f = new ME0(this, arrayList, 0, null, pj1, c0868Ii1.k0, c0868Ii1.l0, c0868Ii1.m0).f(pj1);
            if (this.c0) {
                AbstractC1013Js2.d(f);
                throw new IOException("Canceled");
            }
            j(null);
            return f;
        } catch (IOException e) {
            try {
                throw j(e);
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    j(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:50:0x000e, B:12:0x001d, B:14:0x0021, B:15:0x0023, B:17:0x0027, B:21:0x0030, B:23:0x0034, B:9:0x0017), top: B:49:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0021 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:50:0x000e, B:12:0x001d, B:14:0x0021, B:15:0x0023, B:17:0x0027, B:21:0x0030, B:23:0x0034, B:9:0x0017), top: B:49:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IOException i(M50 m50, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (!m50.equals(this.d0)) {
            return iOException;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (!this.Z) {
                    }
                    if (z) {
                        this.Z = false;
                    }
                    if (z2) {
                        this.a0 = false;
                    }
                    z5 = this.Z;
                    boolean z6 = z5 && !this.a0;
                    if (!z5 && !this.a0) {
                        if (!this.b0) {
                            z3 = true;
                        }
                    }
                    z4 = z3;
                    z3 = z6;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2 || !this.a0) {
                z4 = false;
            }
            if (z) {
            }
            if (z2) {
            }
            z5 = this.Z;
            if (z5) {
            }
            if (!z5) {
                if (!this.b0) {
                }
            }
            z4 = z3;
            z3 = z6;
        }
        if (z3) {
            this.d0 = null;
            WE1 we1 = this.W;
            if (we1 != null) {
                synchronized (we1) {
                    we1.m++;
                }
            }
        }
        return z4 ? c(iOException) : iOException;
    }

    public final IOException j(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.b0) {
                this.b0 = false;
                if (!this.Z) {
                    if (!this.a0) {
                        z = true;
                    }
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket k() {
        WE1 we1 = this.W;
        byte[] bArr = AbstractC1013Js2.a;
        ArrayList arrayList = we1.p;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (TX2.b(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.remove(i);
        this.W = null;
        if (arrayList.isEmpty()) {
            we1.q = System.nanoTime();
            U00 u00 = this.Q;
            u00.getClass();
            byte[] bArr2 = AbstractC1013Js2.a;
            boolean z = we1.j;
            C6635pg2 c6635pg2 = (C6635pg2) u00.c;
            if (z || u00.a == 0) {
                we1.j = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) u00.e;
                concurrentLinkedQueue.remove(we1);
                if (concurrentLinkedQueue.isEmpty()) {
                    c6635pg2.a();
                }
                return we1.d;
            }
            c6635pg2.c((C8668xp0) u00.d, 0L);
        }
        return null;
    }
}
