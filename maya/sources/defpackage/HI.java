package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class HI extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2663Zp1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HI(int i, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1) {
        super(2);
        this.O = i;
        this.P = c2663Zp1;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2663Zp1 c2663Zp1;
        C2663Zp1 c2663Zp12;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C2663Zp1 c2663Zp13 = this.P;
                    boolean z = c2663Zp13.h() == 0;
                    to.b0(1576744171);
                    Object Q = to.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    if (Q == c0767Hj0) {
                        Q = new C4635hh(10, c2663Zp13);
                        to.l0(Q);
                    }
                    to.r(false);
                    AbstractC3376cf2.b(z, (InterfaceC0439Ef0) Q, null, false, MM.a, null, 0L, 0L, null, to, 24624);
                    boolean z2 = c2663Zp13.h() == 1;
                    to.b0(1576750987);
                    Object Q2 = to.Q();
                    if (Q2 == c0767Hj0) {
                        c2663Zp1 = c2663Zp13;
                        Q2 = new C4635hh(11, c2663Zp1);
                        to.l0(Q2);
                    } else {
                        c2663Zp1 = c2663Zp13;
                    }
                    to.r(false);
                    C2663Zp1 c2663Zp14 = c2663Zp1;
                    AbstractC3376cf2.b(z2, (InterfaceC0439Ef0) Q2, null, false, AbstractC1416Np2.o(-991523380, to, new C7225s3(this.Q, 7)), null, 0L, 0L, null, to, 24624);
                    boolean z3 = c2663Zp14.h() == 2;
                    to.b0(1576783115);
                    Object Q3 = to.Q();
                    if (Q3 == c0767Hj0) {
                        c2663Zp12 = c2663Zp14;
                        Q3 = new C4635hh(12, c2663Zp12);
                        to.l0(Q3);
                    } else {
                        c2663Zp12 = c2663Zp14;
                    }
                    to.r(false);
                    C2663Zp1 c2663Zp15 = c2663Zp12;
                    AbstractC3376cf2.b(z3, (InterfaceC0439Ef0) Q3, null, false, MM.b, null, 0L, 0L, null, to, 24624);
                    boolean z4 = c2663Zp15.h() == 3;
                    to.b0(1576799787);
                    Object Q4 = to.Q();
                    if (Q4 == c0767Hj0) {
                        Q4 = new C4635hh(13, c2663Zp15);
                        to.l0(Q4);
                    }
                    to.r(false);
                    AbstractC3376cf2.b(z4, (InterfaceC0439Ef0) Q4, null, false, MM.c, null, 0L, 0L, null, to, 24624);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(R.string.toolsui_sites_list_failed, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    AbstractC8216w03.a(to2, d.f(C9113zb1.b, 10));
                    to2.b0(-646083950);
                    Object Q5 = to2.Q();
                    if (Q5 == OO.a) {
                        Q5 = new C4635hh(27, this.P);
                        to2.l0(Q5);
                    }
                    to2.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q5, null, !((Boolean) this.Q.getValue()).booleanValue(), null, null, null, null, null, null, WN.i, to2, 805306374, 506);
                }
                return C0589Fq2.a;
        }
    }
}
