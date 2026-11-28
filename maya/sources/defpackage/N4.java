package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class N4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ IW1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N4(int i, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = as;
        this.R = iw1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C0767Hj0 c0767Hj0;
        boolean z;
        Object obj4;
        String str;
        int i = 5;
        int i2 = 4;
        C9113zb1 c9113zb1 = C9113zb1.b;
        IW1 iw1 = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC7329sT interfaceC7329sT = this.Q;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    for (C1727Qp1 c1727Qp1 : TK.m(new C1727Qp1("slow", Integer.valueOf(R.string.settings_core_adv_typing_slow)), new C1727Qp1("normal", Integer.valueOf(R.string.settings_core_adv_typing_normal)), new C1727Qp1("fast", Integer.valueOf(R.string.settings_core_adv_typing_fast)))) {
                        String str2 = (String) c1727Qp1.N;
                        int intValue = ((Number) c1727Qp1.O).intValue();
                        InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                        boolean b = TX2.b(str2, (String) interfaceC1367Nd12.getValue());
                        M4 m4 = new M4(str2, (AS) interfaceC7329sT, interfaceC1367Nd12, this.R, 0);
                        C5802mM o = AbstractC1416Np2.o(1792854933, to, new C7211s(intValue, i2));
                        float f = AbstractC2186Va0.a;
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        long j = C1589Ph.c().k;
                        c1589Ph.a();
                        AbstractC6028nG.d(b, m4, o, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, j, C1589Ph.c().p, to, 3455), null, null, null, to, 384, 0, 3832);
                    }
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    EnumC8263wC1 enumC8263wC1 = EnumC8263wC1.O;
                    boolean d = AbstractC4817iP2.d(enumC8263wC1, to2);
                    to2.b0(-611110556);
                    Object Q = to2.Q();
                    C0767Hj0 c0767Hj02 = OO.a;
                    if (Q == c0767Hj02) {
                        Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                        to2.l0(Q);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q;
                    if (((Boolean) AT0.c(to2, false, -611108641, interfaceC1367Nd13)).booleanValue()) {
                        String g = p13.g(R.string.settings_core_maya_rename_title, to2);
                        EnumC2336Wl2 c = AbstractC1508Om2.c(enumC8263wC1);
                        EnumC2336Wl2 f2 = AbstractC4817iP2.f(to2);
                        to2.b0(-611096614);
                        Object Q2 = to2.Q();
                        if (Q2 == c0767Hj02) {
                            Q2 = new A71(interfaceC1367Nd13, 24);
                            to2.l0(Q2);
                        }
                        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q2;
                        to2.r(false);
                        c0767Hj0 = c0767Hj02;
                        AbstractC4072fR2.a(g, c, f2, interfaceC0439Ef0, to2, 3072);
                    } else {
                        c0767Hj0 = c0767Hj02;
                    }
                    to2.r(false);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i3 = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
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
                    YQ2.c(to2, JO.f, e);
                    YQ2.c(to2, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to2, i3, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    b bVar = b.a;
                    AbstractC6028nG.i((String) interfaceC1367Nd1.getValue(), new F3(13, (AS) interfaceC7329sT, interfaceC1367Nd1, iw1), d.d(c9113zb1, 1.0f), d, false, null, null, TN.h, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to2), to2, 12583296, 12582912, 0, 1965936);
                    to2.b0(-1415167067);
                    if (d) {
                        z = false;
                    } else {
                        InterfaceC0216Cb1 a = bVar.a();
                        to2.b0(-1415161000);
                        Object Q3 = to2.Q();
                        if (Q3 == c0767Hj0) {
                            Q3 = new A71(interfaceC1367Nd13, 25);
                            to2.l0(Q3);
                        }
                        to2.r(false);
                        InterfaceC0216Cb1 e2 = a.e(a, false, null, null, (InterfaceC0439Ef0) Q3, 7);
                        z = false;
                        AbstractC5426kr.a(e2, to2, 0);
                    }
                    to2.r(z);
                    to2.r(true);
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    IW1.g.getClass();
                    Iterator it = UU1.e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (TX2.b(((C1727Qp1) next).N, (String) interfaceC1367Nd1.getValue())) {
                                obj4 = next;
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    C1727Qp1 c1727Qp12 = (C1727Qp1) obj4;
                    if (c1727Qp12 == null || (str = (String) c1727Qp12.O) == null) {
                        str = (String) interfaceC1367Nd1.getValue();
                    }
                    IW1.g.getClass();
                    AbstractC6357oZ2.j(str, UU1.e(), new F3(14, (AS) interfaceC7329sT, interfaceC1367Nd1, iw1), to3, 64);
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC5106jZ2.l(p13.g(R.string.settings_core_maya_memory_auto, to4), ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), new F3(15, (AS) interfaceC7329sT, interfaceC1367Nd1, iw1), ((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? AT0.f(to4, -1760310306, R.string.settings_core_maya_memory_auto_on, to4, false) : AT0.f(to4, -1760207107, R.string.settings_core_maya_memory_auto_off, to4, false), null, false, "maya.memory_auto", to4, 1572864, 48);
                    AbstractC5106jZ2.a(AT0.g(c9113zb1, 12, to4, R.string.settings_core_maya_memory_note, to4), null, null, to4, 0, 6);
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    UU1 uu1 = IW1.g;
                    String str3 = (String) interfaceC1367Nd1.getValue();
                    uu1.getClass();
                    String str4 = UU1.g(str3).b;
                    List<C7266sD0> list = IW1.T0;
                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                    for (C7266sD0 c7266sD0 : list) {
                        arrayList.add(new C1727Qp1(c7266sD0.a, c7266sD0.b));
                    }
                    AbstractC6357oZ2.j(str4, arrayList, new F3(16, (AS) interfaceC7329sT, interfaceC1367Nd1, iw1), to5, 64);
                }
                return c0589Fq2;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    IW1.g.getClass();
                    for (C1727Qp1 c1727Qp13 : IW1.U0) {
                        String str5 = (String) c1727Qp13.N;
                        String str6 = (String) c1727Qp13.O;
                        InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
                        AbstractC6028nG.d(TX2.b(str5, (String) interfaceC1367Nd14.getValue()), new M4(str5, (AS) interfaceC7329sT, interfaceC1367Nd14, this.R, 1), AbstractC1416Np2.o(-449958829, to6, new C0176Br1(5, str5, str6)), null, false, null, null, null, AbstractC6357oZ2.l(to6), null, null, null, to6, 384, 0, 3832);
                    }
                }
                return c0589Fq2;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC6617pc0.a(null, AbstractC3385ci.g(8), AbstractC3385ci.g(4), 0, 0, null, AbstractC1416Np2.o(2006437277, to7, new N4(i, (AS) interfaceC7329sT, interfaceC1367Nd1, iw1)), to7, 1573296, 57);
                }
                return c0589Fq2;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC6028nG.i((String) interfaceC1367Nd1.getValue(), new F3(17, (AS) interfaceC7329sT, interfaceC1367Nd1, iw1), d.d(c9113zb1, 1.0f), false, false, null, null, TN.c, null, null, null, null, null, false, null, new C6013nC0(0, null, 4, 0, 123), null, true, 0, 0, null, AbstractC5106jZ2.o(to8), to8, 12583296, 12779520, 0, 1933176);
                }
                return c0589Fq2;
            default:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    IW1.g.getClass();
                    for (C1727Qp1 c1727Qp14 : IW1.R0) {
                        String str7 = (String) c1727Qp14.N;
                        String str8 = (String) c1727Qp14.O;
                        InterfaceC1367Nd1 interfaceC1367Nd15 = this.P;
                        AbstractC6028nG.d(TX2.b(str7, (String) interfaceC1367Nd15.getValue()), new M4(str7, (AS) interfaceC7329sT, interfaceC1367Nd15, this.R, 2), AbstractC1416Np2.o(-430417707, to9, new C4909in(str8, 21)), null, false, null, null, null, AbstractC6357oZ2.l(to9), null, null, null, to9, 384, 0, 3832);
                    }
                }
                return c0589Fq2;
        }
    }
}
