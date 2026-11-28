package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.content.FileProvider;
import com.getmaya.android.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class TU2 {
    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        GA2 ga2;
        int i3;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        float f;
        int i4;
        int i5;
        TO to2;
        C9113zb1 c9113zb1;
        int i6;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        long j;
        C9113zb1 c9113zb12;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        TO to3;
        C9113zb1 c9113zb13;
        TO to4;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        C7562tO2 c7562tO2;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        int i7;
        InterfaceC1367Nd1 interfaceC1367Nd17;
        InterfaceC1367Nd1 interfaceC1367Nd18;
        boolean z;
        to.d0(-1451404444);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? 32 : 16;
        }
        int i8 = i2;
        if ((i8 & 91) == 18 && to.F()) {
            to.V();
            i3 = i;
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(1288071488);
            Object Q2 = to.Q();
            C7562tO2 c7562tO22 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC6217o03.g(GA2.N, c7562tO22);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(1288073213, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO22);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1288074853, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO22);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1288076698, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g("", c7562tO22);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1288078333, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO22);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(1288080029, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO22);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(1288081789, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO22);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k6;
            to.r(false);
            AbstractC6793qJ2.e(to, new MF1(null, interfaceC1367Nd113, interfaceC1367Nd114, interfaceC1367Nd115, applicationContext), C0589Fq2.a);
            C9113zb1 c9113zb14 = C9113zb1.b;
            float f2 = 18;
            InterfaceC0216Cb1 n = a.n(FY2.e(XT2.d(d.c), FY2.d(0, to, 0, 1)), 22, f2);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i9 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                AbstractC4244g8.n(i9, to, i9, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            GA2 ga22 = (GA2) interfaceC1367Nd19.getValue();
            GA2 ga23 = GA2.R;
            FT2.b(0, to, p13.g(ga22 == ga23 ? R.string.settings_safety_applock_rec_new_heading : R.string.settings_safety_applock_forgot, to));
            float f3 = 14;
            int ordinal = ((GA2) AbstractC4244g8.i(c9113zb14, f3, to, interfaceC1367Nd19)).ordinal();
            C1779Rc1 c1779Rc1 = C1779Rc1.T;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    c9113zb13 = c9113zb14;
                    to4 = to;
                    ga2 = ga23;
                    interfaceC1367Nd15 = interfaceC1367Nd19;
                    i3 = i;
                    interfaceC1367Nd1 = interfaceC1367Nd111;
                    interfaceC1367Nd12 = interfaceC1367Nd110;
                    Object h2 = AbstractC4244g8.h(-465372699, -430654247, to4);
                    if (h2 == c0767Hj0) {
                        h2 = AbstractC6217o03.g("", c7562tO22);
                        to4.l0(h2);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) h2;
                    to4.r(false);
                    String g = p13.g(R.string.settings_safety_applock_rec_licence_how, to4);
                    C6655pl2 v = c1779Rc1.v();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, v, to, 0, 0, 65018);
                    float f4 = 12;
                    String str = (String) AbstractC4244g8.i(c9113zb13, f4, to4, interfaceC1367Nd116);
                    InterfaceC0216Cb1 d = d.d(c9113zb13, 0.9f);
                    to4.b0(-430644269);
                    Object Q3 = to.Q();
                    if (Q3 == c0767Hj0) {
                        Q3 = new C5726m3(interfaceC1367Nd116, interfaceC1367Nd1, 9);
                        to4.l0(Q3);
                    }
                    to4.r(false);
                    AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q3, d, false, false, null, null, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, to, 432, 12582912, 0, 4063224);
                    AbstractC8216w03.a(to4, d.f(c9113zb13, f4));
                    AbstractC6028nG.c(new C1585Pg(interfaceC7329sT, interfaceC1367Nd12, context, applicationContext, interfaceC1367Nd116, interfaceC1367Nd112, interfaceC1367Nd1, interfaceC1367Nd15), d.d(c9113zb13, 0.86f), !b(interfaceC1367Nd12) && (AbstractC2396Xa2.p((String) interfaceC1367Nd116.getValue()) ^ true), null, null, null, null, null, null, LN.d, to, 805306416, 504);
                    to4.r(false);
                } else if (ordinal == 2) {
                    c9113zb13 = c9113zb14;
                    to4 = to;
                    ga2 = ga23;
                    i3 = i;
                    interfaceC1367Nd1 = interfaceC1367Nd111;
                    Object h3 = AbstractC4244g8.h(-464136016, -430615303, to4);
                    if (h3 == c0767Hj0) {
                        h3 = AbstractC6217o03.g("", c7562tO22);
                        to4.l0(h3);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) h3;
                    Object k7 = AbstractC2628Zg2.k(-430613255, to4, false);
                    if (k7 == c0767Hj0) {
                        k7 = AbstractC6217o03.g("", c7562tO22);
                        to4.l0(k7);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd118 = (InterfaceC1367Nd1) k7;
                    to4.r(false);
                    String g2 = p13.g(R.string.settings_safety_applock_rec_account_how, to4);
                    C6655pl2 v2 = c1779Rc1.v();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, v2, to, 0, 0, 65018);
                    float f5 = 12;
                    String str2 = (String) AbstractC4244g8.i(c9113zb13, f5, to4, interfaceC1367Nd117);
                    C6013nC0 c6013nC0 = new C6013nC0(0, null, 6, 0, 123);
                    InterfaceC0216Cb1 d2 = d.d(c9113zb13, 0.9f);
                    to4.b0(-430602539);
                    Object Q4 = to.Q();
                    if (Q4 == c0767Hj0) {
                        Q4 = new C5726m3(interfaceC1367Nd117, interfaceC1367Nd1, 10);
                        to4.l0(Q4);
                    }
                    to4.r(false);
                    AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q4, d2, false, false, null, LN.e, null, null, null, null, null, null, false, null, c6013nC0, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4030392);
                    String str3 = (String) AbstractC4244g8.i(c9113zb13, 8, to4, interfaceC1367Nd118);
                    C4923iq1 c4923iq1 = new C4923iq1();
                    C6013nC0 c6013nC02 = new C6013nC0(0, null, 7, 0, 123);
                    InterfaceC0216Cb1 d3 = d.d(c9113zb13, 0.9f);
                    to4.b0(-430588328);
                    Object Q5 = to.Q();
                    if (Q5 == c0767Hj0) {
                        Q5 = new C5726m3(interfaceC1367Nd118, interfaceC1367Nd1, 11);
                        to4.l0(Q5);
                    }
                    to4.r(false);
                    AbstractC6028nG.i(str3, (InterfaceC0543Ff0) Q5, d3, false, false, null, LN.f, null, null, null, null, null, null, false, c4923iq1, c6013nC02, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4014008);
                    AbstractC8216w03.a(to4, d.f(c9113zb13, f5));
                    interfaceC1367Nd12 = interfaceC1367Nd110;
                    AbstractC6028nG.c(new C3155bn(interfaceC7329sT, interfaceC1367Nd110, applicationContext, interfaceC1367Nd117, interfaceC1367Nd118, interfaceC1367Nd112, interfaceC1367Nd1, interfaceC1367Nd19, context), d.d(c9113zb13, 0.86f), !b(interfaceC1367Nd110) && (AbstractC2396Xa2.p((String) interfaceC1367Nd117.getValue()) ^ true) && ((String) interfaceC1367Nd118.getValue()).length() > 0, null, null, null, null, null, null, AbstractC1416Np2.o(1997097542, to4, new C1689Qg(interfaceC1367Nd110, 17)), to, 805306416, 504);
                    to4.b0(-430552295);
                    Object Q6 = to.Q();
                    if (Q6 == c0767Hj0) {
                        interfaceC1367Nd15 = interfaceC1367Nd19;
                        Q6 = new C3131bh(interfaceC1367Nd1, interfaceC1367Nd15, 9);
                        to4.l0(Q6);
                    } else {
                        interfaceC1367Nd15 = interfaceC1367Nd19;
                    }
                    to4.r(false);
                    RX2.c((InterfaceC0439Ef0) Q6, null, !((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), null, null, null, null, null, null, LN.g, to, 805306374, 506);
                    to4.r(false);
                } else if (ordinal == 3) {
                    ga2 = ga23;
                    i3 = i;
                    Object h4 = AbstractC4244g8.h(-461880332, -430544103, to);
                    if (h4 == c0767Hj0) {
                        c7562tO2 = c7562tO22;
                        h4 = AbstractC6217o03.g("", c7562tO2);
                        to.l0(h4);
                    } else {
                        c7562tO2 = c7562tO22;
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd119 = (InterfaceC1367Nd1) h4;
                    Object k8 = AbstractC2628Zg2.k(-430542183, to, false);
                    if (k8 == c0767Hj0) {
                        k8 = AbstractC6217o03.g("", c7562tO2);
                        to.l0(k8);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd120 = (InterfaceC1367Nd1) k8;
                    Object k9 = AbstractC2628Zg2.k(-430540039, to, false);
                    if (k9 == c0767Hj0) {
                        k9 = AbstractC6217o03.g("", c7562tO2);
                        to.l0(k9);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd121 = (InterfaceC1367Nd1) k9;
                    Object k10 = AbstractC2628Zg2.k(-430538116, to, false);
                    if (k10 == c0767Hj0) {
                        k10 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                        to.l0(k10);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd122 = (InterfaceC1367Nd1) k10;
                    to.r(false);
                    String g3 = p13.g(R.string.settings_safety_applock_rec_code_how, to);
                    C6655pl2 v3 = c1779Rc1.v();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, v3, to, 0, 0, 65018);
                    float f6 = 12;
                    String str4 = (String) AbstractC4244g8.i(c9113zb14, f6, to, interfaceC1367Nd119);
                    boolean z2 = !((Boolean) interfaceC1367Nd122.getValue()).booleanValue();
                    C6013nC0 c6013nC03 = new C6013nC0(0, null, 6, 0, 123);
                    InterfaceC0216Cb1 d4 = d.d(c9113zb14, 0.9f);
                    to.b0(-430527403);
                    Object Q7 = to.Q();
                    if (Q7 == c0767Hj0) {
                        interfaceC1367Nd16 = interfaceC1367Nd111;
                        Q7 = new C5726m3(interfaceC1367Nd119, interfaceC1367Nd16, 6);
                        to.l0(Q7);
                    } else {
                        interfaceC1367Nd16 = interfaceC1367Nd111;
                    }
                    to.r(false);
                    InterfaceC1367Nd1 interfaceC1367Nd123 = interfaceC1367Nd16;
                    AbstractC6028nG.i(str4, (InterfaceC0543Ff0) Q7, d4, z2, false, null, LN.h, null, null, null, null, null, null, false, null, c6013nC03, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4030384);
                    if (((Boolean) AbstractC4244g8.i(c9113zb14, 10, to, interfaceC1367Nd122)).booleanValue()) {
                        i7 = 10;
                        to.b0(-460000089);
                        String str5 = (String) interfaceC1367Nd120.getValue();
                        C6013nC0 c6013nC04 = new C6013nC0(0, null, 3, 0, 123);
                        InterfaceC0216Cb1 d5 = d.d(c9113zb14, 0.9f);
                        to.b0(-430479564);
                        Object Q8 = to.Q();
                        if (Q8 == c0767Hj0) {
                            interfaceC1367Nd17 = interfaceC1367Nd123;
                            interfaceC1367Nd18 = interfaceC1367Nd120;
                            Q8 = new C5726m3(interfaceC1367Nd18, interfaceC1367Nd17, 7);
                            to.l0(Q8);
                        } else {
                            interfaceC1367Nd17 = interfaceC1367Nd123;
                            interfaceC1367Nd18 = interfaceC1367Nd120;
                        }
                        to.r(false);
                        InterfaceC1367Nd1 interfaceC1367Nd124 = interfaceC1367Nd18;
                        interfaceC1367Nd1 = interfaceC1367Nd17;
                        AbstractC6028nG.i(str5, (InterfaceC0543Ff0) Q8, d5, false, false, null, LN.j, null, null, null, null, null, null, false, null, c6013nC04, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4030392);
                        String str6 = (String) AbstractC4244g8.i(c9113zb14, 8, to, interfaceC1367Nd121);
                        C4923iq1 c4923iq12 = new C4923iq1();
                        C6013nC0 c6013nC05 = new C6013nC0(0, null, 7, 0, 123);
                        InterfaceC0216Cb1 d6 = d.d(c9113zb14, 0.9f);
                        to.b0(-430464389);
                        Object Q9 = to.Q();
                        if (Q9 == c0767Hj0) {
                            Q9 = new C5726m3(interfaceC1367Nd121, interfaceC1367Nd1, 8);
                            to.l0(Q9);
                        }
                        to.r(false);
                        AbstractC6028nG.i(str6, (InterfaceC0543Ff0) Q9, d6, false, false, null, LN.k, null, null, null, null, null, null, false, c4923iq12, c6013nC05, null, true, 0, 0, null, null, to, 1573296, 12779520, 0, 4014008);
                        AbstractC8216w03.a(to, d.f(c9113zb14, f6));
                        AbstractC6028nG.c(new C4659hn(interfaceC7329sT, interfaceC1367Nd110, applicationContext, interfaceC1367Nd119, interfaceC1367Nd124, interfaceC1367Nd121, interfaceC1367Nd112, interfaceC1367Nd1, interfaceC1367Nd19, context), d.d(c9113zb14, 0.86f), !b(interfaceC1367Nd110) && (AbstractC2396Xa2.p((String) interfaceC1367Nd124.getValue()) ^ true) && ((String) interfaceC1367Nd121.getValue()).length() >= 6, null, null, null, null, null, null, LN.l, to, 805306416, 504);
                        z = false;
                        to.r(false);
                    } else {
                        to.b0(-461016858);
                        AbstractC6028nG.c(new C4316gQ(interfaceC7329sT, interfaceC1367Nd110, applicationContext, interfaceC1367Nd119, context, interfaceC1367Nd122, interfaceC1367Nd123), d.d(c9113zb14, 0.86f), !b(interfaceC1367Nd110) && (AbstractC2396Xa2.p((String) interfaceC1367Nd119.getValue()) ^ true), null, null, null, null, null, null, LN.i, to, 805306416, 504);
                        to.r(false);
                        i7 = 10;
                        interfaceC1367Nd1 = interfaceC1367Nd123;
                        z = false;
                    }
                    to.r(z);
                    to2 = to;
                    c9113zb1 = c9113zb14;
                    i6 = i7;
                    interfaceC1367Nd12 = interfaceC1367Nd110;
                    interfaceC1367Nd13 = interfaceC1367Nd19;
                } else if (ordinal != 4) {
                    to.b0(-457371320);
                    to.r(false);
                    c9113zb1 = c9113zb14;
                    ga2 = ga23;
                    i6 = 10;
                    interfaceC1367Nd13 = interfaceC1367Nd19;
                    to2 = to;
                    i3 = i;
                    interfaceC1367Nd1 = interfaceC1367Nd111;
                    interfaceC1367Nd12 = interfaceC1367Nd110;
                } else {
                    to.b0(-458208661);
                    String g4 = p13.g(R.string.settings_safety_applock_rec_new_intro, to);
                    C6655pl2 v4 = c1779Rc1.v();
                    C1589Ph.a.a();
                    ga2 = ga23;
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, v4, to, 0, 0, 65018);
                    AbstractC8216w03.a(to, d.f(c9113zb14, f3));
                    AbstractC3940ev1.b(b(interfaceC1367Nd110), new C4021fF(interfaceC7329sT, interfaceC1367Nd110, applicationContext, interfaceC0439Ef0, context, interfaceC1367Nd112, interfaceC1367Nd111), false, to, 0);
                    to.r(false);
                    i3 = i;
                    interfaceC1367Nd13 = interfaceC1367Nd19;
                    interfaceC1367Nd1 = interfaceC1367Nd111;
                    interfaceC1367Nd12 = interfaceC1367Nd110;
                    i6 = 10;
                    c9113zb1 = c9113zb14;
                    to2 = to;
                }
                to2 = to4;
                c9113zb1 = c9113zb13;
                interfaceC1367Nd13 = interfaceC1367Nd15;
                i6 = 10;
            } else {
                ga2 = ga23;
                i3 = i;
                interfaceC1367Nd1 = interfaceC1367Nd111;
                interfaceC1367Nd12 = interfaceC1367Nd110;
                to.b0(-467485163);
                String g5 = p13.g(R.string.settings_safety_applock_rec_intro, to);
                C6655pl2 v5 = c1779Rc1.v();
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, v5, to, 0, 0, 65018);
                String h5 = IB0.h(c9113zb14, 16, to, R.string.settings_safety_applock_finger_title, to);
                String g6 = p13.g(R.string.settings_safety_applock_finger_sub, to);
                String g7 = p13.g(R.string.settings_safety_common_cancel, to);
                to.b0(-430707807);
                if (((Boolean) interfaceC1367Nd115.getValue()).booleanValue()) {
                    f = 0.86f;
                    AbstractC6028nG.c(new C3155bn(context, h5, g6, g7, interfaceC7329sT, interfaceC1367Nd112, interfaceC1367Nd1, applicationContext, interfaceC1367Nd19), d.d(c9113zb14, 0.86f), false, null, null, null, null, null, null, LN.a, to, 805306416, 508);
                    i4 = 10;
                    AbstractC8216w03.a(to, d.f(c9113zb14, 10));
                } else {
                    f = 0.86f;
                    i4 = 10;
                }
                to.r(false);
                to.b0(-430687876);
                if (((Boolean) interfaceC1367Nd113.getValue()).booleanValue()) {
                    to.b0(-430686180);
                    Object Q10 = to.Q();
                    if (Q10 == c0767Hj0) {
                        Q10 = new C3131bh(interfaceC1367Nd1, interfaceC1367Nd19, 10);
                        to.l0(Q10);
                    }
                    to.r(false);
                    i5 = i4;
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q10, d.d(c9113zb14, f), false, null, null, null, null, null, null, LN.b, to, 805306422, 508);
                    AbstractC8216w03.a(to, d.f(c9113zb14, i5));
                } else {
                    i5 = i4;
                }
                Object k11 = AbstractC2628Zg2.k(-430676420, to, false);
                if (k11 == c0767Hj0) {
                    k11 = new C3131bh(interfaceC1367Nd1, interfaceC1367Nd19, 11);
                    to.l0(k11);
                }
                to.r(false);
                AbstractC6028nG.g((InterfaceC0439Ef0) k11, d.d(c9113zb14, 0.86f), false, null, null, null, null, null, null, LN.c, to, 805306422, 508);
                to.b0(-430669794);
                if (!((Boolean) interfaceC1367Nd114.getValue()).booleanValue()) {
                    String h6 = IB0.h(c9113zb14, 4, to, R.string.settings_safety_applock_rec_not_linked, to);
                    C6655pl2 D = C1779Rc1.D();
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, D, to, 0, 0, 65018);
                }
                to.r(false);
                AbstractC8216w03.a(to, d.f(c9113zb14, f2));
                to2 = to;
                c9113zb1 = c9113zb14;
                i6 = i5;
                interfaceC1367Nd13 = interfaceC1367Nd19;
                AbstractC5106jZ2.a(p13.g(R.string.settings_safety_applock_rec_last_resort, to), null, EnumC2685Zv.O, to, 384, 2);
                to2.r(false);
            }
            String str7 = (String) interfaceC1367Nd1.getValue();
            to2.b0(-430395184);
            if (str7 == null) {
                to3 = to2;
                c9113zb12 = c9113zb1;
                interfaceC1367Nd14 = interfaceC1367Nd13;
            } else {
                AbstractC8216w03.a(to2, d.f(c9113zb1, i6));
                C6655pl2 y = c1779Rc1.y();
                if (((GA2) interfaceC1367Nd13.getValue()) == GA2.Q) {
                    C1589Ph.a.a();
                    j = C1589Ph.c().q;
                } else {
                    C1589Ph.a.a();
                    j = C1589Ph.c().o;
                }
                c9113zb12 = c9113zb1;
                interfaceC1367Nd14 = interfaceC1367Nd13;
                to3 = to2;
                AbstractC2020Tk2.b(str7, null, j, 0L, null, C3370ce0.T, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, y, to, 196608, 0, 64986);
            }
            if (((GA2) AT0.c(to3, false, -430386948, interfaceC1367Nd14)) != ga2) {
                AbstractC8216w03.a(to3, d.f(c9113zb12, 12));
                to3.b0(-430383940);
                boolean z3 = (i8 & 112) == 32;
                Object Q11 = to.Q();
                if (z3 || Q11 == c0767Hj0) {
                    Q11 = new C90(interfaceC0439Ef02, interfaceC1367Nd1, interfaceC1367Nd14, 2);
                    to3.l0(Q11);
                }
                to3.r(false);
                RX2.c((InterfaceC0439Ef0) Q11, null, !b(interfaceC1367Nd12), null, null, null, null, null, null, LN.m, to, 805306368, 506);
            }
            to3.r(false);
            to3.r(true);
        }
        C5276kF1 v6 = to.v();
        if (v6 != null) {
            v6.d = new C7475t3(interfaceC0439Ef0, interfaceC0439Ef02, i3, 9);
        }
    }

    public static final boolean b(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final void c(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z) {
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
    }

    public static final String d(Context context, KF1 kf1) {
        int i;
        switch (kf1.ordinal()) {
            case 0:
                i = R.string.settings_safety_applock_rec_ok;
                break;
            case 1:
                i = R.string.settings_safety_applock_rec_other_account;
                break;
            case 2:
                i = R.string.settings_safety_applock_rec_wrong;
                break;
            case 3:
                i = R.string.settings_safety_applock_rec_offline;
                break;
            case 4:
                i = R.string.settings_safety_applock_rec_server;
                break;
            case 5:
                i = R.string.settings_safety_applock_rec_busy;
                break;
            case 6:
                i = R.string.settings_safety_applock_rec_not_linked;
                break;
            default:
                throw new RuntimeException();
        }
        return AbstractC8320wQ2.h(context, i, new Object[0]);
    }

    public static final void e(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, String str) {
        interfaceC1367Nd1.setValue(str);
        interfaceC1367Nd12.setValue(null);
        File file = W5.a;
        W5.c("APPLOCK recovery proved via=".concat(str));
        KX2.d(interfaceC7329sT, null, 0, new TF1(context, null), 3);
        interfaceC1367Nd13.setValue(GA2.R);
    }

    public static C1727Qp1 f(Context context) {
        String c;
        List<O71> s = Z71.r.l(context).s();
        ArrayList f = OC.k.v(context).f();
        List<V90> a = C3354ca0.e.l(context).a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("format", "maya-backup");
        jSONObject.put("version", 1);
        jSONObject.put("createdAt", System.currentTimeMillis());
        jSONObject.put("device", "android");
        jSONObject.put("appVersion", "5.2.67");
        JSONArray jSONArray = new JSONArray();
        for (O71 o71 : s) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", o71.a);
            jSONObject2.put("text", o71.b);
            jSONObject2.put("category", o71.c);
            jSONObject2.put("createdAt", o71.d);
            if (o71.e.length() > 0) {
                jSONObject2.put("source", o71.e);
            }
            jSONObject2.put("type", o71.f);
            jSONObject2.put("importance", o71.g);
            jSONObject2.put("origin", o71.h);
            jSONObject2.put("updatedAt", o71.i);
            jSONObject2.put("lastUsedAt", o71.j);
            jSONObject2.put("useCount", o71.k);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("memories", jSONArray);
        G81 m = G81.o.m(context);
        synchronized (m.e) {
            C5186jt2 h = m.h();
            c = h.b() ? null : HE1.c(C5186jt2.a(h, null, null, null, null, null, 47), System.currentTimeMillis());
        }
        if (c != null) {
            jSONObject.put("memoryV3", new JSONObject(c));
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = f.iterator();
        while (it.hasNext()) {
            FS fs = (FS) it.next();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", fs.a);
            jSONObject3.put("title", fs.b);
            JSONArray jSONArray3 = new JSONArray();
            for (PC pc : fs.c) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("m", pc.a);
                jSONObject4.put("t", pc.b);
                jSONObject4.put("at", pc.c);
                jSONArray3.put(jSONObject4);
            }
            jSONObject3.put("lines", jSONArray3);
            jSONArray2.put(jSONObject3);
        }
        jSONObject.put("conversations", jSONArray2);
        JSONArray jSONArray4 = new JSONArray();
        for (V90 v90 : a) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("name", v90.b);
            jSONObject5.put("number", v90.c);
            jSONObject5.put("priority", v90.d);
            jSONObject5.put("isSos", v90.e);
            jSONObject5.put("sms", v90.f);
            jSONObject5.put("whatsapp", v90.g);
            jSONObject5.put("call", v90.h);
            jSONArray4.put(jSONObject5);
        }
        jSONObject.put("favorites", jSONArray4);
        return new C1727Qp1(jSONObject.toString(2), new C0990Jn(s.size(), f.size(), a.size(), System.currentTimeMillis(), "5.2.67"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x0020, code lost:
    
        if (r7 >= 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0216, code lost:
    
        if (r3.j(defpackage.C5186jt2.a(r8, null, null, null, null, null, 47)) != false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC0886In g(Context context, Uri uri) {
        Long l;
        int i;
        int i2;
        FS fs;
        JSONArray optJSONArray;
        PC pc;
        JSONArray jSONArray;
        C8954yy0 c8954yy0;
        Object rk1;
        int size;
        int i3;
        ArrayList arrayList;
        ArrayList arrayList2;
        try {
            AssetFileDescriptor openAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
            if (openAssetFileDescriptor != null) {
                try {
                    long length = openAssetFileDescriptor.getLength();
                    PZ2.s(openAssetFileDescriptor, null);
                    l = Long.valueOf(length);
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        l = null;
        if (l != null) {
            long longValue = l.longValue();
            if (longValue > 33554432) {
                return k(longValue);
            }
        }
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                return new C0678Gn("File padhi nahi ja saki.");
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
                byte[] bArr = new byte[65536];
                while (true) {
                    int read = openInputStream.read(bArr);
                    if (read < 0) {
                        String str = new String(byteArrayOutputStream.toByteArray(), GC.a);
                        PZ2.s(openInputStream, null);
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            if (!TX2.b(jSONObject.optString("format"), "maya-backup")) {
                                return new C0678Gn("Ye Maya ki backup file nahi hai — sahi file chuno.");
                            }
                            int i4 = 1;
                            if (jSONObject.optInt("version", 1) > 1) {
                                return new C0678Gn("Ye backup Maya ke naye version ka hai — pehle app update karo, fir restore karo.");
                            }
                            JSONArray optJSONArray2 = jSONObject.optJSONArray("memories");
                            if (optJSONArray2 == null) {
                                optJSONArray2 = new JSONArray();
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int length2 = optJSONArray2.length();
                            int i5 = 0;
                            while (i5 < length2) {
                                JSONObject optJSONObject = optJSONArray2.optJSONObject(i5);
                                if (optJSONObject != null) {
                                    String k = AbstractC8195vw.k("text", optJSONObject);
                                    if (k.length() != 0) {
                                        long optLong = optJSONObject.optLong("id");
                                        i3 = length2;
                                        long optLong2 = optJSONObject.optLong("createdAt", System.currentTimeMillis());
                                        String optString = optJSONObject.optString("category", "general");
                                        if (optString.length() == 0) {
                                            optString = "general";
                                        }
                                        int l2 = BU2.l(optJSONObject.optInt("importance", 2), i4, 3);
                                        String optString2 = optJSONObject.optString("type", "");
                                        if (optString2.length() == 0) {
                                            optString2 = AbstractC4997j81.a(optString, k);
                                        }
                                        String str2 = optString2;
                                        String optString3 = optJSONObject.optString("origin", "");
                                        if (optString3.length() == 0) {
                                            optString3 = "explicit";
                                        }
                                        String str3 = optString3;
                                        if (optLong != 0) {
                                            arrayList = arrayList3;
                                        } else {
                                            arrayList = arrayList3;
                                            optLong = System.currentTimeMillis() + i5;
                                        }
                                        String str4 = optString;
                                        arrayList2 = arrayList;
                                        arrayList2.add(new O71(optLong, k, str4, optLong2, optJSONObject.optString("source", ""), str2, l2, str3, optJSONObject.optLong("updatedAt", optLong2), optJSONObject.optLong("lastUsedAt", optLong2), optJSONObject.optInt("useCount", 0), null, 0L, null, 260096));
                                        i5++;
                                        arrayList3 = arrayList2;
                                        length2 = i3;
                                        i4 = 1;
                                    }
                                }
                                arrayList2 = arrayList3;
                                i3 = length2;
                                i5++;
                                arrayList3 = arrayList2;
                                length2 = i3;
                                i4 = 1;
                            }
                            ArrayList arrayList4 = arrayList3;
                            int c = arrayList4.isEmpty() ^ true ? Z71.r.l(context).c(arrayList4, M30.N) : 0;
                            JSONObject optJSONObject2 = jSONObject.optJSONObject("memoryV3");
                            if (optJSONObject2 != null) {
                                G81 m = G81.o.m(context);
                                try {
                                    rk1 = HE1.a(optJSONObject2.toString());
                                } catch (Throwable th) {
                                    rk1 = new RK1(th);
                                }
                                if (rk1 instanceof RK1) {
                                    rk1 = null;
                                }
                                C5186jt2 c5186jt2 = (C5186jt2) rk1;
                                if (c5186jt2 == null) {
                                    size = 0;
                                } else {
                                    synchronized (m.e) {
                                        C5186jt2 h = m.h();
                                        C5186jt2 x = AbstractC7074rR2.x(h, c5186jt2);
                                        size = (!TX2.b(x.a, h.a) ? 1 : 0) + (x.b.size() - h.b.size()) + (x.d.size() - h.d.size());
                                        if (!x.equals(h)) {
                                        }
                                        size = 0;
                                    }
                                    m.k();
                                }
                                c += size;
                            }
                            JSONArray optJSONArray3 = jSONObject.optJSONArray("conversations");
                            if (optJSONArray3 == null) {
                                optJSONArray3 = new JSONArray();
                            }
                            ArrayList arrayList5 = new ArrayList();
                            int length3 = optJSONArray3.length();
                            for (int i6 = 0; i6 < length3; i6++) {
                                JSONObject optJSONObject3 = optJSONArray3.optJSONObject(i6);
                                if (optJSONObject3 != null && (optJSONArray = optJSONObject3.optJSONArray("lines")) != null) {
                                    C9204zy0 v = BU2.v(0, optJSONArray.length());
                                    ArrayList arrayList6 = new ArrayList();
                                    C8954yy0 it = v.iterator();
                                    while (it.P) {
                                        JSONObject optJSONObject4 = optJSONArray.optJSONObject(it.a());
                                        if (optJSONObject4 != null) {
                                            String optString4 = optJSONObject4.optString("t");
                                            if (!AbstractC2396Xa2.p(optString4)) {
                                                jSONArray = optJSONArray;
                                                c8954yy0 = it;
                                                pc = new PC(optJSONObject4.optLong("at"), optString4, optJSONObject4.optBoolean("m"));
                                                if (pc == null) {
                                                    arrayList6.add(pc);
                                                }
                                                optJSONArray = jSONArray;
                                                it = c8954yy0;
                                            }
                                        }
                                        jSONArray = optJSONArray;
                                        c8954yy0 = it;
                                        pc = null;
                                        if (pc == null) {
                                        }
                                        optJSONArray = jSONArray;
                                        it = c8954yy0;
                                    }
                                    if (!arrayList6.isEmpty()) {
                                        arrayList5.add(new FS(optJSONObject3.optLong("id"), optJSONObject3.optString("title"), arrayList6));
                                    }
                                }
                            }
                            if (!arrayList5.isEmpty()) {
                                OC v2 = OC.k.v(context);
                                synchronized (v2) {
                                    try {
                                        v2.c();
                                        Iterable iterable = (Iterable) v2.g.getValue();
                                        int e = CP0.e(UK.t(iterable, 10));
                                        if (e < 16) {
                                            e = 16;
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
                                        for (Object obj : iterable) {
                                            linkedHashMap.put(Long.valueOf(((FS) obj).a), obj);
                                        }
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                                        Iterator it2 = arrayList5.iterator();
                                        i2 = 0;
                                        while (it2.hasNext()) {
                                            FS fs2 = (FS) it2.next();
                                            if (fs2.a != 0 && !fs2.c.isEmpty()) {
                                                long j = fs2.a;
                                                if (j != v2.i && ((fs = (FS) linkedHashMap2.get(Long.valueOf(j))) == null || fs2.c.size() > fs.c.size())) {
                                                    linkedHashMap2.put(Long.valueOf(fs2.a), fs2);
                                                    i2++;
                                                }
                                            }
                                        }
                                        if (i2 > 0) {
                                            M92 m92 = v2.g;
                                            List l0 = SK.l0(SK.k0(linkedHashMap2.values(), new C6108na(18)), 50);
                                            m92.getClass();
                                            m92.j(null, l0);
                                            v2.e();
                                        }
                                    } finally {
                                    }
                                }
                                i = i2;
                            } else {
                                i = 0;
                            }
                            JSONArray optJSONArray4 = jSONObject.optJSONArray("favorites");
                            if (optJSONArray4 == null) {
                                optJSONArray4 = new JSONArray();
                            }
                            C3354ca0 l3 = C3354ca0.e.l(context);
                            int length4 = optJSONArray4.length();
                            int i7 = 0;
                            for (int i8 = 0; i8 < length4; i8++) {
                                JSONObject optJSONObject5 = optJSONArray4.optJSONObject(i8);
                                if (optJSONObject5 != null) {
                                    String k2 = AbstractC8195vw.k("name", optJSONObject5);
                                    String k3 = AbstractC8195vw.k("number", optJSONObject5);
                                    if (k2.length() != 0 && k3.length() != 0) {
                                        l3.h(k2, k3, optJSONObject5.optInt("priority", 5), optJSONObject5.optBoolean("isSos", true), optJSONObject5.optBoolean("sms", true), optJSONObject5.optBoolean("whatsapp", true), optJSONObject5.optBoolean("call", true));
                                        i7++;
                                    }
                                }
                            }
                            return new C0782Hn(new C0990Jn(c, i, i7, jSONObject.optLong("createdAt"), jSONObject.optString("appVersion")));
                        } catch (Exception unused2) {
                            return new C0678Gn("Ye Maya ki backup file nahi lag rahi (JSON galat hai).");
                        }
                    }
                    if (byteArrayOutputStream.size() + read > 33554432) {
                        C0678Gn k4 = k(byteArrayOutputStream.size() + read);
                        PZ2.s(openInputStream, null);
                        return k4;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Exception e2) {
            return new C0678Gn(AbstractC5894mj.s("File padhne me dikkat: ", e2.getMessage()));
        } catch (OutOfMemoryError unused3) {
            return new C0678Gn("File itni badi hai ki khul nahi paayi — sahi backup file chuno.");
        }
    }

    public static C1727Qp1 j(Context context) {
        try {
            C1727Qp1 f = f(context);
            String str = (String) f.N;
            C0990Jn c0990Jn = (C0990Jn) f.O;
            File file = new File(context.getCacheDir(), "backups");
            file.mkdirs();
            File file2 = new File(file, "maya-backup-" + new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()) + ".json");
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file3 : listFiles) {
                    if (!TX2.b(file3, file2)) {
                        file3.delete();
                    }
                }
            }
            AbstractC1250Ma0.o(file2, str);
            Uri d = FileProvider.d(context, context.getPackageName() + ".fileprovider", file2);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/json");
            intent.putExtra("android.intent.extra.STREAM", d);
            intent.putExtra("android.intent.extra.SUBJECT", file2.getName());
            intent.addFlags(1);
            Intent createChooser = Intent.createChooser(intent, "Maya backup bhejo");
            createChooser.addFlags(268435456);
            return new C1727Qp1(createChooser, c0990Jn);
        } catch (Exception unused) {
            return null;
        }
    }

    public static C0678Gn k(long j) {
        return new C0678Gn(AbstractC1815Rl1.f(j / 1048576, "Ye file ", " MB ki hai — Maya ka backup itna bada nahi hota. Lagta hai galat file chun li; .json wali backup file chuno."));
    }

    public static AbstractC0886In l(Context context, Uri uri) {
        try {
            C1727Qp1 f = f(context);
            String str = (String) f.N;
            C0990Jn c0990Jn = (C0990Jn) f.O;
            OutputStream openOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
            if (openOutputStream == null) {
                return new C0678Gn("File likhne ke liye khul nahi paayi.");
            }
            try {
                openOutputStream.write(str.getBytes(GC.a));
                openOutputStream.flush();
                PZ2.s(openOutputStream, null);
                return new C0782Hn(c0990Jn);
            } finally {
            }
        } catch (Exception e) {
            return new C0678Gn(AbstractC5894mj.s("Backup save nahi ho paaya: ", e.getMessage()));
        }
    }

    public static String m(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = objArr.length;
            if (i3 >= length) {
                break;
            }
            Object obj = objArr[i3];
            if (obj == null) {
                i = "null";
            } else {
                try {
                    i = obj.toString();
                } catch (Exception e) {
                    String j = AbstractC3830eU.j(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(j), (Throwable) e);
                    i = AT0.i("<", j, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i3] = i;
            i3++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i4 = 0;
        while (true) {
            length2 = objArr.length;
            if (i2 >= length2 || (indexOf = str.indexOf("%s", i4)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i4, indexOf);
            sb.append(objArr[i2]);
            i4 = indexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i4, str.length());
        if (i2 < length2) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public abstract void h(InterfaceC7188ru0 interfaceC7188ru0);

    public abstract void i(C4182ft0 c4182ft0);
}
