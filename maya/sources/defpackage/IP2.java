package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class IP2 implements InterfaceC0568Fl1, InterfaceC0152Bl1, InterfaceC5896mj1 {
    public final /* synthetic */ int N;
    public final Executor O;
    public final Object P;
    public final Object Q;

    public IP2(ExecutorC5600lY executorC5600lY, InterfaceC5896mj1 interfaceC5896mj1) {
        this.N = 0;
        this.P = new Object();
        this.O = executorC5600lY;
        this.Q = interfaceC5896mj1;
    }

    public final void a(C2966b13 c2966b13) {
        switch (this.N) {
            case 0:
                if (c2966b13.d) {
                    synchronized (this.P) {
                        try {
                            if (((InterfaceC5896mj1) this.Q) != null) {
                                this.O.execute(new RunnableC3353ca(this, 21));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.P) {
                    try {
                        if (((InterfaceC6146nj1) this.Q) == null) {
                            return;
                        }
                        this.O.execute(new RunnableC2622Zf0((Object) this, (Object) c2966b13, false, 22));
                        return;
                    } finally {
                    }
                }
            case 2:
                if (c2966b13.f() || c2966b13.d) {
                    return;
                }
                synchronized (this.P) {
                    try {
                        if (((InterfaceC0152Bl1) this.Q) != null) {
                            this.O.execute(new RunnableC2622Zf0((Object) this, (Object) c2966b13, false, 23));
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                if (c2966b13.f()) {
                    synchronized (this.P) {
                        try {
                            if (((InterfaceC0568Fl1) this.Q) != null) {
                                this.O.execute(new RunnableC2622Zf0((Object) this, (Object) c2966b13, false, 25));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                this.O.execute(new RunnableC2622Zf0((Object) this, (Object) c2966b13, false, 26));
                return;
        }
    }

    @Override // defpackage.InterfaceC5896mj1
    public void d() {
        ((C2966b13) this.Q).i();
    }

    @Override // defpackage.InterfaceC0568Fl1
    public void e(Object obj) {
        ((C2966b13) this.Q).h(obj);
    }

    @Override // defpackage.InterfaceC0152Bl1
    public void m(Exception exc) {
        ((C2966b13) this.Q).g(exc);
    }

    public IP2(ExecutorC6411on0 executorC6411on0, C9126ze2 c9126ze2, C2966b13 c2966b13) {
        this.N = 4;
        this.O = executorC6411on0;
        this.P = c9126ze2;
        this.Q = c2966b13;
    }

    public IP2(Executor executor, InterfaceC6146nj1 interfaceC6146nj1) {
        this.N = 1;
        this.P = new Object();
        this.O = executor;
        this.Q = interfaceC6146nj1;
    }

    public IP2(Executor executor, InterfaceC0152Bl1 interfaceC0152Bl1) {
        this.N = 2;
        this.P = new Object();
        this.O = executor;
        this.Q = interfaceC0152Bl1;
    }

    public IP2(Executor executor, InterfaceC0568Fl1 interfaceC0568Fl1) {
        this.N = 3;
        this.P = new Object();
        this.O = executor;
        this.Q = interfaceC0568Fl1;
    }
}
