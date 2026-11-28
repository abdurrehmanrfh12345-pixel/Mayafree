package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: qY, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC6850qY extends AbstractRunnableC5635lg2 {
    public int P;

    public AbstractC6850qY(int i) {
        super(0L, AbstractC7134rg2.g);
        this.P = i;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract CS d();

    public Throwable g(Object obj) {
        RL rl = obj instanceof RL ? (RL) obj : null;
        if (rl != null) {
            return rl.a;
        }
        return null;
    }

    public Object i(Object obj) {
        return obj;
    }

    public final void j(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC4817iP2.c(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        AbstractC5565lP0.c(d().h(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object l();

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = C0589Fq2.a;
        C6664po c6664po = this.O;
        try {
            C6350oY c6350oY = (C6350oY) d();
            CS cs = c6350oY.R;
            Object obj2 = c6350oY.T;
            InterfaceC5580lT h = cs.h();
            Object i = PP2.i(h, obj2);
            C9174zq2 h2 = i != PP2.a ? AbstractC6209nz0.h(cs, h, i) : null;
            try {
                InterfaceC5580lT h3 = cs.h();
                Object l = l();
                Throwable g = g(l);
                InterfaceC1974Sz0 interfaceC1974Sz0 = (g == null && IJ2.b(this.P)) ? (InterfaceC1974Sz0) h3.P(C1779Rc1.S) : null;
                if (interfaceC1974Sz0 != null && !interfaceC1974Sz0.c()) {
                    CancellationException W = interfaceC1974Sz0.W();
                    b(l, W);
                    cs.k(new RK1(W));
                } else if (g != null) {
                    cs.k(new RK1(g));
                } else {
                    cs.k(i(l));
                }
                if (h2 == null || h2.w0()) {
                    PP2.g(h, i);
                }
                try {
                    c6664po.getClass();
                } catch (Throwable th) {
                    obj = new RK1(th);
                }
                j(null, SK1.a(obj));
            } catch (Throwable th2) {
                if (h2 == null || h2.w0()) {
                    PP2.g(h, i);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c6664po.getClass();
            } catch (Throwable th4) {
                obj = new RK1(th4);
            }
            j(th3, SK1.a(obj));
        }
    }
}
