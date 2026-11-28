package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* loaded from: classes.dex */
public final class G4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 6;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G4(C7996v80 c7996v80, boolean z, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.Q = c7996v80;
        this.P = z;
        this.S = c2663Zp1;
        this.R = interfaceC1367Nd1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0598  */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int, boolean] */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        int i;
        int i2;
        String str;
        String f;
        ?? r1;
        boolean z2;
        Object obj4;
        C7121rd1 c7121rd1;
        boolean z3;
        boolean z4;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        int i3;
        String m;
        C0767Hj0 c0767Hj0 = OO.a;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z5 = this.P;
        Object obj5 = this.Q;
        Object obj6 = this.S;
        Object obj7 = this.R;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_core_adv_wake_screen_title, to), null, p13.g(R.string.settings_core_adv_wake_screen_sub, to), 0L, null, false, "screen_lock.wake_screen", AbstractC1416Np2.o(-1270692139, to, new F4(0, (InterfaceC1367Nd1) obj7, (Context) obj6)), to, 113246208, 116);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 16));
                    C1854Rv0 b = TZ2.b();
                    String g = p13.g(R.string.settings_core_adv_unlock_title, to);
                    if (z5) {
                        i = -1874703278;
                        i2 = R.string.settings_core_adv_unlock_on;
                        z = false;
                    } else {
                        z = false;
                        i = -1874701421;
                        i2 = R.string.settings_core_adv_unlock_off;
                    }
                    AbstractC5106jZ2.i(b, g, AT0.m(to, i, i2, to, z), (InterfaceC0439Ef0) obj5, null, 0L, "page.lock_credentials", to, 1572864);
                    AbstractC5106jZ2.a(AT0.g(c9113zb1, 12, to, R.string.settings_core_adv_password_note, to), null, EnumC2685Zv.N, to, 384, 2);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 24));
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj7;
                    if (!z5) {
                        f = AT0.f(to2, -685021036, R.string.settings_voice_coming_soon, to2, false);
                    } else if (((Boolean) interfaceC1367Nd1.getValue()) == null) {
                        f = AT0.f(to2, -685017992, R.string.settings_voice_common_checking, to2, false);
                    } else if (TX2.b((Boolean) interfaceC1367Nd1.getValue(), Boolean.TRUE)) {
                        f = AT0.f(to2, -685014822, R.string.settings_voice_guardian_on_phone, to2, false);
                    } else {
                        to2.b0(239456700);
                        to2.r(false);
                        str = null;
                        boolean z6 = !z5 && TX2.b((Boolean) interfaceC1367Nd1.getValue(), Boolean.TRUE);
                        C7711u c7711u = C7711u.U;
                        C1854Rv0 d = NU2.d();
                        to2.b0(-685005616);
                        String g2 = z5 ? null : p13.g(R.string.settings_voice_coming_soon, to2);
                        to2.r(false);
                        AbstractC5106jZ2.f("Hunter STT", str, z6, c7711u, null, this.P, d, g2, !z5, null, "voice_engine.ears", to2, 3078, 6, 528);
                        to2.b0(-684999581);
                        if (z5) {
                            r1 = 0;
                        } else {
                            to2.b0(-684998062);
                            InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) obj5;
                            boolean g3 = to2.g(interfaceC0439Ef02);
                            Object Q = to2.Q();
                            if (g3 || Q == c0767Hj0) {
                                z2 = false;
                                C3985f6 c3985f6 = new C3985f6((C8758yB0) interfaceC0439Ef02, interfaceC1367Nd1, false ? 1 : 0);
                                to2.l0(c3985f6);
                                obj4 = c3985f6;
                            } else {
                                z2 = false;
                                obj4 = Q;
                            }
                            to2.r(z2);
                            BU2.a((List) obj6, (InterfaceC0439Ef0) obj4, to2, 8);
                            r1 = z2;
                        }
                        to2.r(r1);
                        if (GD1.a("actingMode")) {
                            AbstractC8216w03.a(to2, d.f(c9113zb1, 14));
                            AbstractC8824yR2.e(r1, to2);
                        }
                    }
                    str = f;
                    if (z5) {
                    }
                    C7711u c7711u2 = C7711u.U;
                    C1854Rv0 d2 = NU2.d();
                    to2.b0(-685005616);
                    String g22 = z5 ? null : p13.g(R.string.settings_voice_coming_soon, to2);
                    to2.r(false);
                    AbstractC5106jZ2.f("Hunter STT", str, z6, c7711u2, null, this.P, d2, g22, !z5, null, "voice_engine.ears", to2, 3078, 6, 528);
                    to2.b0(-684999581);
                    if (z5) {
                    }
                    to2.r(r1);
                    if (GD1.a("actingMode")) {
                    }
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                ((Number) obj3).intValue();
                to3.b0(-756081143);
                InterfaceC0091Aw0 interfaceC0091Aw0 = (InterfaceC0091Aw0) to3.l(e.a);
                if (interfaceC0091Aw0 instanceof InterfaceC0507Ew0) {
                    to3.b0(617140216);
                    to3.r(false);
                    c7121rd1 = null;
                } else {
                    to3.b0(617248189);
                    Object Q2 = to3.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = AbstractC6454oy.b(to3);
                    }
                    to3.r(false);
                    c7121rd1 = (C7121rd1) Q2;
                }
                InterfaceC0216Cb1 c = a.c(C9113zb1.b, c7121rd1, interfaceC0091Aw0, this.P, (String) obj7, (JL1) obj6, (InterfaceC0439Ef0) obj5);
                to3.r(false);
                return c;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    int i4 = 0;
                    for (Object obj8 : TK.m(new C1727Qp1(EnumC7246s80.SETTINGS, Integer.valueOf(R.string.settings_safety_flset_area_settings)), new C1727Qp1(EnumC7246s80.CHATS, Integer.valueOf(R.string.settings_safety_flset_area_chat)), new C1727Qp1(EnumC7246s80.MEMORIES, Integer.valueOf(R.string.settings_safety_flset_area_memories)))) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            TK.s();
                            throw null;
                        }
                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj8;
                        EnumC7246s80 enumC7246s80 = (EnumC7246s80) c1727Qp1.N;
                        int intValue = ((Number) c1727Qp1.O).intValue();
                        to4.b0(801707333);
                        if (i4 > 0) {
                            z3 = false;
                            AbstractC5106jZ2.g(null, to4, 0);
                        } else {
                            z3 = false;
                        }
                        to4.r(z3);
                        C2663Zp1 c2663Zp1 = (C2663Zp1) obj6;
                        C7996v80 c7996v80 = (C7996v80) obj5;
                        if (c2663Zp1.h() >= 0) {
                            c7996v80.getClass();
                            if (c7996v80.a.getBoolean(AbstractC5894mj.s("lock_", enumC7246s80.N), false)) {
                                z4 = true;
                                String g4 = p13.g(intValue, to4);
                                boolean z7 = !z5 || z4;
                                int ordinal = enumC7246s80.ordinal();
                                AbstractC5106jZ2.l(g4, z4, new C5480l4((Object) c7996v80, (Object) enumC7246s80, (Object) c2663Zp1, (InterfaceC1367Nd1) obj7, 10), p13.g(ordinal == 0 ? ordinal != 1 ? R.string.settings_safety_flset_area_memories_sub : R.string.settings_safety_flset_area_chat_sub : R.string.settings_safety_flset_area_settings_sub, to4), null, z7, "face_lock.inside", to4, 1572864, 16);
                                i4 = i5;
                            }
                        }
                        z4 = false;
                        String g42 = p13.g(intValue, to4);
                        if (z5) {
                        }
                        int ordinal2 = enumC7246s80.ordinal();
                        AbstractC5106jZ2.l(g42, z4, new C5480l4((Object) c7996v80, (Object) enumC7246s80, (Object) c2663Zp1, (InterfaceC1367Nd1) obj7, 10), p13.g(ordinal2 == 0 ? ordinal2 != 1 ? R.string.settings_safety_flset_area_memories_sub : R.string.settings_safety_flset_area_chat_sub : R.string.settings_safety_flset_area_settings_sub, to4), null, z7, "face_lock.inside", to4, 1572864, 16);
                        i4 = i5;
                    }
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(10), C7363sb1.Y, to5, 54);
                    int i6 = to5.P;
                    InterfaceC3431ct1 n = to5.n();
                    InterfaceC0216Cb1 h = CP0.h(to5, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to5.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo0);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, JO.f, b2);
                    YQ2.c(to5, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to5, i6, c6060nO);
                    }
                    YQ2.c(to5, JO.d, h);
                    to5.b0(1168949396);
                    if (z5) {
                        AbstractC7517tD1.a(d.l(c9113zb1, 18), C0651Gg0.q, 2, C0651Gg0.g, 0, to5, 390, 16);
                    }
                    to5.r(false);
                    C6655pl2 c6655pl2 = AbstractC0547Fg0.K;
                    long j = C0651Gg0.i;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b((String) obj6, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to5, 0, 1572864, 65528);
                    to5.r(true);
                    String str2 = (String) obj7;
                    if (str2 != null && (interfaceC0439Ef0 = (InterfaceC0439Ef0) obj5) != null) {
                        float f2 = 14;
                        float f3 = 8;
                        AbstractC8582xT2.f(str2, interfaceC0439Ef0, AbstractC2018Tk0.m, d.h(c9113zb1, AbstractC0443Eg0.k0, 0.0f, 2), false, false, new C9169zp1(f2, f3, f2, f3), to5, 1576320, 48);
                    }
                }
                return c0589Fq2;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    C0993Jn2 c0993Jn2 = (C0993Jn2) obj5;
                    if (z5) {
                        to6.b0(-1215459445);
                        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj7;
                        AbstractC5106jZ2.l(p13.g(R.string.settings_safety_touchguard_voice_label, to6), ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), new C0681Gn2(c0993Jn2, interfaceC1367Nd12, 0), p13.g(R.string.settings_safety_touchguard_voice_sub, to6), null, false, "touch_guard.voice", to6, 1572864, 48);
                        to6.r(false);
                        i3 = 0;
                    } else {
                        to6.b0(-1215034280);
                        AbstractC5106jZ2.a(p13.g(R.string.settings_safety_touchguard_voice_unavailable, to6), null, EnumC2685Zv.N, to6, 384, 2);
                        i3 = 0;
                        to6.r(false);
                    }
                    AbstractC5106jZ2.g(null, to6, i3);
                    String g5 = p13.g(R.string.settings_safety_touchguard_unlock_note, to6);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to6, 0, 0, 65530);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj6;
                    AbstractC5106jZ2.l(AT0.g(c9113zb1, 12, to6, R.string.settings_safety_touchguard_open_disarm_label, to6), ((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new C0681Gn2(c0993Jn2, interfaceC1367Nd13, 1), p13.g(R.string.settings_safety_touchguard_open_disarm_sub, to6), null, false, "touch_guard.open_disarm", to6, 1572864, 48);
                    if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                        AbstractC5106jZ2.a(AT0.g(c9113zb1, 10, to6, R.string.settings_safety_touchguard_open_disarm_warn, to6), null, EnumC2685Zv.P, to6, 384, 2);
                    }
                }
                return c0589Fq2;
            default:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    String g6 = p13.g(R.string.shell_lic_update_title, to7);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to7, 0, 0, 65530);
                    AbstractC8216w03.a(to7, d.f(c9113zb1, 4));
                    String h2 = p13.h(R.string.shell_lic_update_current, new Object[]{"5.2.67"}, to7);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to7, 0, 0, 65530);
                    float f4 = 14;
                    AbstractC8216w03.a(to7, d.f(c9113zb1, f4));
                    C0801Hr2 c0801Hr2 = (C0801Hr2) obj7;
                    if (c0801Hr2 != null) {
                        to7.b0(-1051748194);
                        String h3 = p13.h(R.string.shell_lic_update_new, new Object[]{c0801Hr2.b}, to7);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(h3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to7, 0, 0, 65530);
                        to7.b0(1213004717);
                        if (!AbstractC2396Xa2.p(c0801Hr2.c)) {
                            AbstractC8216w03.a(to7, d.f(c9113zb1, 8));
                            InterfaceC0216Cb1 e = FY2.e(d.h(d.d(c9113zb1, 1.0f), 0.0f, 220, 1), FY2.d(0, to7, 0, 1));
                            c1589Ph.a();
                            AbstractC2020Tk2.b(c0801Hr2.c, e, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, UO2.e(18), 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to7, 0, 6, 64504);
                        }
                        to7.r(false);
                        AbstractC8216w03.a(to7, d.f(c9113zb1, 16));
                        c1589Ph.a();
                        H2.a((C0801Hr2) obj7, C1589Ph.c().k, null, false, to7, 3072, 4);
                        to7.r(false);
                    } else {
                        to7.b0(-1050527321);
                        Boolean bool = (Boolean) obj6;
                        if (TX2.b(bool, Boolean.TRUE)) {
                            m = AT0.m(to7, 1213044207, R.string.shell_lic_update_checked_latest, to7, false);
                        } else if (TX2.b(bool, Boolean.FALSE)) {
                            m = AT0.m(to7, 1213046957, R.string.shell_lic_update_check_failed, to7, false);
                        } else {
                            if (bool != null) {
                                throw AbstractC5894mj.e(1212696311, to7, false);
                            }
                            m = AT0.m(to7, 1213049607, R.string.shell_lic_update_latest, to7, false);
                        }
                        String str3 = m;
                        c1589Ph.a();
                        AbstractC2020Tk2.b(str3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to7, 0, 0, 65530);
                        AbstractC8216w03.a(to7, d.f(c9113zb1, f4));
                        C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                        c1589Ph.a();
                        AbstractC6028nG.g((InterfaceC0439Ef0) obj5, null, !z5, null, AbstractC1429Nt.e(C1589Ph.c().l, 0L, to7, 13), null, null, null, null, AbstractC1416Np2.o(-133337127, to7, new C8135vh(z5, 5)), to7, 805306368, 490);
                        to7.r(false);
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G4(C0801Hr2 c0801Hr2, Boolean bool, C6614pb1 c6614pb1, boolean z) {
        super(3);
        this.R = c0801Hr2;
        this.S = bool;
        this.Q = c6614pb1;
        this.P = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G4(String str, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, String str2) {
        super(3);
        this.R = str;
        this.Q = interfaceC0439Ef0;
        this.P = z;
        this.S = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G4(boolean z, KU0 ku0, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(3);
        this.P = z;
        this.Q = ku0;
        this.R = interfaceC1367Nd1;
        this.S = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G4(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, C0993Jn2 c0993Jn2, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.P = z;
        this.R = interfaceC1367Nd1;
        this.Q = c0993Jn2;
        this.S = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G4(boolean z, String str, JL1 jl1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(3);
        this.P = z;
        this.R = str;
        this.S = jl1;
        this.Q = interfaceC0439Ef0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G4(boolean z, List list, C8758yB0 c8758yB0, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.P = z;
        this.S = list;
        this.Q = c8758yB0;
        this.R = interfaceC1367Nd1;
    }
}
