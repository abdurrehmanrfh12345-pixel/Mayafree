package defpackage;

import android.os.Build;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: y3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8725y3 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8725y3(InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(3);
        this.O = i;
        this.P = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.j(AbstractC7352sY2.a(), p13.g(R.string.settings_core_advanced_events_title, to), this.P, null, p13.g(R.string.settings_core_advanced_events_sub, to), null, 0L, false, "page.events", to, 113246208, 104);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(R.string.settings_safety_applock_intro, to2);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to2, 0, 0, 65530);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f = 10;
                    String g2 = AT0.g(c9113zb1, f, to2, R.string.settings_safety_applock_covers, to2);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                    AbstractC5106jZ2.a(AT0.g(c9113zb1, f, to2, R.string.settings_safety_applock_voice_not_yet, to2), null, EnumC2685Zv.O, to2, 384, 2);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, 14));
                    AbstractC6028nG.c(this.P, d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC8301wM.b, to2, 805306416, 508);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_safety_applock_title, to3), null, p13.g(R.string.settings_safety_applock_hub_sub, to3), 0L, null, false, "page.app_lock", AbstractC1416Np2.o(-2111188671, to3, new C8725y3(this.P, 1)), to3, 113246208, 116);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    String g3 = p13.g(R.string.settings_safety_applock_done_protected, to4);
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to4, 0, 0, 65530);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    float f2 = 10;
                    String g4 = AT0.g(c9113zb12, f2, to4, R.string.settings_safety_applock_done_not, to4);
                    C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to4, 0, 0, 65530);
                    AbstractC5106jZ2.a(AT0.g(c9113zb12, f2, to4, R.string.settings_safety_applock_voice_not_yet, to4), null, EnumC2685Zv.O, to4, 384, 2);
                    to4.b0(-280376806);
                    if (Build.VERSION.SDK_INT < 33) {
                        AbstractC5106jZ2.a(AT0.g(c9113zb12, f2, to4, R.string.settings_safety_applock_old_android_shots, to4), null, EnumC2685Zv.N, to4, 384, 2);
                    }
                    to4.r(false);
                    AbstractC8216w03.a(to4, d.f(c9113zb12, 14));
                    AbstractC6028nG.c(this.P, d.d(c9113zb12, 1.0f), false, null, null, null, null, null, null, AbstractC8301wM.c, to4, 805306416, 508);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC8216w03.a(to5, d.f(C9113zb1.b, 8));
                    AbstractC5106jZ2.k(M03.q(), p13.g(R.string.settings_safety_applock_done_title, to5), null, null, 0L, null, false, "", AbstractC1416Np2.o(-1915361640, to5, new C8725y3(this.P, 3)), to5, 113246208, 124);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    String g5 = p13.g(R.string.settings_safety_applock_intro, to6);
                    C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to6, 0, 0, 65530);
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    AbstractC5106jZ2.a(AT0.g(c9113zb13, 10, to6, R.string.settings_safety_applock_paid_only, to6), null, EnumC2685Zv.O, to6, 384, 2);
                    AbstractC8216w03.a(to6, d.f(c9113zb13, 12));
                    AbstractC6028nG.c(this.P, d.d(c9113zb13, 1.0f), false, null, null, null, null, null, null, AbstractC8301wM.a, to6, 805306416, 508);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_safety_applock_title, to7), null, p13.g(R.string.settings_safety_applock_hub_sub, to7), 0L, null, false, "page.app_lock", AbstractC1416Np2.o(1318474220, to7, new C8725y3((KU0) this.P, 5)), to7, 113246208, 116);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    C6035nH2.a((GU0) this.P, null, to8, 0);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC5833mT2.h(p13.g(R.string.toolsui_ludo_no_game, to9), null, false, true, AbstractC0547Fg0.a0, null, to9, 27648, 38);
                    AbstractC5833mT2.q(p13.g(R.string.toolsui_ludo_new_game, to9), this.P, null, null, false, to9, 0, 28);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    String g6 = p13.g(R.string.settings_safety_messages_paid_note, to10);
                    C6655pl2 I6 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I6, to10, 0, 0, 65530);
                    C9113zb1 c9113zb14 = C9113zb1.b;
                    OV0.c(AT0.g(c9113zb14, X51.c, to10, R.string.settings_safety_messages_see_plans, to10), this.P, d.d(c9113zb14, 1.0f), null, false, 0L, to10, 384, 56);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC5106jZ2.j(M03.f0(), p13.g(R.string.settings_core_hub_personal_title, to11), this.P, null, p13.g(R.string.settings_core_hub_personal_sub, to11), null, 0L, false, "page.personal", to11, 113246208, 104);
                }
                return C0589Fq2.a;
            case 11:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC5106jZ2.j(TZ2.b(), p13.g(R.string.settings_safety_applock_title, to12), this.P, null, p13.g(R.string.settings_safety_applock_hub_sub, to12), null, 0L, false, "page.app_lock", to12, 113246208, 104);
                }
                return C0589Fq2.a;
            case 12:
                TO to13 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC5106jZ2.j(M03.m(), p13.g(R.string.settings_core_hub_backup_title, to13), this.P, null, p13.g(R.string.settings_core_hub_backup_sub, to13), null, 0L, false, "page.backup", to13, 113246208, 104);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to14 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to14.F()) {
                    to14.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb15 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to14, 48);
                    int i = to14.P;
                    InterfaceC3431ct1 n = to14.n();
                    InterfaceC0216Cb1 h = CP0.h(to14, c9113zb15);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to14.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to14.f0();
                    if (to14.O) {
                        to14.m(c0995Jo0);
                    } else {
                        to14.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to14, c6060nO, b);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to14, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to14.O || !TX2.b(to14.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to14, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to14, c6060nO4, h);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i2 = to14.P;
                    InterfaceC3431ct1 n2 = to14.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to14, layoutWeightElement);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to14.f0();
                    if (to14.O) {
                        to14.m(c0995Jo0);
                    } else {
                        to14.o0();
                    }
                    YQ2.c(to14, c6060nO, e);
                    YQ2.c(to14, c6060nO2, n2);
                    if (to14.O || !TX2.b(to14.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to14, i2, c6060nO3);
                    }
                    YQ2.c(to14, c6060nO4, h2);
                    AbstractC2842aX1.f(0, to14, p13.g(R.string.settings_core_search_recent, to14));
                    to14.r(true);
                    RX2.c(this.P, null, false, null, null, null, null, null, null, RN.g, to14, 805306368, 510);
                    to14.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to15 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to15.F()) {
                    to15.V();
                } else {
                    String g7 = p13.g(R.string.settings_core_maya_secret_body, to15);
                    C6655pl2 I7 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I7, to15, 0, 0, 65530);
                    C9113zb1 c9113zb16 = C9113zb1.b;
                    AbstractC8216w03.a(to15, d.f(c9113zb16, 10));
                    AbstractC6028nG.g(this.P, d.d(c9113zb16, 1.0f), false, null, null, null, null, null, null, TN.i, to15, 805306416, 508);
                }
                return C0589Fq2.a;
        }
    }
}
