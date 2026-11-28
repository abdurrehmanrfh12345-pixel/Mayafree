package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: Na, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1353Na extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ J92 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1353Na(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(2);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        String m;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        J92 j92 = this.P;
        int i = 0;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    ((InterfaceC0959Jf0) j92.getValue()).j(to, 0);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    DS2.b(AbstractC6832qT1.b(c9113zb1, false, G1.o0), AbstractC1416Np2.o(-533674951, to2, new C1353Na((InterfaceC1367Nd1) j92, i)), to2, 48);
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C4061fP c4061fP = AbstractC2293Wb.a;
                    ((InterfaceC0959Jf0) j92.getValue()).j(to3, 0);
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i2 = to4.P;
                    InterfaceC3431ct1 n = to4.n();
                    InterfaceC0216Cb1 h = CP0.h(to4, c9113zb1);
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
                    YQ2.c(to4, JO.f, e);
                    YQ2.c(to4, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to4, i2, c6060nO);
                    }
                    YQ2.c(to4, JO.d, h);
                    b bVar = b.a;
                    C1854Rv0 S = M03.S();
                    if (((Number) ((InterfaceC1367Nd1) j92).getValue()).intValue() > 0) {
                        to4.b0(-82771122);
                        m = p13.h(R.string.shell_app_notifications_unread, new Object[]{String.valueOf(((Number) j92.getValue()).intValue())}, to4);
                        to4.r(false);
                    } else {
                        m = AT0.m(to4, -82598452, R.string.shell_common_notifications, to4, false);
                    }
                    String str = m;
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC0699Gs0.a(S, str, null, C1589Ph.c().p, to4, 0, 4);
                    to4.b0(274439694);
                    if (((Number) j92.getValue()).intValue() > 0) {
                        InterfaceC0216Cb1 f = LZ2.f(d.l(bVar.b(c9113zb1, C7363sb1.Q), 8), AbstractC6304oM1.a);
                        c1589Ph.a();
                        AbstractC5426kr.a(a.b(f, C1589Ph.c().m, PO2.a), to4, 0);
                    }
                    to4.r(false);
                    to4.r(true);
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.shell_app_forget_body, new Object[]{SK.R((List) j92.getValue(), "\n", null, null, ZR0.b0, 30)}, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return c0589Fq2;
            default:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to6.F()) {
                    to6.V();
                } else {
                    InterfaceC0216Cb1 b = AbstractC6832qT1.b(c9113zb1, false, C3995f81.Z);
                    I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
                    int i3 = to6.P;
                    InterfaceC3431ct1 n2 = to6.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to6, b);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to6.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to6.f0();
                    if (to6.O) {
                        to6.m(c0995Jo02);
                    } else {
                        to6.o0();
                    }
                    YQ2.c(to6, JO.f, e2);
                    YQ2.c(to6, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to6, i3, c6060nO2);
                    }
                    YQ2.c(to6, JO.d, h2);
                    ((InterfaceC0959Jf0) j92.getValue()).j(to6, 0);
                    to6.r(true);
                }
                return c0589Fq2;
        }
    }
}
