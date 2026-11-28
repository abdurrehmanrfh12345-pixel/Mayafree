package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: mh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5886mh extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ Object P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC7329sT X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5886mh(C2313Wg c2313Wg, InterfaceC0439Ef0 interfaceC0439Ef0, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, Context context, Context context2, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, C2663Zp1 c2663Zp12, C6315oP0 c6315oP0, InterfaceC0439Ef0 interfaceC0439Ef02) {
        super(3);
        this.a0 = c2313Wg;
        this.P = interfaceC0439Ef0;
        this.b0 = c2663Zp1;
        this.Q = interfaceC1367Nd1;
        this.X = as;
        this.Y = context;
        this.d0 = context2;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.c0 = c2663Zp12;
        this.e0 = c6315oP0;
        this.Z = interfaceC0439Ef02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v23 */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        float f;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        ?? r2;
        Object obj4;
        ?? r3;
        String f2;
        String str;
        String str2;
        String str3;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.b0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj5 = this.e0;
        InterfaceC7329sT interfaceC7329sT = this.X;
        Context context = this.Y;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd15 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd16 = this.U;
        InterfaceC1367Nd1 interfaceC1367Nd17 = this.T;
        C9113zb1 c9113zb1 = C9113zb1.b;
        Object obj6 = this.d0;
        Object obj7 = this.Z;
        Object obj8 = this.P;
        Object obj9 = this.a0;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C2663Zp1 c2663Zp1 = (C2663Zp1) interfaceC1367Nd13;
                    String h = p13.h(R.string.settings_safety_applock_step, new Object[]{String.valueOf(c2663Zp1.h()), "3"}, to);
                    C6655pl2 B = C1779Rc1.B();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
                    float f3 = 10;
                    AbstractC8216w03.a(to, d.f(c9113zb1, f3));
                    int h2 = c2663Zp1.h();
                    C0767Hj0 c0767Hj0 = OO.a;
                    InterfaceC1367Nd1 interfaceC1367Nd18 = this.Q;
                    if (h2 != 1) {
                        C2663Zp1 c2663Zp12 = (C2663Zp1) this.c0;
                        if (h2 != 2) {
                            to.b0(99286175);
                            String g = p13.g(R.string.settings_safety_applock_relock_title, to);
                            C6655pl2 E = C1779Rc1.E();
                            c1589Ph.a();
                            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E, to, 0, 0, 65530);
                            AbstractC8216w03.a(to, d.f(c9113zb1, f3));
                            C2313Wg c2313Wg = (C2313Wg) obj9;
                            EnumC7496t80 a = c2313Wg.a();
                            if (c2663Zp12.h() < 0) {
                                a = null;
                            }
                            if (a == null) {
                                a = c2313Wg.a();
                            }
                            JT2.d(a, new C5636lh(c2313Wg, c2663Zp12, 0), to, 0);
                            float f4 = 18;
                            String g2 = AT0.g(c9113zb1, f4, to, R.string.settings_safety_applock_vmode_title, to);
                            C6655pl2 E2 = C1779Rc1.E();
                            c1589Ph.a();
                            AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E2, to, 0, 0, 65530);
                            String g3 = AT0.g(c9113zb1, 4, to, R.string.settings_safety_applock_vmode_sub, to);
                            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                            c1589Ph.a();
                            AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                            AbstractC8216w03.a(to, d.f(c9113zb1, f3));
                            EnumC6882qg b = c2663Zp12.h() >= 0 ? c2313Wg.b() : null;
                            if (b == null) {
                                b = c2313Wg.b();
                            }
                            JT2.h(b, new C5636lh(c2313Wg, c2663Zp12, 1), to, 0);
                            AbstractC8216w03.a(to, d.f(c9113zb1, f4));
                            AbstractC6028nG.c(new D1(7, c2313Wg, (InterfaceC0439Ef0) obj7), d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC8301wM.j, to, 805306416, 508);
                            to.r(false);
                            f = f3;
                        } else {
                            to.b0(98225014);
                            String g4 = p13.g(R.string.settings_safety_applock_step2_title, to);
                            C6655pl2 E3 = C1779Rc1.E();
                            c1589Ph.a();
                            AbstractC2020Tk2.b(g4, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E3, to, 0, 0, 65530);
                            String g5 = AT0.g(c9113zb1, 4, to, R.string.settings_safety_applock_step2_sub, to);
                            f = f3;
                            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                            c1589Ph.a();
                            AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                            AbstractC8216w03.a(to, d.f(c9113zb1, 14));
                            EnumC4110fb0 enumC4110fb0 = (EnumC4110fb0) this.S.getValue();
                            EnumC2943aw2 enumC2943aw2 = (EnumC2943aw2) interfaceC1367Nd17.getValue();
                            boolean booleanValue = ((Boolean) interfaceC1367Nd16.getValue()).booleanValue();
                            boolean booleanValue2 = ((Boolean) interfaceC1367Nd15.getValue()).booleanValue();
                            boolean booleanValue3 = ((Boolean) interfaceC1367Nd14.getValue()).booleanValue();
                            int h3 = c2663Zp12.h();
                            to.b0(-828097394);
                            Object Q = to.Q();
                            if (Q == c0767Hj0) {
                                r2 = 0;
                                C4635hh c4635hh = new C4635hh(false ? 1 : 0, c2663Zp12);
                                to.l0(c4635hh);
                                obj4 = c4635hh;
                            } else {
                                r2 = 0;
                                obj4 = Q;
                            }
                            to.r(r2);
                            JT2.i(enumC4110fb0, enumC2943aw2, booleanValue, booleanValue2, booleanValue3, h3, (InterfaceC0439Ef0) obj4, new C4885ih((C6315oP0) obj5, r2), new C5386kh(context, interfaceC1367Nd14, c2663Zp12, r2), to, 1572864);
                            AbstractC8216w03.a(to, d.f(c9113zb1, 16));
                            to.b0(-828087504);
                            Object Q2 = to.Q();
                            Object obj10 = Q2;
                            if (Q2 == c0767Hj0) {
                                C4635hh c4635hh2 = new C4635hh(1, c2663Zp1);
                                to.l0(c4635hh2);
                                obj10 = c4635hh2;
                            }
                            to.r(false);
                            AbstractC6028nG.c((InterfaceC0439Ef0) obj10, d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC8301wM.i, to, 805306422, 508);
                            to.r(false);
                        }
                        interfaceC1367Nd1 = interfaceC1367Nd18;
                    } else {
                        f = f3;
                        to.b0(-828148114);
                        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
                        int i = to.P;
                        InterfaceC3431ct1 n = to.n();
                        InterfaceC0216Cb1 h4 = CP0.h(to, d);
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
                        YQ2.c(to, JO.f, a2);
                        YQ2.c(to, JO.e, n);
                        C6060nO c6060nO = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                            AbstractC4244g8.n(i, to, i, c6060nO);
                        }
                        YQ2.c(to, JO.d, h4);
                        String g6 = p13.g(R.string.settings_safety_applock_step1_title, to);
                        C6655pl2 E4 = C1779Rc1.E();
                        c1589Ph.a();
                        AbstractC2020Tk2.b(g6, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, E4, to, 0, 0, 65018);
                        String g7 = AT0.g(c9113zb1, 4, to, R.string.settings_safety_applock_step1_sub, to);
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(g7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65018);
                        interfaceC1367Nd1 = interfaceC1367Nd18;
                        AbstractC3940ev1.b(((Boolean) AbstractC4244g8.r(c9113zb1, 16, to, interfaceC1367Nd1)).booleanValue(), new C2089Uc((AS) interfaceC7329sT, interfaceC1367Nd1, this.Y, (Context) obj6, this.R, (C2663Zp1) interfaceC1367Nd13, 1), false, to, 0);
                        to.r(true);
                        to.r(false);
                    }
                    String str4 = (String) this.R.getValue();
                    to.b0(-828031758);
                    if (str4 != null) {
                        AbstractC8216w03.a(to, d.f(c9113zb1, f));
                        AbstractC5106jZ2.a(str4, null, EnumC2685Zv.P, to, 384, 2);
                    }
                    to.r(false);
                    boolean z = !((Boolean) AbstractC4244g8.r(c9113zb1, 12, to, interfaceC1367Nd1)).booleanValue();
                    InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
                    to.b0(-828026859);
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj8;
                    boolean g8 = to.g(interfaceC0439Ef0);
                    Object Q3 = to.Q();
                    Object obj11 = Q3;
                    if (g8 || Q3 == c0767Hj0) {
                        C4224g3 c4224g3 = new C4224g3(interfaceC0439Ef0, c2663Zp1, interfaceC1367Nd1, 2);
                        to.l0(c4224g3);
                        obj11 = c4224g3;
                    }
                    to.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) obj11, d2, z, null, null, null, null, null, null, AbstractC1416Np2.o(1406283920, to, new C4384gh(0, c2663Zp1)), to, 805306416, 504);
                }
                return c0589Fq2;
            case 1:
                C7797uL c7797uL = (C7797uL) obj;
                TO to2 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to2.g(c7797uL) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to2.F()) {
                    to2.V();
                } else if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                    to2.b0(-1309424553);
                    InterfaceC1367Nd1 interfaceC1367Nd19 = this.R;
                    boolean booleanValue4 = ((Boolean) interfaceC1367Nd19.getValue()).booleanValue();
                    InterfaceC1367Nd1 interfaceC1367Nd110 = this.S;
                    if (booleanValue4 || ((Boolean) interfaceC1367Nd110.getValue()).booleanValue()) {
                        String f5 = ((Boolean) interfaceC1367Nd19.getValue()).booleanValue() ? AT0.f(to2, -1309422432, R.string.shell_setup_done_saved_title, to2, false) : AT0.f(to2, -1309420032, R.string.shell_setup_done_works_title, to2, false);
                        if (((Boolean) interfaceC1367Nd110.getValue()).booleanValue() && !((Boolean) interfaceC1367Nd19.getValue()).booleanValue()) {
                            f2 = AT0.f(to2, -1309415905, R.string.shell_setup_done_works_body, to2, false);
                            r3 = 0;
                        } else if (((Boolean) interfaceC1367Nd17.getValue()).booleanValue()) {
                            r3 = 0;
                            f2 = AT0.f(to2, -1309413025, R.string.shell_setup_done_ready_body, to2, false);
                        } else {
                            r3 = 0;
                            f2 = AT0.f(to2, -1309410429, R.string.shell_setup_done_unchecked_body, to2, false);
                        }
                        AbstractC6603pY2.d(f5, f2, (C9084zU0) ((InterfaceC0439Ef0) obj8), to2, r3);
                        to2.r(r3);
                    } else {
                        to2.r(false);
                        EnumC4759iB0 enumC4759iB0 = (EnumC4759iB0) interfaceC1367Nd16.getValue();
                        int i2 = enumC4759iB0 == null ? -1 : AbstractC6009nB0.a[enumC4759iB0.ordinal()];
                        if (i2 == -1) {
                            str = "Change your Gemini key";
                        } else if (i2 == 1) {
                            str = "Maya needs a free Gemini key";
                        } else if (i2 == 2) {
                            str = "No key is saved for this phone";
                        } else if (i2 == 3) {
                            str = "Google did not accept your key";
                        } else {
                            if (i2 != 4) {
                                throw new RuntimeException();
                            }
                            str = "Google has blocked this key";
                        }
                        String str5 = str;
                        C6655pl2 E5 = C1779Rc1.E();
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(str5, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E5, to2, 0, 0, 65530);
                        float f6 = X51.b;
                        EnumC4759iB0 enumC4759iB02 = (EnumC4759iB0) AbstractC4244g8.i(c9113zb1, f6, to2, interfaceC1367Nd16);
                        int i3 = enumC4759iB02 == null ? -1 : AbstractC6009nB0.a[enumC4759iB02.ordinal()];
                        if (i3 == -1) {
                            str2 = "Your key is saved. Paste a new one here only if you want to replace it.";
                        } else if (i3 == 1) {
                            str2 = "Maya talks using Google's Gemini. She needs a key from Google to work. The key is free. It takes about one minute.";
                        } else if (i3 == 2) {
                            str2 = "We checked. There is no Gemini key saved for this phone. Add one now. It is free and takes about one minute.";
                        } else if (i3 == 3) {
                            str2 = "The saved key is wrong, deleted or expired. Pasting the same key again will not work. Create a new key and paste it here.";
                        } else {
                            if (i3 != 4) {
                                throw new RuntimeException();
                            }
                            str2 = "Google has blocked this key or the Google account behind it. A new key from the same account will fail too. Use a different Google account.";
                        }
                        String str6 = str2;
                        C6655pl2 I4 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(str6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to2, 0, 0, 65530);
                        C2753aB0 c2753aB0 = (C2753aB0) interfaceC1367Nd15.getValue();
                        if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                            to2.b0(-1936543116);
                            AbstractC5106jZ2.a(IB0.h(c9113zb1, X51.c, to2, R.string.shell_setup_checking_saved_key, to2), null, EnumC2685Zv.N, to2, 384, 2);
                            to2.r(false);
                        } else {
                            boolean booleanValue5 = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue();
                            EnumC2685Zv enumC2685Zv = EnumC2685Zv.O;
                            if (booleanValue5) {
                                to2.b0(-1936355318);
                                AbstractC5106jZ2.a(IB0.h(c9113zb1, X51.c, to2, R.string.shell_setup_test_disagrees, to2), null, enumC2685Zv, to2, 384, 2);
                                to2.r(false);
                            } else if (c2753aB0 == null || c2753aB0.b != 3) {
                                to2.b0(-1935882537);
                                to2.r(false);
                            } else {
                                to2.b0(-1936083386);
                                AbstractC8216w03.a(to2, d.f(c9113zb1, X51.c));
                                AbstractC5106jZ2.a(c2753aB0.c, null, enumC2685Zv, to2, 384, 2);
                                to2.r(false);
                            }
                        }
                        AbstractC8216w03.a(to2, d.f(c9113zb1, X51.e));
                        InterfaceC1367Nd1 interfaceC1367Nd111 = this.c0;
                        C4006fB0 c4006fB0 = (C4006fB0) obj9;
                        AbstractC6603pY2.a(c7797uL, c4006fB0, (String) interfaceC1367Nd111.getValue(), to2, intValue & 14);
                        C2753aB0 a3 = c4006fB0.a();
                        OV0.a((a3 == null || a3.a == 1 || !c4006fB0.b()) ? AT0.f(to2, -1935596345, R.string.shell_setup_save_finish, to2, false) : AT0.f(to2, -1935684540, R.string.shell_setup_save_unchecked, to2, false), new C4316gQ((C4006fB0) obj9, (AS) interfaceC7329sT, this.Y, (IW1) obj6, this.c0, this.T, this.R), d.d(c9113zb1, 1.0f), M03.q(), c4006fB0.b(), 0L, to2, 384, 32);
                        to2.b0(-1309344322);
                        if (!c4006fB0.b()) {
                            String h5 = IB0.h(c9113zb1, X51.a, to2, R.string.shell_setup_save_needs_key, to2);
                            C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                            c1589Ph2.a();
                            AbstractC2020Tk2.b(h5, d.d(c9113zb1, 1.0f), C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I5, to2, 48, 0, 65016);
                        }
                        to2.r(false);
                        AbstractC8216w03.a(to2, d.f(c9113zb1, f6));
                        to2.b0(-1309322438);
                        EnumC4759iB0 enumC4759iB03 = (EnumC4759iB0) interfaceC1367Nd16.getValue();
                        AS as = AbstractC3759eC0.a;
                        C5744m71 c5744m71 = C2586Yw0.a;
                        InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) obj7;
                        if (C2586Yw0.a() && enumC4759iB03 == EnumC4759iB0.MISSING) {
                            RX2.c(new C1461Ob(obj5, interfaceC7329sT, (AbstractC5016jD0) interfaceC0439Ef02, (Object) this.Y, this.c0, 12), d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC5055jN.b, to2, 805306416, 508);
                        }
                        to2.r(false);
                        boolean z2 = ((EnumC4759iB0) interfaceC1367Nd16.getValue()) == EnumC4759iB0.REJECTED || ((EnumC4759iB0) interfaceC1367Nd16.getValue()) == EnumC4759iB0.DENIED;
                        boolean z3 = c2753aB0 != null && c2753aB0.b == 2;
                        to2.b0(-1309279414);
                        if (z2 && !((Boolean) interfaceC1367Nd14.getValue()).booleanValue() && !z3) {
                            RX2.c(new C8758yB0(context, (C1461Ob) interfaceC0439Ef02, interfaceC1367Nd111), d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC5055jN.c, to2, 805306416, 508);
                        }
                        to2.r(false);
                        RX2.c((InterfaceC0439Ef0) obj8, d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC5055jN.d, to2, 805306416, 508);
                        AbstractC8216w03.a(to2, d.f(c9113zb1, X51.d));
                    }
                }
                return c0589Fq2;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                        to3.b0(-1951193383);
                        AbstractC5106jZ2.a(p13.g(R.string.settings_core_secret_female_note, to3), null, null, to3, 0, 6);
                        to3.r(false);
                    } else {
                        to3.b0(-1950705660);
                        InterfaceC1367Nd1 interfaceC1367Nd112 = this.R;
                        boolean booleanValue6 = ((Boolean) interfaceC1367Nd112.getValue()).booleanValue();
                        InterfaceC1367Nd1 interfaceC1367Nd113 = this.S;
                        boolean booleanValue7 = ((Boolean) interfaceC1367Nd113.getValue()).booleanValue();
                        boolean booleanValue8 = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
                        EnumC4457gz0 enumC4457gz0 = EnumC4457gz0.N;
                        EnumC4457gz0 enumC4457gz02 = EnumC4457gz0.O;
                        EnumC4457gz0 enumC4457gz03 = EnumC4457gz0.P;
                        EnumC4457gz0 enumC4457gz04 = (!booleanValue8 && booleanValue6) ? booleanValue7 ? enumC4457gz03 : enumC4457gz02 : enumC4457gz0;
                        boolean booleanValue9 = ((Boolean) interfaceC1367Nd17.getValue()).booleanValue();
                        boolean booleanValue10 = ((Boolean) interfaceC1367Nd16.getValue()).booleanValue();
                        boolean booleanValue11 = ((Boolean) interfaceC1367Nd15.getValue()).booleanValue();
                        boolean booleanValue12 = ((Boolean) interfaceC1367Nd14.getValue()).booleanValue();
                        boolean booleanValue13 = ((Boolean) ((InterfaceC1367Nd1) obj9).getValue()).booleanValue();
                        int intValue2 = ((Number) ((InterfaceC1367Nd1) obj8).getValue()).intValue();
                        boolean d3 = SX2.d(context);
                        C3454cz0 c3454cz0 = new C3454cz0(booleanValue9, booleanValue10, booleanValue11, booleanValue12, booleanValue13, intValue2, d3);
                        EnumC4457gz0 e = RX2.e(enumC4457gz04, c3454cz0);
                        to3.b0(-1032735971);
                        if (e != enumC4457gz04) {
                            String h6 = p13.h(R.string.settings_core_secret_clamp, new Object[]{KY2.d(enumC4457gz04, to3), KY2.d(e, to3)}, to3);
                            boolean b2 = SX2.b(context);
                            if (!d3 || b2) {
                                QX2 d4 = RX2.d(enumC4457gz03, c3454cz0);
                                if (d4 instanceof C2953az0) {
                                    str3 = "";
                                } else {
                                    if (!(d4 instanceof C3203bz0)) {
                                        throw new RuntimeException();
                                    }
                                    switch (((C3203bz0) d4).a.ordinal()) {
                                        case 0:
                                            str3 = "This needs an active Maya licence. Settings → License to activate one.";
                                            break;
                                        case 1:
                                            str3 = "Answer the age question first — this mode is 18+.";
                                            break;
                                        case 2:
                                            str3 = "Read the screen that explains what changes, then confirm.";
                                            break;
                                        case 3:
                                            str3 = "A safety check switched 18+ off. If you are an adult, turn it on again here.";
                                            break;
                                        case 4:
                                            str3 = "Consent wasn't saved. Turn it on again so the record can be written.";
                                            break;
                                        case 5:
                                            str3 = "What this mode does has changed. Read it once more and confirm.";
                                            break;
                                        case 6:
                                            str3 = "Not available on this device.";
                                            break;
                                        default:
                                            throw new RuntimeException();
                                    }
                                }
                            } else {
                                str3 = "Paused for this conversation — a new conversation starts fresh.";
                            }
                            AbstractC5106jZ2.a(AbstractC3830eU.j(h6, " ", str3), null, EnumC2685Zv.O, to3, 384, 2);
                            AbstractC8216w03.a(to3, d.f(c9113zb1, 12));
                        }
                        to3.r(false);
                        AbstractC5106jZ2.f(p13.g(R.string.settings_core_secret_level_friendly, to3), p13.g(R.string.settings_core_secret_friendly_note, to3), e == enumC4457gz0, new P3((AS) interfaceC7329sT, interfaceC1367Nd112, interfaceC1367Nd113, (IW1) obj7, 1), null, false, null, null, false, null, "secret.friendly", to3, 0, 6, 1008);
                        float f7 = 8;
                        AbstractC5106jZ2.f(IB0.h(c9113zb1, f7, to3, R.string.settings_core_secret_level_romantic, to3), p13.g(R.string.settings_core_secret_romantic_note, to3), e == enumC4457gz02, new C8073vR1((AS) interfaceC7329sT, this.S, this.b0, this.R, (IW1) obj7, this.c0, (InterfaceC1367Nd1) obj6), null, false, null, null, false, null, "secret.romantic", to3, 0, 6, 1008);
                        AbstractC5106jZ2.f(IB0.h(c9113zb1, f7, to3, R.string.settings_core_secret_level_intense_18, to3), e == enumC4457gz03 ? AT0.f(to3, -1032657293, R.string.settings_core_secret_intense_note_on, to3, false) : AT0.f(to3, -1032653740, R.string.settings_core_secret_intense_note_off, to3, false), e == enumC4457gz03, new C3478d41(this.Y, (AS) interfaceC7329sT, this.c0, this.T, this.U, this.V, this.W, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj8, this.R, this.S, (IW1) obj7, this.b0, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj5), null, false, null, null, false, null, "secret.intense", to3, 0, 6, 1008);
                        if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                            AbstractC8216w03.a(to3, d.f(c9113zb1, 12));
                            RX2.c(new C3155bn((AS) interfaceC7329sT, this.S, this.U, this.V, this.W, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj8, (IW1) obj7, this.Y), null, false, null, null, null, null, null, null, ON.a, to3, 805306368, 510);
                        }
                        to3.r(false);
                    }
                    AbstractC5106jZ2.a(AT0.g(c9113zb1, 12, to3, R.string.settings_core_secret_takes_effect, to3), null, null, to3, 0, 6);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5886mh(C9084zU0 c9084zU0, C4006fB0 c4006fB0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, AS as, Context context, IW1 iw1, AtomicBoolean atomicBoolean, C1461Ob c1461Ob) {
        super(3);
        this.P = c9084zU0;
        this.a0 = c4006fB0;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.b0 = interfaceC1367Nd18;
        this.c0 = interfaceC1367Nd19;
        this.X = as;
        this.Y = context;
        this.d0 = iw1;
        this.e0 = atomicBoolean;
        this.Z = c1461Ob;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5886mh(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, AS as, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, InterfaceC1367Nd1 interfaceC1367Nd113) {
        super(3);
        this.Y = context;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.a0 = interfaceC1367Nd18;
        this.P = interfaceC1367Nd19;
        this.X = as;
        this.Z = iw1;
        this.b0 = interfaceC1367Nd110;
        this.c0 = interfaceC1367Nd111;
        this.d0 = interfaceC1367Nd112;
        this.e0 = interfaceC1367Nd113;
    }
}
