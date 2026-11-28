package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: a03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2710a03 {
    public static final void a(C7482t42 c7482t42, C7232s42 c7232s42, String str, EA ea, TO to, int i) {
        String f;
        String u;
        int i2;
        int i3;
        to.d0(-341698429);
        int i4 = c7232s42.a;
        int C = AbstractC8195vw.C(i4);
        if (C == 0) {
            f = AT0.f(to, -2048034847, R.string.toolsui_snakes_won, to, false);
        } else if (C != 1) {
            if (C == 2) {
                i2 = -2048028213;
                i3 = R.string.toolsui_proom_result_aborted;
            } else {
                if (C != 3) {
                    throw AbstractC5894mj.e(-2048425226, to, false);
                }
                i2 = -2048025303;
                i3 = R.string.toolsui_proom_result_ended;
            }
            f = AT0.f(to, i2, i3, to, false);
        } else {
            to.b0(-2048032243);
            Integer num = c7232s42.c;
            f = p13.h(R.string.toolsui_snakes_lost, new Object[]{num != null ? c7482t42.c(num.intValue()) : str}, to);
            to.r(false);
        }
        String str2 = f;
        String str3 = c7232s42.b;
        if (TX2.b(str3, "hundred")) {
            u = AT0.f(to, -2048022132, R.string.toolsui_snakes_reason_hundred, to, false);
        } else {
            to.b0(-2048019313);
            u = PZ2.u(str3, to);
            to.r(false);
        }
        AbstractC5833mT2.d(str2, M03.v(), i4 == 1, null, u, AbstractC1416Np2.o(-833011807, to, new C8225w3((Object) c7232s42, (Object) c7482t42, str, (AbstractC5016jD0) ea, 18)), to, 196608, 8);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) c7482t42, (Object) c7232s42, (Serializable) str, (InterfaceC0439Ef0) ea, i, 18);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b4, code lost:
    
        if (r0 == null) goto L38;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:252:0x0737. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v96, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v7, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C3299cM1 c3299cM1, C0204By1 c0204By1, String str, C0308Cy1 c0308Cy1, TO to, int i) {
        Integer num;
        Object obj;
        Object obj2;
        String str2;
        boolean z;
        int i2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        float f;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        String f2;
        ?? r1;
        int i5;
        int i6;
        boolean z4;
        Object obj3;
        String h;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        boolean z5;
        to.d0(-256665934);
        AbstractC6793qJ2.e(to, new C4982j42((Context) to.l(AndroidCompositionLocals_androidKt.b), null), C0589Fq2.a);
        C7482t42 c7482t42 = (C7482t42) AbstractC6571pQ2.d(C3479d42.g, to).getValue();
        to.b0(98777627);
        C9113zb1 c9113zb1 = C9113zb1.b;
        if (c7482t42 != null) {
            String str3 = c3299cM1.a;
            String str4 = c7482t42.a;
            if (TX2.b(str4, str3)) {
                to.r(false);
                int i7 = c7482t42.c;
                C8954yy0 it = BU2.v(0, i7).iterator();
                while (true) {
                    boolean z6 = it.P;
                    num = c7482t42.d;
                    if (!z6) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    int intValue = ((Number) obj).intValue();
                    if (num == null || intValue != num.intValue()) {
                        break;
                    }
                }
                Integer num2 = (Integer) obj;
                Iterator it2 = c3299cM1.c.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = it2.next();
                        if (!TX2.b(((RL1) obj2).a, str)) {
                            break;
                        }
                    }
                }
                RL1 rl1 = (RL1) obj2;
                String str5 = rl1 != null ? rl1.a : null;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = str5;
                if (num2 != null) {
                    str2 = c7482t42.c(num2.intValue());
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = null;
                    }
                }
                str2 = "?";
                String str7 = str2;
                InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C3479d42.i, to);
                InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c0204By1.k, to);
                Object Q = to.Q();
                Object obj4 = OO.a;
                if (Q == obj4) {
                    Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
                }
                InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
                to.b0(98804699);
                Object Q2 = to.Q();
                C7562tO2 c7562tO2 = C7562tO2.d0;
                if (Q2 == obj4) {
                    Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                    to.l0(Q2);
                }
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
                Object k = AbstractC2628Zg2.k(98806619, to, false);
                if (k == obj4) {
                    k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                    to.l0(k);
                }
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k;
                Object k2 = AbstractC2628Zg2.k(98808379, to, false);
                if (k2 == obj4) {
                    k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                    to.l0(k2);
                }
                InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k2;
                Object k3 = AbstractC2628Zg2.k(98810019, to, false);
                if (k3 == obj4) {
                    k3 = AbstractC6217o03.g(null, c7562tO2);
                    to.l0(k3);
                }
                InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k3;
                to.r(false);
                String num3 = num != null ? num.toString() : null;
                to.b0(98815042);
                Object Q3 = to.Q();
                if (Q3 == obj4) {
                    Q3 = AbstractC5894mj.f(to);
                }
                C6986r52 c6986r52 = (C6986r52) Q3;
                to.r(false);
                to.b0(98817069);
                boolean g = to.g(str4);
                Object Q4 = to.Q();
                if (g || Q4 == obj4) {
                    Q4 = AbstractC5717m03.i(((List) d2.getValue()).size());
                    to.l0(Q4);
                }
                to.r(false);
                Map r = VS2.r(to);
                AbstractC6793qJ2.e(to, new C5233k42(r, c6986r52, str, num3, d2, (C2663Zp1) Q4, null), Integer.valueOf(((List) d2.getValue()).size()));
                InterfaceC1367Nd1 i8 = AbstractC6217o03.i(to, new AbstractC8122vd2(2, null), Long.valueOf(System.currentTimeMillis()));
                to.b0(98837887);
                C9204zy0 v = BU2.v(0, i7);
                ArrayList arrayList = new ArrayList(UK.t(v, 10));
                C8954yy0 it3 = v.iterator();
                while (it3.P) {
                    int a = it3.a();
                    to.b0(98838071);
                    String h2 = (num != null && a == num.intValue()) ? p13.h(R.string.toolsui_proom_you, new Object[]{c7482t42.c(a)}, to) : c7482t42.c(a);
                    to.r(false);
                    arrayList.add(h2);
                }
                to.r(false);
                AbstractC4716i03.a(c7482t42.f, arrayList, c7482t42.d, c(interfaceC1367Nd13), c7482t42.l, c7482t42.r, to, 294984, 0);
                boolean z7 = i7 > 2;
                long j = 0;
                Set set = c7482t42.l;
                if (z7) {
                    to.b0(-1230758499);
                    to.b0(98852259);
                    if (c7482t42.b()) {
                        Iterator it4 = AbstractC7835uU1.e(set, c7482t42.r).iterator();
                        while (it4.hasNext()) {
                            int intValue2 = ((Number) it4.next()).intValue();
                            to.b0(98853716);
                            if (num != null && intValue2 == num.intValue()) {
                                z5 = false;
                            } else {
                                z5 = false;
                                YS2.c(p13.h(R.string.toolsui_plobby_away_line, new Object[]{c7482t42.c(intValue2)}, to), false, to, 0, 2);
                            }
                            to.r(z5);
                        }
                    }
                    to.r(false);
                    if (c7482t42.a() && c7482t42.b()) {
                        YS2.c(p13.g(R.string.toolsui_plobby_you_left, to), false, to, 0, 2);
                    }
                    to.r(false);
                } else if (num2 != null && set.contains(num2) && c7482t42.b()) {
                    to.b0(-1230228089);
                    YS2.c(p13.h(R.string.toolsui_proom_away, new Object[]{str7}, to), false, to, 0, 2);
                    long j2 = c7482t42.m;
                    boolean z8 = j2 == 0 || ((Number) i8.getValue()).longValue() >= j2;
                    String g2 = p13.g(R.string.toolsui_proom_claim_wait, to);
                    if (z8) {
                        z = false;
                        AbstractC5833mT2.r(p13.g(R.string.toolsui_proom_claim, to), new OA((AS) interfaceC7329sT, g2, interfaceC1367Nd16, 3), null, M03.v(), null, false, to, 0, 52);
                    } else {
                        z = false;
                    }
                    to.r(z);
                } else {
                    to.b0(-1229703383);
                    to.r(false);
                }
                C3857ea2 c3857ea2 = (C3857ea2) SK.T(c7482t42.g);
                long hashCode = (str4.hashCode() * 1000) + r0.size();
                if (c3857ea2 != null) {
                    long size = (c3857ea2.a().size() * 170) + 700;
                    int C = AbstractC8195vw.C(c3857ea2.f);
                    if (C != 0) {
                        i2 = 1;
                        if (C == 1) {
                            j = 900;
                        } else {
                            if (C != 2) {
                                throw new RuntimeException();
                            }
                            j = 1200;
                        }
                    } else {
                        i2 = 1;
                    }
                    j = size + j + 250;
                } else {
                    i2 = 1;
                }
                int i9 = i & 896;
                int i10 = i2;
                LR2.d(c7482t42.a, (List) d2.getValue(), str, num3, c7482t42.i, c7482t42.b(), j + 100, to, i9 | 64);
                C7232s42 c7232s42 = c7482t42.k;
                String str8 = c7232s42 != null ? str4 : null;
                int i11 = c7232s42 != null ? c7232s42.a : 0;
                int i12 = i11 == 0 ? -1 : AbstractC6233o42.a[AbstractC8195vw.C(i11)];
                LR2.a(str8, i12 != i10 ? i12 != 2 ? null : EnumC3097bY1.h0 : EnumC3097bY1.g0, j, to, 0);
                I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                int i13 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                InterfaceC1693Qh interfaceC1693Qh = to.a;
                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                C6060nO c6060nO = JO.f;
                YQ2.c(to, c6060nO, e);
                C6060nO c6060nO2 = JO.e;
                YQ2.c(to, c6060nO2, n);
                C6060nO c6060nO3 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i13))) {
                    AbstractC4244g8.n(i13, to, i13, c6060nO3);
                }
                C6060nO c6060nO4 = JO.d;
                YQ2.c(to, c6060nO4, h3);
                b bVar = b.a;
                String g3 = p13.g(R.string.toolsui_snakes_board_desc, to);
                to.b0(-410409942);
                Object Q5 = to.Q();
                if (Q5 == obj4) {
                    interfaceC1367Nd1 = interfaceC1367Nd13;
                    Q5 = new C5733m42(interfaceC1367Nd1, 0);
                    to.l0(Q5);
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd13;
                }
                to.r(false);
                InterfaceC1367Nd1 interfaceC1367Nd17 = interfaceC1367Nd1;
                AbstractC7478t32.a(c7482t42.f, c3857ea2, hashCode, g3, null, (InterfaceC0543Ff0) Q5, to, 196680, 16);
                InterfaceC0216Cb1 m = a.m(bVar.a(), 8);
                C2317Wh c2317Wh = AbstractC3385ci.g;
                C2449Xo c2449Xo = C7363sb1.a0;
                C7547tL a2 = AbstractC7047rL.a(c2317Wh, c2449Xo, to, 6);
                int i14 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h4 = CP0.h(to, m);
                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, a2);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i14))) {
                    AbstractC4244g8.n(i14, to, i14, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h4);
                ArrayList arrayList2 = new ArrayList();
                ListIterator listIterator = c6986r52.listIterator();
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) listIterator;
                    if (!c7910un0.hasNext()) {
                        break;
                    }
                    Object next = c7910un0.next();
                    if (((Number) i8.getValue()).longValue() - ((C1633Ps) next).d < 4500) {
                        arrayList2.add(next);
                    }
                }
                C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
                int i15 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb1);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, a3);
                YQ2.c(to, JO.e, n3);
                C6060nO c6060nO5 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i15))) {
                    AbstractC4244g8.n(i15, to, i15, c6060nO5);
                }
                YQ2.c(to, JO.d, h5);
                to.b0(1731123865);
                ArrayList arrayList3 = new ArrayList();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Object next2 = it5.next();
                    if (!((C1633Ps) next2).c) {
                        arrayList3.add(next2);
                    }
                }
                Iterator it6 = SK.m0(2, arrayList3).iterator();
                while (it6.hasNext()) {
                    VS2.a((C1633Ps) it6.next(), ((Number) i8.getValue()).longValue(), to, 0);
                }
                to.r(false);
                to.r(true);
                InterfaceC0216Cb1 d3 = d.d(c9113zb1, 1.0f);
                C7547tL a4 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.c0, to, 48);
                int i16 = to.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h6 = CP0.h(to, d3);
                KO.f.getClass();
                C0995Jo0 c0995Jo03 = JO.b;
                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo03);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, a4);
                YQ2.c(to, JO.e, n4);
                C6060nO c6060nO6 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i16))) {
                    AbstractC4244g8.n(i16, to, i16, c6060nO6);
                }
                YQ2.c(to, JO.d, h6);
                to.b0(1731128921);
                ArrayList arrayList4 = new ArrayList();
                Iterator it7 = arrayList2.iterator();
                while (it7.hasNext()) {
                    Object next3 = it7.next();
                    if (((C1633Ps) next3).c) {
                        arrayList4.add(next3);
                    }
                }
                Iterator it8 = SK.m0(2, arrayList4).iterator();
                while (it8.hasNext()) {
                    VS2.a((C1633Ps) it8.next(), ((Number) i8.getValue()).longValue(), to, 0);
                }
                to.r(false);
                to.r(true);
                to.r(true);
                to.r(true);
                if (!c7482t42.i || ((Boolean) interfaceC1367Nd17.getValue()).booleanValue() || ((T32) d.getValue()).a) {
                    f = 1.0f;
                    z2 = false;
                } else {
                    f = 1.0f;
                    z2 = true;
                }
                AbstractC8582xT2.d(d.d(c9113zb1, f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(1747254819, to, new LU1(c3857ea2, hashCode, z2, c7482t42, arrayList, interfaceC1367Nd17, d, 1)), to, 12582918, 126);
                to.b0(98986741);
                if (c7482t42.j) {
                    z3 = false;
                } else {
                    z3 = false;
                    YS2.c(p13.g(R.string.toolsui_proom_history_bad, to), true, to, 48, 0);
                }
                to.r(z3);
                ZZ2 zz2 = ((T32) d.getValue()).b;
                to.b0(98990120);
                if (zz2 == null) {
                    r1 = 0;
                } else {
                    to.b0(1338137057);
                    if (zz2 instanceof Q32) {
                        to.b0(-2104065779);
                        switch (AbstractC8195vw.C(((Q32) zz2).a)) {
                            case 0:
                            case 2:
                                f2 = AT0.f(to, -1453334237, R.string.toolsui_play_err_room_closed, to, false);
                                to.r(false);
                                break;
                            case 1:
                                i5 = -1453331139;
                                i6 = R.string.toolsui_play_room_none;
                                f2 = AT0.f(to, i5, i6, to, false);
                                to.r(false);
                                break;
                            case 3:
                                f2 = AT0.f(to, -1453345087, R.string.toolsui_proom_err_not_turn, to, false);
                                to.r(false);
                                break;
                            case 4:
                            case 5:
                                i5 = -1453338176;
                                i6 = R.string.toolsui_proom_history_bad;
                                f2 = AT0.f(to, i5, i6, to, false);
                                to.r(false);
                                break;
                            case 6:
                                i5 = -1453342238;
                                i6 = R.string.toolsui_proom_rated_no_maya;
                                f2 = AT0.f(to, i5, i6, to, false);
                                to.r(false);
                                break;
                            case 7:
                                to.b0(-1453328313);
                                f2 = p13.h(R.string.toolsui_proom_err_server, new Object[]{"roll"}, to);
                                to.r(false);
                                to.r(false);
                                break;
                            default:
                                throw AbstractC5894mj.e(-1453794386, to, false);
                        }
                    } else if (zz2 instanceof R32) {
                        to.b0(-2103395931);
                        String str9 = ((R32) zz2).a;
                        int hashCode2 = str9.hashCode();
                        if (hashCode2 == -346628827) {
                            if (str9.equals("bad_seq")) {
                                f2 = AT0.f(to, -1453320512, R.string.toolsui_proom_err_bad_seq, to, false);
                                to.r(false);
                            }
                            to.b0(-1453315385);
                            f2 = p13.h(R.string.toolsui_proom_err_server, new Object[]{str9}, to);
                            to.r(false);
                            to.r(false);
                        } else if (hashCode2 != 90385053) {
                            if (hashCode2 == 247578960 && str9.equals("room_closed")) {
                                f2 = AT0.f(to, -1453317629, R.string.toolsui_play_err_room_closed, to, false);
                                to.r(false);
                            }
                            to.b0(-1453315385);
                            f2 = p13.h(R.string.toolsui_proom_err_server, new Object[]{str9}, to);
                            to.r(false);
                            to.r(false);
                        } else {
                            if (str9.equals("not_your_turn")) {
                                f2 = AT0.f(to, -1453323295, R.string.toolsui_proom_err_not_turn, to, false);
                                to.r(false);
                            }
                            to.b0(-1453315385);
                            f2 = p13.h(R.string.toolsui_proom_err_server, new Object[]{str9}, to);
                            to.r(false);
                            to.r(false);
                        }
                    } else {
                        if (zz2.equals(P32.a)) {
                            i3 = -1453312257;
                            i4 = R.string.toolsui_play_err_offline;
                        } else if (zz2.equals(P32.c)) {
                            i3 = -1453309537;
                            i4 = R.string.toolsui_play_err_timeout;
                        } else {
                            if (!zz2.equals(P32.b)) {
                                throw AbstractC5894mj.e(-1453794386, to, false);
                            }
                            i3 = -1453306714;
                            i4 = R.string.toolsui_snakes_err_roll_unknown;
                        }
                        f2 = AT0.f(to, i3, i4, to, false);
                    }
                    to.r(false);
                    r1 = 0;
                    YS2.c(f2, true, to, 48, 0);
                }
                to.r(r1);
                String str10 = (String) interfaceC1367Nd16.getValue();
                to.b0(98991949);
                if (str10 != null) {
                    YS2.c(str10, r1, to, r1, 2);
                }
                to.r(r1);
                to.b0(98993610);
                if (c7232s42 != null && !((Boolean) interfaceC1367Nd17.getValue()).booleanValue()) {
                    a(c7482t42, c7232s42, str7, new EA((AS) interfaceC7329sT, 19), to, 8);
                }
                to.r(false);
                AS as = (AS) interfaceC7329sT;
                AbstractC5833mT2.a(null, AbstractC1416Np2.o(1030379228, to, new C5258kB(c7482t42, c3299cM1, z2, as, interfaceC1367Nd14, interfaceC1367Nd15)), to, 48);
                to.b0(99021329);
                if (c7482t42.b() && c7482t42.q) {
                    z4 = false;
                    YS2.c(p13.g(R.string.toolsui_proom_rated_no_maya, to), false, to, 0, 2);
                } else {
                    z4 = false;
                }
                to.r(z4);
                to.b0(99024878);
                if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                    if (i7 > 2) {
                        h = AT0.f(to, 99029583, R.string.toolsui_plobby_resign_group_q, to, false);
                    } else {
                        to.b0(99031517);
                        h = p13.h(R.string.toolsui_snakes_room_resign_confirm, new Object[]{str7}, to);
                        to.r(false);
                    }
                    to.b0(99034482);
                    Object Q6 = to.Q();
                    obj3 = obj4;
                    if (Q6 == obj3) {
                        interfaceC1367Nd12 = interfaceC1367Nd14;
                        Q6 = new C6348oX1(interfaceC1367Nd12, 11);
                        to.l0(Q6);
                    } else {
                        interfaceC1367Nd12 = interfaceC1367Nd14;
                    }
                    to.r(false);
                    AbstractC8082vT2.b(h, (InterfaceC0439Ef0) Q6, p13.g(R.string.toolsui_snakes_cancel, to), null, p13.g(R.string.toolsui_snakes_yes, to), new JA(as, interfaceC1367Nd12, 6), true, to, 1572912, 8);
                } else {
                    obj3 = obj4;
                }
                to.r(false);
                if (((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                    boolean d4 = c0308Cy1.d(str6);
                    boolean c = c0308Cy1.c(str6);
                    List list = (List) d2.getValue();
                    to.b0(99048717);
                    Object Q7 = to.Q();
                    if (Q7 == obj3) {
                        Q7 = new C6348oX1(interfaceC1367Nd15, 12);
                        to.l0(Q7);
                    }
                    to.r(false);
                    VS2.b(c3299cM1, c0204By1, str, num3, str7, d4, c, list, r, (InterfaceC0439Ef0) Q7, to, i9 | 956301384);
                }
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new C4733i42(c3299cM1, c0204By1, str, c0308Cy1, i, 0);
                    return;
                }
                return;
            }
        }
        AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, XN.a, to, 14155782, 62);
        to.r(false);
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new C4733i42(c3299cM1, c0204By1, str, c0308Cy1, i, 1);
        }
    }

    public static final boolean c(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final Object d(C0329Dd2 c0329Dd2, InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        Object c = AbstractC5815mP0.c(new C4552hM0(c0329Dd2, interfaceC2640Zj2, null), cs);
        return c == EnumC7579tT.N ? c : C0589Fq2.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FI e(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        H30 h30;
        String str5;
        long j;
        H30 h302;
        String str6;
        long j2;
        int i;
        String optString = jSONObject.optString("slug");
        String optString2 = jSONObject.optString("name");
        String optString3 = AbstractC2396Xa2.p(optString2) ? jSONObject.optString("slug") : optString2;
        String optString4 = jSONObject.optString("brief");
        String optString5 = jSONObject.optString("kind", "web");
        String optString6 = jSONObject.optString("entry", "index.html");
        long optLong = jSONObject.optLong("createdAt");
        long optLong2 = jSONObject.optLong("updatedAt");
        String optString7 = jSONObject.optString("githubRepo");
        String optString8 = jSONObject.optString("githubUrl");
        String optString9 = jSONObject.optString("siteName");
        String optString10 = jSONObject.optString("siteUrl");
        JSONArray optJSONArray = jSONObject.optJSONArray("revisions");
        String str7 = "at";
        H30 h303 = H30.N;
        if (optJSONArray == null) {
            str4 = optString7;
            str3 = optString8;
            str2 = optString9;
            str = optString10;
            h30 = h303;
        } else {
            str = optString10;
            str2 = optString9;
            ArrayList arrayList = new ArrayList(optJSONArray.length());
            int length = optJSONArray.length();
            str3 = optString8;
            int i2 = 0;
            while (i2 < length) {
                int i3 = length;
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                JSONArray jSONArray = optJSONArray;
                if (optJSONObject != null) {
                    str5 = optString7;
                    arrayList.add(new EI(optJSONObject.optLong("at"), optJSONObject.optString("request"), optJSONObject.optString("summary"), optJSONObject.optBoolean("ok"), optJSONObject.optInt("filesTouched"), optJSONObject.optInt("turns"), optJSONObject.optString("brainNote")));
                } else {
                    str5 = optString7;
                }
                i2++;
                length = i3;
                optJSONArray = jSONArray;
                optString7 = str5;
            }
            str4 = optString7;
            h30 = arrayList;
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("feedback");
        if (optJSONArray2 == null) {
            h302 = h303;
            j = optLong2;
        } else {
            ArrayList arrayList2 = new ArrayList(optJSONArray2.length());
            int length2 = optJSONArray2.length();
            int i4 = 0;
            while (i4 < length2) {
                JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i4);
                JSONArray jSONArray2 = optJSONArray2;
                if (optJSONObject2 != null) {
                    j2 = optLong2;
                    str6 = str7;
                    i = length2;
                    arrayList2.add(new DI(optJSONObject2.optLong(str7), optJSONObject2.optString("text"), optJSONObject2.optBoolean("liked")));
                } else {
                    str6 = str7;
                    j2 = optLong2;
                    i = length2;
                }
                i4++;
                optJSONArray2 = jSONArray2;
                optLong2 = j2;
                str7 = str6;
                length2 = i;
            }
            j = optLong2;
            h302 = arrayList2;
        }
        return new FI(optString, optString3, optString4, optString5, optString6, optLong, j, str4, str3, str2, str, h30, h302);
    }

    public static String f(List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (BI.b((String) it.next())) {
                    return "web";
                }
            }
        }
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (AbstractC7835uU1.h("py", "sh", "js", "rb", "php").contains(BI.a((String) it2.next()))) {
                    return "script";
                }
            }
        }
        return "other";
    }
}
