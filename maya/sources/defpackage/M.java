package defpackage;

/* loaded from: classes2.dex */
public abstract class M extends C5004jA0 implements CS, InterfaceC7329sT {
    public final InterfaceC5580lT P;

    public M(InterfaceC5580lT interfaceC5580lT, boolean z) {
        super(z);
        a0((InterfaceC1974Sz0) interfaceC5580lT.P(C1779Rc1.S));
        this.P = interfaceC5580lT.I(this);
    }

    @Override // defpackage.C5004jA0
    public final String F() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.C5004jA0
    public final void Z(TL tl) {
        AbstractC5565lP0.c(this.P, tl);
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return this.P;
    }

    @Override // defpackage.InterfaceC7329sT
    public final InterfaceC5580lT i() {
        return this.P;
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        Throwable a = SK1.a(obj);
        if (a != null) {
            obj = new RL(a, false);
        }
        Object i0 = i0(obj);
        if (i0 == WJ2.b) {
            return;
        }
        w(i0);
    }

    @Override // defpackage.C5004jA0
    public final void m0(Object obj) {
        if (!(obj instanceof RL)) {
            u0(obj);
            return;
        }
        RL rl = (RL) obj;
        Throwable th = rl.a;
        rl.getClass();
        t0(th, RL.b.get(rl) != 0);
    }

    public void t0(Throwable th, boolean z) {
    }

    public void u0(Object obj) {
    }

    public final void v0(int i, M m, InterfaceC0959Jf0 interfaceC0959Jf0) {
        Object j;
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            AbstractC7852uY2.c(interfaceC0959Jf0, m, this);
            return;
        }
        if (C != 1) {
            if (C == 2) {
                UX2.b(UX2.a(this, interfaceC0959Jf0, m)).k(C0589Fq2.a);
                return;
            }
            if (C != 3) {
                throw new RuntimeException();
            }
            try {
                InterfaceC5580lT interfaceC5580lT = this.P;
                Object i2 = PP2.i(interfaceC5580lT, null);
                try {
                    if (interfaceC0959Jf0 instanceof AbstractC8163vo) {
                        AbstractC1416Np2.h(2, interfaceC0959Jf0);
                        j = interfaceC0959Jf0.j(m, this);
                    } else {
                        j = UX2.d(this, interfaceC0959Jf0, m);
                    }
                    PP2.g(interfaceC5580lT, i2);
                    if (j != EnumC7579tT.N) {
                        k(j);
                    }
                } catch (Throwable th) {
                    PP2.g(interfaceC5580lT, i2);
                    throw th;
                }
            } catch (Throwable th2) {
                k(new RK1(th2));
            }
        }
    }
}
