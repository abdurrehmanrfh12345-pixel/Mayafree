package defpackage;

import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class PN0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C3306cO0 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ C3299cM1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC7329sT S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PN0(C3306cO0 c3306cO0, boolean z, C3299cM1 c3299cM1, boolean z2, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.O = c3306cO0;
        this.P = z;
        this.Q = c3299cM1;
        this.R = z2;
        this.S = as;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC9053zM1 interfaceC9053zM1 = (InterfaceC9053zM1) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(interfaceC9053zM1) ? 4 : 2;
        }
        int i = intValue;
        if ((i & 91) == 18 && to.F()) {
            to.V();
        } else {
            to.b0(1468946252);
            C3306cO0 c3306cO0 = this.O;
            boolean c = c3306cO0.c();
            C0767Hj0 c0767Hj0 = OO.a;
            if (c && !c3306cO0.b()) {
                C1854Rv0 g0 = M03.g0();
                String g = p13.g(R.string.toolsui_ludo_roll, to);
                AS as = (AS) this.S;
                int i2 = i & 14;
                int i3 = i2 | 196608;
                AbstractC5833mT2.b(interfaceC9053zM1, g0, g, new EA(as, 7), this.P, AbstractC2018Tk0.u, to, i3, 0);
                to.b0(1468956257);
                C3299cM1 c3299cM1 = this.Q;
                if (!(c3299cM1 != null && c3299cM1.c())) {
                    AbstractC5833mT2.b(interfaceC9053zM1, AbstractC9086zU2.e(), p13.g(R.string.toolsui_proom_act_maya, to), new EA(as, 8), (!c3306cO0.j || c3306cO0.r || this.R) ? false : true, AbstractC2018Tk0.v, to, i3, 0);
                }
                to.r(false);
                C1854Rv0 u = M03.u();
                String g2 = p13.g(R.string.toolsui_proom_act_resign, to);
                to.b0(1468968688);
                Object Q = to.Q();
                if (Q == c0767Hj0) {
                    Q = new ON0(this.T, 0);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC5833mT2.b(interfaceC9053zM1, u, g2, (InterfaceC0439Ef0) Q, false, AbstractC2018Tk0.w, to, i2 | 199680, 8);
            }
            to.r(false);
            C1854Rv0 p = M03.p();
            String g3 = p13.g(R.string.toolsui_proom_act_chat, to);
            to.b0(1468973483);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new ON0(this.U, 1);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC5833mT2.b(interfaceC9053zM1, p, g3, (InterfaceC0439Ef0) Q2, false, null, to, (i & 14) | 3072, 24);
        }
        return C0589Fq2.a;
    }
}
