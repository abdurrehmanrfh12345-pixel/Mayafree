package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class FU0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FU0(IW1 iw1, EnumC0392Dt1 enumC0392Dt1, C7450sx0 c7450sx0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, InterfaceC1367Nd1 interfaceC1367Nd13, boolean z) {
        super(4);
        this.U = iw1;
        this.V = enumC0392Dt1;
        this.W = c7450sx0;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.T = interfaceC7329sT;
        this.X = str;
        this.Y = c5129jf1;
        this.Z = c5218k10;
        this.S = interfaceC1367Nd13;
        this.P = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0474, code lost:
    
        if (defpackage.TX2.b(r12.Q(), java.lang.Integer.valueOf(r10)) == false) goto L109;
     */
    @Override // defpackage.InterfaceC1167Lf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        EnumC1719Qn1 enumC1719Qn1;
        C0589Fq2 c0589Fq2;
        C0589Fq2 c0589Fq22;
        C2657Zo c2657Zo;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1693Qh interfaceC1693Qh;
        C5218k10 c5218k10;
        C5129jf1 c5129jf1;
        boolean z;
        boolean z2;
        int i;
        C0589Fq2 c0589Fq23 = C0589Fq2.a;
        Object obj5 = this.X;
        Object obj6 = this.Y;
        Object obj7 = this.Z;
        Object obj8 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.Q;
        boolean z3 = this.P;
        Object obj9 = this.V;
        Object obj10 = this.U;
        switch (this.O) {
            case 0:
                TO to = (TO) obj3;
                ((Number) obj4).intValue();
                InterfaceC1367Nd1 d = AbstractC6571pQ2.d(MayaForegroundService.G5, to);
                InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(MayaForegroundService.I5, to);
                InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(MayaForegroundService.O5, to);
                InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(MayaForegroundService.j6, to);
                InterfaceC1367Nd1 d5 = AbstractC6571pQ2.d(MayaForegroundService.o6, to);
                InterfaceC1367Nd1 d6 = AbstractC6571pQ2.d(MayaForegroundService.x6, to);
                InterfaceC1367Nd1 d7 = AbstractC6571pQ2.d(MayaForegroundService.u6, to);
                InterfaceC1367Nd1 d8 = AbstractC6571pQ2.d(MayaForegroundService.z6, to);
                InterfaceC1367Nd1 d9 = AbstractC6571pQ2.d(MayaForegroundService.F6, to);
                Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
                to.b0(-1833538697);
                Object Q = to.Q();
                C0767Hj0 c0767Hj0 = OO.a;
                if (Q == c0767Hj0) {
                    Q = Boolean.valueOf(AbstractC3211c03.a(context));
                    to.l0(Q);
                }
                boolean booleanValue = ((Boolean) Q).booleanValue();
                to.r(false);
                to.b0(-1833532918);
                Object Q2 = to.Q();
                if (Q2 == c0767Hj0) {
                    Q2 = Boolean.valueOf(!AbstractC4088fV2.f(context).b());
                    to.l0(Q2);
                }
                boolean booleanValue2 = ((Boolean) Q2).booleanValue();
                to.r(false);
                IW1 iw1 = (IW1) obj10;
                InterfaceC1367Nd1 b = AbstractC6571pQ2.b(new C7834uU0(iw1.f, booleanValue, booleanValue2), new C7420sp2("", "", Boolean.valueOf(booleanValue || booleanValue2)), to, 8);
                C6490p61 c6490p61 = iw1.f;
                InterfaceC1367Nd1 b2 = AbstractC6571pQ2.b(new C4987j6(c6490p61, 5), "", to, 56);
                InterfaceC1367Nd1 b3 = AbstractC6571pQ2.b(new C4987j6(c6490p61, 6), C0795Hq0.e, to, 8);
                boolean z4 = ((Number) AbstractC6571pQ2.d(C6139nh2.j, to).getValue()).intValue() > 0 && ((Boolean) AbstractC6571pQ2.d(AbstractC1177Lh2.c, to).getValue()).booleanValue() && ((Boolean) AbstractC1177Lh2.d.getValue()).booleanValue();
                EnumC5732m41 enumC5732m41 = (EnumC5732m41) d.getValue();
                EnumC5732m41 enumC5732m412 = (EnumC5732m41) d2.getValue();
                List list = (List) d3.getValue();
                EnumC1463Ob1 enumC1463Ob1 = (EnumC1463Ob1) d4.getValue();
                boolean booleanValue3 = ((Boolean) d5.getValue()).booleanValue();
                float floatValue = ((Number) d6.getValue()).floatValue();
                boolean booleanValue4 = ((Boolean) d7.getValue()).booleanValue();
                boolean booleanValue5 = ((Boolean) d8.getValue()).booleanValue();
                String str = (String) d9.getValue();
                String str2 = (String) interfaceC1367Nd14.getValue();
                int intValue = ((Number) interfaceC1367Nd13.getValue()).intValue();
                EnumC0576Fn1 b4 = AbstractC5821mQ2.b((String) ((C7420sp2) b.getValue()).N);
                String str3 = (String) ((C7420sp2) b.getValue()).O;
                EnumC1719Qn1[] values = EnumC1719Qn1.values();
                int length = values.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        enumC1719Qn1 = values[i2];
                        if (!TX2.b(enumC1719Qn1.N, str3)) {
                            i2++;
                        }
                    } else {
                        enumC1719Qn1 = null;
                    }
                }
                EnumC1719Qn1 enumC1719Qn12 = enumC1719Qn1 == null ? EnumC1719Qn1.S : enumC1719Qn1;
                C0795Hq0 c0795Hq0 = (C0795Hq0) b3.getValue();
                boolean booleanValue6 = ((Boolean) ((C7420sp2) b.getValue()).P).booleanValue();
                String str4 = (String) b2.getValue();
                C6819qQ0 c6819qQ0 = new C6819qQ0(context, 6);
                Q7 q7 = new Q7(context, 6);
                InterfaceC7329sT interfaceC7329sT = this.T;
                String str5 = (String) obj5;
                C5129jf1 c5129jf12 = (C5129jf1) obj6;
                C5218k10 c5218k102 = (C5218k10) obj7;
                AbstractC0163Bo0.d(enumC5732m41, enumC5732m412, list, enumC1463Ob1, booleanValue3, floatValue, booleanValue4, booleanValue5, str, (EnumC0392Dt1) obj9, str2, intValue, b4, enumC1719Qn12, c0795Hq0, booleanValue6, str4, (C7450sx0) ((InterfaceC0439Ef0) obj8), c6819qQ0, q7, z4, new YT0(interfaceC7329sT, str5, c5129jf12, c5218k102, 25), new Q7(context, 7), new C4495h8(context, 2), to, 512, 0, 0);
                InterfaceC1367Nd1 d10 = AbstractC6571pQ2.d(C8139vi.e, to);
                InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C7294sK0.f0, to, 3080, 6);
                to.b0(-1833334298);
                if (!((Boolean) d10.getValue()).booleanValue() || ((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                    c0589Fq2 = c0589Fq23;
                } else {
                    c0589Fq2 = c0589Fq23;
                    AbstractC6793qJ2.e(to, new C7084rU0(null, interfaceC1367Nd15, context), c0589Fq2);
                }
                to.r(false);
                EnumC4208fz2 enumC4208fz2 = (EnumC4208fz2) AbstractC6571pQ2.d(C3706dz2.c, to).getValue();
                if (!(!((Boolean) d10.getValue()).booleanValue())) {
                    enumC4208fz2 = null;
                }
                to.b0(-1833300601);
                boolean booleanValue7 = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
                C2657Zo c2657Zo2 = C7363sb1.P;
                b bVar = b.a;
                C2657Zo c2657Zo3 = C7363sb1.O;
                C9113zb1 c9113zb1 = C9113zb1.b;
                InterfaceC1693Qh interfaceC1693Qh2 = to.a;
                if (booleanValue7 || ((Boolean) d10.getValue()).booleanValue() || enumC4208fz2 != null) {
                    FillElement fillElement = d.c;
                    c0589Fq22 = c0589Fq2;
                    float f = X51.d;
                    EnumC4208fz2 enumC4208fz22 = enumC4208fz2;
                    float f2 = X51.b;
                    InterfaceC0216Cb1 n = a.n(fillElement, f, f2);
                    I61 e = AbstractC5426kr.e(c2657Zo3, false);
                    int i3 = to.P;
                    c2657Zo = c2657Zo3;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, n);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    interfaceC1367Nd1 = d10;
                    boolean z5 = interfaceC1693Qh2 instanceof InterfaceC1693Qh;
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    interfaceC1693Qh = interfaceC1693Qh2;
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to, c6060nO, e);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to, c6060nO2, n2);
                    C6060nO c6060nO3 = JO.g;
                    c5218k10 = c5218k102;
                    if (!to.O) {
                        c5129jf1 = c5129jf12;
                        break;
                    } else {
                        c5129jf1 = c5129jf12;
                    }
                    AbstractC4244g8.n(i3, to, i3, c6060nO3);
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h);
                    InterfaceC0216Cb1 b5 = bVar.b(c9113zb1, c2657Zo2);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(f2), C7363sb1.b0, to, 48);
                    int i4 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, b5);
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO, a);
                    YQ2.c(to, c6060nO2, n3);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to, i4, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    to.b0(-1498184073);
                    if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                        z = false;
                        KQ2.a(new YT0(interfaceC7329sT, str5, c5129jf1, c5218k10, 26), null, to, 0);
                    } else {
                        z = false;
                    }
                    to.r(z);
                    androidx.compose.animation.a.c(((Boolean) interfaceC1367Nd1.getValue()).booleanValue() && !((Boolean) interfaceC1367Nd15.getValue()).booleanValue(), null, S40.a(null, 3), S40.b(AbstractC4833iT2.q(700, 0, null, 6), 2).a(S40.d(AbstractC4833iT2.q(700, 0, null, 6), 14)), null, AbstractC1416Np2.o(583196001, to, new C6718q1(context, 2)), to, 200064, 18);
                    to.b0(-1498132323);
                    if (enumC4208fz22 == null) {
                        enumC4208fz2 = enumC4208fz22;
                        z2 = false;
                    } else {
                        enumC4208fz2 = enumC4208fz22;
                        z2 = false;
                        RS2.c(enumC4208fz2, null, to, 0);
                    }
                    AbstractC8232w42.k(to, z2, true, true);
                } else {
                    interfaceC1693Qh = interfaceC1693Qh2;
                    interfaceC1367Nd1 = d10;
                    c5129jf1 = c5129jf12;
                    c0589Fq22 = c0589Fq2;
                    c5218k10 = c5218k102;
                    c2657Zo = c2657Zo3;
                    z2 = false;
                }
                to.r(z2);
                if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue() && !((Boolean) interfaceC1367Nd1.getValue()).booleanValue() && enumC4208fz2 == null) {
                    InterfaceC0216Cb1 n4 = a.n(d.c, X51.d, X51.b);
                    C2657Zo c2657Zo4 = c2657Zo;
                    I61 e2 = AbstractC5426kr.e(c2657Zo4, false);
                    int i5 = to.P;
                    InterfaceC3431ct1 n5 = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, n4);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z6 = interfaceC1693Qh instanceof InterfaceC1693Qh;
                    if (!z6) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo02);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO5 = JO.f;
                    YQ2.c(to, c6060nO5, e2);
                    C6060nO c6060nO6 = JO.e;
                    YQ2.c(to, c6060nO6, n5);
                    C6060nO c6060nO7 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to, i5, c6060nO7);
                    }
                    C6060nO c6060nO8 = JO.d;
                    YQ2.c(to, c6060nO8, h3);
                    InterfaceC0216Cb1 b6 = bVar.b(c9113zb1, c2657Zo2);
                    I61 e3 = AbstractC5426kr.e(c2657Zo4, false);
                    int i6 = to.P;
                    InterfaceC3431ct1 n6 = to.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to, b6);
                    if (!z6) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo02);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO5, e3);
                    YQ2.c(to, c6060nO6, n6);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to, i6, c6060nO7);
                    }
                    YQ2.c(to, c6060nO8, h4);
                    DT2.a(z3, new YT0(interfaceC7329sT, str5, c5129jf1, c5218k10, 27), to, 0);
                    to.r(true);
                    to.r(true);
                }
                return c0589Fq22;
            default:
                TE0 te0 = (TE0) obj;
                int intValue2 = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue3 = ((Number) obj4).intValue();
                if ((intValue3 & 6) == 0) {
                    i = intValue3 | (to2.g(te0) ? 4 : 2);
                } else {
                    i = intValue3;
                }
                if ((intValue3 & 48) == 0) {
                    i |= to2.e(intValue2) ? 32 : 16;
                }
                if ((i & 147) == 146 && to2.F()) {
                    to2.V();
                } else {
                    OU1 ou1 = (OU1) ((List) obj10).get(intValue2);
                    to2.b0(1988282045);
                    C0021Ae2 c0021Ae2 = GU1.a;
                    AU1 d11 = GU1.d(ou1.a);
                    if (d11 == null) {
                        to2.r(false);
                    } else {
                        float f3 = AbstractC2842aX1.a;
                        EnumC2336Wl2 enumC2336Wl2 = d11.k;
                        int i7 = enumC2336Wl2 == null ? -1 : ZW1.a[enumC2336Wl2.ordinal()];
                        boolean z7 = i7 != -1 && (i7 == 1 ? !z3 : !((EnumC2336Wl2) ((J92) obj9).getValue()).a(enumC2336Wl2));
                        String str6 = (String) interfaceC1367Nd14.getValue();
                        String str7 = (String) ((Map) interfaceC1367Nd13.getValue()).get(d11.a);
                        EnumC4949ix0 enumC4949ix0 = d11.m;
                        Boolean bool = (enumC4949ix0 == null || z7) ? null : (Boolean) ((Map) interfaceC1367Nd12.getValue()).get(enumC4949ix0);
                        AS as = (AS) this.T;
                        Context context2 = (Context) obj8;
                        AbstractC2842aX1.g(d11, str6, str7, z7, bool, new P2(enumC4949ix0, as, this.S, context2, this.R, 15), new C4316gQ(d11, (I62) obj5, (BU0) ((InterfaceC0543Ff0) obj6), as, this.Q, context2, (InterfaceC1367Nd1) obj7), to2, 8);
                        to2.r(false);
                    }
                }
                return c0589Fq23;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FU0(List list, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, AS as, Context context, I62 i62, BU0 bu0, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(4);
        this.U = list;
        this.P = z;
        this.V = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = as;
        this.W = context;
        this.X = i62;
        this.Y = bu0;
        this.Z = interfaceC1367Nd15;
    }
}
