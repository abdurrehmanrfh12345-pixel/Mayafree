package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: hV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4588hV0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ String P;
    public final /* synthetic */ C0801Hr2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4588hV0(float f, String str, C0801Hr2 c0801Hr2) {
        super(3);
        this.O = f;
        this.P = str;
        this.Q = c0801Hr2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C0801Hr2 c0801Hr2;
        C9113zb1 c9113zb1;
        TO to;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 h = d.h(d.d(c9113zb12, 1.0f), 0.0f, this.O, 1);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to2, 48);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, h);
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
            YQ2.c(to2, JO.d, h2);
            C1854Rv0 f = M03.f("update");
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(f, null, d.l(c9113zb12, 44), C1589Ph.c().m, to2, 432, 0);
            String g = AT0.g(c9113zb12, 14, to2, R.string.shell_app_update_required_title, to2);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to2, 0, 0, 65530);
            AbstractC8216w03.a(to2, d.f(c9113zb12, 10));
            to2.b0(-865443869);
            String str = this.P;
            boolean p = AbstractC2396Xa2.p(str);
            C0801Hr2 c0801Hr22 = this.Q;
            if (p) {
                String str2 = c0801Hr22 != null ? c0801Hr22.b : null;
                if (str2 == null) {
                    str2 = "";
                }
                to2.b0(-865440977);
                str = AbstractC2396Xa2.p(str2) ^ true ? p13.h(R.string.shell_app_update_required_body, new Object[]{str2}, to2) : "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
                to2.r(false);
            }
            to2.r(false);
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65018);
            String str3 = c0801Hr22 != null ? c0801Hr22.c : null;
            String str4 = str3 == null ? "" : str3;
            to2.b0(-865423152);
            if (!AbstractC2396Xa2.p(str4)) {
                AbstractC8216w03.a(to2, d.f(c9113zb12, 12));
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                InterfaceC0216Cb1 e = FY2.e(d.d(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), false), 1.0f), FY2.d(0, to2, 0, 1));
                c1589Ph.a();
                c9113zb1 = c9113zb12;
                c0801Hr2 = c0801Hr22;
                AbstractC2020Tk2.b(str4, e, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65016);
                to = to2;
            } else {
                c0801Hr2 = c0801Hr22;
                c9113zb1 = c9113zb12;
                to = to2;
            }
            to.r(false);
            AbstractC8216w03.a(to, d.f(c9113zb1, 18));
            c1589Ph.a();
            H2.a(c0801Hr2, C1589Ph.c().k, null, false, to, 0, 12);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
