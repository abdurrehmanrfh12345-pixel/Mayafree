package defpackage;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class Z3 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ IW1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;
    public final /* synthetic */ InterfaceC1367Nd1 g0;
    public final /* synthetic */ InterfaceC1367Nd1 h0;
    public final /* synthetic */ InterfaceC1367Nd1 i0;
    public final /* synthetic */ InterfaceC1367Nd1 j0;
    public final /* synthetic */ InterfaceC1367Nd1 k0;
    public final /* synthetic */ InterfaceC1367Nd1 l0;
    public final /* synthetic */ InterfaceC1367Nd1 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z3(boolean z, boolean z2, boolean z3, boolean z4, Context context, boolean z5, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, InterfaceC1367Nd1 interfaceC1367Nd113, InterfaceC1367Nd1 interfaceC1367Nd114, InterfaceC1367Nd1 interfaceC1367Nd115, InterfaceC1367Nd1 interfaceC1367Nd116, InterfaceC1367Nd1 interfaceC1367Nd117) {
        super(3);
        this.O = z;
        this.P = z2;
        this.Q = z3;
        this.R = z4;
        this.S = context;
        this.T = z5;
        this.U = as;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = iw1;
        this.Y = interfaceC1367Nd13;
        this.Z = interfaceC1367Nd14;
        this.a0 = interfaceC1367Nd15;
        this.b0 = interfaceC1367Nd16;
        this.c0 = interfaceC1367Nd17;
        this.d0 = interfaceC1367Nd18;
        this.e0 = interfaceC1367Nd19;
        this.f0 = interfaceC1367Nd110;
        this.g0 = interfaceC1367Nd111;
        this.h0 = interfaceC1367Nd112;
        this.i0 = interfaceC1367Nd113;
        this.j0 = interfaceC1367Nd114;
        this.k0 = interfaceC1367Nd115;
        this.l0 = interfaceC1367Nd116;
        this.m0 = interfaceC1367Nd117;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x014e, code lost:
    
        if (r2 == defpackage.OO.a) goto L145;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0566  */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [int, boolean] */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Object obj5;
        Context context;
        ?? r15;
        EnumC8263wC1 enumC8263wC1;
        boolean z;
        Context context2;
        boolean z2;
        IW1 iw1;
        AS as;
        InterfaceC0216Cb1 interfaceC0216Cb1;
        TO to;
        Context context3;
        TO to2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        boolean z3;
        boolean z4;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        boolean z5;
        C7797uL c7797uL = (C7797uL) obj;
        TO to3 = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to3.g(c7797uL) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to3.F()) {
            to3.V();
        } else {
            String g = p13.g(R.string.settings_core_adv_orb_label, to3);
            String g2 = p13.g(R.string.settings_core_adv_orb_note, to3);
            boolean z6 = this.O;
            InterfaceC7329sT interfaceC7329sT = this.U;
            AS as2 = (AS) interfaceC7329sT;
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.V;
            InterfaceC1367Nd1 interfaceC1367Nd14 = this.W;
            IW1 iw12 = this.X;
            AbstractC5106jZ2.f(g, g2, !z6, new P3(as2, interfaceC1367Nd13, interfaceC1367Nd14, iw12, 0), null, false, null, null, false, null, "appearance.look", to3, 0, 6, 1008);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 8;
            AbstractC8216w03.a(to3, d.f(c9113zb1, f));
            String m = this.P ? AT0.m(to3, 2137193149, R.string.settings_core_adv_3d_label, to3, false) : AT0.m(to3, 2137195620, R.string.settings_core_adv_3d_label_locked, to3, false);
            boolean z7 = this.Q;
            AbstractC5106jZ2.f(m, z7 ? AT0.m(to3, 2137200417, R.string.settings_core_adv_3d_note_full, to3, false) : this.R ? AT0.m(to3, 2137215137, R.string.settings_core_adv_3d_note_free, to3, false) : AT0.m(to3, 2137218595, R.string.settings_core_adv_3d_note_locked, to3, false), this.O, new S3(this.P, this.Q, (AS) interfaceC7329sT, this.S, c7797uL, this.Y, this.V, this.W, this.X, this.Z), null, false, null, null, false, null, "appearance.character", to3, 0, 6, 1008);
            boolean booleanValue = ((Boolean) interfaceC1367Nd14.getValue()).booleanValue();
            to3.b0(2137331916);
            boolean h = to3.h(booleanValue) | to3.h(z6);
            Object Q = to3.Q();
            EnumC0366Dn enumC0366Dn = EnumC0366Dn.Q;
            Context context4 = this.S;
            if (!h) {
                obj5 = Q;
            }
            try {
                obj4 = AbstractC0470En.c(context4);
            } catch (Throwable th) {
                obj4 = new RK1(th);
            }
            boolean z8 = obj4 instanceof RK1;
            Object obj6 = obj4;
            if (z8) {
                obj6 = enumC0366Dn;
            }
            EnumC0366Dn enumC0366Dn2 = (EnumC0366Dn) obj6;
            to3.l0(enumC0366Dn2);
            obj5 = enumC0366Dn2;
            EnumC0366Dn enumC0366Dn3 = (EnumC0366Dn) obj5;
            to3.r(false);
            to3.b0(2137340374);
            if (z6 && ((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                EnumC0366Dn enumC0366Dn4 = EnumC0366Dn.P;
                if (enumC0366Dn3 == enumC0366Dn4 || enumC0366Dn3 == enumC0366Dn) {
                    AbstractC8216w03.a(to3, d.f(c9113zb1, f));
                    String m2 = enumC0366Dn3 == enumC0366Dn4 ? AT0.m(to3, 2137352259, R.string.settings_core_adv_bgstart_denied, to3, false) : AT0.m(to3, 2137354916, R.string.settings_core_adv_bgstart_unknown, to3, false);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(m2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to3, 0, 0, 65530);
                    context = context4;
                    OV0.c(AT0.g(c9113zb1, 6, to3, R.string.settings_core_adv_open_other_permissions, to3), new E0(context4, 6), null, null, true, 0L, to3, 24576, 44);
                    r15 = 0;
                } else {
                    r15 = 0;
                    context = context4;
                }
            } else {
                context = context4;
                r15 = 0;
            }
            to3.r(r15);
            AbstractC5106jZ2.g(null, to3, r15);
            to3.b0(2137375458);
            EnumC8263wC1 enumC8263wC12 = EnumC8263wC1.P;
            if (!z6 && !z7) {
                AbstractC4817iP2.a(enumC8263wC12, p13.g(R.string.settings_core_adv_change_look_locked, to3), null, to3, 6);
            }
            to3.r(r15);
            to3.b0(2137385397);
            boolean z9 = true;
            if (z6 || !z7) {
                enumC8263wC1 = enumC8263wC12;
                z = z6;
                context2 = context;
                z2 = r15;
                iw1 = iw12;
                as = as2;
                interfaceC0216Cb1 = null;
                to = to3;
            } else {
                InterfaceC1367Nd1 interfaceC1367Nd15 = this.a0;
                EnumC0576Fn1 enumC0576Fn1 = (EnumC0576Fn1) interfaceC1367Nd15.getValue();
                InterfaceC1367Nd1 interfaceC1367Nd16 = this.b0;
                EnumC1719Qn1 enumC1719Qn1 = (EnumC1719Qn1) interfaceC1367Nd16.getValue();
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                long j = C1589Ph.c().k;
                c1589Ph.a();
                long j2 = C1589Ph.c().l;
                InterfaceC1367Nd1 interfaceC1367Nd17 = this.c0;
                as = as2;
                context2 = context;
                iw1 = iw12;
                enumC8263wC1 = enumC8263wC12;
                z = z6;
                interfaceC0216Cb1 = null;
                AbstractC1303Mn1.e(enumC0576Fn1, enumC1719Qn1, j, j2, (C0795Hq0) interfaceC1367Nd17.getValue(), new F3(4, as, interfaceC1367Nd15, iw1), to3, 0);
                to = to3;
                AbstractC5106jZ2.g(null, to, 0);
                to.b0(2137401419);
                if (((EnumC0576Fn1) interfaceC1367Nd15.getValue()) == EnumC0576Fn1.HUD_RED) {
                    AbstractC1303Mn1.b((C0795Hq0) interfaceC1367Nd17.getValue(), !((EnumC1719Qn1) interfaceC1367Nd16.getValue()).a(), new F3(5, as, interfaceC1367Nd17, iw1), new F3(6, as, interfaceC1367Nd17, iw1), new F3(7, as, interfaceC1367Nd17, iw1), new F3(8, as, interfaceC1367Nd17, iw1), to, 0);
                    z2 = false;
                    AbstractC5106jZ2.g(null, to, 0);
                } else {
                    z2 = false;
                }
                to.r(z2);
                AbstractC1303Mn1.f((EnumC1719Qn1) interfaceC1367Nd16.getValue(), new F3(9, as, interfaceC1367Nd16, iw1), to, z2 ? 1 : 0);
                AbstractC5106jZ2.g(null, to, z2 ? 1 : 0);
                InterfaceC1367Nd1 interfaceC1367Nd18 = this.d0;
                AbstractC1303Mn1.d(((Number) interfaceC1367Nd18.getValue()).intValue(), new F3(0, as, interfaceC1367Nd18, iw1), to, z2 ? 1 : 0);
            }
            to.r(z2);
            to.b0(2137456898);
            InterfaceC1367Nd1 interfaceC1367Nd19 = this.e0;
            if (z || !((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                context3 = context2;
            } else {
                AbstractC5106jZ2.g(interfaceC0216Cb1, to, z2 ? 1 : 0);
                context3 = context2;
                AbstractC7074rR2.r(((Boolean) interfaceC1367Nd19.getValue()).booleanValue(), new H3(0, as, interfaceC1367Nd19, context3), false, false, to, 0, 12);
                z2 = false;
            }
            to.r(z2);
            to.b0(2137493633);
            InterfaceC1367Nd1 interfaceC1367Nd110 = this.f0;
            if (((Boolean) interfaceC1367Nd110.getValue()).booleanValue()) {
                to2 = to;
                AbstractC5106jZ2.l(p13.g(R.string.settings_core_adv_light_mode_label, to), true, new I3(0, interfaceC1367Nd110, context3), p13.g(R.string.settings_core_adv_light_mode_sub, to), null, false, "", to, 1572912, 48);
            } else {
                to2 = to;
            }
            to2.r(false);
            to2.b0(2137520310);
            InterfaceC1367Nd1 interfaceC1367Nd111 = this.g0;
            if (((Boolean) interfaceC1367Nd111.getValue()).booleanValue()) {
                AbstractC5106jZ2.l(p13.g(R.string.settings_core_adv_wake_off_label, to2), true, new I3(1, interfaceC1367Nd111, context3), p13.g(R.string.settings_core_adv_wake_off_sub, to2), null, false, "", to2, 1572912, 48);
            }
            to2.r(false);
            to2.b0(2137550593);
            if (z) {
                to2.b0(2137549943);
                InterfaceC1367Nd1 interfaceC1367Nd112 = this.Z;
                if (((C1825Ro) interfaceC1367Nd112.getValue()).a) {
                    interfaceC1367Nd1 = interfaceC1367Nd112;
                    AbstractC5106jZ2.l(p13.g(R.string.settings_core_adv_saver_show_label, to2), ((C1825Ro) interfaceC1367Nd112.getValue()).e, new I3(2, interfaceC1367Nd112, context3), ((C1825Ro) interfaceC1367Nd112.getValue()).e ? AT0.m(to2, 2137556712, R.string.settings_core_adv_saver_show_sub_kept, to2, false) : AT0.m(to2, 2137560551, R.string.settings_core_adv_saver_show_sub_off, to2, false), null, false, "", to2, 1572864, 48);
                    z3 = false;
                    AbstractC5106jZ2.g(null, to2, 0);
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd112;
                    z3 = false;
                }
                to2.r(z3);
                InterfaceC1367Nd1 interfaceC1367Nd113 = this.h0;
                AbstractC7074rR2.p((String) interfaceC1367Nd113.getValue(), (String) this.i0.getValue(), ((Boolean) this.j0.getValue()).booleanValue() && z7, !z7, new F3(1, as, interfaceC1367Nd113, iw1), to2, 0);
                to2.b0(2137638561);
                InterfaceC1367Nd1 interfaceC1367Nd114 = this.k0;
                boolean z10 = this.T;
                if (z7) {
                    AbstractC5106jZ2.g(null, to2, 0);
                    boolean canDrawOverlays = Settings.canDrawOverlays(context3);
                    if (!((Boolean) interfaceC1367Nd14.getValue()).booleanValue() || (z10 && !((Boolean) interfaceC1367Nd114.getValue()).booleanValue())) {
                        z9 = false;
                    }
                    String g3 = p13.g(R.string.settings_core_adv_overlay_label, to2);
                    to2.b0(2137649073);
                    String str = "";
                    String j3 = z10 ? AbstractC5894mj.j(p13.g(R.string.settings_core_adv_overlay_lowram, to2), " ") : "";
                    to2.r(false);
                    String g4 = p13.g(R.string.settings_core_adv_overlay_body, to2);
                    to2.b0(2137657236);
                    if (z9 && !canDrawOverlays) {
                        str = AbstractC5894mj.s("\n", p13.g(R.string.settings_core_adv_overlay_needs_perm, to2));
                    }
                    to2.r(false);
                    z4 = z10;
                    interfaceC1367Nd12 = interfaceC1367Nd114;
                    AbstractC5106jZ2.l(g3, z9, new L3(this.T, (AS) interfaceC7329sT, this.S, c7797uL, this.W, this.k0, this.X), j3 + g4 + str, null, false, "appearance.overlay", to2, 1572864, 48);
                    if (z9) {
                        InterfaceC1367Nd1 interfaceC1367Nd115 = this.l0;
                        int intValue2 = ((Number) interfaceC1367Nd115.getValue()).intValue();
                        F3 f3 = new F3(2, as, interfaceC1367Nd115, iw1);
                        z5 = false;
                        AbstractC1303Mn1.a(intValue2, f3, to2, 0);
                        to2.r(z5);
                        to2.b0(2137711810);
                        if (z4) {
                            AbstractC5106jZ2.g(null, to2, z5 ? 1 : 0);
                            String g5 = p13.g(R.string.settings_core_adv_lowram_label, to2);
                            String g6 = p13.g(R.string.settings_core_adv_lowram_sub, to2);
                            InterfaceC1367Nd1 interfaceC1367Nd116 = this.m0;
                            AbstractC5106jZ2.l(g5, ((Boolean) interfaceC1367Nd116.getValue()).booleanValue(), new F3(3, as, interfaceC1367Nd116, iw1), g6, null, false, "", to2, 1572864, 48);
                            z5 = false;
                        }
                        to2.r(z5);
                        if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue() && ((z4 && !((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) || (((C1825Ro) interfaceC1367Nd1.getValue()).a && !((C1825Ro) interfaceC1367Nd1.getValue()).e))) {
                            AbstractC5106jZ2.g(null, to2, 0);
                            AbstractC7074rR2.r(((Boolean) interfaceC1367Nd19.getValue()).booleanValue(), new H3(1, as, interfaceC1367Nd19, context3), true, false, to2, 384, 8);
                        }
                    }
                } else {
                    z4 = z10;
                    interfaceC1367Nd12 = interfaceC1367Nd114;
                }
                z5 = false;
                to2.r(z5);
                to2.b0(2137711810);
                if (z4) {
                }
                to2.r(z5);
                if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                    AbstractC5106jZ2.g(null, to2, 0);
                    AbstractC7074rR2.r(((Boolean) interfaceC1367Nd19.getValue()).booleanValue(), new H3(1, as, interfaceC1367Nd19, context3), true, false, to2, 384, 8);
                }
            }
            to2.r(false);
            if (!z && !z7 && !((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                AbstractC4817iP2.a(enumC8263wC1, p13.g(R.string.settings_core_adv_3d_locked_note, to2), null, to2, 6);
            }
        }
        return C0589Fq2.a;
    }
}
