package defpackage;

import com.getmaya.android.R;
import java.util.List;

/* loaded from: classes.dex */
public final class VH extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VH(long j, InterfaceC1367Nd1 interfaceC1367Nd1, String str, InterfaceC1367Nd1 interfaceC1367Nd12, OH oh, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(4);
        this.P = j;
        this.Q = interfaceC1367Nd1;
        this.T = str;
        this.R = interfaceC1367Nd12;
        this.U = oh;
        this.S = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj2).intValue();
                TO to = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 112) == 0) {
                    intValue2 |= to.e(intValue) ? 32 : 16;
                }
                if ((intValue2 & 721) == 144 && to.F()) {
                    to.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    FH fh = (FH) ((List) interfaceC1367Nd1.getValue()).get(intValue);
                    boolean z = !fh.b && intValue == TK.l((List) interfaceC1367Nd1.getValue());
                    boolean z2 = !fh.b;
                    to.b0(1866966928);
                    String h = fh.d.isEmpty() ? "" : p13.h(R.string.toolsui_code_attached, new Object[]{SK.R(fh.d, ", ", null, null, null, 62)}, to);
                    to.r(false);
                    AbstractC6107nZ2.b(z2, fh.c, this.P, h, false, AbstractC1416Np2.o(-407528873, to, new UH(z, (String) this.T, this.P, this.R, (OH) this.U, (InterfaceC1367Nd1) this.S)), to, 196608, 16);
                }
                return C0589Fq2.a;
            default:
                Object obj5 = (TE0) obj;
                int intValue3 = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i = (to2.g(obj5) ? 4 : 2) | intValue4;
                } else {
                    i = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i |= to2.e(intValue3) ? 32 : 16;
                }
                if ((i & 147) == 146 && to2.F()) {
                    to2.V();
                } else {
                    R31 r31 = (R31) ((List) this.S).get(intValue3);
                    to2.b0(1149238767);
                    C8036vI0 c8036vI0 = new C8036vI0((CM1) this.T, r31, (C6986r52) this.U, 5);
                    to2.b0(1976746733);
                    boolean g = to2.g(r31);
                    Object Q = to2.Q();
                    Object obj6 = OO.a;
                    if (g || Q == obj6) {
                        Q = new T31(r31, this.Q, 0);
                        to2.l0(Q);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
                    to2.r(false);
                    to2.b0(1976748366);
                    boolean g2 = to2.g(r31);
                    Object Q2 = to2.Q();
                    if (g2 || Q2 == obj6) {
                        Q2 = new T31(r31, this.R, 1);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    Q03.d(r31, this.P, c8036vI0, interfaceC0439Ef0, (InterfaceC0439Ef0) Q2, to2, 0);
                    to2.r(false);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VH(List list, long j, CM1 cm1, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(4);
        this.S = list;
        this.P = j;
        this.T = cm1;
        this.U = c6986r52;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }
}
