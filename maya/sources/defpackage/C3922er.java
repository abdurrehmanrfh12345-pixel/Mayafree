package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: er, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3922er extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ C8970z12 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3922er(boolean z, C8970z12 c8970z12, boolean z2, int i, boolean z3, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(2);
        this.O = z;
        this.P = c8970z12;
        this.Q = z2;
        this.R = i;
        this.S = z3;
        this.T = str;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        String m;
        boolean z;
        C0767Hj0 c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C9113zb1 c9113zb1;
        TO to;
        String g;
        TO to2;
        ?? r4;
        TO to3;
        boolean z2;
        TO to4 = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
            to4.V();
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 e = FY2.e(c9113zb12, FY2.d(0, to4, 0, 1));
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(10), C7363sb1.a0, to4, 6);
            int i = to4.P;
            InterfaceC3431ct1 n = to4.n();
            InterfaceC0216Cb1 h = CP0.h(to4, e);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to4.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to4.f0();
            if (to4.O) {
                to4.m(c0995Jo0);
            } else {
                to4.o0();
            }
            YQ2.c(to4, JO.f, a);
            YQ2.c(to4, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to4, i, c6060nO);
            }
            YQ2.c(to4, JO.d, h);
            boolean z3 = this.O;
            if (z3) {
                to4.b0(-1858270946);
                m = p13.h(R.string.toolsui_home_change_body_default, new Object[]{this.P.b(), "admin"}, to4);
                to4.r(false);
            } else {
                m = AT0.m(to4, -1858113032, R.string.toolsui_home_change_body, to4, false);
            }
            String str = m;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to4, 0, 0, 65530);
            to4.b0(78616118);
            C0767Hj0 c0767Hj02 = OO.a;
            boolean z4 = this.Q;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
            if (z3) {
                z = z4;
                c0767Hj0 = c0767Hj02;
                interfaceC1367Nd1 = interfaceC1367Nd12;
                c9113zb1 = c9113zb12;
                to = to4;
            } else {
                String str2 = (String) interfaceC1367Nd12.getValue();
                boolean z5 = !z4;
                C6013nC0 c6013nC0 = AbstractC4925ir.a;
                C2895ak2 o = AbstractC5106jZ2.o(to4);
                InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                to4.b0(78619762);
                Object Q = to4.Q();
                if (Q == c0767Hj02) {
                    Q = new C6975r3(interfaceC1367Nd12, 11);
                    to4.l0(Q);
                }
                to4.r(false);
                c9113zb1 = c9113zb12;
                interfaceC1367Nd1 = interfaceC1367Nd12;
                z = z4;
                c0767Hj0 = c0767Hj02;
                AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q, d, z5, false, null, EM.l, null, null, null, null, null, null, false, null, c6013nC0, null, true, 0, 0, null, o, to4, 1573296, 12779520, 0, 1933232);
                to = to4;
            }
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.V;
            String str3 = (String) interfaceC1367Nd13.getValue();
            boolean z6 = !z;
            int length = ((String) interfaceC1367Nd13.getValue()).length();
            int i2 = this.R;
            boolean z7 = length > 0 && i2 != 0;
            C6013nC0 c6013nC02 = AbstractC4925ir.a;
            C2895ak2 o2 = AbstractC5106jZ2.o(to);
            C9113zb1 c9113zb13 = c9113zb1;
            InterfaceC0216Cb1 d2 = d.d(c9113zb13, 1.0f);
            to.b0(78636658);
            Object Q2 = to.Q();
            C0767Hj0 c0767Hj03 = c0767Hj0;
            if (Q2 == c0767Hj03) {
                Q2 = new C6975r3(interfaceC1367Nd13, 12);
                to.l0(Q2);
            }
            to.r(false);
            TO to5 = to;
            AbstractC6028nG.i(str3, (InterfaceC0543Ff0) Q2, d2, z6, false, null, EM.m, null, null, null, null, null, null, z7, null, c6013nC02, null, true, 0, 0, null, o2, to5, 1573296, 12779520, 0, 1925040);
            InterfaceC1367Nd1 interfaceC1367Nd14 = this.W;
            String str4 = (String) interfaceC1367Nd14.getValue();
            C2895ak2 o3 = AbstractC5106jZ2.o(to5);
            InterfaceC0216Cb1 d3 = d.d(c9113zb13, 1.0f);
            to5.b0(78654420);
            Object Q3 = to5.Q();
            if (Q3 == c0767Hj03) {
                Q3 = new C6975r3(interfaceC1367Nd14, 13);
                to5.l0(Q3);
            }
            to5.r(false);
            C5802mM c5802mM = EM.n;
            boolean z8 = this.S;
            AbstractC6028nG.i(str4, (InterfaceC0543Ff0) Q3, d3, z6, false, null, c5802mM, null, null, null, null, null, null, z8, null, c6013nC02, null, true, 0, 0, null, o3, to5, 1573296, 12779520, 0, 1925040);
            TO to6 = to5;
            to6.b0(78669099);
            if (((String) interfaceC1367Nd13.getValue()).length() <= 0 || i2 == 0) {
                g = z8 ? p13.g(R.string.toolsui_home_mismatch, to6) : null;
            } else {
                int C = AbstractC8195vw.C(i2);
                if (C == 0) {
                    g = "Use at least 4 characters.";
                } else if (C == 1) {
                    g = "Use at most 32 characters.";
                } else if (C == 2) {
                    g = "Use English letters, numbers and symbols only, with no space at the start or end.";
                } else {
                    if (C != 3) {
                        throw new RuntimeException();
                    }
                    g = "\"admin\" is the default — choose a password of your own.";
                }
            }
            to6.r(false);
            to6.b0(78676917);
            if (g == null) {
                r4 = 0;
                to2 = to6;
            } else {
                c1589Ph.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to6, 0, 0, 65530);
                to2 = to6;
                r4 = 0;
            }
            to2.r(r4);
            to2.b0(78679881);
            if (z) {
                AbstractC4925ir.e(r4, to2, p13.g(R.string.toolsui_home_asking_box, to2));
            }
            to2.r(r4);
            String str5 = this.T;
            if (str5 == null || !TX2.b((C1727Qp1) this.X.getValue(), new C1727Qp1((String) interfaceC1367Nd1.getValue(), (String) interfaceC1367Nd13.getValue()))) {
                str5 = null;
            }
            to2.b0(78684429);
            if (str5 == null) {
                to3 = to2;
                z2 = r4;
            } else {
                c1589Ph.a();
                TO to7 = to2;
                AbstractC2020Tk2.b(str5, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to7, 0, 0, 65530);
                to3 = to7;
                z2 = false;
            }
            to3.r(z2);
            to3.r(true);
        }
        return C0589Fq2.a;
    }
}
