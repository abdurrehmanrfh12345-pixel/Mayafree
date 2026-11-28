package defpackage;

import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class JU0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ C5129jf1 S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C5218k10 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ JU0(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C5129jf1 c5129jf1, InterfaceC7329sT interfaceC7329sT, String str, C5218k10 c5218k10, int i) {
        super(4);
        this.O = i;
        this.P = z;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = c5129jf1;
        this.T = interfaceC7329sT;
        this.U = str;
        this.V = c5218k10;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj3;
                ((Number) obj4).intValue();
                boolean z = this.P;
                C5218k10 c5218k10 = this.V;
                String str = this.U;
                InterfaceC7329sT interfaceC7329sT = this.T;
                C5129jf1 c5129jf1 = this.S;
                if (z) {
                    to.b0(-1832713660);
                    AbstractC3102bZ2.a((String) this.Q.getValue(), (String) this.R.getValue(), new GU0(c5129jf1, interfaceC7329sT, str, c5218k10, 13), to, 0);
                    to.r(false);
                } else {
                    to.b0(-1832705713);
                    AbstractC4839iV0.f(p13.g(R.string.toolsui_carrom_title, to), new GU0(interfaceC7329sT, str, c5129jf1, c5218k10, 14), to, 0);
                    to.r(false);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj3;
                ((Number) obj4).intValue();
                boolean z2 = this.P;
                C5218k10 c5218k102 = this.V;
                String str2 = this.U;
                InterfaceC7329sT interfaceC7329sT2 = this.T;
                C5129jf1 c5129jf12 = this.S;
                if (z2) {
                    to2.b0(-1832605790);
                    AbstractC5967n03.a((String) this.Q.getValue(), (String) this.R.getValue(), new GU0(c5129jf12, interfaceC7329sT2, str2, c5218k102, 27), to2, 0);
                    to2.r(false);
                } else {
                    to2.b0(-1832597907);
                    AbstractC4839iV0.f(p13.g(R.string.toolsui_ludo_title, to2), new GU0(interfaceC7329sT2, str2, c5129jf12, c5218k102, 28), to2, 0);
                    to2.r(false);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj3;
                ((Number) obj4).intValue();
                boolean z3 = this.P;
                C5218k10 c5218k103 = this.V;
                String str3 = this.U;
                InterfaceC7329sT interfaceC7329sT3 = this.T;
                C5129jf1 c5129jf13 = this.S;
                if (z3) {
                    to3.b0(-1832581053);
                    GZ2.b((String) this.Q.getValue(), (String) this.R.getValue(), new GU0(c5129jf13, interfaceC7329sT3, str3, c5218k103, 29), to3, 0);
                    to3.r(false);
                } else {
                    to3.b0(-1832573138);
                    AbstractC4839iV0.f(p13.g(R.string.toolsui_chess_title, to3), new KU0(interfaceC7329sT3, str3, c5129jf13, c5218k103, 0), to3, 0);
                    to3.r(false);
                }
                return C0589Fq2.a;
        }
    }
}
