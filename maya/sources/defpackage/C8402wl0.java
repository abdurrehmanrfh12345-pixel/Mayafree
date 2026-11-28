package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: wl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8402wl0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 2;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8402wl0(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.R = interfaceC7329sT;
        this.P = str;
        this.S = c5129jf1;
        this.T = c5218k10;
        this.Q = z;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0243, code lost:
    
        if (defpackage.TX2.b(r14.Q(), java.lang.Integer.valueOf(r4)) == false) goto L68;
     */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        InterfaceC0216Cb1 a;
        C6060nO c6060nO;
        InterfaceC7329sT interfaceC7329sT;
        C5218k10 c5218k10;
        boolean z2;
        boolean z3;
        boolean z4;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(8), C7363sb1.Z, to, 54);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, d);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z5 = to.a instanceof InterfaceC1693Qh;
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO2 = JO.f;
                    YQ2.c(to, c6060nO2, b);
                    C6060nO c6060nO3 = JO.e;
                    YQ2.c(to, c6060nO3, n);
                    C6060nO c6060nO4 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO4);
                    }
                    C6060nO c6060nO5 = JO.d;
                    YQ2.c(to, c6060nO5, h);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to, 6);
                    int i2 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO2, a2);
                    YQ2.c(to, c6060nO3, n2);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO4);
                    }
                    YQ2.c(to, c6060nO5, h2);
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_gz_rm_title, to), AbstractC6832qT1.b(c9113zb1, false, C7652tl0.R), C0651Gg0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.h, to, 0, 1572864, 65528);
                    String g = p13.g(R.string.toolsui_gz_rm_sub, to);
                    C6655pl2 c6655pl2 = AbstractC0547Fg0.J;
                    long j = C0651Gg0.j;
                    AbstractC2020Tk2.b(g, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 1572864, 65530);
                    to.r(true);
                    to.b0(194337438);
                    String str = (String) this.T;
                    if (str != null) {
                        z = false;
                        C6035nH2.g(str, null, to, 0);
                    } else {
                        z = false;
                    }
                    to.r(z);
                    to.r(true);
                    C6035nH2.d((ArrayList) ((List) this.R), this.P, (InterfaceC0543Ff0) this.V, null, to, 8);
                    float f = 12;
                    float f2 = 6;
                    AbstractC8582xT2.e((InterfaceC0439Ef0) this.W, AbstractC2018Tk0.a, d.h(d.d(c9113zb1, 1.0f), AbstractC0443Eg0.H, 0.0f, 2), this.Q, false, null, null, new C9169zp1(f, f2, f, f2), AbstractC1416Np2.o(-295595031, to, new C8152vl0((String) this.U, 0, this.Q)), to, 113246640, 112);
                    String str2 = (String) this.S;
                    if (str2 != null && !AbstractC2396Xa2.p(str2)) {
                        AbstractC2020Tk2.b((String) this.S, d.d(c9113zb1, 1.0f), j, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, AbstractC0547Fg0.O, to, 48, 1572864, 65016);
                    }
                }
                return C0589Fq2.a;
            case 1:
                C7797uL c7797uL = (C7797uL) obj;
                TO to2 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to2.g(c7797uL) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC4839iV0.b(0, to2);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    float f3 = X51.b;
                    AbstractC8216w03.a(to2, d.f(c9113zb12, f3));
                    InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.R;
                    String str3 = this.P;
                    C5129jf1 c5129jf1 = (C5129jf1) this.S;
                    C5218k10 c5218k102 = (C5218k10) this.T;
                    YT0 yt0 = new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 2);
                    float f4 = X51.d;
                    AbstractC2842aX1.c(yt0, a.n(c9113zb12, f4, f3), to2, 0, 0);
                    a = c7797uL.a(c9113zb12, true);
                    InterfaceC0216Cb1 e = FY2.e(a, FY2.d(0, to2, 0, 1));
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i3 = to2.P;
                    InterfaceC3431ct1 n3 = to2.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to2, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z6 = to2.a instanceof InterfaceC1693Qh;
                    if (!z6) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO6 = JO.f;
                    YQ2.c(to2, c6060nO6, a3);
                    C6060nO c6060nO7 = JO.e;
                    YQ2.c(to2, c6060nO7, n3);
                    C6060nO c6060nO8 = JO.g;
                    if (!to2.O) {
                        c6060nO = c6060nO6;
                        break;
                    } else {
                        c6060nO = c6060nO6;
                    }
                    AbstractC4244g8.n(i3, to2, i3, c6060nO8);
                    C6060nO c6060nO9 = JO.d;
                    YQ2.c(to2, c6060nO9, h3);
                    AbstractC4839iV0.d(0, to2, p13.g(R.string.shell_common_home, to2));
                    C6060nO c6060nO10 = c6060nO;
                    AbstractC4839iV0.c(p13.g(R.string.shell_common_home, to2), AbstractC3082bU2.c(), str3.equals("home"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 11), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_maya_home, to2), AbstractC3082bU2.c(), str3.equals("maya_home"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 12), to2, 0, 24);
                    AbstractC4839iV0.d(0, to2, p13.g(R.string.shell_app_drawer_productivity, to2));
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_markets, to2), M03.X(), str3.equals("markets"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 13), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_marketing, to2), M03.W(), str3.equals("marketing"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 14), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_documents, to2), AbstractC7542tJ2.e(), str3.equals("documents"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 15), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.toolsui_images_menu, to2), M03.N(), str3.equals("my_pictures"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 16), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_coding, to2), M03.z(), str3.equals("code_projects"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 17), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.toolsui_term_title, to2), M03.y0(), str3.equals("terminal"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 18), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.toolsui_games_title, to2), M03.r(), str3.equals("games") || str3.equals("chess") || str3.equals("ludo") || str3.equals("carrom") || str3.equals("play_friends") || str3.equals("play_room") || str3.equals("play_chat/{peer}") || str3.equals("snakes") || str3.equals("play_match/{game}"), JZ2.o(to2) != null, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 19), to2, 0, 16);
                    AbstractC4839iV0.c(p13.g(R.string.toolsui_browser_menu, to2), M03.V(), false, false, 0L, new GR0((Object) interfaceC7329sT2, (Context) to2.l(AndroidCompositionLocals_androidKt.b), (Object) c5218k102, 2), to2, 384, 24);
                    AbstractC4839iV0.c(p13.g(R.string.a11y_menu, to2), M03.h(), str3.equals("settings_accessibility"), ((Boolean) ((InterfaceC1367Nd1) this.U).getValue()).booleanValue(), 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 3), to2, 0, 16);
                    AbstractC4839iV0.d(0, to2, p13.g(R.string.shell_app_drawer_system, to2));
                    AbstractC4839iV0.c(p13.g(R.string.shell_common_settings, to2), M03.o0(), str3.equals("settings"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 4), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_maya_rules, to2), M03.m0(), str3.equals("maya_rules"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 5), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_pc_phone, to2), M03.e0(), str3.equals("pc_hub"), false, 0L, new YT0(interfaceC7329sT2, str3, c5129jf1, c5218k102, 6), to2, 0, 24);
                    to2.b0(-1530741581);
                    if (this.Q) {
                        c5218k10 = c5218k102;
                        interfaceC7329sT = interfaceC7329sT2;
                        AbstractC4839iV0.c(p13.g(R.string.settings_safety_applock_lock_now, to2), TZ2.b(), false, false, 0L, new C5585lU0(interfaceC7329sT2, c5218k102, 0), to2, 384, 24);
                    } else {
                        interfaceC7329sT = interfaceC7329sT2;
                        c5218k10 = c5218k102;
                    }
                    to2.r(false);
                    AbstractC4839iV0.d(0, to2, p13.g(R.string.shell_app_drawer_other, to2));
                    boolean z7 = false;
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_privacy, to2), TZ2.b(), str3.equals("privacy"), false, 0L, new YT0(interfaceC7329sT, str3, c5129jf1, c5218k10, 7), to2, 0, 24);
                    AbstractC4839iV0.c(p13.g(R.string.shell_app_about, to2), M03.g(), str3.equals("about"), false, 0L, new YT0(interfaceC7329sT, str3, c5129jf1, c5218k10, 8), to2, 0, 24);
                    String g2 = p13.g(R.string.shell_app_upgrade, to2);
                    C1854Rv0 e2 = O03.e();
                    boolean equals = str3.equals("license");
                    boolean z8 = ((C0801Hr2) ((J92) this.V).getValue()) != null;
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC4839iV0.c(g2, e2, equals, z8, C1589Ph.c().m, new YT0(interfaceC7329sT, str3, c5129jf1, c5218k10, 9), to2, 0, 0);
                    String g3 = p13.g(R.string.shell_common_notifications, to2);
                    C1854Rv0 S = M03.S();
                    boolean equals2 = str3.equals("notices");
                    if (((Number) ((InterfaceC1367Nd1) ((J92) this.W)).getValue()).intValue() > 0) {
                        z7 = true;
                    }
                    AbstractC4839iV0.c(g3, S, equals2, z7, 0L, new YT0(interfaceC7329sT, str3, c5129jf1, c5218k10, 10), to2, 0, 16);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, f4));
                    to2.r(true);
                    c1589Ph.a();
                    MJ2.a(0.0f, 0, 3, C1589Ph.c().j, to2, null);
                    InterfaceC0216Cb1 n4 = a.n(d.d(c9113zb12, 1.0f), X51.e, f4);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                    int i4 = to2.P;
                    InterfaceC3431ct1 n5 = to2.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to2, n4);
                    if (!z6) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO10, b2);
                    YQ2.c(to2, c6060nO7, n5);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to2, i4, c6060nO8);
                    }
                    YQ2.c(to2, c6060nO9, h4);
                    C6655pl2 D = C1779Rc1.D();
                    c1589Ph.a();
                    AbstractC2020Tk2.b("v5.2.67", null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to2, 0, 0, 65530);
                    AbstractC8216w03.a(to2, d.p(c9113zb12, f3));
                    C6655pl2 D2 = C1779Rc1.D();
                    c1589Ph.a();
                    AbstractC2020Tk2.b("·", null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D2, to2, 6, 0, 65530);
                    AbstractC8216w03.a(to2, d.p(c9113zb12, f3));
                    C6655pl2 D3 = C1779Rc1.D();
                    c1589Ph.a();
                    AbstractC2020Tk2.b("The Hunter AI", null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D3, to2, 6, 0, 65530);
                    to2.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC0459Ek0 abstractC0459Ek0 = (AbstractC0459Ek0) this.R;
                    if (abstractC0459Ek0 == null) {
                        to3.b0(-388318868);
                        to3.r(false);
                    } else {
                        boolean equals3 = abstractC0459Ek0.equals(C0355Dk0.a);
                        Context context = (Context) this.T;
                        C9148zk0 c9148zk0 = (C9148zk0) this.S;
                        if (equals3) {
                            to3.b0(1234401815);
                            RX2.c(new C5703lx2(context, c9148zk0, 0), null, false, null, null, null, null, null, null, AbstractC6560pO.a, to3, 805306368, 510);
                            to3.r(false);
                        } else if (abstractC0459Ek0 instanceof C0043Ak0) {
                            to3.b0(1234411057);
                            to3.b0(1234411543);
                            boolean g4 = to3.g(c9148zk0);
                            Object Q = to3.Q();
                            if (g4 || Q == OO.a) {
                                Q = new C0185Bt2(c9148zk0, 1);
                                to3.l0(Q);
                            }
                            to3.r(false);
                            RX2.c((InterfaceC0439Ef0) Q, null, false, null, null, null, null, null, null, AbstractC6560pO.b, to3, 805306368, 510);
                            to3.r(false);
                        } else if (abstractC0459Ek0 instanceof C0147Bk0) {
                            to3.b0(1234419954);
                            RX2.c(new C5703lx2(context, c9148zk0, 1), null, false, null, null, null, null, null, null, AbstractC6560pO.c, to3, 805306368, 510);
                            to3.r(false);
                        } else {
                            boolean z9 = abstractC0459Ek0 instanceof C0251Ck0;
                            if (z9) {
                                to3.b0(-387376189);
                                to3.b0(1234430278);
                                if (this.Q) {
                                    z2 = z9;
                                    z3 = false;
                                } else {
                                    z2 = z9;
                                    RX2.c(new C6468p1((Context) this.T, (C9148zk0) this.S, (C6675pq2) this.U, this.P, (InterfaceC1367Nd1) this.V, (InterfaceC1367Nd1) this.W), null, false, null, null, null, null, null, null, AbstractC6560pO.d, to3, 805306368, 510);
                                    z3 = false;
                                }
                                to3.r(z3);
                                if (!z2 || ((C0251Ck0) abstractC0459Ek0).b) {
                                    z4 = z3;
                                } else {
                                    z4 = z3;
                                    RX2.c(new XQ((Context) this.T, (C9148zk0) this.S, this.Q, (C6675pq2) this.U, this.P, (InterfaceC1367Nd1) this.W), null, false, null, null, null, null, null, null, AbstractC6560pO.e, to3, 805306368, 510);
                                }
                                to3.r(z4);
                            } else {
                                to3.b0(-386175218);
                                to3.r(false);
                            }
                        }
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8402wl0(AbstractC0459Ek0 abstractC0459Ek0, C9148zk0 c9148zk0, boolean z, Context context, C6675pq2 c6675pq2, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.R = abstractC0459Ek0;
        this.S = c9148zk0;
        this.Q = z;
        this.T = context;
        this.U = c6675pq2;
        this.P = str;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8402wl0(ArrayList arrayList, String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, String str2, String str3, String str4) {
        super(3);
        this.R = arrayList;
        this.P = str;
        this.V = interfaceC0543Ff0;
        this.W = interfaceC0439Ef0;
        this.Q = z;
        this.S = str2;
        this.T = str3;
        this.U = str4;
    }
}
