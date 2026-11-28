package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Yw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2588Yw2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ C6986r52 Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C6675pq2 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2588Yw2(ArrayList arrayList, boolean z, C6986r52 c6986r52, List list, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(2);
        this.O = arrayList;
        this.P = z;
        this.Q = c6986r52;
        this.R = list;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = c6675pq2;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9113zb1 c9113zb1;
        TO to;
        boolean z;
        TO to2;
        boolean z2;
        TO to3 = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
            to3.V();
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to3, 0);
            int i = to3.P;
            InterfaceC3431ct1 n = to3.n();
            InterfaceC0216Cb1 h = CP0.h(to3, c9113zb12);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to3.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to3.f0();
            if (to3.O) {
                to3.m(c0995Jo0);
            } else {
                to3.o0();
            }
            YQ2.c(to3, JO.f, a);
            YQ2.c(to3, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to3, i, c6060nO);
            }
            YQ2.c(to3, JO.d, h);
            boolean booleanValue = ((Boolean) this.S.getValue()).booleanValue();
            List list = this.O;
            if (!booleanValue) {
                to3.b0(137469435);
                String h2 = p13.h(R.string.settings_voice_enroll_intro, new Object[]{String.valueOf(list.size())}, to3);
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                float f = 10;
                AbstractC8216w03.a(to3, d.f(c9113zb12, f));
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
                String str = (String) interfaceC1367Nd1.getValue();
                C2895ak2 o = AbstractC5106jZ2.o(to3);
                InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                to3.b0(1251371602);
                Object Q = to3.Q();
                if (Q == OO.a) {
                    Q = new C5733m42(interfaceC1367Nd1, 16);
                    to3.l0(Q);
                }
                to3.r(false);
                AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q, d, false, false, null, null, AbstractC6560pO.l, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to3, 12583344, 12582912, 0, 1965944);
                String g = AT0.g(c9113zb12, f, to3, R.string.settings_voice_enroll_role, to3);
                c1589Ph.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                AbstractC8216w03.a(to3, d.f(c9113zb12, 4));
                AbstractC6617pc0.a(null, AbstractC3385ci.g(8), null, 0, 0, null, AbstractC1416Np2.o(908332210, to3, new C7650tk2(5, this.U, this.V)), to3, 1572912, 61);
                z = false;
                to3.r(false);
                c9113zb1 = c9113zb12;
                to = to3;
            } else if (this.P) {
                to3.b0(139145543);
                List list2 = AbstractC8898yk0.a;
                C6986r52 c6986r52 = this.Q;
                float b = AbstractC8898yk0.b(c6986r52.h().c);
                String h3 = p13.h(R.string.settings_voice_enroll_all_recorded, new Object[]{String.valueOf(c6986r52.size())}, to3);
                C1589Ph c1589Ph2 = C1589Ph.a;
                c1589Ph2.a();
                AbstractC2020Tk2.b(h3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to3, 0, 0, 65530);
                AbstractC8216w03.a(to3, d.f(c9113zb12, 6));
                String h4 = p13.h(b >= 0.6f ? R.string.settings_voice_enroll_consistency_strong : R.string.settings_voice_enroll_consistency_weak, new Object[]{String.valueOf((int) (100 * b))}, to3);
                c1589Ph2.a();
                AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                to3.r(false);
                to = to3;
                c9113zb1 = c9113zb12;
                z = false;
            } else {
                to3.b0(139956503);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
                String str2 = "“" + list.get(AS2.c(interfaceC1367Nd12)) + "”";
                C1589Ph c1589Ph3 = C1589Ph.a;
                c1589Ph3.a();
                AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to3, 0, 0, 65530);
                String str3 = ((C7898uk0) this.R.get(((Number) AbstractC4244g8.r(c9113zb12, 8, to3, interfaceC1367Nd12)).intValue())).b + " " + p13.g(R.string.settings_voice_enroll_tap_then_say, to3);
                c1589Ph3.a();
                c9113zb1 = c9113zb12;
                AbstractC2020Tk2.b(str3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                to = to3;
                z = false;
                to.r(false);
            }
            to.b0(1251456517);
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.X;
            if (!AbstractC2396Xa2.p((String) interfaceC1367Nd13.getValue())) {
                String str4 = (String) AbstractC4244g8.r(c9113zb1, 10, to, interfaceC1367Nd13);
                C1589Ph.a.a();
                TO to4 = to;
                AbstractC2020Tk2.b(str4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to4, 0, 0, 65530);
                to2 = to4;
                z2 = false;
            } else {
                to2 = to;
                z2 = z;
            }
            to2.r(z2);
            to2.r(true);
        }
        return C0589Fq2.a;
    }
}
