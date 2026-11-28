package defpackage;

import java.net.InetAddress;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Lo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1203Lo0 implements InterfaceC1450Ny0 {
    public final /* synthetic */ int a;

    public /* synthetic */ C1203Lo0(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC1450Ny0
    public final JK1 a(ME0 me0) {
        InetAddress inetAddress;
        Object a;
        InetAddress inetAddress2;
        String str = null;
        switch (this.a) {
            case 0:
                M50 m50 = (M50) me0.h;
                WE1 we1 = m50 != null ? (WE1) m50.h : null;
                if (we1 != null && (inetAddress = we1.d.getInetAddress()) != null) {
                    str = inetAddress.getHostAddress();
                }
                List list = AbstractC2034To0.a;
                PJ1 pj1 = (PJ1) me0.i;
                AbstractC1930So0 c = str != null ? AbstractC2034To0.c(str) : AbstractC2034To0.b(pj1.a.d);
                if (c instanceof C1618Po0) {
                    throw new C1306Mo0(AbstractC6454oy.g(AbstractC1815Rl1.i(pj1.a.d, " ("), ((C1618Po0) c).a, ") - yahan request nahi bhejti"));
                }
                return me0.f(pj1);
            default:
                M50 m502 = (M50) me0.h;
                WE1 we12 = m502 != null ? (WE1) m502.h : null;
                if (we12 != null && (inetAddress2 = we12.d.getInetAddress()) != null) {
                    str = inetAddress2.getHostAddress();
                }
                Set set = AbstractC1000Jp1.a;
                PJ1 pj12 = (PJ1) me0.i;
                if (str != null) {
                    String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '[', ']');
                    String lowerCase = AbstractC1564Pa2.l0(t0, '%', t0).toLowerCase(Locale.ROOT);
                    if (lowerCase.length() == 0) {
                        a = new C0792Hp1("address khaali hai");
                    } else {
                        int[] b = AbstractC1000Jp1.b(lowerCase);
                        a = b != null ? AbstractC1000Jp1.c(lowerCase, b) : AbstractC1564Pa2.K(lowerCase, ':', 0, false, 6) >= 0 ? AbstractC1000Jp1.d(lowerCase) : new C0792Hp1(AbstractC1815Rl1.g("\"", str, "\" address jaisa nahi hai"));
                    }
                } else {
                    a = AbstractC1000Jp1.a(pj12.a.d);
                }
                if (!(a instanceof C0688Gp1)) {
                    return me0.f(pj12);
                }
                StringBuilder i = AbstractC1815Rl1.i(pj12.a.d, " - ");
                i.append(((C0688Gp1) a).b);
                throw new C0376Dp1(i.toString());
        }
    }
}
