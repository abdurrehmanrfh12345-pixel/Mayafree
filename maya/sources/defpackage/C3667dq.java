package defpackage;

import android.content.Context;

/* renamed from: dq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3667dq extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC1367Nd1 O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC7329sT S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C2723a32 V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ C6315oP0 Z;
    public final /* synthetic */ C6315oP0 a0;
    public final /* synthetic */ C2663Zp1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3667dq(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, AS as, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, C2723a32 c2723a32, SC sc, InterfaceC1367Nd1 interfaceC1367Nd17, Context context, C6315oP0 c6315oP0, C6315oP0 c6315oP02, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd18) {
        super(2);
        this.O = interfaceC1367Nd1;
        this.P = interfaceC1367Nd12;
        this.Q = interfaceC1367Nd13;
        this.R = interfaceC1367Nd14;
        this.S = as;
        this.T = interfaceC1367Nd15;
        this.U = interfaceC1367Nd16;
        this.V = c2723a32;
        this.W = sc;
        this.X = interfaceC1367Nd17;
        this.Y = context;
        this.Z = c6315oP0;
        this.a0 = c6315oP02;
        this.b0 = c2663Zp1;
        this.c0 = interfaceC1367Nd18;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else {
            EnumC6418op enumC6418op = (EnumC6418op) this.O.getValue();
            boolean z = true;
            if (((C6668pp) this.P.getValue()) != null) {
                to.b0(1932943657);
                AS as = (AS) this.S;
                SC sc = (SC) this.W;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                InterfaceC1367Nd1 interfaceC1367Nd14 = this.T;
                C1585Pg c1585Pg = new C1585Pg(interfaceC1367Nd1, interfaceC1367Nd12, as, interfaceC1367Nd13, interfaceC1367Nd14, this.U, this.V, sc);
                boolean booleanValue = ((Boolean) interfaceC1367Nd14.getValue()).booleanValue();
                InterfaceC1367Nd1 interfaceC1367Nd15 = this.Q;
                if (booleanValue || (((Boolean) interfaceC1367Nd15.getValue()).booleanValue() && ((String) this.R.getValue()).length() <= 0)) {
                    z = false;
                }
                RX2.c(c1585Pg, null, z, null, null, null, null, null, null, AbstractC1416Np2.o(1619705502, to, new C1689Qg(interfaceC1367Nd15, 4)), to, 805306368, 506);
                to.r(false);
            } else {
                EnumC6418op enumC6418op2 = EnumC6418op.O;
                if (enumC6418op == enumC6418op2) {
                    InterfaceC1367Nd1 interfaceC1367Nd16 = this.X;
                    if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                        to.b0(1932961371);
                        RX2.c(new C3417cq(0, interfaceC1367Nd16, this.Y), null, false, null, null, null, null, null, null, CM.a, to, 805306368, 510);
                        to.r(false);
                    }
                }
                if (enumC6418op == enumC6418op2) {
                    to.b0(1932985554);
                    RX2.c(new C4885ih(this.Z, 4), null, false, null, null, null, null, null, null, CM.b, to, 805306368, 510);
                    to.r(false);
                } else {
                    EnumC6418op enumC6418op3 = EnumC6418op.P;
                    C2663Zp1 c2663Zp1 = this.b0;
                    if (enumC6418op == enumC6418op3) {
                        to.b0(1932993870);
                        RX2.c(new D1(12, this.a0, c2663Zp1), null, false, null, null, null, null, null, null, CM.c, to, 805306368, 510);
                        to.r(false);
                    } else if (enumC6418op == EnumC6418op.N) {
                        to.b0(1933010454);
                        to.r(false);
                    } else {
                        Object h = AbstractC4244g8.h(1933011586, 1933012093, to);
                        if (h == OO.a) {
                            h = new C4635hh(3, c2663Zp1);
                            to.l0(h);
                        }
                        to.r(false);
                        RX2.c((InterfaceC0439Ef0) h, null, true ^ ((Boolean) this.c0.getValue()).booleanValue(), null, null, null, null, null, null, CM.d, to, 805306374, 506);
                        to.r(false);
                    }
                }
            }
        }
        return C0589Fq2.a;
    }
}
