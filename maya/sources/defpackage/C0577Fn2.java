package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: Fn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0577Fn2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ C0993Jn2 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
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
    public final /* synthetic */ C2663Zp1 d0;
    public final /* synthetic */ C2663Zp1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;
    public final /* synthetic */ boolean g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0577Fn2(InterfaceC1367Nd1 interfaceC1367Nd1, C0993Jn2 c0993Jn2, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, C2663Zp1 c2663Zp1, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd113, boolean z) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = c0993Jn2;
        this.R = context;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = interfaceC1367Nd19;
        this.a0 = interfaceC1367Nd110;
        this.b0 = interfaceC1367Nd111;
        this.c0 = interfaceC1367Nd112;
        this.d0 = c2663Zp1;
        this.e0 = c2663Zp12;
        this.f0 = interfaceC1367Nd113;
        this.g0 = z;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String h;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    String h2 = p13.h(R.string.settings_safety_touchguard_godmode_body, new Object[]{"7"}, to);
                    C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC8216w03.a(to, d.f(c9113zb1, 12));
                    if (this.g0) {
                        to.b0(-1216766033);
                        String g = p13.g(R.string.settings_safety_touchguard_godmode_title, to);
                        String g2 = p13.g(R.string.settings_safety_touchguard_godmode_toggle_sub, to);
                        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                        AbstractC5106jZ2.l(g, ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), new C0369Dn2(this.Q, this.R, this.P, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, 2), g2, null, false, "touch_guard.god_mode", to, 1572864, 48);
                        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                            AbstractC5106jZ2.a(AT0.g(c9113zb1, 10, to, R.string.settings_safety_touchguard_godmode_override_warn, to), null, EnumC2685Zv.P, to, 384, 2);
                        }
                        to.r(false);
                    } else {
                        to.b0(-1217109513);
                        AbstractC5106jZ2.a(p13.g(R.string.settings_safety_touchguard_godmode_needs_voice, to), null, EnumC2685Zv.O, to, 384, 2);
                        to.r(false);
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5106jZ2.k(M03.z0(), p13.g(R.string.settings_safety_touchguard_title, to2), null, p13.g(R.string.settings_safety_touchguard_subtitle, to2), 0L, null, false, "touch_guard.enable", AbstractC1416Np2.o(-959077214, to2, new C0473En2(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0)), to2, 113246208, 116);
                    to2.b0(-512026517);
                    boolean booleanValue = ((Boolean) this.P.getValue()).booleanValue();
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    if (booleanValue) {
                        to2.r(false);
                        float f = 20;
                        AbstractC8216w03.a(to2, d.f(c9113zb12, f));
                        C1854Rv0 a = AZ2.a();
                        String g3 = p13.g(R.string.settings_safety_touchguard_godmode_title, to2);
                        String g4 = p13.g(R.string.settings_safety_touchguard_godmode_subtitle, to2);
                        C1589Ph.a.a();
                        AbstractC5106jZ2.k(a, g3, null, g4, C1589Ph.c().o, null, false, "touch_guard.god_mode", AbstractC1416Np2.o(1034371673, to2, new C0577Fn2(this.g0, this.T, this.Q, this.R, this.P, this.S, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0)), to2, 113246208, 100);
                        AbstractC8216w03.a(to2, d.f(c9113zb12, f));
                        C1854Rv0 a2 = RY2.a();
                        String g5 = p13.g(R.string.settings_safety_touchguard_off_title, to2);
                        String g6 = p13.g(R.string.settings_safety_touchguard_off_subtitle, to2);
                        InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
                        boolean z = this.g0;
                        InterfaceC1367Nd1 interfaceC1367Nd13 = this.U;
                        C0993Jn2 c0993Jn2 = this.Q;
                        AbstractC5106jZ2.k(a2, g5, null, g6, 0L, null, false, "touch_guard.off", AbstractC1416Np2.o(1982861402, to2, new G4(z, interfaceC1367Nd13, c0993Jn2, interfaceC1367Nd12)), to2, 113246208, 116);
                        AbstractC8216w03.a(to2, d.f(c9113zb12, f));
                        AbstractC5106jZ2.k(M03.D(), p13.g(R.string.settings_safety_touchguard_touch_title, to2), null, p13.g(R.string.settings_safety_touchguard_touch_subtitle, to2), 0L, null, false, "touch_guard.on_touch", AbstractC1416Np2.o(-1363616165, to2, new C7217s1(this.e0, this.Q, this.d0, this.W, this.Z, this.a0, this.Y)), to2, 113246208, 116);
                        AbstractC8216w03.a(to2, d.f(c9113zb12, f));
                        AbstractC5106jZ2.k(AbstractC7835uU1.c(), p13.g(R.string.settings_safety_touchguard_detect_title, to2), null, p13.g(R.string.settings_safety_touchguard_detect_subtitle, to2), 0L, null, false, "touch_guard.detect", AbstractC1416Np2.o(-415126436, to2, new C8225w3(this.c0, c0993Jn2, this.b0, this.X, 21)), to2, 113246208, 116);
                        AbstractC8216w03.a(to2, d.f(c9113zb12, f));
                        C1854Rv0 P = M03.P();
                        String g7 = p13.g(R.string.settings_safety_touchguard_log_title, to2);
                        InterfaceC1367Nd1 interfaceC1367Nd14 = this.f0;
                        if (((List) interfaceC1367Nd14.getValue()).isEmpty()) {
                            h = AT0.f(to2, 1317873010, R.string.settings_safety_touchguard_log_empty_subtitle, to2, false);
                        } else {
                            to2.b0(1317980704);
                            h = p13.h(R.string.settings_safety_touchguard_log_count, new Object[]{String.valueOf(((List) interfaceC1367Nd14.getValue()).size())}, to2);
                            to2.r(false);
                        }
                        AbstractC5106jZ2.k(P, g7, null, h, 0L, null, false, "touch_guard.log", AbstractC1416Np2.o(533363293, to2, new C8131vg((Object) interfaceC1367Nd14, (Object) this.R, (Object) c0993Jn2, 24, false)), to2, 113246208, 116);
                        AbstractC8216w03.a(to2, d.f(c9113zb12, 24));
                    } else {
                        AbstractC8216w03.a(to2, d.f(c9113zb12, 24));
                        to2.r(false);
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0577Fn2(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, C0993Jn2 c0993Jn2, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, C2663Zp1 c2663Zp1, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd113) {
        super(3);
        this.g0 = z;
        this.P = interfaceC1367Nd1;
        this.Q = c0993Jn2;
        this.R = context;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = interfaceC1367Nd19;
        this.a0 = interfaceC1367Nd110;
        this.b0 = interfaceC1367Nd111;
        this.c0 = interfaceC1367Nd112;
        this.d0 = c2663Zp1;
        this.e0 = c2663Zp12;
        this.f0 = interfaceC1367Nd113;
    }
}
