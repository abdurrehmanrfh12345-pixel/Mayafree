package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: b4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2975b4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2975b4(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, C4265gD0 c4265gD0, C8683xt c8683xt, C1727Qp1 c1727Qp1) {
        super(3);
        this.O = 9;
        this.S = as;
        this.P = interfaceC1367Nd1;
        this.R = c4265gD0;
        this.Q = c8683xt;
        this.T = c1727Qp1;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5833mT2.g(p13.g(R.string.toolsui_ludo_players, to), null, 0L, to, 0);
            List m = TK.m(2, 3, 4);
            ArrayList arrayList = new ArrayList(UK.t(m, 10));
            Iterator it = m.iterator();
            while (it.hasNext()) {
                arrayList.add(new C3649dl0(String.valueOf(((Number) it.next()).intValue()), null));
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) this.T;
            AbstractC5833mT2.c(arrayList, m.indexOf(Integer.valueOf(c2663Zp1.h())), new C3807eO0(m, c2663Zp1, 0), null, AbstractC0547Fg0.n, to, 24584, 8);
            AbstractC5833mT2.g(p13.g(R.string.toolsui_ludo_your_colour, to), null, 0L, to, 0);
            to.b0(-749184490);
            List<PM0> list = (List) this.R;
            ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
            for (PM0 pm0 : list) {
                arrayList2.add(new C3649dl0(AbstractC5967n03.g(pm0, to), new ZK(AbstractC5557lN0.b(pm0))));
            }
            to.r(false);
            Object obj4 = (PM0) this.Q;
            int indexOf = list.indexOf(obj4);
            if (indexOf < 0) {
                indexOf = 0;
            }
            AbstractC5833mT2.c(arrayList2, indexOf, new C6258oB(list, (InterfaceC1367Nd1) this.P, 3), null, null, to, 8, 24);
            AbstractC5833mT2.h(p13.h(R.string.toolsui_ludo_her_seats, new Object[]{String.valueOf(c2663Zp1.h() - 1)}, to), null, false, false, null, null, to, 0, 62);
            String g = p13.g(R.string.toolsui_ludo_start, to);
            to.b0(-749173322);
            Object obj5 = (InterfaceC0959Jf0) this.S;
            boolean g2 = to.g(obj5) | to.g(c2663Zp1) | to.g(obj4);
            Object Q = to.Q();
            if (g2 || Q == OO.a) {
                Q = new C4224g3((K8) obj5, obj4, c2663Zp1, 27);
                to.l0(Q);
            }
            to.r(false);
            AbstractC5833mT2.q(g, (InterfaceC0439Ef0) Q, null, null, false, to, 0, 28);
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            LU2.a(new YT0((InterfaceC7329sT) this.S, (String) this.R, (C5129jf1) this.P, (C5218k10) this.Q, 22), null, false, null, null, AbstractC1416Np2.o(1493483457, to, new C1353Na((InterfaceC1367Nd1) ((J92) this.T), 3)), to, 196608, 30);
            AbstractC1519Op1 d = NQ2.d(R.drawable.maya_logo, to);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.c;
            AbstractC4088fV2.a(d, null, LZ2.f(d.l(a.q(c9113zb1, 0.0f, 0.0f, f, 0.0f, 11), 32), AbstractC6304oM1.b(f)), null, null, 0.0f, null, to, 56, 120);
        }
        return C0589Fq2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        ((InterfaceC1367Nd1) this.P).setValue(Boolean.FALSE);
        C1727Qp1 c1727Qp1 = (C1727Qp1) this.T;
        KX2.d((InterfaceC7329sT) this.S, null, 0, new C1695Qh1((Map) obj, (C4265gD0) this.R, (C8683xt) this.Q, (String) obj2, c1727Qp1, (String) obj3, null), 3);
        return C0589Fq2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5106jZ2.j(PT2.b(), p13.g(R.string.settings_core_hub_maya_title, to), (InterfaceC0439Ef0) this.R, null, p13.g(R.string.settings_core_hub_maya_sub, to), null, 0L, false, "page.maya", to, 100663296, 232);
            AbstractC5106jZ2.j(NU2.d(), p13.g(R.string.settings_core_hub_voice_engine_title, to), (InterfaceC0439Ef0) this.P, null, p13.g(R.string.settings_core_hub_voice_engine_sub, to), null, 0L, false, "page.voice_engine", to, 100663296, 232);
            AbstractC5106jZ2.j(TZ2.b(), p13.g(R.string.settings_core_hub_secret_title, to), (InterfaceC0439Ef0) this.Q, null, p13.g(R.string.settings_core_hub_secret_sub, to), null, 0L, false, "page.secret", to, 100663296, 232);
            AbstractC5106jZ2.j(AX2.a(), p13.g(R.string.settings_core_hub_skills_title, to), (InterfaceC0439Ef0) this.S, null, p13.g(R.string.settings_core_hub_skills_sub, to), null, 0L, false, "page.skills", to, 100663296, 232);
            AbstractC5106jZ2.j(M03.v0(), p13.g(R.string.settings_core_hub_subagents_title, to), (InterfaceC0439Ef0) this.T, null, p13.g(R.string.settings_core_hub_subagents_sub, to), null, 0L, false, "page.subagents", to, 113246208, 104);
        }
        return C0589Fq2.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.settings_core_maya_call_announce, to);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            AS as = (AS) ((InterfaceC7329sT) this.S);
            Context context = (Context) this.R;
            AbstractC5106jZ2.l(g, booleanValue, new H3(10, as, interfaceC1367Nd1, context), null, null, false, "maya.call_announce", to, 1572864, 56);
            AbstractC5106jZ2.g(null, to, 0);
            String g2 = p13.g(R.string.settings_core_maya_call_speaker, to);
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.Q;
            AbstractC5106jZ2.l(g2, ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), new H3(11, as, interfaceC1367Nd12, context), null, null, false, "maya.call_speaker", to, 1572864, 56);
            AbstractC5106jZ2.g(null, to, 0);
            String g3 = p13.g(R.string.settings_core_maya_call_dial_speaker, to);
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.T;
            AbstractC5106jZ2.l(g3, ((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new H3(12, as, interfaceC1367Nd13, context), null, null, false, "maya.dial_speaker", to, 1572864, 56);
        }
        return C0589Fq2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String str = (String) ((InterfaceC1367Nd1) this.P).getValue();
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            C5802mM c5802mM = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? TN.a : null;
            AbstractC6028nG.i(str, new CR1((AS) ((InterfaceC7329sT) this.S), (InterfaceC1367Nd1) this.P, (InterfaceC1367Nd1) this.R, (InterfaceC1367Nd1) this.Q, (IW1) this.T), d.d(C9113zb1.b, 1.0f), false, false, null, null, TN.b, null, null, null, null, c5802mM, booleanValue, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 12583296, 12582912, 0, 1953656);
        }
        return C0589Fq2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        String m;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5106jZ2.a(p13.g(R.string.settings_safety_social_daily_callout, to), null, EnumC2685Zv.N, to, 384, 2);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 10;
            String g = AT0.g(c9113zb1, f, to, R.string.settings_safety_social_daily_title, to);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            C3737e62 c3737e62 = (C3737e62) this.S;
            Context context = (Context) this.R;
            C3721e22 c3721e22 = new C3721e22(c3737e62, context, interfaceC1367Nd1, 3);
            boolean booleanValue2 = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.Q;
            if (booleanValue2) {
                to.b0(987126524);
                m = p13.h(R.string.settings_safety_social_daily_on, new Object[]{((C3988f62) interfaceC1367Nd12.getValue()).a()}, to);
                to.r(false);
            } else {
                m = AT0.m(to, 987129542, R.string.settings_safety_common_off, to, false);
            }
            AbstractC5106jZ2.l(g, booleanValue, c3721e22, m, null, false, "social.daily", to, 1572864, 48);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
                YQ2.c(to, JO.f, b);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                    AbstractC4244g8.n(i, to, i, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.T;
                String str = (String) interfaceC1367Nd13.getValue();
                C2895ak2 o = AbstractC5106jZ2.o(to);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                to.b0(-516713213);
                Object Q = to.Q();
                if (Q == OO.a) {
                    Q = new C5733m42(interfaceC1367Nd13, 2);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q, layoutWeightElement, false, false, null, null, ZN.c, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to, 12582960, 12582912, 0, 1965944);
                AbstractC8216w03.a(to, d.f(c9113zb1, 0));
                AbstractC6028nG.g(new C6614pb1(interfaceC1367Nd13, c3737e62, context, interfaceC1367Nd12, 12), a.q(c9113zb1, 8, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, null, null, null, ZN.d, to, 805306416, 508);
                to.r(true);
            }
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C1854Rv0 h0;
        int i;
        C1854Rv0 c1854Rv0;
        int i2 = 3;
        Object obj4 = OO.a;
        int i3 = 16;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj5 = this.T;
        Object obj6 = this.S;
        Object obj7 = this.P;
        Object obj8 = this.Q;
        Object obj9 = this.R;
        switch (this.O) {
            case 0:
                C7797uL c7797uL = (C7797uL) obj;
                TO to = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to.g(c7797uL) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.i(AbstractC9086zU2.e(), p13.g(R.string.settings_core_adv_wallpaper_set_title, to), p13.g(R.string.settings_core_adv_wallpaper_set_sub, to), new E0(c7797uL, (Context) obj9, 7), null, 0L, "appearance.wallpaper", to, 1572864);
                    TS2.b(0, to);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj7;
                    String str = (String) interfaceC1367Nd1.getValue();
                    F3 f3 = new F3(10, (AS) ((InterfaceC7329sT) obj6), interfaceC1367Nd1, (IW1) obj5);
                    to.b0(2137881821);
                    Object Q = to.Q();
                    if (Q == obj4) {
                        Q = new C6975r3((InterfaceC1367Nd1) obj8, 1);
                        to.l0(Q);
                    }
                    to.r(false);
                    AbstractC7074rR2.u(str, f3, (InterfaceC0543Ff0) Q, to, 384);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    BrowserActivity browserActivity = (BrowserActivity) obj9;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj7;
                    BrowserActivity.n(browserActivity, R.string.toolsui_browser_new_tab, M03.i(), false, new C7929us(browserActivity, interfaceC1367Nd12, 0), to2, 32768, 4);
                    BrowserActivity.n((BrowserActivity) obj9, R.string.toolsui_browser_reload, M03.j0(), false, new C7929us(browserActivity, interfaceC1367Nd12, 1), to2, 32768, 4);
                    C1854Rv0 c1854Rv02 = AbstractC8966z03.a;
                    if (c1854Rv02 == null) {
                        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Computer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i4 = AbstractC8936yt2.a;
                        L62 l62 = new L62(ZK.b);
                        C0622Fz a = AbstractC6454oy.a(20.0f, 18.0f);
                        a.g(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
                        a.j(22.0f, 6.0f);
                        a.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        a.h(4.0f);
                        a.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        a.r(10.0f);
                        a.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        a.h(1.0f);
                        a.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        a.n(0.45f, 1.0f, 1.0f, 1.0f);
                        a.i(22.0f);
                        a.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        a.n(-0.45f, -1.0f, -1.0f, -1.0f);
                        a.i(-3.0f);
                        a.e();
                        a.l(5.0f, 6.0f);
                        a.i(14.0f);
                        a.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        a.r(8.0f);
                        a.g(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        a.h(5.0f);
                        a.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        a.q(7.0f);
                        a.g(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        a.e();
                        C1750Qv0.a(c1750Qv0, a.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c1854Rv02 = c1750Qv0.b();
                        AbstractC8966z03.a = c1854Rv02;
                    }
                    C8679xs c8679xs = (C8679xs) obj6;
                    BrowserActivity.n((BrowserActivity) obj9, R.string.toolsui_browser_desktop_site, c1854Rv02, c8679xs != null && c8679xs.a(), new C7929us(browserActivity, interfaceC1367Nd12, 2), to2, 32768, 0);
                    to2.b0(-1673808985);
                    if (((C5105jZ1) obj5) == null) {
                        BrowserActivity.n((BrowserActivity) obj9, R.string.toolsui_browser_share, M03.p0(), false, new C7929us(browserActivity, interfaceC1367Nd12, i2), to2, 32768, 4);
                        BrowserActivity.n((BrowserActivity) obj9, R.string.toolsui_browser_copy, M03.C(), false, new C7929us(browserActivity, interfaceC1367Nd12, 4), to2, 32768, 4);
                    }
                    to2.r(false);
                    BrowserActivity.n((BrowserActivity) obj9, R.string.toolsui_browser_open_chrome, M03.c0(), false, new C7929us(browserActivity, interfaceC1367Nd12, 5), to2, 32768, 4);
                    BrowserActivity.n((BrowserActivity) obj9, R.string.toolsui_browser_downloads, M03.F(), false, new C7929us(browserActivity, interfaceC1367Nd12, 6), to2, 32768, 4);
                    C1854Rv0 o0 = M03.o0();
                    to2.b0(-1673787584);
                    Object Q2 = to2.Q();
                    if (Q2 == obj4) {
                        Q2 = new C3131bh(interfaceC1367Nd12, (InterfaceC1367Nd1) obj8, i2);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    BrowserActivity.n((BrowserActivity) obj9, R.string.toolsui_browser_settings, o0, false, (InterfaceC0439Ef0) Q2, to2, 35840, 4);
                    BrowserActivity.n((BrowserActivity) obj9, R.string.toolsui_browser_close, M03.y(), false, new C7929us(browserActivity, interfaceC1367Nd12, 7), to2, 32768, 4);
                }
                return c0589Fq2;
            case 2:
                C7797uL c7797uL2 = (C7797uL) obj;
                TO to3 = (TO) obj2;
                int intValue2 = ((Number) obj3).intValue();
                if ((intValue2 & 14) == 0) {
                    intValue2 |= to3.g(c7797uL2) ? 4 : 2;
                }
                if ((intValue2 & 91) == 18 && to3.F()) {
                    to3.V();
                } else {
                    C2663Zp1 c2663Zp1 = (C2663Zp1) obj8;
                    int h = c2663Zp1.h();
                    J92 j92 = (J92) obj9;
                    if (h == 0) {
                        to3.b0(-665307331);
                        CD cd = (CD) j92.getValue();
                        to3.b0(-665305739);
                        boolean g = to3.g(j92) | to3.g(c2663Zp1);
                        Object Q3 = to3.Q();
                        if (g || Q3 == obj4) {
                            Q3 = new C4224g3((InterfaceC1367Nd1) j92, c2663Zp1, (InterfaceC1367Nd1) obj7, 11);
                            to3.l0(Q3);
                        }
                        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q3;
                        to3.r(false);
                        to3.b0(-665302528);
                        boolean g2 = to3.g(c2663Zp1);
                        Object Q4 = to3.Q();
                        if (g2 || Q4 == obj4) {
                            Q4 = new C4635hh(6, c2663Zp1);
                            to3.l0(Q4);
                        }
                        InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q4;
                        to3.r(false);
                        to3.b0(-665300960);
                        boolean g3 = to3.g(c2663Zp1);
                        Object Q5 = to3.Q();
                        if (g3 || Q5 == obj4) {
                            Q5 = new C4635hh(7, c2663Zp1);
                            to3.l0(Q5);
                        }
                        to3.r(false);
                        GZ2.l(cd, interfaceC0439Ef0, interfaceC0439Ef02, (InterfaceC0439Ef0) Q5, to3, 8);
                        to3.r(false);
                    } else if (h == 1) {
                        to3.b0(-665298911);
                        CD cd2 = (CD) j92.getValue();
                        to3.b0(-665297984);
                        boolean g4 = to3.g(c2663Zp1);
                        Object Q6 = to3.Q();
                        if (g4 || Q6 == obj4) {
                            Q6 = new C4635hh(8, c2663Zp1);
                            to3.l0(Q6);
                        }
                        InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) Q6;
                        to3.r(false);
                        to3.b0(-665296928);
                        boolean g5 = to3.g(c2663Zp1);
                        Object Q7 = to3.Q();
                        if (g5 || Q7 == obj4) {
                            Q7 = new C4635hh(9, c2663Zp1);
                            to3.l0(Q7);
                        }
                        to3.r(false);
                        GZ2.q(c7797uL2, cd2, (String) obj6, (String) obj5, interfaceC0439Ef03, (InterfaceC0439Ef0) Q7, to3, (intValue2 & 14) | 64);
                        to3.r(false);
                    } else if (h != 2) {
                        to3.b0(-665294346);
                        GZ2.o((CD) j92.getValue(), to3, 8);
                        to3.r(false);
                    } else {
                        to3.b0(-665295370);
                        GZ2.p((CD) j92.getValue(), to3, 8);
                        to3.r(false);
                    }
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    float f = 6;
                    InterfaceC0216Cb1 p = a.p(C9113zb1.b, 16, f, 4, f);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to4, 48);
                    int i5 = to4.P;
                    InterfaceC3431ct1 n = to4.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to4, p);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to4.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo0);
                    } else {
                        to4.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to4, c6060nO, b);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to4, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to4, i5, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to4, c6060nO4, h2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to4, 0);
                    int i6 = to4.P;
                    InterfaceC3431ct1 n2 = to4.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to4, layoutWeightElement);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to4.f0();
                    if (to4.O) {
                        to4.m(c0995Jo0);
                    } else {
                        to4.o0();
                    }
                    YQ2.c(to4, c6060nO, a2);
                    YQ2.c(to4, c6060nO2, n2);
                    if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to4, i6, c6060nO3);
                    }
                    YQ2.c(to4, c6060nO4, h3);
                    File file = (File) obj6;
                    String name = file.getName();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(name, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to4, 0, 0, 65530);
                    String h4 = p13.h(R.string.settings_safety_docs_file_meta, new Object[]{AbstractC1250Ma0.g(file).toUpperCase(Locale.ROOT), String.valueOf(file.length() / 1024)}, to4);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to4, 0, 0, 65530);
                    to4.r(true);
                    C2848aZ c2848aZ = (C2848aZ) obj5;
                    Context context = (Context) obj9;
                    LU2.a(new C6246o8((Object) c2848aZ, (Object) file, context, (InterfaceC1367Nd1) obj7, 11), null, false, null, null, UM.a, to4, 196608, 30);
                    LU2.a(new C8353wZ(context, c2848aZ, file, 1), null, false, null, null, UM.b, to4, 196608, 30);
                    LU2.a(new D1(26, file, (InterfaceC1367Nd1) obj8), null, false, null, null, UM.c, to4, 196608, 30);
                    to4.r(true);
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    I50 i50 = (I50) obj9;
                    AbstractC5106jZ2.k(AbstractC7352sY2.a(), p13.g(R.string.settings_safety_triggers_title, to5), null, p13.g(R.string.settings_safety_triggers_subtitle, to5), 0L, null, false, "events.master", AbstractC1416Np2.o(-1419517634, to5, new C8225w3((InterfaceC1367Nd1) obj7, i50, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj6, 9)), to5, 113246208, 116);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC8216w03.a(to5, d.f(c9113zb1, X51.d));
                    AbstractC5106jZ2.a(p13.h(R.string.settings_safety_triggers_callout, new Object[]{p13.g(AbstractC4315gP2.d(EnumC6735q50.Y), to5)}, to5), null, null, to5, 0, 6);
                    to5.b0(1798712566);
                    Iterator it = EnumC6485p50.S.iterator();
                    while (it.hasNext()) {
                        EnumC6485p50 enumC6485p50 = (EnumC6485p50) it.next();
                        C2980b50 c2980b50 = EnumC6735q50.n0;
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = c2980b50.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (((EnumC6735q50) next).P == enumC6485p50) {
                                arrayList.add(next);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            AbstractC8216w03.a(to5, d.f(c9113zb1, X51.d));
                            int ordinal = enumC6485p50.ordinal();
                            if (ordinal == 0) {
                                h0 = M03.h0();
                            } else if (ordinal == 1) {
                                h0 = PT2.b();
                            } else if (ordinal == 2) {
                                h0 = NT2.a;
                                if (h0 == null) {
                                    C1750Qv0 c1750Qv02 = new C1750Qv0("Rounded.Wifi", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i7 = AbstractC8936yt2.a;
                                    L62 l622 = new L62(ZK.b);
                                    C0622Fz a3 = AbstractC6454oy.a(2.06f, 10.06f);
                                    a3.g(0.51f, 0.51f, 1.32f, 0.56f, 1.87f, 0.1f);
                                    a3.g(4.67f, -3.84f, 11.45f, -3.84f, 16.13f, -0.01f);
                                    a3.g(0.56f, 0.46f, 1.38f, 0.42f, 1.89f, -0.09f);
                                    a3.g(0.59f, -0.59f, 0.55f, -1.57f, -0.1f, -2.1f);
                                    a3.g(-5.71f, -4.67f, -13.97f, -4.67f, -19.69f, 0.0f);
                                    a3.g(-0.65f, 0.52f, -0.7f, 1.5f, -0.1f, 2.1f);
                                    a3.e();
                                    a3.l(9.82f, 17.82f);
                                    a3.k(1.47f, 1.47f);
                                    a3.g(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                                    a3.k(1.47f, -1.47f);
                                    a3.g(0.47f, -0.47f, 0.37f, -1.28f, -0.23f, -1.59f);
                                    a3.g(-1.22f, -0.63f, -2.68f, -0.63f, -3.91f, 0.0f);
                                    a3.g(-0.57f, 0.31f, -0.68f, 1.12f, -0.21f, 1.59f);
                                    a3.e();
                                    a3.l(6.09f, 14.09f);
                                    a3.g(0.49f, 0.49f, 1.26f, 0.54f, 1.83f, 0.13f);
                                    a3.g(2.44f, -1.73f, 5.72f, -1.73f, 8.16f, 0.0f);
                                    a3.g(0.57f, 0.4f, 1.34f, 0.36f, 1.83f, -0.13f);
                                    a3.k(0.01f, -0.01f);
                                    a3.g(0.6f, -0.6f, 0.56f, -1.62f, -0.13f, -2.11f);
                                    a3.g(-3.44f, -2.49f, -8.13f, -2.49f, -11.58f, 0.0f);
                                    a3.g(-0.69f, 0.5f, -0.73f, 1.51f, -0.12f, 2.12f);
                                    a3.e();
                                    C1750Qv0.a(c1750Qv02, a3.a, "", l622, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                                    h0 = c1750Qv02.b();
                                    NT2.a = h0;
                                }
                            } else {
                                if (ordinal != 3) {
                                    throw new RuntimeException();
                                }
                                h0 = M03.j();
                            }
                            C1854Rv0 c1854Rv03 = h0;
                            int ordinal2 = enumC6485p50.ordinal();
                            if (ordinal2 == 0) {
                                i = R.string.settings_safety_triggers_group_power;
                            } else if (ordinal2 == 1) {
                                i = R.string.settings_safety_triggers_group_audio;
                            } else if (ordinal2 == 2) {
                                i = R.string.settings_safety_triggers_group_network;
                            } else {
                                if (ordinal2 != 3) {
                                    throw new RuntimeException();
                                }
                                i = R.string.settings_safety_triggers_group_system;
                            }
                            AbstractC5106jZ2.k(c1854Rv03, p13.g(i, to5), null, null, 0L, null, false, "", AbstractC1416Np2.o(544698916, to5, new C8131vg(arrayList, (C7486t52) obj5, i50, 8)), to5, 113246208, 124);
                        }
                    }
                    to5.r(false);
                    AbstractC8216w03.a(to5, d.f(c9113zb1, X51.e));
                }
                return c0589Fq2;
            case 5:
                return c(obj, obj2, obj3);
            case 6:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    C2663Zp1 c2663Zp12 = (C2663Zp1) obj9;
                    J92 j922 = (J92) obj5;
                    if (c2663Zp12.h() == 0) {
                        to6.b0(-345323483);
                        TM0 tm0 = (TM0) j922.getValue();
                        to6.b0(-345322309);
                        boolean g6 = to6.g(c2663Zp12);
                        Object Q8 = to6.Q();
                        if (g6 || Q8 == obj4) {
                            Q8 = new C4635hh(i3, c2663Zp12);
                            to6.l0(Q8);
                        }
                        to6.r(false);
                        AbstractC5967n03.c(tm0, (InterfaceC0439Ef0) Q8, new K8(20, (AS) ((InterfaceC7329sT) obj6), c2663Zp12), to6, 8);
                        to6.r(false);
                    } else {
                        to6.b0(-345317861);
                        TM0 tm02 = (TM0) j922.getValue();
                        to6.b0(-345316901);
                        boolean g7 = to6.g(c2663Zp12);
                        Object Q9 = to6.Q();
                        if (g7 || Q9 == obj4) {
                            Q9 = new C4635hh(17, c2663Zp12);
                            to6.l0(Q9);
                        }
                        to6.r(false);
                        AbstractC5967n03.d(tm02, (String) obj7, (String) obj8, (InterfaceC0439Ef0) Q9, to6, 8);
                        to6.r(false);
                    }
                }
                return c0589Fq2;
            case 7:
                ((Number) obj3).intValue();
                C8499x9.m(((C4757iA2) obj9).a, (U42) obj7, (QP0) obj8, (InterfaceC0439Ef0) obj6, (C8036vI0) ((InterfaceC0543Ff0) obj5), (TO) obj2, 576);
                return c0589Fq2;
            case 8:
                return e(obj, obj2, obj3);
            case 9:
                return f(obj, obj2, obj3);
            case 10:
                return h(obj, obj2, obj3);
            case 11:
                return k(obj, obj2, obj3);
            case 12:
                return m(obj, obj2, obj3);
            case TYPE_UINT32_VALUE:
                return n(obj, obj2, obj3);
            default:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj8;
                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj7;
                    CJ1 cj1 = (CJ1) obj9;
                    AbstractC5106jZ2.k(M03.O(), p13.g(R.string.settings_safety_wagroups_groups_title, to7), null, p13.g(R.string.settings_safety_wagroups_groups_subtitle, to7), 0L, null, false, "wagroups.groups", AbstractC1416Np2.o(526184994, to7, new C8131vg((Object) interfaceC1367Nd14, (Object) cj1, (Object) interfaceC1367Nd13, 28, false)), to7, 113246208, 116);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    float f2 = 16;
                    AbstractC8216w03.a(to7, d.f(c9113zb12, f2));
                    C1854Rv0 c1854Rv04 = XT2.a;
                    if (c1854Rv04 != null) {
                        c1854Rv0 = c1854Rv04;
                    } else {
                        C1750Qv0 c1750Qv03 = new C1750Qv0("AutoMirrored.Rounded.Assignment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        int i8 = AbstractC8936yt2.a;
                        L62 l623 = new L62(ZK.b);
                        C0622Fz c0622Fz = new C0622Fz(3, false);
                        c0622Fz.l(19.0f, 3.0f);
                        c0622Fz.i(-4.18f);
                        c0622Fz.f(14.4f, 1.84f, 13.3f, 1.0f, 12.0f, 1.0f);
                        c0622Fz.n(-2.4f, 0.84f, -2.82f, 2.0f);
                        c0622Fz.j(5.0f, 3.0f);
                        c0622Fz.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        c0622Fz.r(14.0f);
                        c0622Fz.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        c0622Fz.i(14.0f);
                        c0622Fz.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        c0622Fz.j(21.0f, 5.0f);
                        c0622Fz.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        c0622Fz.e();
                        c0622Fz.l(12.0f, 3.0f);
                        c0622Fz.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0622Fz.n(-0.45f, 1.0f, -1.0f, 1.0f);
                        c0622Fz.n(-1.0f, -0.45f, -1.0f, -1.0f);
                        c0622Fz.n(0.45f, -1.0f, 1.0f, -1.0f);
                        IB0.j(c0622Fz, 13.0f, 17.0f, 8.0f, 17.0f);
                        c0622Fz.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c0622Fz.n(0.45f, -1.0f, 1.0f, -1.0f);
                        c0622Fz.i(5.0f);
                        c0622Fz.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0622Fz.n(-0.45f, 1.0f, -1.0f, 1.0f);
                        IB0.j(c0622Fz, 16.0f, 13.0f, 8.0f, 13.0f);
                        c0622Fz.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c0622Fz.n(0.45f, -1.0f, 1.0f, -1.0f);
                        c0622Fz.i(8.0f);
                        c0622Fz.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0622Fz.n(-0.45f, 1.0f, -1.0f, 1.0f);
                        IB0.j(c0622Fz, 16.0f, 9.0f, 8.0f, 9.0f);
                        c0622Fz.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c0622Fz.n(0.45f, -1.0f, 1.0f, -1.0f);
                        c0622Fz.i(8.0f);
                        c0622Fz.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0622Fz.n(-0.45f, 1.0f, -1.0f, 1.0f);
                        c0622Fz.e();
                        C1750Qv0.a(c1750Qv03, c0622Fz.a, "", l623, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        C1854Rv0 b2 = c1750Qv03.b();
                        XT2.a = b2;
                        c1854Rv0 = b2;
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj6;
                    InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj5;
                    AbstractC5106jZ2.k(c1854Rv0, p13.g(R.string.settings_safety_wagroups_formats_title, to7), null, p13.h(R.string.settings_safety_wagroups_formats_count, new Object[]{String.valueOf(((List) interfaceC1367Nd15.getValue()).size()), "20"}, to7), 0L, null, false, "wagroups.formats", AbstractC1416Np2.o(707586265, to7, new C8225w3(interfaceC1367Nd15, interfaceC1367Nd16, cj1, interfaceC1367Nd14, 24)), to7, 113246208, 116);
                    DJ1 dj1 = (DJ1) interfaceC1367Nd16.getValue();
                    to7.b0(-1162903979);
                    if (dj1 != null) {
                        List list = (List) AbstractC4244g8.r(c9113zb12, f2, to7, interfaceC1367Nd14);
                        to7.b0(245167675);
                        Object Q10 = to7.Q();
                        if (Q10 == obj4) {
                            Q10 = new C2544Yl2(interfaceC1367Nd16, 10);
                            to7.l0(Q10);
                        }
                        to7.r(false);
                        FT2.j(dj1, list, (InterfaceC0439Ef0) Q10, new C5480l4((Object) cj1, (Object) interfaceC1367Nd15, (Object) interfaceC1367Nd14, (Object) interfaceC1367Nd16, 28), to7, 456);
                    }
                    to7.r(false);
                    AbstractC8216w03.a(to7, d.f(c9113zb12, 24));
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2975b4(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, IW1 iw1) {
        super(3);
        this.O = 12;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.S = as;
        this.R = interfaceC1367Nd13;
        this.T = iw1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2975b4(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.O = 8;
        this.S = interfaceC7329sT;
        this.R = str;
        this.P = c5129jf1;
        this.Q = c5218k10;
        this.T = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2975b4(InterfaceC1367Nd1 interfaceC1367Nd1, Object obj, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Object obj2, int i) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.R = obj;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2975b4(InterfaceC1367Nd1 interfaceC1367Nd1, Object obj, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.S = obj;
        this.R = context;
        this.Q = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2975b4(C2663Zp1 c2663Zp1, String str, String str2, InterfaceC1367Nd1 interfaceC1367Nd1, AS as) {
        super(3);
        this.O = 6;
        this.R = c2663Zp1;
        this.P = str;
        this.Q = str2;
        this.T = interfaceC1367Nd1;
        this.S = as;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2975b4(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.O = 0;
        this.R = context;
        this.P = interfaceC1367Nd1;
        this.S = as;
        this.T = iw1;
        this.Q = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2975b4(BrowserActivity browserActivity, C8679xs c8679xs, C5105jZ1 c5105jZ1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.O = 1;
        this.R = browserActivity;
        this.S = c8679xs;
        this.T = c5105jZ1;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2975b4(File file, C2848aZ c2848aZ, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.O = 3;
        this.S = file;
        this.T = c2848aZ;
        this.R = context;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2975b4(Object obj, Object obj2, Serializable serializable, Object obj3, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(3);
        this.O = i;
        this.R = obj;
        this.Q = obj2;
        this.S = serializable;
        this.T = obj3;
        this.P = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2975b4(Object obj, Object obj2, Object obj3, InterfaceC0439Ef0 interfaceC0439Ef0, AbstractC5016jD0 abstractC5016jD0, int i) {
        super(3);
        this.O = i;
        this.R = obj;
        this.P = obj2;
        this.Q = obj3;
        this.S = interfaceC0439Ef0;
        this.T = abstractC5016jD0;
    }
}
