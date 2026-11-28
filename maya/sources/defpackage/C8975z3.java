package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* renamed from: z3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8975z3 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8975z3(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04, InterfaceC0439Ef0 interfaceC0439Ef05, InterfaceC0439Ef0 interfaceC0439Ef06, InterfaceC0439Ef0 interfaceC0439Ef07, InterfaceC0439Ef0 interfaceC0439Ef08, InterfaceC0439Ef0 interfaceC0439Ef09, InterfaceC0439Ef0 interfaceC0439Ef010, InterfaceC0439Ef0 interfaceC0439Ef011, InterfaceC0439Ef0 interfaceC0439Ef012) {
        super(3);
        this.O = 0;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0439Ef02;
        this.R = interfaceC0439Ef03;
        this.S = interfaceC0439Ef04;
        this.T = interfaceC0439Ef05;
        this.U = interfaceC0439Ef06;
        this.V = interfaceC0439Ef07;
        this.W = interfaceC0439Ef08;
        this.X = interfaceC0439Ef09;
        this.Y = interfaceC0439Ef010;
        this.Z = interfaceC0439Ef011;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String h;
        Object obj4;
        C0767Hj0 c0767Hj0 = OO.a;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.W;
        Object obj8 = this.Z;
        Object obj9 = this.P;
        Object obj10 = this.V;
        Object obj11 = this.Q;
        Object obj12 = this.U;
        Object obj13 = this.S;
        Object obj14 = this.R;
        Object obj15 = this.T;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.h(p13.g(R.string.settings_core_advanced_group_look, to), null, AbstractC1416Np2.o(892935053, to, new C8225w3((InterfaceC0439Ef0) obj9, (InterfaceC0439Ef0) obj11, (InterfaceC0439Ef0) obj14, (InterfaceC0439Ef0) obj13, 0)), to, 384);
                    float f = 20;
                    AbstractC5106jZ2.h(AT0.g(c9113zb1, f, to, R.string.settings_core_advanced_group_safety, to), null, AbstractC1416Np2.o(-773307068, to, new C8475x3((InterfaceC0439Ef0) obj15, (InterfaceC0439Ef0) obj12, (InterfaceC0439Ef0) obj10, (InterfaceC0439Ef0) obj7, (InterfaceC0439Ef0) obj6, (InterfaceC0439Ef0) obj5, 0)), to, 384);
                    AbstractC5106jZ2.h(AT0.g(c9113zb1, f, to, R.string.settings_core_advanced_group_system, to), null, AbstractC1416Np2.o(1387249477, to, new C8725y3((InterfaceC0439Ef0) obj8, 0)), to, 384);
                    to.b0(-1042793167);
                    to.r(false);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 16));
                    HZ2.a(null, to, 0);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 24));
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C2313Wg c2313Wg = (C2313Wg) obj9;
                    C2663Zp1 c2663Zp1 = (C2663Zp1) obj11;
                    AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_safety_applock_title, to2), null, p13.g(R.string.settings_safety_applock_hub_sub, to2), 0L, null, false, "page.app_lock", AbstractC1416Np2.o(-1012643604, to2, new C8131vg((Object) c2313Wg, (Object) c2663Zp1, (InterfaceC1367Nd1) obj14, 1)), to2, 113246208, 116);
                    float f2 = 16;
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                    AbstractC5106jZ2.k(M03.U(), p13.g(R.string.settings_safety_applock_ways_title, to2), null, p13.g(R.string.settings_safety_applock_ways_sub, to2), 0L, null, false, "app_lock.ways", AbstractC1416Np2.o(980805283, to2, new V4((InterfaceC1367Nd1) obj14, (InterfaceC1367Nd1) obj13, (InterfaceC1367Nd1) obj15, (InterfaceC1367Nd1) obj12, (InterfaceC1367Nd1) obj10, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj6, (C2663Zp1) obj11, (C6315oP0) obj5, (Context) obj8)), to2, 113246208, 116);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                    AbstractC5106jZ2.k(M03.x(), p13.g(R.string.settings_safety_applock_relock_title, to2), null, null, 0L, null, false, "app_lock.relock", AbstractC1416Np2.o(1929295012, to2, new C7135rh(c2313Wg, c2663Zp1, 0)), to2, 113246208, 124);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                    AbstractC5106jZ2.k(NU2.d(), p13.g(R.string.settings_safety_applock_vmode_title, to2), null, p13.g(R.string.settings_safety_applock_vmode_sub, to2), 0L, null, false, "app_lock.voice_mode", AbstractC1416Np2.o(-1417182555, to2, new C7135rh(c2313Wg, c2663Zp1, 1)), to2, 113246208, 116);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                    AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_safety_applock_privacy_title, to2), null, null, 0L, null, false, "", AbstractC1416Np2.o(-468692826, to2, new C7135rh(c2313Wg, c2663Zp1, 2)), to2, 113246208, 124);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                    AbstractC5106jZ2.k(AbstractC7606tZ2.b(), p13.g(R.string.settings_safety_applock_done_title_short, to2), null, null, 0L, null, false, "", AbstractC8301wM.g, to2, 113246208, 124);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, 24));
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj14;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj13;
                    AbstractC5106jZ2.k(M03.K(), p13.g(R.string.settings_safety_flset_title, to3), null, p13.g(R.string.settings_safety_flset_subtitle, to3), 0L, null, false, "page.face_lock", AbstractC1416Np2.o(-1163869172, to3, new C3726e4(7, interfaceC1367Nd1, interfaceC1367Nd12)), to3, 113246208, 116);
                    boolean z = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue() && ((EnumC2211Vg1) interfaceC1367Nd12.getValue()) == null;
                    float f3 = 16;
                    AbstractC8216w03.a(to3, d.f(c9113zb1, f3));
                    C7996v80 c7996v80 = (C7996v80) obj15;
                    C2663Zp1 c2663Zp12 = (C2663Zp1) obj12;
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj10;
                    AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_safety_flset_inside_title, to3), null, p13.g(R.string.settings_safety_flset_inside_subtitle, to3), 0L, null, false, "face_lock.inside", AbstractC1416Np2.o(-1109606347, to3, new G4(c7996v80, z, c2663Zp12, interfaceC1367Nd13)), to3, 113246208, 116);
                    AbstractC8216w03.a(to3, d.f(c9113zb1, f3));
                    int h2 = c2663Zp12.h();
                    to3.b0(-2060919377);
                    boolean e = to3.e(h2);
                    Object Q = to3.Q();
                    if (e || Q == c0767Hj0) {
                        C3707e c3707e = C3707e.a;
                        Q = C3707e.l((Context) obj7);
                        to3.l0(Q);
                    }
                    to3.r(false);
                    AbstractC5106jZ2.k(M03.h(), p13.g(R.string.settings_safety_flset_apps_title, to3), null, p13.g(R.string.settings_safety_flset_apps_subtitle, to3), 0L, null, false, "face_lock.app_lock", AbstractC1416Np2.o(913893204, to3, new KG((C7996v80) obj15, z, (EnumC6462p) Q, (C2663Zp1) obj12, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj10, (Context) obj5)), to3, 113246208, 116);
                    AbstractC8216w03.a(to3, d.f(c9113zb1, f3));
                    AbstractC5106jZ2.k(RY2.a(), p13.g(R.string.settings_safety_flset_how_title, to3), null, null, 0L, null, false, "face_lock.liveness", AbstractC1416Np2.o(-1357574541, to3, new C8131vg((Object) c7996v80, (Object) c2663Zp12, interfaceC1367Nd13, 10, false)), to3, 113246208, 124);
                    AbstractC5106jZ2.h(AT0.g(c9113zb1, 12, to3, R.string.settings_safety_flset_history, to3), null, AbstractC1416Np2.o(-2022141844, to3, new C3726e4((KU0) ((InterfaceC0439Ef0) obj9), (C2663Zp1) obj8, 8)), to3, 384);
                    AbstractC8216w03.a(to3, d.f(c9113zb1, f3));
                    to3.b0(-2060710299);
                    Object Q2 = to3.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = new E80(interfaceC1367Nd13, 1);
                        to3.l0(Q2);
                    }
                    to3.r(false);
                    BP2.a((InterfaceC0543Ff0) obj11, (InterfaceC0543Ff0) Q2, to3, 48);
                    AbstractC8216w03.a(to3, d.f(c9113zb1, 24));
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    for (C5654ll1 c5654ll1 : (List) obj11) {
                        String str = c5654ll1.a.a;
                        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj14;
                        if (TX2.b((String) interfaceC1367Nd14.getValue(), str)) {
                            h = AT0.f(to4, 1218846843, R.string.settings_voice_hunter_remove_confirm, to4, false);
                        } else {
                            to4.b0(1218849635);
                            h = p13.h(R.string.settings_voice_hunter_remove, new Object[]{c5654ll1.a.b}, to4);
                            to4.r(false);
                        }
                        OV0.c(h, new T20(str, (Context) obj15, (AS) ((InterfaceC7329sT) obj12), interfaceC1367Nd14, (InterfaceC1367Nd1) obj13, (C6675pq2) obj10, c5654ll1, (C8758yB0) ((InterfaceC0439Ef0) obj9), (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj8), null, null, !((Boolean) r24.getValue()).booleanValue(), 0L, to4, 0, 44);
                    }
                }
                return c0589Fq2;
            default:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj14;
                    InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj13;
                    boolean z2 = (((Boolean) interfaceC1367Nd15.getValue()).booleanValue() || ((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) ? false : true;
                    to5.b0(756467992);
                    Object Q3 = to5.Q();
                    if (Q3 == c0767Hj0) {
                        obj4 = obj5;
                        Q3 = new C3131bh((InterfaceC1367Nd1) obj15, (InterfaceC1367Nd1) obj12, 17);
                        to5.l0(Q3);
                    } else {
                        obj4 = obj5;
                    }
                    to5.r(false);
                    C6986r52 c6986r52 = (C6986r52) obj11;
                    RX2.c((InterfaceC0439Ef0) Q3, null, z2, null, null, null, null, null, null, AbstractC1416Np2.o(2100491907, to5, new WQ(c6986r52, 1)), to5, 805306374, 506);
                    AbstractC8216w03.a(to5, d.p(c9113zb1, 4));
                    for (Iterator it = ((List) obj9).iterator(); it.hasNext(); it = it) {
                        String str2 = (String) it.next();
                        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) obj13;
                        RX2.c(new C1585Pg((AS) ((InterfaceC7329sT) obj10), interfaceC1367Nd17, (InterfaceC1367Nd1) obj15, (Context) obj7, str2, (C6986r52) obj6, (C6675pq2) obj4, (List) obj8), null, (((Boolean) interfaceC1367Nd15.getValue()).booleanValue() || ((Boolean) interfaceC1367Nd16.getValue()).booleanValue() || !(c6986r52.isEmpty() ^ true)) ? false : true, null, null, null, null, null, null, AbstractC1416Np2.o(-1705240027, to5, new C4754iA(str2, interfaceC1367Nd17, 1)), to5, 805306368, 506);
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8975z3(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C7996v80 c7996v80, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, Context context2, KU0 ku0, C2663Zp1 c2663Zp12) {
        super(3);
        this.O = 2;
        this.Q = interfaceC0543Ff0;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = c7996v80;
        this.U = c2663Zp1;
        this.V = interfaceC1367Nd13;
        this.W = context;
        this.X = interfaceC1367Nd14;
        this.Y = context2;
        this.P = ku0;
        this.Z = c2663Zp12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8975z3(Object obj, Object obj2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i) {
        super(3);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = obj3;
        this.W = obj4;
        this.X = obj5;
        this.Y = obj6;
        this.Z = obj7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8975z3(List list, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, AS as, C6675pq2 c6675pq2, C8758yB0 c8758yB0, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(3);
        this.O = 3;
        this.Q = list;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = context;
        this.U = as;
        this.V = c6675pq2;
        this.P = c8758yB0;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
        this.Z = interfaceC1367Nd16;
    }
}
