package defpackage;

import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: Lg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1171Lg0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ List T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC0543Ff0 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;
    public final /* synthetic */ InterfaceC0439Ef0 Z;
    public final /* synthetic */ InterfaceC0543Ff0 a0;
    public final /* synthetic */ J92 b0;
    public final /* synthetic */ J92 c0;
    public final /* synthetic */ C0204By1 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1171Lg0(boolean z, int i, GU0 gu0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, List list, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC0543Ff0 interfaceC0543Ff0, GU0 gu02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04, InterfaceC0439Ef0 interfaceC0439Ef05, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C0204By1 c0204By1, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(3);
        this.O = z;
        this.P = i;
        this.Q = gu0;
        this.R = interfaceC0439Ef0;
        this.S = interfaceC0439Ef02;
        this.T = list;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC0543Ff0;
        this.W = gu02;
        this.X = interfaceC0439Ef03;
        this.Y = interfaceC0439Ef04;
        this.Z = interfaceC0439Ef05;
        this.a0 = interfaceC0543Ff02;
        this.b0 = interfaceC1367Nd12;
        this.c0 = interfaceC1367Nd13;
        this.d0 = c0204By1;
        this.e0 = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        String f;
        int i;
        Map map;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            J92 j92 = this.b0;
            C5756mA1 c5756mA1 = ((C0308Cy1) j92.getValue()).a;
            if (c5756mA1 == null || (str = c5756mA1.b) == null || AbstractC2396Xa2.p(str)) {
                str = null;
            }
            to.b0(1766050872);
            if (str == null) {
                str = p13.g(R.string.toolsui_play_no_name, to);
            }
            to.r(false);
            String str2 = c5756mA1 != null ? c5756mA1.a : null;
            String g = p13.g(R.string.toolsui_gz_back, to);
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.Q;
            C6035nH2.j(str, str2, this.O, this.P, (GU0) interfaceC0439Ef0, null, null, this.R, g, to, 0);
            YS2.a((C2379Ww1) this.c0.getValue(), new C7878uf0(this.d0, 1), null, to, 0);
            JZ2.b(this.S, to, 0);
            C0624Fz1 c0624Fz1 = (C0624Fz1) this.e0.getValue();
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
            String e = YS2.e((String) interfaceC1367Nd1.getValue(), to);
            Integer num = (c0624Fz1 == null || (map = c0624Fz1.c) == null) ? null : (Integer) map.get((String) interfaceC1367Nd1.getValue());
            to.b0(1766072985);
            List<String> list = this.T;
            ArrayList arrayList = new ArrayList(UK.t(list, 10));
            for (String str3 : list) {
                arrayList.add(new C4150fl0(str3, YS2.e(str3, to)));
            }
            to.r(false);
            String str4 = (String) interfaceC1367Nd1.getValue();
            to.b0(1766076028);
            boolean g2 = to.g(interfaceC1367Nd1);
            Object Q = to.Q();
            Object obj4 = OO.a;
            if (g2 || Q == obj4) {
                Q = new E80(interfaceC1367Nd1, 6);
                to.l0(Q);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q;
            to.r(false);
            String h = p13.h(R.string.toolsui_gz_play, new Object[]{e.toUpperCase(Locale.ROOT)}, to);
            to.b0(1766080129);
            InterfaceC0543Ff0 interfaceC0543Ff02 = this.V;
            boolean g3 = to.g(interfaceC0543Ff02) | to.g(interfaceC1367Nd1);
            Object Q2 = to.Q();
            if (g3 || Q2 == obj4) {
                Q2 = new C8996z80(interfaceC0543Ff02, interfaceC1367Nd1, 1);
                to.l0(Q2);
            }
            InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q2;
            to.r(false);
            Integer num2 = c0624Fz1 != null ? c0624Fz1.a : null;
            to.b0(1766081902);
            String h2 = num2 == null ? null : p13.h(R.string.toolsui_gz_online, new Object[]{String.valueOf(num2.intValue())}, to);
            to.r(false);
            to.b0(1766085236);
            if (num == null) {
                f = null;
            } else {
                int intValue = num.intValue();
                f = p13.f(R.plurals.toolsui_gz_searching_line, intValue, new Object[]{String.valueOf(intValue), YS2.f((String) interfaceC1367Nd1.getValue(), to)}, to);
            }
            to.r(false);
            C6035nH2.h(arrayList, str4, interfaceC0543Ff0, h, interfaceC0439Ef02, null, h2, f, false, to, 8);
            C6035nH2.i(p13.g(R.string.toolsui_gz_games, to), null, null, null, to, 0, 14);
            to.b0(1766092654);
            ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
            for (String str5 : list) {
                arrayList2.add(new C1606Pl0(str5, YS2.f(str5, to), str5.equals("chess") ? AT0.f(to, 169719482, R.string.toolsui_gz_tile_chess, to, false) : str5.equals("carrom") ? AT0.f(to, 169722392, R.string.toolsui_gz_tile_1v1, to, false) : AT0.f(to, 169724860, R.string.toolsui_gz_tile_players, to, false)));
            }
            to.r(false);
            to.b0(1766106331);
            Object obj5 = this.W;
            boolean g4 = to.g(obj5);
            InterfaceC0439Ef0 interfaceC0439Ef03 = this.X;
            boolean g5 = g4 | to.g(interfaceC0439Ef03);
            InterfaceC0439Ef0 interfaceC0439Ef04 = this.Y;
            boolean g6 = g5 | to.g(interfaceC0439Ef04);
            InterfaceC0439Ef0 interfaceC0439Ef05 = this.Z;
            boolean g7 = g6 | to.g(interfaceC0439Ef05);
            Object Q3 = to.Q();
            if (g7 || Q3 == obj4) {
                Q3 = new C1067Kg0((GU0) obj5, interfaceC0439Ef03, interfaceC0439Ef04, interfaceC0439Ef05);
                to.l0(Q3);
            }
            to.r(false);
            C6035nH2.c(arrayList2, (InterfaceC0543Ff0) ((AbstractC1790Rf0) Q3), this.V, null, to, 8);
            List<C4628hf0> k0 = SK.k0(((C0308Cy1) j92.getValue()).b, AbstractC6467p03.a(C5501l90.q0, C5501l90.r0));
            if (k0.isEmpty()) {
                i = 0;
            } else {
                Iterator it = k0.iterator();
                i = 0;
                while (it.hasNext()) {
                    NB1 nb1 = ((C4628hf0) it.next()).c;
                    if (nb1 == NB1.P || nb1 == NB1.Q) {
                        i++;
                        if (i < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
            }
            C6035nH2.i(p13.h(R.string.toolsui_gz_friends_online, new Object[]{String.valueOf(i)}, to), null, p13.g(R.string.toolsui_gz_all_friends, to), this.Q, to, 0, 2);
            to.b0(1766123516);
            ArrayList arrayList3 = new ArrayList(UK.t(k0, 10));
            for (C4628hf0 c4628hf0 : k0) {
                String str6 = c4628hf0.a;
                String str7 = c4628hf0.b;
                if (AbstractC2396Xa2.p(str7)) {
                    str7 = c4628hf0.a;
                }
                arrayList3.add(new C3899el0(str6, str7, c4628hf0.c, YS2.j(c4628hf0, to)));
            }
            to.r(false);
            C6035nH2.b(arrayList3, this.a0, (GU0) interfaceC0439Ef0, null, to, 8);
        }
        return C0589Fq2.a;
    }
}
