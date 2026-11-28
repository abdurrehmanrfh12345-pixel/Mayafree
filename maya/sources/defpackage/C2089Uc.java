package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.layout.a;
import java.io.File;

/* renamed from: Uc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2089Uc extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2089Uc(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, C8610xa2 c8610xa2, C6986r52 c6986r52, Context context, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(2);
        this.O = 5;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = c8610xa2;
        this.T = c6986r52;
        this.S = context;
        this.U = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj3 = this.S;
        Object obj4 = this.R;
        Object obj5 = this.T;
        Object obj6 = this.U;
        Object obj7 = this.Q;
        Object obj8 = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    Object Q = to.Q();
                    Object obj9 = OO.a;
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) obj4;
                    C3115bd c3115bd = (C3115bd) obj3;
                    if (Q == obj9) {
                        Q = (C3822eS) interfaceC0543Ff0.l(c3115bd);
                        to.l0(Q);
                    }
                    C3822eS c3822eS = (C3822eS) Q;
                    C1620Po2 c1620Po2 = (C1620Po2) obj8;
                    Object c = c1620Po2.f().c();
                    Object obj10 = this.Q;
                    boolean h = to.h(TX2.b(c, obj10));
                    Object Q2 = to.Q();
                    if (h || Q2 == obj9) {
                        Q2 = TX2.b(c1620Po2.f().c(), obj10) ? C6489p60.b : ((C3822eS) interfaceC0543Ff0.l(c3115bd)).b;
                        to.l0(Q2);
                    }
                    C6489p60 c6489p60 = (C6489p60) Q2;
                    Object Q3 = to.Q();
                    C3419cq1 c3419cq1 = c1620Po2.d;
                    if (Q3 == obj9) {
                        Q3 = new C2505Yc(TX2.b(obj10, c3419cq1.getValue()));
                        to.l0(Q3);
                    }
                    C2505Yc c2505Yc = (C2505Yc) Q3;
                    W40 w40 = c3822eS.a;
                    boolean i = to.i(c3822eS);
                    Object Q4 = to.Q();
                    if (i || Q4 == obj9) {
                        Q4 = new I4(c3822eS, 1);
                        to.l0(Q4);
                    }
                    InterfaceC0216Cb1 b = a.b(c9113zb1, (InterfaceC1063Kf0) Q4);
                    c2505Yc.b.setValue(Boolean.valueOf(TX2.b(obj10, c3419cq1.getValue())));
                    InterfaceC0216Cb1 k = b.k(c2505Yc);
                    boolean i2 = to.i(obj10);
                    Object Q5 = to.Q();
                    if (i2 || Q5 == obj9) {
                        Q5 = new C1985Tc(obj10, 0);
                        to.l0(Q5);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) Q5;
                    boolean g = to.g(c6489p60);
                    Object Q6 = to.Q();
                    if (g || Q6 == obj9) {
                        Q6 = new K(c6489p60, 6);
                        to.l0(Q6);
                    }
                    androidx.compose.animation.a.a((C1620Po2) obj8, interfaceC0543Ff02, k, w40, c6489p60, (InterfaceC0959Jf0) Q6, AbstractC1416Np2.o(-616195562, to, new C8225w3((C6986r52) obj5, obj10, c3115bd, (C5802mM) ((InterfaceC1167Lf0) obj6), 2)), to, 12582912);
                }
                return c0589Fq2;
            case 1:
                ((InterfaceC1367Nd1) obj7).setValue(Boolean.TRUE);
                KX2.d((InterfaceC7329sT) obj8, null, 0, new C4133fh((Context) obj4, (String) obj, (EnumC2163Uu1) obj2, (Context) obj3, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj5, (C2663Zp1) obj6, null), 3);
                return c0589Fq2;
            case 2:
                ((InterfaceC1367Nd1) obj7).setValue(Boolean.TRUE);
                KX2.d((InterfaceC7329sT) obj8, null, 0, new C6886qh((Context) obj4, (String) obj, (EnumC2163Uu1) obj2, (Context) obj3, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj6, null), 3);
                return c0589Fq2;
            case 3:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C6468p1 c6468p1 = new C6468p1((JK) obj8, (FI) obj7, (Context) obj4, (InterfaceC1367Nd1) obj3, (InterfaceC1367Nd1) obj5, (C2663Zp1) obj6, 2);
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(c6468p1, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to2, 14), null, null, null, null, MM.g, to2, 805306368, 494);
                }
                return c0589Fq2;
            case 4:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C6468p1 c6468p12 = new C6468p1((C2848aZ) obj8, (File) obj7, (Context) obj4, (InterfaceC1367Nd1) obj3, (InterfaceC1367Nd1) obj5, (C2663Zp1) obj6, 3);
                    C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(c6468p12, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to3, 14), null, null, null, null, UM.d, to3, 805306368, 494);
                }
                return c0589Fq2;
            case 5:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    RX2.c(new C6468p1((AS) ((InterfaceC7329sT) obj8), (InterfaceC1367Nd1) obj7, (C8610xa2) obj4, (C6986r52) obj5, (Context) obj3, (InterfaceC1367Nd1) obj6), null, false, null, null, null, null, null, null, AbstractC3552dN.k, to4, 805306368, 510);
                }
                return c0589Fq2;
            case 6:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    RX2.c(new C6468p1((AS) ((InterfaceC7329sT) obj8), (InterfaceC1367Nd1) obj7, (Context) obj4, (InterfaceC1367Nd1) obj3, (C6986r52) obj5, (InterfaceC1367Nd1) obj6), null, false, null, null, null, null, null, null, AbstractC3552dN.m, to5, 805306368, 510);
                }
                return c0589Fq2;
            case 7:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    RX2.c(new C6468p1((AS) ((InterfaceC7329sT) obj8), (InterfaceC1367Nd1) obj7, (C1221Lt) obj4, (C8683xt) obj3, (C3572dS) obj5, (Context) obj6, 9), null, false, null, null, null, null, null, null, AbstractC6806qN.d, to6, 805306368, 510);
                }
                return c0589Fq2;
            case 8:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(8), C7363sb1.a0, to7, 6);
                    int i3 = to7.P;
                    InterfaceC3431ct1 n = to7.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to7, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to7.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to7.f0();
                    if (to7.O) {
                        to7.m(c0995Jo0);
                    } else {
                        to7.o0();
                    }
                    YQ2.c(to7, JO.f, a);
                    YQ2.c(to7, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to7.O || !TX2.b(to7.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to7, i3, c6060nO);
                    }
                    YQ2.c(to7, JO.d, h2);
                    to7.b0(-385664820);
                    for (String str : C3204bz1.b) {
                        AbstractC8582xT2.f(YS2.f(str, to7), new C4316gQ((InterfaceC7329sT) obj8, (InterfaceC1367Nd1) obj7, (C0204By1) obj4, (String) obj3, (C4628hf0) obj5, str, (InterfaceC1367Nd1) obj6, 10), AbstractC2018Tk0.m, d.d(c9113zb1, 1.0f), false, false, androidx.compose.foundation.layout.a.b(0.0f, 12, 1), to7, 1576320, 48);
                    }
                    to7.r(false);
                    to7.r(true);
                }
                return c0589Fq2;
            case 9:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    C6468p1 c6468p13 = new C6468p1((C4363gb2) obj8, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj4, (IW1) obj3, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj6, 22);
                    C9169zp1 c9169zp13 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(c6468p13, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to8, 14), null, null, null, null, AbstractC3055bO.b, to8, 805306368, 494);
                }
                return c0589Fq2;
            case 10:
                EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) obj;
                String str2 = (String) obj2;
                int ordinal = enumC0392Dt1.ordinal();
                if (ordinal == 0) {
                    ((InterfaceC1367Nd1) obj7).setValue(str2);
                } else if (ordinal == 1) {
                    ((InterfaceC1367Nd1) obj4).setValue(str2);
                } else if (ordinal == 2) {
                    ((InterfaceC1367Nd1) obj3).setValue(str2);
                } else if (ordinal == 3) {
                    ((InterfaceC1367Nd1) obj5).setValue(str2);
                }
                KX2.d((InterfaceC7329sT) obj8, null, 0, new C4706hy2((IW1) obj6, enumC0392Dt1, str2, null), 3);
                return c0589Fq2;
            case 11:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    RX2.c(new SF2((AS) ((InterfaceC7329sT) obj8), (C6986r52) obj5, (Context) obj7, (O71) obj4, (InterfaceC1367Nd1) obj3, (InterfaceC1367Nd1) obj6), null, false, null, null, null, null, null, null, AbstractC8059vO.p, to9, 805306368, 510);
                }
                return c0589Fq2;
            default:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    RX2.c(new C6468p1((AS) ((InterfaceC7329sT) obj8), (C6986r52) obj5, (Context) obj7, (C4686ht2) obj4, (InterfaceC1367Nd1) obj3, (InterfaceC1367Nd1) obj6), null, false, null, null, null, null, null, null, AbstractC8059vO.l, to10, 805306368, 510);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2089Uc(AS as, C6986r52 c6986r52, Context context, Object obj, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(2);
        this.O = i;
        this.P = as;
        this.T = c6986r52;
        this.Q = context;
        this.R = obj;
        this.S = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2089Uc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        super(2);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
        this.T = obj5;
        this.U = obj6;
    }
}
