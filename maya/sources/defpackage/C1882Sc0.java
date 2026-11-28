package defpackage;

import androidx.compose.ui.focus.b;

/* renamed from: Sc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1882Sc0 extends AbstractC0112Bb1 implements ZO, InterfaceC4390gi1, InterfaceC0528Fb1 {
    public boolean a0;
    public boolean b0;
    public EnumC1778Rc0 c0;

    public static final boolean S0(C1882Sc0 c1882Sc0) {
        AbstractC0112Bb1 abstractC0112Bb1 = c1882Sc0.N;
        if (!abstractC0112Bb1.Z) {
            EX2.e("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
        if (abstractC0112Bb12 == null) {
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb1);
        } else {
            c2199Vd1.c(abstractC0112Bb12);
        }
        while (c2199Vd1.m()) {
            AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
            if ((abstractC0112Bb13.Q & 1024) != 0) {
                for (AbstractC0112Bb1 abstractC0112Bb14 = abstractC0112Bb13; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                    if ((abstractC0112Bb14.P & 1024) != 0) {
                        C2199Vd1 c2199Vd12 = null;
                        AbstractC0112Bb1 abstractC0112Bb15 = abstractC0112Bb14;
                        while (abstractC0112Bb15 != null) {
                            if (abstractC0112Bb15 instanceof C1882Sc0) {
                                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb15;
                                if (c1882Sc02.c0 != null) {
                                    int ordinal = c1882Sc02.R0().ordinal();
                                    if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
                                        return true;
                                    }
                                    if (ordinal == 3) {
                                        return false;
                                    }
                                    throw new RuntimeException();
                                }
                            } else if ((abstractC0112Bb15.P & 1024) != 0 && (abstractC0112Bb15 instanceof AbstractC9091zW)) {
                                int i = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb16 = ((AbstractC9091zW) abstractC0112Bb15).b0; abstractC0112Bb16 != null; abstractC0112Bb16 = abstractC0112Bb16.S) {
                                    if ((abstractC0112Bb16.P & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC0112Bb15 = abstractC0112Bb16;
                                        } else {
                                            if (c2199Vd12 == null) {
                                                c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb15 != null) {
                                                c2199Vd12.c(abstractC0112Bb15);
                                                abstractC0112Bb15 = null;
                                            }
                                            c2199Vd12.c(abstractC0112Bb16);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC0112Bb15 = AbstractC4793iJ2.b(c2199Vd12);
                        }
                    }
                }
            }
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb13);
        }
        return false;
    }

    public static final boolean T0(C1882Sc0 c1882Sc0) {
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb1 = c1882Sc0.N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R;
        UD0 g = AbstractC4793iJ2.g(c1882Sc0);
        while (g != null) {
            if ((((AbstractC0112Bb1) g.j0.f).Q & 1024) != 0) {
                while (abstractC0112Bb12 != null) {
                    if ((abstractC0112Bb12.P & 1024) != 0) {
                        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12;
                        C2199Vd1 c2199Vd1 = null;
                        while (abstractC0112Bb13 != null) {
                            if (abstractC0112Bb13 instanceof C1882Sc0) {
                                C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb13;
                                if (c1882Sc02.c0 != null) {
                                    int ordinal = c1882Sc02.R0().ordinal();
                                    if (ordinal == 0) {
                                        return false;
                                    }
                                    if (ordinal == 1) {
                                        return true;
                                    }
                                    if (ordinal == 2 || ordinal == 3) {
                                        return false;
                                    }
                                    throw new RuntimeException();
                                }
                            } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                int i = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC0112Bb13 = abstractC0112Bb14;
                                        } else {
                                            if (c2199Vd1 == null) {
                                                c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb13 != null) {
                                                c2199Vd1.c(abstractC0112Bb13);
                                                abstractC0112Bb13 = null;
                                            }
                                            c2199Vd1.c(abstractC0112Bb14);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC0112Bb13 = AbstractC4793iJ2.b(c2199Vd1);
                        }
                    }
                    abstractC0112Bb12 = abstractC0112Bb12.R;
                }
            }
            g = g.s();
            abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
        }
        return false;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000e, code lost:
    
        if (r0 != 2) goto L19;
     */
    @Override // defpackage.AbstractC0112Bb1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        int ordinal = R0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C4862ib h = KQ2.h(this);
                try {
                    if (h.O) {
                        C4862ib.c(h);
                    }
                    h.O = true;
                    V0(EnumC1778Rc0.P);
                    C4862ib.d(h);
                } catch (Throwable th) {
                    C4862ib.d(h);
                    throw th;
                }
            }
            this.c0 = null;
        }
        ((b) ((C4105fa) AbstractC4793iJ2.h(this)).getFocusOwner()).a(8, true, false);
        KQ2.g(this);
        this.c0 = null;
    }

    @Override // defpackage.InterfaceC4390gi1
    public final void M() {
        EnumC1778Rc0 R0 = R0();
        U0();
        if (R0 != R0()) {
            BQ2.h(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [Jc0, Kc0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v9, types: [Mc0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [Vd1] */
    public final C1051Kc0 Q0() {
        XO xo;
        ?? obj = new Object();
        obj.a = true;
        C1466Oc0 c1466Oc0 = C1466Oc0.b;
        obj.b = c1466Oc0;
        obj.c = c1466Oc0;
        obj.d = c1466Oc0;
        obj.e = c1466Oc0;
        obj.f = c1466Oc0;
        obj.g = c1466Oc0;
        obj.h = c1466Oc0;
        obj.i = c1466Oc0;
        obj.j = C5501l90.e0;
        obj.k = C5501l90.f0;
        AbstractC0112Bb1 abstractC0112Bb1 = this.N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        UD0 g = AbstractC4793iJ2.g(this);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1;
        loop0: while (g != null) {
            if ((((AbstractC0112Bb1) g.j0.f).Q & 3072) != 0) {
                while (abstractC0112Bb12 != null) {
                    int i = abstractC0112Bb12.P;
                    if ((i & 3072) != 0) {
                        if (abstractC0112Bb12 != abstractC0112Bb1 && (i & 1024) != 0) {
                            break loop0;
                        }
                        if ((i & 2048) != 0) {
                            AbstractC9091zW abstractC9091zW = abstractC0112Bb12;
                            ?? r7 = 0;
                            while (abstractC9091zW != 0) {
                                if (abstractC9091zW instanceof InterfaceC1258Mc0) {
                                    ((InterfaceC1258Mc0) abstractC9091zW).V(obj);
                                } else if ((abstractC9091zW.P & 2048) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                    AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                    int i2 = 0;
                                    abstractC9091zW = abstractC9091zW;
                                    r7 = r7;
                                    while (abstractC0112Bb13 != null) {
                                        if ((abstractC0112Bb13.P & 2048) != 0) {
                                            i2++;
                                            r7 = r7;
                                            if (i2 == 1) {
                                                abstractC9091zW = abstractC0112Bb13;
                                            } else {
                                                if (r7 == 0) {
                                                    r7 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC9091zW != 0) {
                                                    r7.c(abstractC9091zW);
                                                    abstractC9091zW = 0;
                                                }
                                                r7.c(abstractC0112Bb13);
                                            }
                                        }
                                        abstractC0112Bb13 = abstractC0112Bb13.S;
                                        abstractC9091zW = abstractC9091zW;
                                        r7 = r7;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC9091zW = AbstractC4793iJ2.b(r7);
                            }
                        }
                    }
                    abstractC0112Bb12 = abstractC0112Bb12.R;
                }
            }
            g = g.s();
            abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
        }
        return obj;
    }

    public final EnumC1778Rc0 R0() {
        EnumC1778Rc0 enumC1778Rc0;
        UD0 ud0;
        InterfaceC1723Qo1 interfaceC1723Qo1;
        InterfaceC0843Ic0 focusOwner;
        AbstractC8883yg1 abstractC8883yg1 = this.N.U;
        C4862ib c4862ib = (abstractC8883yg1 == null || (ud0 = abstractC8883yg1.Y) == null || (interfaceC1723Qo1 = ud0.V) == null || (focusOwner = ((C4105fa) interfaceC1723Qo1).getFocusOwner()) == null) ? null : ((b) focusOwner).h;
        if (c4862ib != null && (enumC1778Rc0 = (EnumC1778Rc0) ((C0640Gd1) c4862ib.P).e(this)) != null) {
            return enumC1778Rc0;
        }
        EnumC1778Rc0 enumC1778Rc02 = this.c0;
        return enumC1778Rc02 == null ? EnumC1778Rc0.P : enumC1778Rc02;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, UG1] */
    public final void U0() {
        EnumC1778Rc0 enumC1778Rc0 = this.c0;
        if (enumC1778Rc0 == null) {
            if (!(!(enumC1778Rc0 != null))) {
                throw new IllegalStateException("Re-initializing focus target node.".toString());
            }
            C4862ib h = KQ2.h(this);
            try {
                if (h.O) {
                    C4862ib.c(h);
                }
                h.O = true;
                V0((T0(this) && S0(this)) ? EnumC1778Rc0.O : EnumC1778Rc0.P);
                C4862ib.d(h);
            } catch (Throwable th) {
                C4862ib.d(h);
                throw th;
            }
        }
        int ordinal = R0().ordinal();
        if (ordinal == 0 || ordinal == 2) {
            ?? obj = new Object();
            BO2.a(this, new B80(1, obj, this));
            Object obj2 = obj.N;
            if ((obj2 == null ? null : (InterfaceC0947Jc0) obj2).a()) {
                return;
            }
            ((b) ((C4105fa) AbstractC4793iJ2.h(this)).getFocusOwner()).a(8, true, true);
        }
    }

    public final void V0(EnumC1778Rc0 enumC1778Rc0) {
        ((C0640Gd1) KQ2.h(this).P).i(this, enumC1778Rc0);
    }
}
