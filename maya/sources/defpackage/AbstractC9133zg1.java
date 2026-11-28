package defpackage;

import androidx.compose.ui.focus.b;
import androidx.security.crypto.MasterKey;

/* renamed from: zg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9133zg1 {
    public static final C8871yd1 a;

    static {
        C8871yd1 c8871yd1 = AbstractC2886ai1.a;
        a = new C8871yd1();
    }

    public static final void a(AbstractC0112Bb1 abstractC0112Bb1) {
        if (abstractC0112Bb1.Z) {
            b(abstractC0112Bb1, -1, 1);
        } else {
            EX2.e("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void b(AbstractC0112Bb1 abstractC0112Bb1, int i, int i2) {
        if (!(abstractC0112Bb1 instanceof AbstractC9091zW)) {
            c(abstractC0112Bb1, i & abstractC0112Bb1.P, i2);
            return;
        }
        AbstractC9091zW abstractC9091zW = (AbstractC9091zW) abstractC0112Bb1;
        c(abstractC0112Bb1, abstractC9091zW.a0 & i, i2);
        int i3 = (~abstractC9091zW.a0) & i;
        for (AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0; abstractC0112Bb12 != null; abstractC0112Bb12 = abstractC0112Bb12.S) {
            b(abstractC0112Bb12, i3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(AbstractC0112Bb1 abstractC0112Bb1, int i, int i2) {
        if (i2 != 0 || abstractC0112Bb1.F0()) {
            if ((i & 2) != 0 && (abstractC0112Bb1 instanceof OD0)) {
                KY2.g((OD0) abstractC0112Bb1);
                if (i2 == 2) {
                    AbstractC8883yg1 e = AbstractC4793iJ2.e(abstractC0112Bb1, 2);
                    e.c0 = true;
                    e.p0.a();
                    if (e.r0 != null) {
                        if (e.s0 != null) {
                            e.s0 = null;
                        }
                        e.v1(null, false);
                        e.Y.T(false);
                    }
                }
            }
            if ((i & 128) != 0 && (abstractC0112Bb1 instanceof ED0) && i2 != 2) {
                AbstractC4793iJ2.g(abstractC0112Bb1).A();
            }
            if ((i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 && (abstractC0112Bb1 instanceof InterfaceC7144rj0) && i2 != 2) {
                UD0 g = AbstractC4793iJ2.g(abstractC0112Bb1);
                C3016bE0 c3016bE0 = g.k0;
                if (!c3016bE0.e && !c3016bE0.d && !g.s0) {
                    C4105fa c4105fa = (C4105fa) XD0.a(g);
                    ((C2199Vd1) c4105fa.x0.e.O).c(g);
                    g.s0 = true;
                    c4105fa.B(null);
                }
            }
            if ((i & 4) != 0 && (abstractC0112Bb1 instanceof Z00)) {
                AbstractC4044fK2.d((Z00) abstractC0112Bb1);
            }
            if ((i & 8) != 0 && (abstractC0112Bb1 instanceof InterfaceC7081rT1)) {
                AbstractC3102bZ2.c((InterfaceC7081rT1) abstractC0112Bb1);
            }
            if ((i & 64) != 0 && (abstractC0112Bb1 instanceof InterfaceC3920eq1)) {
                C3016bE0 c3016bE02 = AbstractC4793iJ2.g((InterfaceC3920eq1) abstractC0112Bb1).k0;
                c3016bE02.r.d0 = true;
                ZD0 zd0 = c3016bE02.s;
                if (zd0 != null) {
                    zd0.i0 = true;
                }
            }
            if ((i & 1024) != 0 && (abstractC0112Bb1 instanceof C1882Sc0) && i2 != 2) {
                KQ2.g((C1882Sc0) abstractC0112Bb1);
            }
            if ((i & 2048) != 0 && (abstractC0112Bb1 instanceof InterfaceC1258Mc0)) {
                InterfaceC1258Mc0 interfaceC1258Mc0 = (InterfaceC1258Mc0) abstractC0112Bb1;
                C0930Iy.b = null;
                interfaceC1258Mc0.V(C0930Iy.a);
                if (C0930Iy.b != null) {
                    if (i2 == 2) {
                        AbstractC0112Bb1 abstractC0112Bb12 = ((AbstractC0112Bb1) interfaceC1258Mc0).N;
                        if (!abstractC0112Bb12.Z) {
                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                        }
                        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.S;
                        if (abstractC0112Bb13 == null) {
                            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb12);
                        } else {
                            c2199Vd1.c(abstractC0112Bb13);
                        }
                        while (c2199Vd1.m()) {
                            AbstractC0112Bb1 abstractC0112Bb14 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
                            if ((abstractC0112Bb14.Q & 1024) == 0) {
                                AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb14);
                            } else {
                                while (true) {
                                    if (abstractC0112Bb14 == null) {
                                        break;
                                    }
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        C2199Vd1 c2199Vd12 = null;
                                        while (abstractC0112Bb14 != null) {
                                            if (abstractC0112Bb14 instanceof C1882Sc0) {
                                                KQ2.g((C1882Sc0) abstractC0112Bb14);
                                            } else if ((abstractC0112Bb14.P & 1024) != 0 && (abstractC0112Bb14 instanceof AbstractC9091zW)) {
                                                int i3 = 0;
                                                for (AbstractC0112Bb1 abstractC0112Bb15 = ((AbstractC9091zW) abstractC0112Bb14).b0; abstractC0112Bb15 != null; abstractC0112Bb15 = abstractC0112Bb15.S) {
                                                    if ((abstractC0112Bb15.P & 1024) != 0) {
                                                        i3++;
                                                        if (i3 == 1) {
                                                            abstractC0112Bb14 = abstractC0112Bb15;
                                                        } else {
                                                            if (c2199Vd12 == null) {
                                                                c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                            }
                                                            if (abstractC0112Bb14 != null) {
                                                                c2199Vd12.c(abstractC0112Bb14);
                                                                abstractC0112Bb14 = null;
                                                            }
                                                            c2199Vd12.c(abstractC0112Bb15);
                                                        }
                                                    }
                                                }
                                                if (i3 == 1) {
                                                }
                                            }
                                            abstractC0112Bb14 = AbstractC4793iJ2.b(c2199Vd12);
                                        }
                                    } else {
                                        abstractC0112Bb14 = abstractC0112Bb14.S;
                                    }
                                }
                            }
                        }
                    } else {
                        C0531Fc0 c0531Fc0 = ((b) ((C4105fa) AbstractC4793iJ2.h(interfaceC1258Mc0)).getFocusOwner()).g;
                        c0531Fc0.b(c0531Fc0.e, interfaceC1258Mc0);
                    }
                }
            }
            if ((i & 4096) == 0 || !(abstractC0112Bb1 instanceof InterfaceC9116zc0)) {
                return;
            }
            InterfaceC9116zc0 interfaceC9116zc0 = (InterfaceC9116zc0) abstractC0112Bb1;
            C0531Fc0 c0531Fc02 = ((b) ((C4105fa) AbstractC4793iJ2.h(interfaceC9116zc0)).getFocusOwner()).g;
            c0531Fc02.b(c0531Fc02.d, interfaceC9116zc0);
        }
    }

    public static final void d(AbstractC0112Bb1 abstractC0112Bb1) {
        if (abstractC0112Bb1.Z) {
            b(abstractC0112Bb1, -1, 0);
        } else {
            EX2.e("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int e(InterfaceC0008Ab1 interfaceC0008Ab1) {
        int i = interfaceC0008Ab1 instanceof MD0 ? 3 : 1;
        if (interfaceC0008Ab1 instanceof Y00) {
            i |= 4;
        }
        if (interfaceC0008Ab1 instanceof InterfaceC6582pT1) {
            i |= 8;
        }
        if (interfaceC0008Ab1 instanceof SA1) {
            i |= 16;
        }
        if ((interfaceC0008Ab1 instanceof InterfaceC0320Db1) || (interfaceC0008Ab1 instanceof InterfaceC0632Gb1)) {
            i |= 32;
        }
        if (interfaceC0008Ab1 instanceof C2337Wm) {
            i |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        }
        return interfaceC0008Ab1 instanceof InterfaceC3669dq1 ? i | 64 : i;
    }

    public static final int f(AbstractC0112Bb1 abstractC0112Bb1) {
        int i = abstractC0112Bb1.P;
        if (i != 0) {
            return i;
        }
        Class<?> cls = abstractC0112Bb1.getClass();
        C8871yd1 c8871yd1 = a;
        int c = c8871yd1.c(cls);
        if (c >= 0) {
            return c8871yd1.c[c];
        }
        int i2 = abstractC0112Bb1 instanceof OD0 ? 3 : 1;
        if (abstractC0112Bb1 instanceof Z00) {
            i2 |= 4;
        }
        if (abstractC0112Bb1 instanceof InterfaceC7081rT1) {
            i2 |= 8;
        }
        if (abstractC0112Bb1 instanceof RA1) {
            i2 |= 16;
        }
        if (abstractC0112Bb1 instanceof InterfaceC0528Fb1) {
            i2 |= 32;
        }
        if (abstractC0112Bb1 instanceof InterfaceC3920eq1) {
            i2 |= 64;
        }
        if (abstractC0112Bb1 instanceof ED0) {
            i2 |= 128;
        }
        if (abstractC0112Bb1 instanceof InterfaceC7144rj0) {
            i2 |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        }
        if (abstractC0112Bb1 instanceof C1882Sc0) {
            i2 |= 1024;
        }
        if (abstractC0112Bb1 instanceof InterfaceC1258Mc0) {
            i2 |= 2048;
        }
        if (abstractC0112Bb1 instanceof InterfaceC9116zc0) {
            i2 |= 4096;
        }
        if (abstractC0112Bb1 instanceof DB0) {
            i2 |= 8192;
        }
        if (abstractC0112Bb1 instanceof C5304kM1) {
            i2 |= 16384;
        }
        if (abstractC0112Bb1 instanceof ZO) {
            i2 |= 32768;
        }
        int i3 = abstractC0112Bb1 instanceof InterfaceC2915ap2 ? 262144 | i2 : i2;
        c8871yd1.f(i3, cls);
        return i3;
    }

    public static final int g(AbstractC0112Bb1 abstractC0112Bb1) {
        if (!(abstractC0112Bb1 instanceof AbstractC9091zW)) {
            return f(abstractC0112Bb1);
        }
        AbstractC9091zW abstractC9091zW = (AbstractC9091zW) abstractC0112Bb1;
        int i = abstractC9091zW.a0;
        for (AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0; abstractC0112Bb12 != null; abstractC0112Bb12 = abstractC0112Bb12.S) {
            i |= g(abstractC0112Bb12);
        }
        return i;
    }

    public static final boolean h(int i) {
        return (i & 128) != 0;
    }
}
