package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: Fl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0567Fl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0567Fl0(String str, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z) {
        super(2);
        this.Q = str;
        this.R = interfaceC0439Ef0;
        this.P = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        String m;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    String str = (String) this.Q;
                    if (str != null && (interfaceC0439Ef0 = (InterfaceC0439Ef0) this.R) != null) {
                        RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(15237603, to, new C8152vl0(str, 1, this.P)), to, 805306368, 510);
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to2.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to2, c6060nO, b);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to2, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to2, c6060nO4, h);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, layoutWeightElement);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO, a);
                    YQ2.c(to2, c6060nO2, n2);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO3);
                    }
                    YQ2.c(to2, c6060nO4, h2);
                    FI fi = (FI) this.Q;
                    String str2 = fi.b;
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to2, 0, 0, 65530);
                    String str3 = fi.j;
                    if (str3.length() > 0) {
                        to2.b0(-535710608);
                        m = p13.h(R.string.toolsui_sites_at, new Object[]{str3, "getmaya.cloud"}, to2);
                        to2.r(false);
                    } else {
                        m = AT0.m(to2, -535707084, R.string.toolsui_sites_not_online, to2, false);
                    }
                    c1589Ph.a();
                    AbstractC2020Tk2.b(m, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    to2.r(true);
                    AbstractC8216w03.a(to2, d.l(c9113zb1, 8));
                    AbstractC6028nG.g(new II(fi, (InterfaceC1367Nd1) this.R, 2), null, !this.P, null, null, null, null, null, null, AbstractC1416Np2.o(286704702, to2, new I4(fi, 26)), to2, 805306368, 506);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0567Fl0(boolean z, FI fi, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(2);
        this.P = z;
        this.Q = fi;
        this.R = interfaceC1367Nd1;
    }
}
