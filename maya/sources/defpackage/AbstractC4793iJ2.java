package defpackage;

/* renamed from: iJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4793iJ2 {
    public static final C1235Lw1 a = new C1235Lw1(null, new C0196Bw1());
    public static C1854Rv0 b;

    public static final void a(C2199Vd1 c2199Vd1, AbstractC0112Bb1 abstractC0112Bb1) {
        C2199Vd1 v = g(abstractC0112Bb1).v();
        int i = v.P;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = v.N;
            do {
                c2199Vd1.c((AbstractC0112Bb1) ((UD0) objArr[i2]).j0.f);
                i2--;
            } while (i2 >= 0);
        }
    }

    public static final AbstractC0112Bb1 b(C2199Vd1 c2199Vd1) {
        if (c2199Vd1 == null || c2199Vd1.l()) {
            return null;
        }
        return (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final OD0 c(AbstractC0112Bb1 abstractC0112Bb1) {
        if ((abstractC0112Bb1.P & 2) != 0) {
            if (abstractC0112Bb1 instanceof OD0) {
                return (OD0) abstractC0112Bb1;
            }
            if (abstractC0112Bb1 instanceof AbstractC9091zW) {
                AbstractC0112Bb1 abstractC0112Bb12 = ((AbstractC9091zW) abstractC0112Bb1).b0;
                while (abstractC0112Bb12 != 0) {
                    if (abstractC0112Bb12 instanceof OD0) {
                        return (OD0) abstractC0112Bb12;
                    }
                    abstractC0112Bb12 = (!(abstractC0112Bb12 instanceof AbstractC9091zW) || (abstractC0112Bb12.P & 2) == 0) ? abstractC0112Bb12.S : ((AbstractC9091zW) abstractC0112Bb12).b0;
                }
            }
        }
        return null;
    }

    public static W91 d(W91 w91, HD0 hd0, C6655pl2 c6655pl2, PW pw, InterfaceC0119Bd0 interfaceC0119Bd0) {
        if (w91 != null && hd0 == w91.a && TX2.b(c6655pl2, w91.b) && pw.a() == w91.c.a() && interfaceC0119Bd0 == w91.d) {
            return w91;
        }
        W91 w912 = W91.h;
        if (w912 != null && hd0 == w912.a && TX2.b(c6655pl2, w912.b) && pw.a() == w912.c.a() && interfaceC0119Bd0 == w912.d) {
            return w912;
        }
        W91 w913 = new W91(hd0, SO2.i(c6655pl2, hd0), new QW(pw.a(), pw.n()), interfaceC0119Bd0);
        W91.h = w913;
        return w913;
    }

    public static final AbstractC8883yg1 e(InterfaceC8341wW interfaceC8341wW, int i) {
        AbstractC8883yg1 abstractC8883yg1 = ((AbstractC0112Bb1) interfaceC8341wW).N.U;
        return (abstractC8883yg1.Z0() == interfaceC8341wW && AbstractC9133zg1.h(i)) ? abstractC8883yg1.a0 : abstractC8883yg1;
    }

    public static final AbstractC8883yg1 f(InterfaceC8341wW interfaceC8341wW) {
        if (!((AbstractC0112Bb1) interfaceC8341wW).N.Z) {
            EX2.e("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        AbstractC8883yg1 e = e(interfaceC8341wW, 2);
        if (e.Z0().Z) {
            return e;
        }
        EX2.e("LayoutCoordinates is not attached.");
        throw null;
    }

    public static final UD0 g(InterfaceC8341wW interfaceC8341wW) {
        AbstractC8883yg1 abstractC8883yg1 = ((AbstractC0112Bb1) interfaceC8341wW).N.U;
        if (abstractC8883yg1 != null) {
            return abstractC8883yg1.Y;
        }
        EX2.f("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    public static final InterfaceC1723Qo1 h(InterfaceC8341wW interfaceC8341wW) {
        InterfaceC1723Qo1 interfaceC1723Qo1 = g(interfaceC8341wW).V;
        if (interfaceC1723Qo1 != null) {
            return interfaceC1723Qo1;
        }
        EX2.f("This node does not have an owner.");
        throw null;
    }
}
