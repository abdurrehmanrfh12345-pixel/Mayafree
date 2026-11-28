package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class UH extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UH(long j, E90 e90, C6246o8 c6246o8, E90 e902, C8610xa2 c8610xa2, boolean z) {
        super(3);
        this.P = j;
        this.R = e90;
        this.S = c6246o8;
        this.T = e902;
        this.U = c8610xa2;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String upperCase;
        String str;
        C0995Jo0 c0995Jo0;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        boolean z2;
        C8610xa2 c8610xa2;
        String str2;
        long j;
        C8610xa2 c8610xa22;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else if (this.Q && AbstractC2396Xa2.p((String) ((InterfaceC1367Nd1) this.S).getValue())) {
                    String str3 = (String) this.R;
                    if (!AbstractC2396Xa2.p(str3)) {
                        AbstractC6107nZ2.a(M03.z(), p13.g(R.string.toolsui_code_start_build, to), this.P, new C4224g3((OH) this.U, str3, (InterfaceC1367Nd1) this.T, 13), to, 0);
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z3 = to2.a instanceof InterfaceC1693Qh;
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO3 = JO.f;
                    YQ2.c(to2, c6060nO3, b);
                    C6060nO c6060nO4 = JO.e;
                    YQ2.c(to2, c6060nO4, n);
                    C6060nO c6060nO5 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO5);
                    }
                    C6060nO c6060nO6 = JO.d;
                    YQ2.c(to2, c6060nO6, h);
                    InterfaceC0216Cb1 f = LZ2.f(d.l(c9113zb1, 46), AbstractC6304oM1.a);
                    long j2 = this.P;
                    InterfaceC0216Cb1 a = a.a(f, new OI0(TK.m(new ZK(ZK.b(0.9f, j2)), new ZK(ZK.b(0.45f, j2))), null, 0L, 9187343241974906880L, 0), null, 6);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, a);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO3, e);
                    YQ2.c(to2, c6060nO4, n2);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO5);
                    }
                    YQ2.c(to2, c6060nO6, h2);
                    C8610xa2 c8610xa23 = (C8610xa2) this.U;
                    List p = AbstractC8195vw.p("\\s+", 0, AbstractC1564Pa2.s0(c8610xa23.b).toString());
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : p) {
                        if (((String) obj4).length() > 0) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        str = "?";
                        z = false;
                    } else {
                        if (arrayList.size() == 1) {
                            z = false;
                            upperCase = AbstractC1564Pa2.p0(2, (String) arrayList.get(0)).toUpperCase(Locale.ROOT);
                        } else {
                            z = false;
                            upperCase = AbstractC1564Pa2.p0(1, (String) arrayList.get(0)).concat(AbstractC1564Pa2.p0(1, (String) arrayList.get(1))).toUpperCase(Locale.ROOT);
                        }
                        str = upperCase;
                    }
                    AbstractC2020Tk2.b(str, null, ZK.d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to2, 384, 0, 65530);
                    to2.r(true);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, 12));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i3 = to2.P;
                    InterfaceC3431ct1 n3 = to2.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to2, layoutWeightElement);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo03);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO7 = JO.f;
                    YQ2.c(to2, c6060nO7, a2);
                    C6060nO c6060nO8 = JO.e;
                    YQ2.c(to2, c6060nO8, n3);
                    C6060nO c6060nO9 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to2, i3, c6060nO9);
                    }
                    C6060nO c6060nO10 = JO.d;
                    YQ2.c(to2, c6060nO10, h3);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(c8610xa23.b, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to2, 0, 0, 65530);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, 3));
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
                    int i4 = to2.P;
                    InterfaceC3431ct1 n4 = to2.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to2, c9113zb1);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        c0995Jo0 = c0995Jo03;
                        to2.m(c0995Jo0);
                    } else {
                        c0995Jo0 = c0995Jo03;
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO7, b2);
                    YQ2.c(to2, c6060nO8, n4);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                        c6060nO = c6060nO9;
                        AbstractC4244g8.n(i4, to2, i4, c6060nO);
                        c6060nO2 = c6060nO10;
                    } else {
                        c6060nO2 = c6060nO10;
                        c6060nO = c6060nO9;
                    }
                    YQ2.c(to2, c6060nO2, h4);
                    float f2 = 8;
                    InterfaceC0216Cb1 n5 = androidx.compose.foundation.layout.a.n(a.b(LZ2.f(c9113zb1, AbstractC6304oM1.a()), ZK.b(0.18f, j2), PO2.a), f2, 2);
                    I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
                    int i5 = to2.P;
                    InterfaceC3431ct1 n6 = to2.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to2, n5);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO7, e2);
                    YQ2.c(to2, c6060nO8, n6);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to2, i5, c6060nO);
                    }
                    YQ2.c(to2, c6060nO2, h5);
                    AbstractC2020Tk2.b(p13.g(I90.g(c8610xa23.c), to2), null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    to2.r(true);
                    AbstractC8216w03.a(to2, d.p(c9113zb1, f2));
                    boolean z4 = this.Q;
                    if (z4) {
                        z2 = false;
                        str2 = AT0.m(to2, 1853439420, R.string.settings_safety_faces_stale, to2, false);
                        c8610xa2 = c8610xa23;
                    } else {
                        z2 = false;
                        to2.b0(1853442092);
                        c8610xa2 = c8610xa23;
                        List list = c8610xa2.f;
                        String f3 = p13.f(R.plurals.settings_safety_faces_views, list.size(), new Object[]{String.valueOf(list.size())}, to2);
                        to2.r(false);
                        str2 = f3;
                    }
                    if (z4) {
                        c1589Ph.a();
                        j = C1589Ph.c().m;
                    } else {
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                    }
                    C8610xa2 c8610xa24 = c8610xa2;
                    AbstractC2020Tk2.b(str2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    to2.r(true);
                    to2.b0(-799026938);
                    String str4 = c8610xa24.g;
                    if (!AbstractC2396Xa2.p(str4)) {
                        String concat = "📞 ".concat(str4);
                        c1589Ph.a();
                        c8610xa22 = c8610xa24;
                        AbstractC2020Tk2.b(concat, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    } else {
                        c8610xa22 = c8610xa24;
                    }
                    to2.r(false);
                    to2.r(true);
                    LU2.a((InterfaceC0439Ef0) this.R, null, false, null, null, AbstractC1416Np2.o(-180803117, to2, new C8000v90(c8610xa22, 2)), to2, 196608, 30);
                    LU2.a((InterfaceC0439Ef0) this.S, null, false, null, null, AbstractC3552dN.q, to2, 196608, 30);
                    LU2.a((InterfaceC0439Ef0) this.T, null, false, null, null, AbstractC3552dN.r, to2, 196608, 30);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UH(boolean z, String str, long j, InterfaceC1367Nd1 interfaceC1367Nd1, OH oh, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.Q = z;
        this.R = str;
        this.P = j;
        this.S = interfaceC1367Nd1;
        this.U = oh;
        this.T = interfaceC1367Nd12;
    }
}
