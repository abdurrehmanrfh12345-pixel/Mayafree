package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* renamed from: tk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7650tk2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7650tk2(int i, Object obj, Object obj2) {
        super(3);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String h;
        C9113zb1 c9113zb1 = C9113zb1.b;
        int i = 8;
        Object obj4 = OO.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        int i2 = 0;
        Object obj5 = this.P;
        Object obj6 = this.Q;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                ((Number) obj3).intValue();
                to.b0(-102778667);
                Object Q = to.Q();
                if (Q == obj4) {
                    Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
                }
                Object obj7 = ((C3810eP) Q).N;
                Object Q2 = to.Q();
                if (Q2 == obj4) {
                    Q2 = AbstractC6217o03.g(null, C7562tO2.d0);
                    to.l0(Q2);
                }
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
                InterfaceC1367Nd1 m = AbstractC6217o03.m((InterfaceC0543Ff0) obj5, to);
                Object obj8 = (C7121rd1) obj6;
                boolean g = to.g(obj8);
                Object Q3 = to.Q();
                if (g || Q3 == obj4) {
                    Q3 = new C6401ok2(i2, interfaceC1367Nd1, obj8);
                    to.l0(Q3);
                }
                AbstractC6793qJ2.b(obj8, (InterfaceC0543Ff0) Q3, to);
                boolean i3 = to.i(obj7) | to.g(obj8) | to.g(m);
                Object Q4 = to.Q();
                if (i3 || Q4 == obj4) {
                    Q4 = new C7400sk2((AS) obj7, interfaceC1367Nd1, (C7121rd1) obj6, m, null);
                    to.l0(Q4);
                }
                InterfaceC0216Cb1 a = AbstractC8372wd2.a(c9113zb1, obj8, (InterfaceC0959Jf0) Q4);
                to.r(false);
                return a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    EnumC4655hm enumC4655hm = (EnumC4655hm) obj5;
                    Context context = (Context) obj6;
                    YO2.d(enumC4655hm == null, new XX1(context, i), AbstractC4559hO.a, to2, 384);
                    EnumC4655hm[] values = EnumC4655hm.values();
                    int length = values.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        EnumC4655hm enumC4655hm2 = values[i4];
                        YO2.d(enumC4655hm == enumC4655hm2, new VZ1(6, context, enumC4655hm2), AbstractC1416Np2.o(1940438732, to2, new C0176Br1(8, enumC4655hm2, enumC4655hm)), to2, 384);
                    }
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    Iterator it = EnumC8662xn2.S.iterator();
                    while (it.hasNext()) {
                        EnumC8662xn2 enumC8662xn2 = (EnumC8662xn2) it.next();
                        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj5;
                        boolean z = enumC8662xn2 == ((EnumC8662xn2) interfaceC1367Nd12.getValue());
                        C5241k62 c5241k62 = new C5241k62(enumC8662xn2, (C0993Jn2) obj6, interfaceC1367Nd12, 4);
                        C5802mM o = AbstractC1416Np2.o(-1589202304, to3, new RM1(enumC8662xn2, 13));
                        float f = AbstractC2186Va0.a;
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        long j = C1589Ph.c().k;
                        c1589Ph.a();
                        AbstractC6028nG.d(z, c5241k62, o, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, j, C1589Ph.c().p, to3, 3455), null, null, null, to3, 384, 0, 3832);
                    }
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    if (((JZ) obj5) instanceof EZ) {
                        h = AT0.f(to4, 1165579189, R.string.shell_common_try_again, to4, false);
                    } else {
                        to4.b0(1165581674);
                        h = p13.h(R.string.shell_comp_update_version, new Object[]{((C0801Hr2) obj6).b}, to4);
                        to4.r(false);
                    }
                    AbstractC2020Tk2.b(h, null, 0L, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 196608, 0, 131038);
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    C1854Rv0 a2 = UP2.a();
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC0699Gs0.a(a2, null, d.l(c9113zb1, 44), C1589Ph.c().k, to5, 432, 0);
                    float f2 = 12;
                    AbstractC8216w03.a(to5, d.f(c9113zb1, f2));
                    String g2 = p13.g(((EnumC2336Wl2) ((J92) obj5).getValue()) == EnumC2336Wl2.P ? R.string.shell_lic_promax_active : R.string.shell_lic_pro_active, to5);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to5, 0, 0, 65530);
                    String g3 = AT0.g(c9113zb1, 8, to5, R.string.shell_lic_pro_verified, to5);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to5, 0, 0, 65530);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj6;
                    if (((String) interfaceC1367Nd13.getValue()).length() > 0) {
                        String str = (String) AbstractC4244g8.r(c9113zb1, f2, to5, interfaceC1367Nd13);
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(str, null, C1589Ph.c().l, 0L, null, null, AbstractC0223Cd0.Q, UO2.e(2), null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to5, 12582912, 0, 65338);
                    }
                }
                return c0589Fq2;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    for (String str2 : TK.m("boss", "family", "friend", "guest", "blocked")) {
                        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj5;
                        boolean b = TX2.b((String) interfaceC1367Nd14.getValue(), str2);
                        to6.b0(-645614769);
                        boolean g4 = to6.g(str2);
                        Object Q5 = to6.Q();
                        if (g4 || Q5 == obj4) {
                            Q5 = new C7250s90(str2, interfaceC1367Nd14, 2);
                            to6.l0(Q5);
                        }
                        to6.r(false);
                        C5802mM o2 = AbstractC1416Np2.o(432744081, to6, new C0176Br1(10, (C6675pq2) obj6, str2));
                        float f3 = AbstractC2186Va0.a;
                        C1589Ph c1589Ph3 = C1589Ph.a;
                        c1589Ph3.a();
                        long j2 = C1589Ph.c().k;
                        c1589Ph3.a();
                        AbstractC6028nG.d(b, (InterfaceC0439Ef0) Q5, o2, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, j2, C1589Ph.c().p, to6, 3455), null, null, null, to6, 384, 0, 3832);
                    }
                }
                return c0589Fq2;
            default:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    for (String str3 : (List) obj5) {
                        C1854Rv0 O = M03.O();
                        to7.b0(1100183115);
                        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj6;
                        boolean g5 = to7.g(interfaceC1367Nd15) | to7.g(str3);
                        Object Q6 = to7.Q();
                        if (g5 || Q6 == obj4) {
                            Q6 = new C7250s90(str3, interfaceC1367Nd15, 3);
                            to7.l0(Q6);
                        }
                        to7.r(false);
                        P03.a(O, str3, null, null, 0L, (InterfaceC0439Ef0) Q6, to7, 0, 28);
                    }
                }
                return c0589Fq2;
        }
    }
}
