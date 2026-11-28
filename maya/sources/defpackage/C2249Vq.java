package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: Vq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2249Vq extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249Vq(C4021fF c4021fF, boolean z, boolean z2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(2);
        this.U = c4021fF;
        this.P = z;
        this.Q = z2;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    to.b0(-1003349613);
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.U;
                    boolean g = to.g(interfaceC0959Jf0);
                    Object Q = to.Q();
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
                    if (g || Q == OO.a) {
                        Q = new C6246o8(interfaceC0959Jf0, this.R, interfaceC1367Nd1, this.T, 4);
                        to.l0(Q);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
                    boolean z3 = false;
                    to.r(false);
                    if (!this.P && this.Q && ((String) interfaceC1367Nd1.getValue()).length() > 0) {
                        z3 = true;
                    }
                    RX2.c(interfaceC0439Ef0, null, z3, null, null, null, null, null, null, EM.d, to, 805306368, 506);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 e = FY2.e(c9113zb1, FY2.d(0, to2, 0, 1));
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(10), C7363sb1.a0, to2, 6);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, a);
                    YQ2.c(to2, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    String h2 = p13.h(R.string.toolsui_home_add_id_body, new Object[]{"admin"}, to2);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                    String str = (String) interfaceC1367Nd12.getValue();
                    boolean z4 = this.P;
                    boolean z5 = !z4;
                    boolean z6 = ((String) interfaceC1367Nd12.getValue()).length() >= 12 && !this.Q;
                    C6013nC0 c6013nC0 = new C6013nC0(1, Boolean.FALSE, 0, 0, 124);
                    C2895ak2 o = AbstractC5106jZ2.o(to2);
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    to2.b0(-1308984203);
                    Object Q2 = to2.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    if (Q2 == c0767Hj0) {
                        Q2 = new C6975r3(interfaceC1367Nd12, 8);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q2, d, z5, false, null, EM.g, EM.h, null, null, null, null, null, z6, null, c6013nC0, null, true, 0, 0, null, o, to2, 14156208, 12779520, 0, 1924912);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.S;
                    String str2 = (String) interfaceC1367Nd13.getValue();
                    C6013nC0 c6013nC02 = AbstractC4925ir.a;
                    C2895ak2 o2 = AbstractC5106jZ2.o(to2);
                    InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
                    to2.b0(-1308958929);
                    Object Q3 = to2.Q();
                    if (Q3 == c0767Hj0) {
                        Q3 = new C6975r3(interfaceC1367Nd13, 9);
                        to2.l0(Q3);
                    }
                    to2.r(false);
                    AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q3, d2, z5, false, null, EM.i, null, null, null, null, null, null, false, null, c6013nC02, null, true, 0, 0, null, o2, to2, 1573296, 12779520, 0, 1933232);
                    to2.b0(-1308946143);
                    if (z4) {
                        z = false;
                        AbstractC4925ir.e(0, to2, p13.g(R.string.toolsui_home_asking_box, to2));
                    } else {
                        z = false;
                    }
                    to2.r(z);
                    String str3 = (String) this.U;
                    if (str3 == null || !TX2.b((C1727Qp1) this.T.getValue(), new C1727Qp1((String) interfaceC1367Nd12.getValue(), (String) interfaceC1367Nd13.getValue()))) {
                        str3 = null;
                    }
                    to2.b0(-1308941467);
                    if (str3 == null) {
                        z2 = z;
                    } else {
                        c1589Ph.a();
                        AbstractC2020Tk2.b(str3, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                        z2 = false;
                    }
                    to2.r(z2);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249Vq(boolean z, boolean z2, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(2);
        this.P = z;
        this.Q = z2;
        this.U = str;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }
}
