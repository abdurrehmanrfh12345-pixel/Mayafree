package defpackage;

import com.getmaya.android.R;
import java.util.Map;

/* loaded from: classes.dex */
public final class PR0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2663Zp1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PR0(int i, C2663Zp1 c2663Zp1) {
        super(2);
        this.O = i;
        this.P = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C2663Zp1 c2663Zp1 = this.P;
        C0767Hj0 c0767Hj0 = OO.a;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    int i = 0;
                    for (Object obj3 : TK.m(Integer.valueOf(R.string.toolsui_mkt_tab_business), Integer.valueOf(R.string.toolsui_mkt_tab_content), Integer.valueOf(R.string.toolsui_mkt_tab_calendar), Integer.valueOf(R.string.toolsui_mkt_tab_leads), Integer.valueOf(R.string.toolsui_mkt_tab_numbers), Integer.valueOf(R.string.toolsui_mkt_tab_research))) {
                        int i2 = i + 1;
                        if (i < 0) {
                            TK.s();
                            throw null;
                        }
                        int intValue = ((Number) obj3).intValue();
                        Map map = WR0.a;
                        boolean z = c2663Zp1.h() == i;
                        to.b0(-1964821280);
                        boolean e = to.e(i);
                        Object Q = to.Q();
                        if (e || Q == c0767Hj0) {
                            Q = new OR0(i, c2663Zp1);
                            to.l0(Q);
                        }
                        to.r(false);
                        AbstractC3376cf2.b(z, (InterfaceC0439Ef0) Q, null, false, AbstractC1416Np2.o(-1600402074, to, new C7211s(intValue, 25)), null, 0L, 0L, null, to, 24576);
                        i = i2;
                    }
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    to2.b0(-366071315);
                    Object Q2 = to2.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = new C4635hh(22, c2663Zp1);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    AbstractC6028nG.c((InterfaceC0439Ef0) Q2, null, false, null, null, null, null, null, null, RN.d, to2, 805306374, 510);
                }
                return c0589Fq2;
        }
    }
}
