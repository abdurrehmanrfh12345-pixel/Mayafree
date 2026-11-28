package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: e02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3711e02 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ BZ1 P;
    public final /* synthetic */ C2663Zp1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3711e02(BZ1 bz1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(2);
        this.O = i;
        this.P = bz1;
        this.Q = c2663Zp1;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    String g = p13.g(R.string.toolsui_sites_could_not_check, to);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC8216w03.a(to, d.f(c9113zb1, 4));
                    String str = ((C8355wZ1) this.P).a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 10));
                    to.b0(-646128782);
                    Object Q = to.Q();
                    if (Q == OO.a) {
                        Q = new C4635hh(29, this.Q);
                        to.l0(Q);
                    }
                    to.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q, null, !((Boolean) this.R.getValue()).booleanValue(), null, null, null, null, null, null, WN.g, to, 805306374, 506);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    String g2 = p13.g(R.string.toolsui_sites_server_no, to2);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to2, 0, 0, 65530);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    AbstractC8216w03.a(to2, d.f(c9113zb12, 4));
                    String str2 = ((AZ1) this.P).a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, 10));
                    to2.b0(-646113166);
                    Object Q2 = to2.Q();
                    if (Q2 == OO.a) {
                        Q2 = new C3962f02(0, this.Q);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q2, null, !((Boolean) this.R.getValue()).booleanValue(), null, null, null, null, null, null, WN.h, to2, 805306374, 506);
                }
                return C0589Fq2.a;
        }
    }
}
