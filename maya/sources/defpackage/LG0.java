package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class LG0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LG0(Object obj, long j, Object obj2, int i) {
        super(3);
        this.O = i;
        this.Q = obj;
        this.P = j;
        this.R = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00da, code lost:
    
        if (defpackage.TX2.b(r2.Q(), java.lang.Integer.valueOf(r11)) == false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x046f  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        long j;
        Object obj4;
        boolean z;
        boolean z2;
        String str;
        String f;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj5 = this.R;
        Object obj6 = this.Q;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i2 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, b);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    VF0 vf0 = (VF0) obj6;
                    String str2 = vf0.c;
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    long j2 = C1589Ph.c().p;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(str2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, I, to, 0, 3120, 55288);
                    YF0 yf0 = (YF0) obj5;
                    int i3 = yf0.b;
                    Map map = SG0.a;
                    int C = AbstractC8195vw.C(i3);
                    if (C == 0) {
                        i = R.string.toolsui_leads_band_high;
                    } else if (C == 1) {
                        i = R.string.toolsui_leads_band_medium;
                    } else {
                        if (C != 2) {
                            throw new RuntimeException();
                        }
                        i = R.string.toolsui_leads_band_low;
                    }
                    String upperCase = p13.g(i, to).toUpperCase(Locale.ROOT);
                    C6655pl2 B = C1779Rc1.B();
                    int C2 = AbstractC8195vw.C(yf0.b);
                    if (C2 == 0) {
                        c1589Ph.a();
                        j = C1589Ph.c().n;
                    } else if (C2 == 1) {
                        c1589Ph.a();
                        j = C1589Ph.c().m;
                    } else {
                        if (C2 != 2) {
                            throw new RuntimeException();
                        }
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                    }
                    AbstractC2020Tk2.b(upperCase, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
                    to.r(true);
                    List m = TK.m(p13.g(SG0.f(vf0.k), to), vf0.g, vf0.h);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : m) {
                        if (!AbstractC2396Xa2.p((String) obj7)) {
                            arrayList.add(obj7);
                        }
                    }
                    String R = SK.R(arrayList, " · ", null, null, null, 62);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(R, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, I2, to, 0, 3120, 55290);
                    long j3 = vf0.p;
                    long j4 = this.P;
                    if (1 <= j3 && j3 <= j4) {
                        to.b0(-1947764716);
                        String g = p13.g(R.string.toolsui_leads_follow_due, to);
                        C6655pl2 B2 = C1779Rc1.B();
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(g, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B2, to, 0, 0, 65530);
                        to.r(false);
                    } else if (j3 > j4) {
                        to.b0(-1947572113);
                        String h2 = p13.h(R.string.toolsui_leads_next_follow, new Object[]{AbstractC3830eU.i(j3, SG0.b)}, to);
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65530);
                        to.r(false);
                    } else {
                        to.b0(-1947297267);
                        to.r(false);
                    }
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                    return c0589Fq2;
                }
                C2553Yo c2553Yo = C7363sb1.X;
                C7562tO2 c7562tO2 = AbstractC3385ci.a;
                C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to2, 48);
                int i4 = to2.P;
                InterfaceC3431ct1 n2 = to2.n();
                InterfaceC0216Cb1 h3 = CP0.h(to2, c9113zb1);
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
                C6060nO c6060nO2 = JO.f;
                YQ2.c(to2, c6060nO2, b2);
                C6060nO c6060nO3 = JO.e;
                YQ2.c(to2, c6060nO3, n2);
                C6060nO c6060nO4 = JO.g;
                if (!to2.O) {
                    obj4 = "invalid weight 1.0; must be greater than zero";
                    break;
                } else {
                    obj4 = "invalid weight 1.0; must be greater than zero";
                }
                AbstractC4244g8.n(i4, to2, i4, c6060nO4);
                C6060nO c6060nO5 = JO.d;
                YQ2.c(to2, c6060nO5, h3);
                InterfaceC0216Cb1 l = d.l(c9113zb1, 36);
                C1589Ph c1589Ph3 = C1589Ph.a;
                c1589Ph3.a();
                InterfaceC0216Cb1 f2 = LZ2.f(l, AbstractC6304oM1.b(C1589Ph.b().O * 24));
                c1589Ph3.a();
                long j5 = C1589Ph.c().i;
                C2366Wt0 c2366Wt0 = PO2.a;
                InterfaceC0216Cb1 b3 = a.b(f2, j5, c2366Wt0);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i5 = to2.P;
                InterfaceC3431ct1 n3 = to2.n();
                InterfaceC0216Cb1 h4 = CP0.h(to2, b3);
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
                YQ2.c(to2, c6060nO2, e);
                YQ2.c(to2, c6060nO3, n3);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to2, i5, c6060nO4);
                }
                YQ2.c(to2, c6060nO5, h4);
                C5137jh1 c5137jh1 = (C5137jh1) obj6;
                AbstractC0699Gs0.a(M03.f(c5137jh1.b), null, d.l(c9113zb1, 20), this.P, to2, 432, 0);
                to2.r(true);
                AbstractC8216w03.a(to2, d.p(c9113zb1, X51.c));
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(obj4.toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                int i6 = to2.P;
                InterfaceC3431ct1 n4 = to2.n();
                InterfaceC0216Cb1 h5 = CP0.h(to2, layoutWeightElement);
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
                YQ2.c(to2, c6060nO2, a);
                YQ2.c(to2, c6060nO3, n4);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to2, i6, c6060nO4);
                }
                YQ2.c(to2, c6060nO5, h5);
                C2553Yo c2553Yo2 = C7363sb1.Y;
                C8803yM1 b4 = AbstractC8553xM1.b(c7562tO2, c2553Yo2, to2, 48);
                int i7 = to2.P;
                InterfaceC3431ct1 n5 = to2.n();
                InterfaceC0216Cb1 h6 = CP0.h(to2, c9113zb1);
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
                YQ2.c(to2, c6060nO2, b4);
                YQ2.c(to2, c6060nO3, n5);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i7))) {
                    AbstractC4244g8.n(i7, to2, i7, c6060nO4);
                }
                YQ2.c(to2, c6060nO5, h6);
                C6655pl2 z4 = C1779Rc1.z();
                c1589Ph3.a();
                long j6 = C1589Ph.c().p;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(obj4.toString());
                }
                AbstractC2020Tk2.b(c5137jh1.c, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), false), j6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z4, to2, 0, 0, 65528);
                to2.b0(957164426);
                if (c5137jh1.j) {
                    z = false;
                } else {
                    AbstractC8216w03.a(to2, d.p(c9113zb1, X51.b));
                    InterfaceC0216Cb1 f3 = LZ2.f(d.l(c9113zb1, 7), AbstractC6304oM1.a);
                    c1589Ph3.a();
                    z = false;
                    AbstractC5426kr.a(a.b(f3, C1589Ph.c().k, c2366Wt0), to2, 0);
                }
                to2.r(z);
                to2.r(true);
                to2.b0(784496761);
                if (!AbstractC2396Xa2.p(c5137jh1.d)) {
                    AbstractC8216w03.a(to2, d.f(c9113zb1, X51.a));
                    C6655pl2 I4 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    c1589Ph3.a();
                    AbstractC2020Tk2.b(c5137jh1.d, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to2, 0, 0, 65530);
                }
                to2.r(false);
                AbstractC8216w03.a(to2, d.f(c9113zb1, X51.b));
                InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.g, c2553Yo2, to2, 54);
                int i8 = to2.P;
                InterfaceC3431ct1 n6 = to2.n();
                InterfaceC0216Cb1 h7 = CP0.h(to2, d);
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
                YQ2.c(to2, c6060nO2, b5);
                YQ2.c(to2, c6060nO3, n6);
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to2, i8, c6060nO4);
                }
                YQ2.c(to2, c6060nO5, h7);
                to2.b0(-1192984370);
                long f4 = BU2.f(System.currentTimeMillis() - c5137jh1.i, 0L);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long minutes = timeUnit.toMinutes(f4);
                long hours = timeUnit.toHours(f4);
                long days = timeUnit.toDays(f4);
                if (minutes < 1) {
                    f = AT0.f(to2, 1437164269, R.string.shell_notices_just_now, to2, false);
                } else if (minutes < 60) {
                    to2.b0(1437166619);
                    f = p13.f(R.plurals.shell_notices_minutes_ago, (int) BU2.i(minutes, 2147483647L), new Object[]{String.valueOf(minutes)}, to2);
                    to2.r(false);
                } else if (hours < 24) {
                    to2.b0(1437170325);
                    f = p13.f(R.plurals.shell_notices_hours_ago, (int) BU2.i(hours, 2147483647L), new Object[]{String.valueOf(hours)}, to2);
                    to2.r(false);
                } else {
                    if (days >= 7) {
                        to2.b0(1602825512);
                        long j7 = days / 7;
                        String f5 = p13.f(R.plurals.shell_notices_weeks_ago, (int) BU2.i(j7, 2147483647L), new Object[]{String.valueOf(j7)}, to2);
                        z2 = false;
                        to2.r(false);
                        str = f5;
                        to2.r(z2);
                        C6655pl2 D = C1779Rc1.D();
                        c1589Ph3.a();
                        AbstractC2020Tk2.b(str, null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to2, 0, 0, 65530);
                        to2.b0(957199602);
                        if (!AbstractC2396Xa2.p(c5137jh1.g)) {
                            RX2.c((InterfaceC0439Ef0) obj5, null, false, null, null, null, null, null, null, AbstractC1416Np2.o(672472785, to2, new I4(c5137jh1, 21)), to2, 805306368, 510);
                        }
                        to2.r(false);
                        to2.r(true);
                        to2.r(true);
                        to2.r(true);
                        return c0589Fq2;
                    }
                    to2.b0(1437173778);
                    f = p13.f(R.plurals.shell_notices_days_ago, (int) BU2.i(days, 2147483647L), new Object[]{String.valueOf(days)}, to2);
                    to2.r(false);
                }
                str = f;
                z2 = false;
                to2.r(z2);
                C6655pl2 D2 = C1779Rc1.D();
                c1589Ph3.a();
                AbstractC2020Tk2.b(str, null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D2, to2, 0, 0, 65530);
                to2.b0(957199602);
                if (!AbstractC2396Xa2.p(c5137jh1.g)) {
                }
                to2.r(false);
                to2.r(true);
                to2.r(true);
                to2.r(true);
                return c0589Fq2;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    int size = ((C6986r52) obj6).size();
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj5;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                    to3.b0(-35134716);
                    Object Q = to3.Q();
                    if (Q == OO.a) {
                        Q = new C2544Yl2(interfaceC1367Nd1, 15);
                        to3.l0(Q);
                    }
                    to3.r(false);
                    AbstractC2127Ul1.c(size, booleanValue, this.P, (InterfaceC0439Ef0) Q, to3, 3072);
                }
                return c0589Fq2;
        }
    }
}
