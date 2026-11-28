package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: n9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6000n9 implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final Object O;
    public final Object P;
    public final Object Q;

    public C6000n9(FY fy, UG1 ug1, InterfaceC1151Lb0 interfaceC1151Lb0) {
        this.N = 2;
        this.P = fy;
        this.O = ug1;
        this.Q = interfaceC1151Lb0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0191  */
    @Override // defpackage.InterfaceC1151Lb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Object obj, CS cs) {
        C5750m9 c5750m9;
        int i;
        C6000n9 c6000n9;
        boolean z;
        EY ey;
        int i2;
        C2502Yb0 c2502Yb0;
        int i3;
        C6000n9 c6000n92;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        Object obj2 = this.Q;
        Object obj3 = this.P;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = this.O;
        switch (this.N) {
            case 0:
                if (cs instanceof C5750m9) {
                    c5750m9 = (C5750m9) cs;
                    int i4 = c5750m9.U;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c5750m9.U = i4 - Integer.MIN_VALUE;
                        Object obj5 = c5750m9.S;
                        i = c5750m9.U;
                        if (i != 0) {
                            LX2.c(obj5);
                            InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) ((UG1) obj4).N;
                            if (interfaceC1974Sz0 != null) {
                                interfaceC1974Sz0.g(new CancellationException());
                                c5750m9.Q = this;
                                c5750m9.R = obj;
                                c5750m9.getClass();
                                c5750m9.U = 1;
                                if (interfaceC1974Sz0.r0(c5750m9) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            c6000n9 = this;
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = c5750m9.R;
                            c6000n9 = c5750m9.Q;
                            LX2.c(obj5);
                        }
                        UG1 ug1 = (UG1) c6000n9.O;
                        InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) c6000n9.Q;
                        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) c6000n9.P;
                        ug1.N = KX2.d(interfaceC7329sT, null, 4, new C5500l9(interfaceC0959Jf0, obj, interfaceC7329sT, null), 1);
                        return c0589Fq2;
                    }
                }
                c5750m9 = new C5750m9(this, cs);
                Object obj52 = c5750m9.S;
                i = c5750m9.U;
                if (i != 0) {
                }
                UG1 ug12 = (UG1) c6000n9.O;
                InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) c6000n9.Q;
                InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) c6000n9.P;
                ug12.N = KX2.d(interfaceC7329sT2, null, 4, new C5500l9(interfaceC0959Jf02, obj, interfaceC7329sT2, null), 1);
                return c0589Fq2;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    C1620Po2 c1620Po2 = (C1620Po2) obj3;
                    z = ((Boolean) ((InterfaceC0959Jf0) ((J92) obj2).getValue()).j(c1620Po2.c(), c1620Po2.d.getValue())).booleanValue();
                } else {
                    z = false;
                }
                ((RC1) obj4).setValue(Boolean.valueOf(z));
                return c0589Fq2;
            case 2:
                if (cs instanceof EY) {
                    ey = (EY) cs;
                    int i5 = ey.S;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        ey.S = i5 - Integer.MIN_VALUE;
                        Object obj6 = ey.Q;
                        i2 = ey.S;
                        if (i2 != 0) {
                            LX2.c(obj6);
                            FY fy = (FY) obj3;
                            Object l = fy.O.l(obj);
                            UG1 ug13 = (UG1) obj4;
                            Object obj7 = ug13.N;
                            if (obj7 == VN2.a || !((Boolean) fy.P.j(obj7, l)).booleanValue()) {
                                ug13.N = l;
                                ey.S = 1;
                                if (((InterfaceC1151Lb0) obj2).n(obj, ey) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj6);
                        }
                        return c0589Fq2;
                    }
                }
                ey = new EY(this, cs);
                Object obj62 = ey.Q;
                i2 = ey.S;
                if (i2 != 0) {
                }
                return c0589Fq2;
            case 3:
                if (cs instanceof C2502Yb0) {
                    c2502Yb0 = (C2502Yb0) cs;
                    int i6 = c2502Yb0.U;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c2502Yb0.U = i6 - Integer.MIN_VALUE;
                        Object obj8 = c2502Yb0.S;
                        i3 = c2502Yb0.U;
                        if (i3 != 0) {
                            LX2.c(obj8);
                            if (((QG1) obj4).N) {
                                c2502Yb0.U = 1;
                                if (((InterfaceC1151Lb0) obj3).n(obj, c2502Yb0) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                return c0589Fq2;
                            }
                            c2502Yb0.Q = this;
                            c2502Yb0.R = obj;
                            c2502Yb0.U = 2;
                            obj8 = ((InterfaceC0959Jf0) obj2).j(obj, c2502Yb0);
                            if (obj8 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c6000n92 = this;
                            if (!((Boolean) obj8).booleanValue()) {
                            }
                            return c0589Fq2;
                        }
                        if (i3 != 1) {
                            if (i3 == 2) {
                                obj = c2502Yb0.R;
                                c6000n92 = c2502Yb0.Q;
                                LX2.c(obj8);
                                if (!((Boolean) obj8).booleanValue()) {
                                    ((QG1) c6000n92.O).N = true;
                                    c2502Yb0.Q = null;
                                    c2502Yb0.R = null;
                                    c2502Yb0.U = 3;
                                    if (((InterfaceC1151Lb0) c6000n92.P).n(obj, c2502Yb0) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                }
                                return c0589Fq2;
                            }
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        LX2.c(obj8);
                        return c0589Fq2;
                    }
                }
                c2502Yb0 = new C2502Yb0(this, cs);
                Object obj82 = c2502Yb0.S;
                i3 = c2502Yb0.U;
                if (i3 != 0) {
                }
            case 4:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                QG1 qg1 = (QG1) obj4;
                if (qg1.N && !booleanValue) {
                    boolean z2 = !((JF0) obj3).c();
                    C0341Dg2 c0341Dg2 = AbstractC1073Kh2.a;
                    ((InterfaceC1367Nd1) obj2).setValue(Boolean.valueOf(z2));
                }
                qg1.N = booleanValue;
                return c0589Fq2;
            case 5:
                if (((EnumC5425kq2) obj) != ((EnumC5425kq2) obj4)) {
                    QG1 qg12 = (QG1) obj3;
                    if (!qg12.N) {
                        AbstractActivityC3798eM abstractActivityC3798eM = (AbstractActivityC3798eM) obj2;
                        if (!abstractActivityC3798eM.isFinishing()) {
                            qg12.N = true;
                            abstractActivityC3798eM.recreate();
                        }
                    }
                }
                return c0589Fq2;
            default:
                Object b = AbstractC5357kZ2.b((InterfaceC5580lT) obj4, obj, obj3, (C8924yq2) obj2, cs);
                return b == enumC7579tT ? b : c0589Fq2;
        }
    }

    public /* synthetic */ C6000n9(Object obj, Object obj2, Object obj3, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
    }

    public C6000n9(InterfaceC1151Lb0 interfaceC1151Lb0, InterfaceC5580lT interfaceC5580lT) {
        this.N = 6;
        this.O = interfaceC5580lT;
        this.P = interfaceC5580lT.D(0, C8807yN1.p0);
        this.Q = new C8924yq2(interfaceC1151Lb0, null);
    }
}
