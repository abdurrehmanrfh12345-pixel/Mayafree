package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class LI extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LI(S7 s7, Context context, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd18, String str) {
        super(3);
        this.X = s7;
        this.P = context;
        this.Q = as;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.Y = interfaceC1367Nd17;
        this.Z = c3417cq;
        this.a0 = interfaceC1367Nd18;
        this.b0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r15v7 */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object rk1;
        InterfaceC0216Cb1 a;
        switch (this.O) {
            case 0:
                C7797uL c7797uL = (C7797uL) obj;
                TO to = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to.g(c7797uL) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to.F()) {
                    to.V();
                } else {
                    int h = ((C2663Zp1) this.X).h();
                    long j = ZK.g;
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC6381of2.c(h, null, j, C1589Ph.c().p, null, null, AbstractC1416Np2.o(-1100281873, to, new HI(0, this.R, (C2663Zp1) this.X)), to, 1573248);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f = 14;
                    AbstractC8216w03.a(to, d.f(c9113zb1, f));
                    to.b0(940428788);
                    if (((C2663Zp1) this.X).h() == 1) {
                        XZ2.a(0, to);
                        to.r(false);
                    } else {
                        to.r(false);
                        to.b0(940431929);
                        if (((C2663Zp1) this.X).h() == 2) {
                            List list = (List) this.S.getValue();
                            a = c7797uL.a(c9113zb1, true);
                            TZ2.a(list, a, to, 8);
                            to.r(false);
                        } else {
                            to.r(false);
                            to.b0(940441199);
                            if (((C2663Zp1) this.X).h() == 3) {
                                List list2 = (List) this.S.getValue();
                                to.b0(940448846);
                                C2663Zp1 c2663Zp1 = (C2663Zp1) this.Y;
                                Object Q = to.Q();
                                if (Q == OO.a) {
                                    Q = new C4635hh(14, c2663Zp1);
                                    to.l0(Q);
                                }
                                to.r(false);
                                AbstractC5466l02.e(list2, (InterfaceC0439Ef0) Q, to, 56);
                                to.r(false);
                            } else {
                                to.r(false);
                                String g = p13.g(R.string.toolsui_code_intro, to);
                                c1589Ph.a();
                                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                                c1589Ph.a();
                                float f2 = 16;
                                AbstractC6028nG.f(d.d(c9113zb1, 1.0f), AbstractC6304oM1.b(f2), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(919706315, to, new C8131vg((Context) this.P, this.T, (C6315oP0) this.Z, 7)), to, 196614);
                                AbstractC8216w03.a(to, d.f(c9113zb1, f2));
                                to.b0(940533301);
                                if (((List) this.S.getValue()).isEmpty()) {
                                    String g2 = p13.g(R.string.toolsui_code_projects_empty, to);
                                    c1589Ph.a();
                                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
                                    to.r(false);
                                } else {
                                    boolean z = 0;
                                    to.r(false);
                                    to.b0(940543427);
                                    List<FI> list3 = (List) this.S.getValue();
                                    C2663Zp1 c2663Zp12 = (C2663Zp1) this.Y;
                                    JK jk = (JK) this.a0;
                                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
                                    Context context = (Context) this.P;
                                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
                                    InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.Q;
                                    C5540lJ c5540lJ = (C5540lJ) this.b0;
                                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.W;
                                    for (FI fi : list3) {
                                        String str = fi.a;
                                        int h2 = c2663Zp12.h();
                                        to.b0(1576922281);
                                        boolean g3 = to.g(str) | to.e(h2);
                                        Object Q2 = to.Q();
                                        if (g3 || Q2 == OO.a) {
                                            try {
                                                rk1 = Integer.valueOf(JK.h(jk, fi.a).size());
                                            } catch (Throwable th) {
                                                rk1 = new RK1(th);
                                            }
                                            Object valueOf = Integer.valueOf((int) z);
                                            if (rk1 instanceof RK1) {
                                                rk1 = valueOf;
                                            }
                                            Q2 = Integer.valueOf(((Number) rk1).intValue());
                                            to.l0(Q2);
                                        }
                                        int intValue2 = ((Number) Q2).intValue();
                                        to.r(z);
                                        AS as = (AS) interfaceC7329sT;
                                        InterfaceC1367Nd1 interfaceC1367Nd14 = interfaceC1367Nd13;
                                        AbstractC2961b03.c(fi, intValue2, ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), new D1(20, context, fi), new II(fi, interfaceC1367Nd12, 0), new C1461Ob(as, c5540lJ, fi, context, c2663Zp12, 4), new C6468p1(as, interfaceC1367Nd1, c5540lJ, fi, context, c2663Zp12), new II(fi, interfaceC1367Nd14, 1), to, 8);
                                        AbstractC8216w03.a(to, d.f(C9113zb1.b, 12));
                                        interfaceC1367Nd13 = interfaceC1367Nd14;
                                        interfaceC1367Nd1 = interfaceC1367Nd1;
                                        jk = jk;
                                        interfaceC1367Nd12 = interfaceC1367Nd12;
                                        context = context;
                                        z = 0;
                                    }
                                    to.r(z);
                                    to.b0(940620741);
                                    Context context2 = (Context) this.P;
                                    Object Q3 = to.Q();
                                    Object obj4 = OO.a;
                                    if (Q3 == obj4) {
                                        Q3 = C6536pI.b.w(context2);
                                        to.l0(Q3);
                                    }
                                    C6536pI c6536pI = (C6536pI) Q3;
                                    to.r(false);
                                    int h3 = ((C2663Zp1) this.Y).h();
                                    to.b0(940622565);
                                    boolean e = to.e(h3);
                                    Object Q4 = to.Q();
                                    if (e || Q4 == obj4) {
                                        synchronized (c6536pI) {
                                            Q4 = SK.f0(c6536pI.b().a);
                                        }
                                        to.l0(Q4);
                                    }
                                    to.r(false);
                                    C9113zb1 c9113zb12 = C9113zb1.b;
                                    AbstractC8216w03.a(to, d.f(c9113zb12, 8));
                                    C1589Ph.a.a();
                                    AbstractC6028nG.f(d.d(c9113zb12, 1.0f), AbstractC6304oM1.b(f2), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(1297502018, to, new C8225w3((List) Q4, c6536pI, (Context) this.P, (C2663Zp1) this.Y, 8)), to, 196614);
                                    AbstractC8216w03.a(to, d.f(c9113zb12, 12));
                                }
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    to2.b0(1969276203);
                    Iterator it = AbstractC1444Nw2.a.iterator();
                    while (it.hasNext()) {
                        S7 s7 = (S7) it.next();
                        AbstractC8611xb.b(AbstractC1416Np2.o(-1859652207, to2, new RM1(s7, 14)), new T20(s7, (Context) this.P, (AS) ((InterfaceC7329sT) this.Q), this.R, this.S, this.T, this.U, this.V, this.W, (InterfaceC1367Nd1) this.Y, (C3417cq) ((InterfaceC0439Ef0) this.Z), (InterfaceC1367Nd1) this.a0), null, null, null, false, null, null, null, to2, 6, 508);
                    }
                    to2.r(false);
                    C5802mM o = AbstractC1416Np2.o(-1550121608, to2, new C4909in((String) this.b0, 27));
                    to2.b0(1969308937);
                    boolean g4 = to2.g((S7) this.X);
                    Object Q5 = to2.Q();
                    if (g4 || Q5 == OO.a) {
                        Q5 = new C1585Pg((S7) this.X, this.R, this.S, this.T, this.U, this.V, this.W, (InterfaceC1367Nd1) this.Y, 13);
                        to2.l0(Q5);
                    }
                    to2.r(false);
                    AbstractC8611xb.b(o, (InterfaceC0439Ef0) Q5, null, null, null, false, null, null, null, to2, 6, 508);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    boolean z2 = (((Boolean) this.R.getValue()).booleanValue() || ((Boolean) this.S.getValue()).booleanValue()) ? false : true;
                    to3.b0(1234720076);
                    String str2 = (String) this.X;
                    boolean g5 = to3.g(str2) | to3.g((String) this.Y);
                    Object Q6 = to3.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    if (g5 || Q6 == c0767Hj0) {
                        Q6 = new C1461Ob((String) this.X, (String) this.Y, this.T, this.U, this.V);
                        to3.l0(Q6);
                    }
                    to3.r(false);
                    RX2.c((InterfaceC0439Ef0) Q6, null, z2, null, null, null, null, null, null, AbstractC6560pO.f, to3, 805306368, 506);
                    to3.b0(1234727816);
                    boolean g6 = to3.g(str2);
                    Object Q7 = to3.Q();
                    if (g6 || Q7 == c0767Hj0) {
                        Q7 = new C4316gQ((String) this.X, (C6986r52) this.P, this.W, (InterfaceC1367Nd1) this.Z, (InterfaceC1367Nd1) this.a0, (InterfaceC1367Nd1) this.Q, (InterfaceC1367Nd1) this.b0);
                        to3.l0(Q7);
                    }
                    to3.r(false);
                    RX2.c((InterfaceC0439Ef0) Q7, null, false, null, null, null, null, null, null, AbstractC6560pO.g, to3, 805306368, 510);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LI(C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, C6315oP0 c6315oP0, JK jk, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, AS as, C5540lJ c5540lJ, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(3);
        this.X = c2663Zp1;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.Y = c2663Zp12;
        this.P = context;
        this.T = interfaceC1367Nd13;
        this.Z = c6315oP0;
        this.a0 = jk;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.Q = as;
        this.b0 = c5540lJ;
        this.W = interfaceC1367Nd16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LI(String str, String str2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110) {
        super(3);
        this.X = str;
        this.Y = str2;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.P = c6986r52;
        this.W = interfaceC1367Nd16;
        this.Z = interfaceC1367Nd17;
        this.a0 = interfaceC1367Nd18;
        this.Q = interfaceC1367Nd19;
        this.b0 = interfaceC1367Nd110;
    }
}
