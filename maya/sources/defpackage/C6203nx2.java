package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: nx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6203nx2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6986r52 O;
    public final /* synthetic */ C6986r52 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ C6675pq2 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ List e0;
    public final /* synthetic */ InterfaceC7329sT f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6203nx2(C6986r52 c6986r52, C6986r52 c6986r522, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, List list, AS as) {
        super(2);
        this.O = c6986r52;
        this.P = c6986r522;
        this.Q = interfaceC1367Nd1;
        this.R = context;
        this.S = c6675pq2;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
        this.Y = interfaceC1367Nd17;
        this.Z = interfaceC1367Nd18;
        this.a0 = interfaceC1367Nd19;
        this.b0 = interfaceC1367Nd110;
        this.c0 = interfaceC1367Nd111;
        this.d0 = interfaceC1367Nd112;
        this.e0 = list;
        this.f0 = as;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0ef2  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0593  */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        C0589Fq2 c0589Fq2;
        C9113zb1 c9113zb1;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Serializable a;
        String str;
        boolean booleanValue;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        String str2;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        C6675pq2 c6675pq2;
        C6986r52 c6986r52;
        C2449Xo c2449Xo;
        C0767Hj0 c0767Hj0;
        float f;
        C6203nx2 c6203nx2;
        C0767Hj0 c0767Hj02;
        Context context;
        boolean z;
        InterfaceC0216Cb1 d;
        C6986r52 c6986r522;
        String h;
        float f2;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        int i;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        C7910un0 c7910un0;
        InterfaceC0216Cb1 d2;
        long j;
        C0355Dk0 c0355Dk0;
        C0355Dk0 c0355Dk02;
        TO to;
        TO to2;
        String h2;
        Context context2;
        TO to3 = (TO) obj;
        int intValue = ((Number) obj2).intValue() & 11;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (intValue == 2 && to3.F()) {
            to3.V();
            return c0589Fq22;
        }
        to3.b0(1687022505);
        InterfaceC1367Nd1 interfaceC1367Nd17 = this.Q;
        boolean booleanValue2 = ((Boolean) interfaceC1367Nd17.getValue()).booleanValue();
        C1779Rc1 c1779Rc1 = C1779Rc1.T;
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (booleanValue2) {
            String h3 = p13.h(R.string.settings_voice_guardian_model_missing, new Object[]{p13.g(R.string.settings_voice_guardian_model_title, to3)}, to3);
            C1589Ph.a.a();
            c9113zb1 = c9113zb12;
            interfaceC1367Nd1 = interfaceC1367Nd17;
            c0589Fq2 = c0589Fq22;
            AbstractC2020Tk2.b(h3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to3, 0, 0, 65530);
            to3 = to3;
            AbstractC8216w03.a(to3, d.f(c9113zb1, 10));
        } else {
            c0589Fq2 = c0589Fq22;
            c9113zb1 = c9113zb12;
            interfaceC1367Nd1 = interfaceC1367Nd17;
        }
        to3.u();
        C0979Jk0 c0979Jk0 = C0979Jk0.a;
        InterfaceC1367Nd1 b = AbstractC6217o03.b(C0979Jk0.e, to3);
        to3.b0(1687046648);
        Object Q = to3.Q();
        C0767Hj0 c0767Hj03 = OO.a;
        Context context3 = this.R;
        if (Q == c0767Hj03) {
            Q = AbstractC6217o03.g(AbstractC2827aT2.d(context3), C7562tO2.d0);
            to3.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) Q;
        Object e = AbstractC1815Rl1.e(1687049517, to3);
        if (e == c0767Hj03) {
            try {
                a = C0979Jk0.f(context3);
            } catch (Throwable th) {
                a = LX2.a(th);
            }
            H30 h30 = H30.N;
            if (SK1.b(a)) {
                a = h30;
            }
            e = (List) a;
            to3.l0(e);
        }
        List list = (List) e;
        to3.u();
        C0589Fq2 c0589Fq23 = c0589Fq2;
        AbstractC6793qJ2.e(to3, new C4951ix2(context3, null), c0589Fq23);
        AbstractC6793qJ2.e(to3, new C5453kx2(null, b, interfaceC1367Nd1, context3), (Map) b.getValue());
        String g = p13.g(R.string.settings_voice_guardian_model_title, to3);
        C1589Ph.a.a();
        Context context4 = context3;
        TO to4 = to3;
        AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to4, 0, 0, 65530);
        float f3 = 6;
        TO to5 = to4;
        AbstractC8216w03.a(to5, d.f(c9113zb1, f3));
        to5.b0(1687078070);
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C2449Xo c2449Xo2 = C7363sb1.a0;
            if (hasNext) {
                C9148zk0 c9148zk0 = (C9148zk0) it.next();
                AbstractC0459Ek0 abstractC0459Ek0 = (AbstractC0459Ek0) ((Map) b.getValue()).get(c9148zk0.a);
                String str3 = (String) interfaceC1367Nd18.getValue();
                String str4 = c9148zk0.a;
                boolean b2 = TX2.b(str4, str3);
                String g2 = AS2.g(str4, c9148zk0.b, to5);
                d2 = d.d(c9113zb1, 1.0f);
                C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo2, to5, 0);
                int b3 = AbstractC7216s03.b(to5);
                InterfaceC3431ct1 B = to5.B();
                InterfaceC0216Cb1 h4 = CP0.h(to5, d2);
                KO.f.getClass();
                C0995Jo0 a3 = JO.a();
                if (!(to5.A() instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to5.f0();
                if (to5.E()) {
                    to5.m(a3);
                } else {
                    to5.o0();
                }
                YQ2.c(to5, JO.c(), a2);
                YQ2.c(to5, JO.e(), B);
                C6060nO b4 = JO.b();
                if (to5.E() || !TX2.b(to5.Q(), Integer.valueOf(b3))) {
                    AbstractC4244g8.n(b3, to5, b3, b4);
                }
                YQ2.c(to5, JO.d(), h4);
                String h5 = p13.h(b2 ? R.string.settings_voice_guardian_model_row_in_use : R.string.settings_voice_guardian_model_row, new Object[]{g2, String.valueOf((int) (((c9148zk0.e + c9148zk0.f) + 524288) / 1048576))}, to5);
                if (b2) {
                    C1589Ph.a.a();
                    j = C1589Ph.c().k;
                } else {
                    C1589Ph.a.a();
                    j = C1589Ph.c().p;
                }
                float f4 = f3;
                TO to6 = to5;
                AbstractC2020Tk2.b(h5, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to6, 0, 0, 65530);
                C0355Dk0 c0355Dk03 = C0355Dk0.a;
                if (abstractC0459Ek0 == null) {
                    to6.b0(-1484775986);
                    String g3 = p13.g(R.string.settings_voice_common_checking, to6);
                    C1589Ph.a.a();
                    c0355Dk0 = c0355Dk03;
                    to2 = to6;
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to2, 0, 0, 65530);
                    to2.u();
                } else {
                    c0355Dk0 = c0355Dk03;
                    if (abstractC0459Ek0 instanceof C0043Ak0) {
                        to6.b0(-1484770054);
                        int i2 = ((C0043Ak0) abstractC0459Ek0).a;
                        if (i2 < 0) {
                            to6.b0(-1484768847);
                            h2 = p13.g(R.string.settings_voice_guardian_downloading, to6);
                            to6.u();
                        } else {
                            to6.b0(-1484765944);
                            h2 = p13.h(R.string.settings_voice_guardian_downloading_pct, new Object[]{String.valueOf(i2)}, to6);
                            to6.u();
                        }
                        C1589Ph.a.a();
                        to2 = to6;
                        AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to2, 0, 0, 65530);
                        to2.u();
                    } else if (abstractC0459Ek0 instanceof C0147Bk0) {
                        to6.b0(-1484758217);
                        String a4 = ((C0147Bk0) abstractC0459Ek0).a();
                        C1589Ph.a.a();
                        to2 = to6;
                        AbstractC2020Tk2.b(a4, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to2, 0, 0, 65530);
                        to2.u();
                    } else if (abstractC0459Ek0 instanceof C0251Ck0) {
                        to6.b0(-1484754125);
                        String g4 = p13.g(((C0251Ck0) abstractC0459Ek0).b ? R.string.settings_voice_guardian_in_app : R.string.settings_voice_guardian_on_phone, to6);
                        C1589Ph.a.a();
                        to2 = to6;
                        AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to2, 0, 0, 65530);
                        to2.u();
                    } else {
                        if (TX2.b(abstractC0459Ek0, c0355Dk0)) {
                            to6.b0(-1484744298);
                            String g5 = p13.g(R.string.settings_voice_guardian_not_downloaded, to6);
                            C1589Ph.a.a();
                            c0355Dk02 = c0355Dk0;
                            AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to6, 0, 0, 65530);
                            to6.u();
                            to = to6;
                        } else {
                            c0355Dk02 = c0355Dk0;
                            to = to6;
                            to.b0(1217708845);
                            to.u();
                        }
                        context2 = this.R;
                        AbstractC6617pc0.a(null, null, null, 0, 0, null, AbstractC1416Np2.o(25717835, to, new C8402wl0(abstractC0459Ek0, c9148zk0, b2, context2, this.S, g2, interfaceC1367Nd18, this.T)), to, 1572864, 63);
                        to.b0(-1484663282);
                        if (b2 && TX2.b(abstractC0459Ek0, c0355Dk02)) {
                            AbstractC6793qJ2.e(to, new C5953mx2(context2, c9148zk0, null), str4);
                        }
                        to.u();
                        AbstractC8216w03.a(to, d.f(c9113zb1, 4));
                        to.t();
                        to5 = to;
                        f3 = f4;
                    }
                }
                to = to2;
                c0355Dk02 = c0355Dk0;
                context2 = this.R;
                AbstractC6617pc0.a(null, null, null, 0, 0, null, AbstractC1416Np2.o(25717835, to, new C8402wl0(abstractC0459Ek0, c9148zk0, b2, context2, this.S, g2, interfaceC1367Nd18, this.T)), to, 1572864, 63);
                to.b0(-1484663282);
                if (b2) {
                    AbstractC6793qJ2.e(to, new C5953mx2(context2, c9148zk0, null), str4);
                }
                to.u();
                AbstractC8216w03.a(to, d.f(c9113zb1, 4));
                to.t();
                to5 = to;
                f3 = f4;
            } else {
                float f5 = f3;
                TO to7 = to5;
                to7.u();
                String h6 = IB0.h(c9113zb1, 10, to7, R.string.settings_voice_guardian_on, to7);
                InterfaceC1367Nd1 interfaceC1367Nd19 = this.U;
                boolean booleanValue3 = ((Boolean) interfaceC1367Nd19.getValue()).booleanValue();
                IS0 is0 = new IS0(this.S, this.Q, this.V, this.T, this.W, this.U, this.X);
                to7.b0(1687265826);
                boolean booleanValue4 = ((Boolean) interfaceC1367Nd19.getValue()).booleanValue();
                C6986r52 c6986r523 = this.O;
                if (!booleanValue4) {
                    if (!(c6986r523 instanceof Collection) || !c6986r523.isEmpty()) {
                        Iterator it2 = c6986r523.iterator();
                        do {
                            c7910un0 = (C7910un0) it2;
                            if (c7910un0.hasNext()) {
                            }
                        } while (!TX2.b(((C7420sp2) c7910un0.next()).O, "boss"));
                    }
                    str = p13.g(R.string.settings_voice_guardian_needs_voice, to7);
                    to7.u();
                    AbstractC5106jZ2.l(h6, booleanValue3, is0, str, null, false, "guardian.on", to7, 1572864, 48);
                    to7.b0(1687275278);
                    booleanValue = ((Boolean) interfaceC1367Nd19.getValue()).booleanValue();
                    C6675pq2 c6675pq22 = this.S;
                    InterfaceC1367Nd1 interfaceC1367Nd110 = this.b0;
                    InterfaceC1367Nd1 interfaceC1367Nd111 = this.T;
                    InterfaceC1367Nd1 interfaceC1367Nd112 = this.a0;
                    if (booleanValue) {
                        interfaceC1367Nd12 = interfaceC1367Nd112;
                        interfaceC1367Nd13 = interfaceC1367Nd111;
                        str2 = "%.2f";
                        interfaceC1367Nd14 = interfaceC1367Nd110;
                        c6675pq2 = c6675pq22;
                        c6986r52 = c6986r523;
                        c2449Xo = c2449Xo2;
                        c0767Hj0 = c0767Hj03;
                        f = f5;
                    } else {
                        String h7 = IB0.h(c9113zb1, 4, to7, R.string.settings_voice_guardian_away, to7);
                        InterfaceC1367Nd1 interfaceC1367Nd113 = this.X;
                        boolean booleanValue5 = ((Boolean) interfaceC1367Nd113.getValue()).booleanValue();
                        to7.b0(1687279669);
                        Object Q2 = to7.Q();
                        if (Q2 == c0767Hj03) {
                            Q2 = new C5733m42(interfaceC1367Nd113, 17);
                            to7.l0(Q2);
                        }
                        to7.u();
                        interfaceC1367Nd13 = interfaceC1367Nd111;
                        c6675pq2 = c6675pq22;
                        AbstractC5106jZ2.l(h7, booleanValue5, (InterfaceC0543Ff0) Q2, null, null, false, "guardian.away", to7, 1573248, 56);
                        float f6 = 12;
                        c6986r52 = c6986r523;
                        c2449Xo = c2449Xo2;
                        AbstractC2020Tk2.b(IB0.h(c9113zb1, f6, to7, R.string.settings_voice_guardian_listen_mode, to7), null, K03.g(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to7, 0, 0, 65530);
                        AbstractC8216w03.a(to7, d.f(c9113zb1, f5));
                        AbstractC6617pc0.a(null, null, null, 0, 0, null, AbstractC1416Np2.o(-1235746216, to7, new C8131vg((Object) this.Y, (Object) c6675pq2, (Object) interfaceC1367Nd13, 26, false)), to7, 1572864, 63);
                        to7.b0(1687340783);
                        InterfaceC1367Nd1 interfaceC1367Nd114 = this.Z;
                        if (!AbstractC2396Xa2.p((String) interfaceC1367Nd114.getValue())) {
                            f2 = f6;
                            f = f5;
                            AbstractC2020Tk2.b((String) AbstractC4244g8.i(c9113zb1, f6, to7, interfaceC1367Nd114), null, K03.g(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                        } else {
                            f = f5;
                            f2 = f6;
                        }
                        to7.u();
                        AbstractC8216w03.a(to7, d.f(c9113zb1, f2));
                        str2 = "%.2f";
                        AbstractC2020Tk2.b(p13.h(R.string.settings_voice_guardian_strictness, new Object[]{String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(AS2.e(interfaceC1367Nd112))}, 1)), String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((Number) interfaceC1367Nd110.getValue()).floatValue())}, 1))}, to7), null, K03.g(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to7, 0, 0, 65530);
                        float e2 = AS2.e(interfaceC1367Nd112);
                        ZG zg = new ZG(0.1f, 0.9f);
                        W02 w02 = W02.a;
                        R02 c = W02.c(K03.e().k, K03.e().k, 0L, 0L, 0L, to7, 1020);
                        to7.b0(1687358185);
                        Object Q3 = to7.Q();
                        if (Q3 == c0767Hj03) {
                            interfaceC1367Nd15 = interfaceC1367Nd112;
                            i = 18;
                            Q3 = new C5733m42(interfaceC1367Nd15, i);
                            to7.l0(Q3);
                        } else {
                            interfaceC1367Nd15 = interfaceC1367Nd112;
                            i = 18;
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q3;
                        Object e3 = AbstractC1815Rl1.e(1687360227, to7);
                        if (e3 == c0767Hj03) {
                            interfaceC1367Nd16 = interfaceC1367Nd110;
                            e3 = new C3131bh(interfaceC1367Nd15, interfaceC1367Nd16, i);
                            to7.l0(e3);
                        } else {
                            interfaceC1367Nd16 = interfaceC1367Nd110;
                        }
                        to7.u();
                        interfaceC1367Nd14 = interfaceC1367Nd16;
                        interfaceC1367Nd12 = interfaceC1367Nd15;
                        c0767Hj0 = c0767Hj03;
                        AbstractC3466d12.a(e2, interfaceC0543Ff0, null, false, zg, 0, (InterfaceC0439Ef0) e3, c, null, to7, 1572912, 300);
                    }
                    to7.u();
                    String h8 = IB0.h(c9113zb1, 12, to7, R.string.settings_voice_guardian_enrolled, to7);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                    float f7 = 4;
                    AbstractC8216w03.a(to7, d.f(c9113zb1, f7));
                    if (c6986r52.isEmpty()) {
                        to7.b0(769429936);
                        Iterator it3 = c6986r52.iterator();
                        while (true) {
                            C7910un0 c7910un02 = (C7910un0) it3;
                            if (!c7910un02.hasNext()) {
                                c6203nx2 = this;
                                c0767Hj02 = c0767Hj0;
                                to7.u();
                                break;
                            }
                            C7420sp2 c7420sp2 = (C7420sp2) c7910un02.next();
                            String str5 = (String) c7420sp2.N;
                            String str6 = (String) c7420sp2.O;
                            int size = c6986r52.size();
                            String str7 = (String) interfaceC1367Nd13.getValue();
                            to7.b0(756352414);
                            boolean e4 = to7.e(size) | to7.g(str5) | to7.g(str7);
                            Object Q4 = to7.Q();
                            if (e4 || Q4 == c0767Hj0) {
                                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                                Q4 = C2172Uw2.L(str5);
                                to7.l0(Q4);
                            }
                            C1727Qp1 c1727Qp1 = (C1727Qp1) Q4;
                            to7.u();
                            int intValue2 = ((Number) c1727Qp1.a()).intValue();
                            int intValue3 = ((Number) c1727Qp1.b()).intValue();
                            int size2 = c6986r52.size();
                            String str8 = (String) interfaceC1367Nd13.getValue();
                            to7.b0(756366948);
                            boolean e5 = to7.e(size2) | to7.g(str5) | to7.g(str8);
                            Object Q5 = to7.Q();
                            if (e5 || Q5 == c0767Hj0) {
                                C2172Uw2 c2172Uw22 = C2172Uw2.a;
                                String G = C2172Uw2.G(str5);
                                if (G == null) {
                                    G = "";
                                }
                                Q5 = G;
                                to7.l0(Q5);
                            }
                            String str9 = (String) Q5;
                            to7.u();
                            boolean z2 = !TX2.b(str9, (String) interfaceC1367Nd18.getValue());
                            Map map = (Map) b.getValue();
                            to7.b0(756372555);
                            boolean g6 = to7.g(map) | to7.g(str9);
                            Object Q6 = to7.Q();
                            if (g6 || Q6 == c0767Hj0) {
                                if (str9.length() == 0) {
                                    context = context4;
                                } else {
                                    C0979Jk0 c0979Jk02 = C0979Jk0.a;
                                    context = context4;
                                    if (!C0979Jk0.j(context, str9)) {
                                        z = false;
                                        Q6 = Boolean.valueOf(z);
                                        to7.l0(Q6);
                                    }
                                }
                                z = true;
                                Q6 = Boolean.valueOf(z);
                                to7.l0(Q6);
                            } else {
                                context = context4;
                            }
                            boolean booleanValue6 = ((Boolean) Q6).booleanValue();
                            to7.u();
                            d = d.d(c9113zb1, 1.0f);
                            C2449Xo c2449Xo3 = c2449Xo;
                            C7547tL a5 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo3, to7, 0);
                            int b5 = AbstractC7216s03.b(to7);
                            InterfaceC3431ct1 B2 = to7.B();
                            InterfaceC0216Cb1 h9 = CP0.h(to7, d);
                            KO.f.getClass();
                            C0995Jo0 a6 = JO.a();
                            C0767Hj0 c0767Hj04 = c0767Hj0;
                            if (!(to7.A() instanceof InterfaceC1693Qh)) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to7.f0();
                            if (to7.E()) {
                                to7.m(a6);
                            } else {
                                to7.o0();
                            }
                            YQ2.c(to7, JO.c(), a5);
                            YQ2.c(to7, JO.e(), B2);
                            C6060nO b6 = JO.b();
                            if (to7.E() || !TX2.b(to7.Q(), Integer.valueOf(b5))) {
                                AbstractC4244g8.n(b5, to7, b5, b6);
                            }
                            YQ2.c(to7, JO.d(), h9);
                            C1589Ph c1589Ph2 = C1589Ph.a;
                            c1589Ph2.a();
                            Context context5 = context;
                            float f8 = f7;
                            AbstractC2020Tk2.b(str5, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to7, 0, 0, 65530);
                            C6675pq2 c6675pq23 = c6675pq2;
                            String h10 = p13.h(intValue2 < 4 ? R.string.settings_voice_guardian_samples_few : R.string.settings_voice_guardian_samples, new Object[]{AS2.h(c6675pq23, str6), String.valueOf(intValue2), String.valueOf(intValue3)}, to7);
                            c1589Ph2.a();
                            AbstractC2020Tk2.b(h10, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                            if (z2 && !booleanValue6) {
                                to7.b0(1226618121);
                                String h11 = p13.h(R.string.settings_voice_guardian_model_gone, new Object[]{AS2.g(str9, str9, to7), p13.g(R.string.settings_voice_guardian_add_samples, to7)}, to7);
                                c1589Ph2.a();
                                AbstractC2020Tk2.b(h11, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                                to7.u();
                            } else if (z2) {
                                to7.b0(1227177082);
                                String h12 = p13.h(R.string.settings_voice_guardian_model_old, new Object[]{p13.g(R.string.settings_voice_guardian_add_samples, to7)}, to7);
                                c1589Ph2.a();
                                AbstractC2020Tk2.b(h12, null, C1589Ph.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                                to7.u();
                            } else {
                                to7.b0(1227564365);
                                to7.u();
                            }
                            AbstractC6617pc0.a(null, null, null, 0, 0, null, AbstractC1416Np2.o(-1612439713, to7, new LI(str5, str6, this.Q, this.c0, interfaceC1367Nd13, this.d0, this.W, c6986r52, this.U, this.X, this.Y, this.a0, this.b0)), to7, 1572864, 63);
                            to7.t();
                            AbstractC8216w03.a(to7, d.f(c9113zb1, f8));
                            f7 = f8;
                            c0767Hj0 = c0767Hj04;
                            c6675pq2 = c6675pq23;
                            c2449Xo = c2449Xo3;
                            context4 = context5;
                        }
                    } else {
                        to7.b0(769174775);
                        String g7 = p13.g(R.string.settings_voice_guardian_no_voices, to7);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(g7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                        to7.u();
                        c6203nx2 = this;
                        c0767Hj02 = c0767Hj0;
                    }
                    float f9 = 8;
                    AbstractC8216w03.a(to7, d.f(c9113zb1, f9));
                    AbstractC6617pc0.a(null, null, null, 0, 0, null, AbstractC1416Np2.o(1801178630, to7, new C8975z3(c6203nx2.e0, c6203nx2.O, c6203nx2.Q, c6203nx2.c0, c6203nx2.T, c6203nx2.W, (AS) c6203nx2.f0, c6203nx2.R, c6203nx2.P, c6203nx2.S, list, 4)), to7, 1572864, 63);
                    to7.b0(1687602281);
                    c6986r522 = c6203nx2.P;
                    if (!c6986r522.isEmpty()) {
                        AbstractC8216w03.a(to7, d.f(c9113zb1, f9));
                        to7.b0(1687602517);
                        Iterator it4 = c6986r522.iterator();
                        while (true) {
                            C7910un0 c7910un03 = (C7910un0) it4;
                            if (!c7910un03.hasNext()) {
                                break;
                            }
                            C1392Nj2 c1392Nj2 = (C1392Nj2) c7910un03.next();
                            String str10 = c1392Nj2.a;
                            String str11 = c1392Nj2.d;
                            if (str10 == null) {
                                to7.b0(756569505);
                                to7.u();
                                h = String.valueOf(str11);
                            } else {
                                float f10 = c1392Nj2.c;
                                String str12 = c1392Nj2.a;
                                if (str11 == null && c1392Nj2.e) {
                                    to7.b0(756571753);
                                    h = p13.h(R.string.settings_voice_guardian_test_held, new Object[]{str12, String.valueOf((int) (c1392Nj2.b() * 100)), String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1))}, to7);
                                    to7.u();
                                } else if (str11 == null) {
                                    to7.b0(756579882);
                                    h = p13.h(R.string.settings_voice_guardian_test_match, new Object[]{str12, String.valueOf((int) (c1392Nj2.b() * 100)), String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1))}, to7);
                                    to7.u();
                                } else {
                                    to7.b0(756587725);
                                    h = p13.h(R.string.settings_voice_guardian_test_no_match, new Object[]{str12, String.valueOf((int) (c1392Nj2.b() * 100)), String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1))}, to7);
                                    to7.u();
                                }
                            }
                            C1589Ph c1589Ph3 = C1589Ph.a;
                            c1589Ph3.a();
                            C0767Hj0 c0767Hj05 = c0767Hj02;
                            AbstractC2020Tk2.b(h, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                            String a7 = c1392Nj2.a();
                            to7.b0(1687634371);
                            if (a7 != null) {
                                c1589Ph3.a();
                                AbstractC2020Tk2.b(a7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                            }
                            to7.u();
                            c0767Hj02 = c0767Hj05;
                        }
                        C0767Hj0 c0767Hj06 = c0767Hj02;
                        to7.u();
                        ArrayList arrayList = new ArrayList();
                        Iterator it5 = c6986r522.iterator();
                        while (true) {
                            C7910un0 c7910un04 = (C7910un0) it5;
                            if (!c7910un04.hasNext()) {
                                break;
                            }
                            Object next = c7910un04.next();
                            C1392Nj2 c1392Nj22 = (C1392Nj2) next;
                            if (c1392Nj22.a != null && c1392Nj22.d == null && c1392Nj22.c >= 1.0f && !c1392Nj22.e) {
                                arrayList.add(next);
                            }
                        }
                        if (arrayList.size() >= 2) {
                            to7.b0(777933174);
                            Iterator it6 = arrayList.iterator();
                            if (!it6.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float b7 = ((C1392Nj2) it6.next()).b();
                            while (it6.hasNext()) {
                                b7 = Math.min(b7, ((C1392Nj2) it6.next()).b());
                            }
                            Iterator it7 = arrayList.iterator();
                            if (!it7.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float b8 = ((C1392Nj2) it7.next()).b();
                            while (it7.hasNext()) {
                                b8 = Math.max(b8, ((C1392Nj2) it7.next()).b());
                            }
                            float k = BU2.k(b7 - 0.08f, 0.1f, 0.9f);
                            AbstractC8216w03.a(to7, d.f(c9113zb1, f));
                            float f11 = 100;
                            String str13 = str2;
                            String f12 = p13.f(k < AS2.e(interfaceC1367Nd12) ? R.plurals.settings_voice_guardian_suggest_strict : R.plurals.settings_voice_guardian_suggest, arrayList.size(), new Object[]{String.valueOf(arrayList.size()), String.valueOf((int) (b7 * f11)), String.valueOf((int) (b8 * f11)), String.format(str13, Arrays.copyOf(new Object[]{Float.valueOf(k)}, 1)), String.format(str13, Arrays.copyOf(new Object[]{Float.valueOf(AS2.e(interfaceC1367Nd12))}, 1))}, to7);
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(f12, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to7, 0, 0, 65530);
                            AbstractC6617pc0.a(null, null, null, 0, 0, null, AbstractC1416Np2.o(-1970384523, to7, new C4702hx2(k, interfaceC1367Nd12, interfaceC1367Nd14, c6986r522)), to7, 1572864, 63);
                            to7.u();
                        } else {
                            Object h13 = AbstractC4244g8.h(779349471, 1687709352, to7);
                            if (h13 == c0767Hj06) {
                                h13 = new C4451gx2(c6986r522, 1);
                                to7.l0(h13);
                            }
                            to7.u();
                            RX2.c((InterfaceC0439Ef0) h13, null, false, null, null, null, null, null, null, AbstractC6560pO.i, to7, 805306374, 510);
                            to7.u();
                        }
                    }
                    to7.u();
                    if (!AbstractC2396Xa2.p((String) interfaceC1367Nd13.getValue())) {
                        return c0589Fq23;
                    }
                    String str14 = (String) interfaceC1367Nd13.getValue();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str14, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                    return c0589Fq23;
                }
                str = null;
                to7.u();
                AbstractC5106jZ2.l(h6, booleanValue3, is0, str, null, false, "guardian.on", to7, 1572864, 48);
                to7.b0(1687275278);
                booleanValue = ((Boolean) interfaceC1367Nd19.getValue()).booleanValue();
                C6675pq2 c6675pq222 = this.S;
                InterfaceC1367Nd1 interfaceC1367Nd1102 = this.b0;
                InterfaceC1367Nd1 interfaceC1367Nd1112 = this.T;
                InterfaceC1367Nd1 interfaceC1367Nd1122 = this.a0;
                if (booleanValue) {
                }
                to7.u();
                String h82 = IB0.h(c9113zb1, 12, to7, R.string.settings_voice_guardian_enrolled, to7);
                C1589Ph c1589Ph4 = C1589Ph.a;
                c1589Ph4.a();
                AbstractC2020Tk2.b(h82, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to7, 0, 0, 65530);
                float f72 = 4;
                AbstractC8216w03.a(to7, d.f(c9113zb1, f72));
                if (c6986r52.isEmpty()) {
                }
                float f92 = 8;
                AbstractC8216w03.a(to7, d.f(c9113zb1, f92));
                AbstractC6617pc0.a(null, null, null, 0, 0, null, AbstractC1416Np2.o(1801178630, to7, new C8975z3(c6203nx2.e0, c6203nx2.O, c6203nx2.Q, c6203nx2.c0, c6203nx2.T, c6203nx2.W, (AS) c6203nx2.f0, c6203nx2.R, c6203nx2.P, c6203nx2.S, list, 4)), to7, 1572864, 63);
                to7.b0(1687602281);
                c6986r522 = c6203nx2.P;
                if (!c6986r522.isEmpty()) {
                }
                to7.u();
                if (!AbstractC2396Xa2.p((String) interfaceC1367Nd13.getValue())) {
                }
            }
        }
    }
}
