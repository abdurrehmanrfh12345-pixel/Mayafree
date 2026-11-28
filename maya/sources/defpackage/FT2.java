package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class FT2 {
    /* JADX WARN: Removed duplicated region for block: B:110:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, String str, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, TO to, int i, int i2) {
        int i3;
        String str2;
        int i4;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i5;
        Object Q;
        C0767Hj0 c0767Hj0;
        Object k;
        Object Q2;
        boolean z2;
        TO to2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        String str3;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        boolean z3;
        to.d0(-797705497);
        if ((i & 14) == 0) {
            i3 = (to.i(interfaceC0543Ff0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i3 | 48;
        int i7 = i2 & 4;
        if (i7 != 0) {
            i6 = i3 | 432;
        } else if ((i & 896) == 0) {
            str2 = str;
            i6 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i6 |= 3072;
            } else if ((i & 7168) == 0) {
                interfaceC0439Ef02 = interfaceC0439Ef0;
                i6 |= to.i(interfaceC0439Ef02) ? 2048 : 1024;
                i5 = i6 | 24576;
                if ((46811 & i5) == 9362 || !to.F()) {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    String str4 = i7 != 0 ? null : str2;
                    InterfaceC0439Ef0 interfaceC0439Ef04 = i4 != 0 ? null : interfaceC0439Ef02;
                    Context applicationContext = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                    to.b0(-689162063);
                    Q = to.Q();
                    c0767Hj0 = OO.a;
                    if (Q == c0767Hj0) {
                        Q = C2313Wg.b.s(applicationContext);
                        to.l0(Q);
                    }
                    C2313Wg c2313Wg = (C2313Wg) Q;
                    k = AbstractC2628Zg2.k(-689160335, to, false);
                    if (k == c0767Hj0) {
                        k = AbstractC6217o03.g(EnumC7113rb1.N, C7562tO2.d0);
                        to.l0(k);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
                    to.r(false);
                    FillElement fillElement = d.c;
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    ZK zk = new ZK(C1589Ph.c().f);
                    c1589Ph.a();
                    InterfaceC0216Cb1 a = a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6);
                    to.b0(-689152269);
                    Q2 = to.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = AbstractC6454oy.b(to);
                    }
                    to.r(false);
                    InterfaceC0216Cb1 d = a.d(a, (C7121rd1) Q2, null, false, null, null, C7711u.n0, 28);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i8 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, d);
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
                    YQ2.c(to, JO.f, e);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to, i8, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    int ordinal = ((EnumC7113rb1) interfaceC1367Nd1.getValue()).ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            to.b0(-288531322);
                            to.b0(-288530174);
                            boolean z4 = (i5 & 14) == 4;
                            Object Q3 = to.Q();
                            if (z4 || Q3 == c0767Hj0) {
                                Q3 = new C4475h3(4, interfaceC0543Ff0);
                                to.l0(Q3);
                            }
                            InterfaceC0439Ef0 interfaceC0439Ef05 = (InterfaceC0439Ef0) Q3;
                            Object k2 = AbstractC2628Zg2.k(-288528578, to, false);
                            if (k2 == c0767Hj0) {
                                k2 = new r(interfaceC1367Nd1, 11);
                                to.l0(k2);
                            }
                            to.r(false);
                            f(interfaceC0439Ef05, (InterfaceC0439Ef0) k2, to, 48);
                            to.r(false);
                        } else if (ordinal == 2) {
                            to.b0(-355149537);
                            String g = p13.g(R.string.settings_safety_applock_what_maya, to);
                            String g2 = p13.g(R.string.settings_safety_applock_use_maya_pin, to);
                            to.b0(-288544575);
                            boolean z5 = (i5 & 14) == 4;
                            Object Q4 = to.Q();
                            if (z5 || Q4 == c0767Hj0) {
                                Q4 = new C4475h3(2, interfaceC0543Ff0);
                                to.l0(Q4);
                            }
                            InterfaceC0439Ef0 interfaceC0439Ef06 = (InterfaceC0439Ef0) Q4;
                            Object k3 = AbstractC2628Zg2.k(-288542946, to, false);
                            if (k3 == c0767Hj0) {
                                k3 = new r(interfaceC1367Nd1, 8);
                                to.l0(k3);
                            }
                            InterfaceC0439Ef0 interfaceC0439Ef07 = (InterfaceC0439Ef0) k3;
                            Object k4 = AbstractC2628Zg2.k(-288541410, to, false);
                            if (k4 == c0767Hj0) {
                                k4 = new r(interfaceC1367Nd1, 9);
                                to.l0(k4);
                            }
                            to.r(false);
                            AbstractC6996r80.a(g, "all", interfaceC0439Ef06, interfaceC0439Ef07, null, str4, (InterfaceC0439Ef0) k4, g2, to, (458752 & (i5 << 9)) | 1575984, 16);
                            to.r(false);
                        } else if (ordinal != 3) {
                            to.b0(-354030313);
                            to.r(false);
                        } else {
                            to.b0(-288536401);
                            to.b0(-288535067);
                            boolean z6 = (i5 & 14) == 4;
                            Object Q5 = to.Q();
                            if (z6 || Q5 == c0767Hj0) {
                                Q5 = new C4475h3(3, interfaceC0543Ff0);
                                to.l0(Q5);
                            }
                            InterfaceC0439Ef0 interfaceC0439Ef08 = (InterfaceC0439Ef0) Q5;
                            Object k5 = AbstractC2628Zg2.k(-288533378, to, false);
                            if (k5 == c0767Hj0) {
                                k5 = new r(interfaceC1367Nd1, 10);
                                to.l0(k5);
                            }
                            to.r(false);
                            TU2.a(interfaceC0439Ef08, (InterfaceC0439Ef0) k5, to, 48);
                            to.r(false);
                        }
                        z2 = true;
                        to2 = to;
                    } else {
                        Object h2 = AbstractC4244g8.h(-288526353, -288520800, to);
                        if (h2 == c0767Hj0) {
                            h2 = new r(interfaceC1367Nd1, 12);
                            to.l0(h2);
                        }
                        InterfaceC0439Ef0 interfaceC0439Ef09 = (InterfaceC0439Ef0) h2;
                        Object k6 = AbstractC2628Zg2.k(-288519265, to, false);
                        if (k6 == c0767Hj0) {
                            k6 = new r(interfaceC1367Nd1, 13);
                            to.l0(k6);
                        }
                        InterfaceC0439Ef0 interfaceC0439Ef010 = (InterfaceC0439Ef0) k6;
                        Object k7 = AbstractC2628Zg2.k(-288517694, to, false);
                        if (k7 == c0767Hj0) {
                            k7 = new r(interfaceC1367Nd1, 7);
                            to.l0(k7);
                        }
                        to.r(false);
                        z2 = true;
                        to2 = to;
                        d(c2313Wg, str4, true, interfaceC0543Ff0, interfaceC0439Ef09, interfaceC0439Ef010, (InterfaceC0439Ef0) k7, interfaceC0439Ef04, to, ((i5 >> 3) & 112) | 1794056 | ((i5 >> 6) & 896) | ((i5 << 9) & 7168) | ((i5 << 12) & 29360128));
                        to2.r(false);
                    }
                    to2.r(z2);
                    interfaceC0216Cb12 = c9113zb1;
                    str3 = str4;
                    interfaceC0439Ef03 = interfaceC0439Ef04;
                    z3 = true;
                } else {
                    to.V();
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    z3 = z;
                    str3 = str2;
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C8381wg(interfaceC0543Ff0, interfaceC0216Cb12, str3, interfaceC0439Ef03, z3, i, i2);
                    return;
                }
                return;
            }
            interfaceC0439Ef02 = interfaceC0439Ef0;
            i5 = i6 | 24576;
            if ((46811 & i5) == 9362) {
            }
            C9113zb1 c9113zb12 = C9113zb1.b;
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            Context applicationContext2 = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            to.b0(-689162063);
            Q = to.Q();
            c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
            }
            C2313Wg c2313Wg2 = (C2313Wg) Q;
            k = AbstractC2628Zg2.k(-689160335, to, false);
            if (k == c0767Hj0) {
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            to.r(false);
            FillElement fillElement2 = d.c;
            C1589Ph c1589Ph2 = C1589Ph.a;
            c1589Ph2.a();
            ZK zk2 = new ZK(C1589Ph.c().f);
            c1589Ph2.a();
            InterfaceC0216Cb1 a2 = a.a(fillElement2, UG.g0(TK.m(zk2, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6);
            to.b0(-689152269);
            Q2 = to.Q();
            if (Q2 == c0767Hj0) {
            }
            to.r(false);
            InterfaceC0216Cb1 d2 = a.d(a2, (C7121rd1) Q2, null, false, null, null, C7711u.n0, 28);
            I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
            int i82 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, d2);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        str2 = str;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        i5 = i6 | 24576;
        if ((46811 & i5) == 9362) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        Context applicationContext22 = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
        to.b0(-689162063);
        Q = to.Q();
        c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
        }
        C2313Wg c2313Wg22 = (C2313Wg) Q;
        k = AbstractC2628Zg2.k(-689160335, to, false);
        if (k == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd122 = (InterfaceC1367Nd1) k;
        to.r(false);
        FillElement fillElement22 = d.c;
        C1589Ph c1589Ph22 = C1589Ph.a;
        c1589Ph22.a();
        ZK zk22 = new ZK(C1589Ph.c().f);
        c1589Ph22.a();
        InterfaceC0216Cb1 a22 = a.a(fillElement22, UG.g0(TK.m(zk22, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6);
        to.b0(-689152269);
        Q2 = to.Q();
        if (Q2 == c0767Hj0) {
        }
        to.r(false);
        InterfaceC0216Cb1 d22 = a.d(a22, (C7121rd1) Q2, null, false, null, null, C7711u.n0, 28);
        I61 e22 = AbstractC5426kr.e(C7363sb1.O, false);
        int i822 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h32 = CP0.h(to, d22);
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    public static final void b(int i, TO to, String str) {
        int i2;
        to.d0(431203469);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 l = d.l(c9113zb1, 52);
            C6054nM1 c6054nM1 = AbstractC6304oM1.a;
            InterfaceC0216Cb1 f = LZ2.f(l, c6054nM1);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 b = a.b(f, ZK.b(0.22f, C1589Ph.c().k), PO2.a);
            float f2 = 2;
            c1589Ph.a();
            InterfaceC0216Cb1 c = BX2.c(f2, C1589Ph.c().k, b, c6054nM1);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1854Rv0 b2 = TZ2.b();
            c1589Ph.a();
            AbstractC0699Gs0.a(b2, null, d.l(c9113zb1, 26), C1589Ph.c().p, to, 432, 0);
            to.r(true);
            String h2 = IB0.h(c9113zb1, 10, to, R.string.settings_safety_applock_label, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(h2, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, i2 & 14, 0, 65018);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 1);
        }
    }

    public static final void c(int i, TO to, String str) {
        int i2;
        to.d0(1732988212);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, d.d(C9113zb1.b, 0.9f), C1589Ph.c().o, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to, (i2 & 14) | 48, 0, 65016);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0248, code lost:
    
        if (defpackage.TX2.b(r85.Q(), java.lang.Integer.valueOf(r5)) == false) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0584  */
    /* JADX WARN: Type inference failed for: r14v11, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int, boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(C2313Wg c2313Wg, String str, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04, TO to, int i) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        C0767Hj0 c0767Hj0;
        int i2;
        EnumC2163Uu1 enumC2163Uu1;
        EnumC2163Uu1 enumC2163Uu12;
        boolean z2;
        C9113zb1 c9113zb1;
        ?? r3;
        TO to2;
        float f;
        C9113zb1 c9113zb12;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        boolean z3;
        TO to3;
        int i3;
        String h;
        ?? r14;
        TO to4;
        EnumC2163Uu1 enumC2163Uu13;
        EnumC2163Uu1 enumC2163Uu14;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        boolean z4;
        C9113zb1 c9113zb13;
        C9113zb1 c9113zb14;
        C9113zb1 c9113zb15;
        InterfaceC1367Nd1 interfaceC1367Nd17;
        boolean z5;
        float f2;
        C9113zb1 c9113zb16;
        to.d0(-940666311);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Context applicationContext = context.getApplicationContext();
        Object Q = to.Q();
        C0767Hj0 c0767Hj02 = OO.a;
        if (Q == c0767Hj02) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        InterfaceC0259Cm0 interfaceC0259Cm0 = (InterfaceC0259Cm0) to.l(AbstractC3560dP.j);
        to.b0(490493733);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj02) {
            C4625he1 c4625he1 = C6444ov1.a;
            C2371Wu1 e = C6444ov1.e(applicationContext);
            if (e == null || (Q2 = e.e) == null) {
                Q2 = EnumC2163Uu1.P;
            }
            to.l0(Q2);
        }
        EnumC2163Uu1 enumC2163Uu15 = (EnumC2163Uu1) Q2;
        Object k = AbstractC2628Zg2.k(490495399, to, false);
        if (k == c0767Hj02) {
            C4625he1 c4625he12 = C6444ov1.a;
            C2371Wu1 e2 = C6444ov1.e(applicationContext);
            k = Integer.valueOf(e2 != null ? e2.f : 0);
            to.l0(k);
        }
        int intValue = ((Number) k).intValue();
        to.r(false);
        to.b0(490497122);
        Object Q3 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q3 == c0767Hj02) {
            Q3 = AbstractC6217o03.g("", c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) Q3;
        Object k2 = AbstractC2628Zg2.k(490498661, to, false);
        if (k2 == c0767Hj02) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(490500301, to, false);
        if (k3 == c0767Hj02) {
            k3 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(490502405, to, false);
        if (k4 == c0767Hj02) {
            k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(490504102, to, false);
        if (k5 == c0767Hj02) {
            k5 = AbstractC5967n03.i(0L);
            to.l0(k5);
        }
        C2918aq1 c2918aq1 = (C2918aq1) k5;
        Object k6 = AbstractC2628Zg2.k(490505988, to, false);
        if (k6 == c0767Hj02) {
            k6 = AbstractC5717m03.i(0);
            to.l0(k6);
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) k6;
        Object k7 = AbstractC2628Zg2.k(490507915, to, false);
        if (k7 == c0767Hj02) {
            k7 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k7;
        Object k8 = AbstractC2628Zg2.k(490512933, to, false);
        if (k8 == c0767Hj02) {
            k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k8;
        Object k9 = AbstractC2628Zg2.k(490514725, to, false);
        if (k9 == c0767Hj02) {
            k9 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k9);
        }
        InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k9;
        Object k10 = AbstractC2628Zg2.k(490516421, to, false);
        if (k10 == c0767Hj02) {
            k10 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k10);
        }
        InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k10;
        to.r(false);
        boolean z6 = c2313Wg.a.getBoolean("voice_unlock", false);
        InterfaceC1367Nd1 interfaceC1367Nd116 = interfaceC1367Nd18;
        AbstractC6793qJ2.e(to, new C8881yg(c2313Wg, applicationContext, interfaceC1367Nd114, interfaceC1367Nd115, c2918aq1, null), C0589Fq2.a);
        AbstractC6793qJ2.e(to, new C0026Ag(c2918aq1, applicationContext, null), Boolean.valueOf(c2918aq1.h() > 0));
        String g = p13.g(R.string.settings_safety_applock_finger_title, to);
        String g2 = p13.g(R.string.settings_safety_applock_finger_sub, to);
        String g3 = p13.g(R.string.settings_safety_applock_use_maya_pin, to);
        Boolean bool = (Boolean) interfaceC1367Nd114.getValue();
        bool.getClass();
        AS as = (AS) interfaceC7329sT;
        AbstractC6793qJ2.e(to, new C0130Bg(z, interfaceC1367Nd114, context, g, g2, g3, interfaceC1367Nd110, interfaceC0259Cm0, as, interfaceC0543Ff0, interfaceC1367Nd112, applicationContext, interfaceC1367Nd113, null), bool);
        C9113zb1 c9113zb17 = C9113zb1.b;
        float f3 = 18;
        InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(FY2.e(XT2.d(d.c), FY2.d(0, to, 0, 1)), 22, f3);
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
        int i4 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, n);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z7 = to.a instanceof InterfaceC1693Qh;
        if (!z7) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        C6060nO c6060nO = JO.f;
        YQ2.c(to, c6060nO, a);
        C6060nO c6060nO2 = JO.e;
        YQ2.c(to, c6060nO2, n2);
        C6060nO c6060nO3 = JO.g;
        if (to.O) {
            interfaceC1367Nd1 = interfaceC1367Nd114;
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd114;
        }
        AbstractC4244g8.n(i4, to, i4, c6060nO3);
        C6060nO c6060nO4 = JO.d;
        YQ2.c(to, c6060nO4, h2);
        to.b0(1588153355);
        String g4 = str == null ? p13.g(R.string.settings_safety_applock_panel_heading, to) : str;
        to.r(false);
        b(0, to, g4);
        AbstractC8216w03.a(to, d.f(c9113zb17, 4));
        EnumC2163Uu1 enumC2163Uu16 = EnumC2163Uu1.Q;
        String g5 = p13.g(enumC2163Uu15 == enumC2163Uu16 ? R.string.settings_safety_applock_enter_password : R.string.settings_safety_applock_enter_pin, to);
        C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        InterfaceC1367Nd1 interfaceC1367Nd117 = interfaceC1367Nd1;
        AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I, to, 0, 0, 65018);
        AbstractC8216w03.a(to, d.f(c9113zb17, f3));
        boolean z8 = c2918aq1.h() > 0;
        EnumC2163Uu1 enumC2163Uu17 = EnumC2163Uu1.P;
        if (enumC2163Uu15 == enumC2163Uu17) {
            to.b0(1988614525);
            AbstractC3940ev1.e(((String) interfaceC1367Nd116.getValue()).length(), intValue, ((String) interfaceC1367Nd110.getValue()) != null, to, 48);
            to.r(false);
            enumC2163Uu1 = enumC2163Uu15;
            enumC2163Uu12 = enumC2163Uu17;
            z2 = z8;
            r3 = 0;
            i2 = intValue;
            to2 = to;
            c9113zb1 = c9113zb17;
            interfaceC1367Nd14 = interfaceC1367Nd110;
            c0767Hj0 = c0767Hj02;
        } else {
            int i5 = 0;
            to.b0(1988699031);
            String str2 = (String) interfaceC1367Nd116.getValue();
            boolean z9 = (z8 || e(interfaceC1367Nd19)) ? false : true;
            C4923iq1 c4923iq1 = new C4923iq1();
            C6013nC0 c6013nC0 = new C6013nC0(0, null, 7, 0, 123);
            InterfaceC0216Cb1 d = d.d(c9113zb17, 0.86f);
            to.b0(1588174766);
            boolean h3 = to.h(z8);
            Object Q4 = to.Q();
            if (h3 || Q4 == c0767Hj02) {
                interfaceC1367Nd12 = interfaceC1367Nd110;
                interfaceC1367Nd13 = interfaceC1367Nd116;
                Q4 = new C0234Cg(z8, interfaceC1367Nd13, interfaceC1367Nd12, i5);
                to.l0(Q4);
            } else {
                interfaceC1367Nd12 = interfaceC1367Nd110;
                interfaceC1367Nd13 = interfaceC1367Nd116;
            }
            to.r(false);
            interfaceC1367Nd14 = interfaceC1367Nd12;
            interfaceC1367Nd116 = interfaceC1367Nd13;
            c0767Hj0 = c0767Hj02;
            i2 = intValue;
            enumC2163Uu1 = enumC2163Uu15;
            enumC2163Uu12 = enumC2163Uu17;
            z2 = z8;
            c9113zb1 = c9113zb17;
            AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q4, d, z9, false, null, null, null, null, null, null, null, null, false, c4923iq1, c6013nC0, null, true, 0, 0, null, null, to, 384, 12779520, 0, 4014064);
            TO to5 = to;
            r3 = 0;
            to5.r(false);
            to2 = to5;
        }
        float f4 = 10;
        C9113zb1 c9113zb18 = c9113zb1;
        if (((Boolean) AbstractC4244g8.i(c9113zb18, f4, to2, interfaceC1367Nd111)).booleanValue()) {
            to2.b0(1588189100);
            c(r3, to2, p13.g(R.string.settings_safety_applock_pin_unavailable, to2));
            to2.r(r3);
        } else {
            if (!z2) {
                if (e(interfaceC1367Nd19)) {
                    to2.b0(1989420773);
                    String g6 = p13.g(R.string.settings_safety_applock_checking, to2);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    c9113zb12 = c9113zb18;
                    interfaceC1367Nd15 = interfaceC1367Nd111;
                    f = f4;
                    AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                    TO to6 = to;
                    z3 = false;
                    to6.r(false);
                    to3 = to6;
                } else {
                    f = f4;
                    boolean z10 = r3;
                    c9113zb12 = c9113zb18;
                    interfaceC1367Nd15 = interfaceC1367Nd111;
                    TO to7 = to2;
                    if (((String) interfaceC1367Nd14.getValue()) != null) {
                        to7.b0(1588200274);
                        c(z10 ? 1 : 0, to7, (String) interfaceC1367Nd14.getValue());
                        to7.r(z10);
                        to3 = to7;
                        z3 = z10;
                    } else {
                        to7.b0(1989593536);
                        to7.r(z10);
                        to3 = to7;
                        z3 = z10;
                    }
                }
                i3 = 14;
                to4 = to3;
                r14 = z3;
                C9113zb1 c9113zb19 = c9113zb12;
                AbstractC8216w03.a(to4, d.f(c9113zb19, i3));
                enumC2163Uu13 = enumC2163Uu1;
                if (enumC2163Uu13 != enumC2163Uu12) {
                    to4.b0(1989710995);
                    boolean z11 = (z2 || e(interfaceC1367Nd19) || ((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) ? r14 : true;
                    C0338Dg c0338Dg = new C0338Dg(i2, as, interfaceC0543Ff0, interfaceC0259Cm0, interfaceC1367Nd116, interfaceC1367Nd14, interfaceC1367Nd19, interfaceC1367Nd112, interfaceC1367Nd113, interfaceC1367Nd15, c2663Zp1, c2918aq1, applicationContext, context);
                    to4.b0(1588214175);
                    Object Q5 = to.Q();
                    if (Q5 == c0767Hj0) {
                        interfaceC1367Nd17 = interfaceC1367Nd116;
                        Q5 = new r(interfaceC1367Nd17, i3);
                        to4.l0(Q5);
                    } else {
                        interfaceC1367Nd17 = interfaceC1367Nd116;
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef05 = (InterfaceC0439Ef0) Q5;
                    C5802mM o = ((Boolean) AT0.c(to4, r14, 1588216323, interfaceC1367Nd117)).booleanValue() ? AbstractC1416Np2.o(609054058, to4, new C0546Fg(g, context, g2, g3, interfaceC1367Nd14, interfaceC0259Cm0, as, interfaceC0543Ff0, interfaceC1367Nd112, applicationContext, interfaceC1367Nd113)) : null;
                    to4.r(r14);
                    AbstractC3940ev1.f(z11, c0338Dg, interfaceC0439Ef05, o, to, 384, 0);
                    int i6 = i2;
                    if (4 > i6 || i6 >= 7) {
                        AbstractC8216w03.a(to4, d.f(c9113zb19, f));
                        if (z2 || e(interfaceC1367Nd19) || ((String) interfaceC1367Nd17.getValue()).length() < 4) {
                            z5 = r14;
                            f2 = 0.86f;
                        } else {
                            f2 = 0.86f;
                            z5 = true;
                        }
                        interfaceC1367Nd16 = interfaceC1367Nd117;
                        enumC2163Uu14 = enumC2163Uu13;
                        c9113zb16 = c9113zb19;
                        AbstractC6028nG.c(new C0650Gg(0, as, interfaceC0543Ff0, interfaceC0259Cm0, interfaceC1367Nd17, interfaceC1367Nd19, interfaceC1367Nd14, interfaceC1367Nd112, interfaceC1367Nd113, interfaceC1367Nd15, c2663Zp1, c2918aq1, applicationContext, context), d.d(c9113zb19, f2), z5, null, null, null, null, null, null, AbstractC7801uM.a, to, 805306416, 504);
                    } else {
                        interfaceC1367Nd16 = interfaceC1367Nd117;
                        enumC2163Uu14 = enumC2163Uu13;
                        c9113zb16 = c9113zb19;
                    }
                    to4.r(r14);
                    c9113zb14 = c9113zb16;
                } else {
                    enumC2163Uu14 = enumC2163Uu13;
                    InterfaceC1367Nd1 interfaceC1367Nd118 = interfaceC1367Nd116;
                    interfaceC1367Nd16 = interfaceC1367Nd117;
                    to4.b0(1990844138);
                    if (z2 || e(interfaceC1367Nd19) || ((String) interfaceC1367Nd118.getValue()).length() <= 0) {
                        z4 = r14;
                        c9113zb13 = c9113zb19;
                    } else {
                        c9113zb13 = c9113zb19;
                        z4 = true;
                    }
                    c9113zb14 = c9113zb13;
                    AbstractC6028nG.c(new C0650Gg(1, as, interfaceC0543Ff0, interfaceC0259Cm0, interfaceC1367Nd118, interfaceC1367Nd19, interfaceC1367Nd14, interfaceC1367Nd112, interfaceC1367Nd113, interfaceC1367Nd15, c2663Zp1, c2918aq1, applicationContext, context), d.d(c9113zb13, 0.86f), z4, null, null, null, null, null, null, AbstractC7801uM.b, to, 805306416, 504);
                    to4.r(r14);
                }
                to4.b0(1588251817);
                if (!((Boolean) interfaceC1367Nd16.getValue()).booleanValue() || z6 || ((Boolean) interfaceC1367Nd115.getValue()).booleanValue()) {
                    c9113zb15 = c9113zb14;
                    AbstractC8216w03.a(to4, d.f(c9113zb15, 16));
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(8), C7363sb1.X, to4, 6);
                    int i7 = to4.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to4, c9113zb15);
                    if (z7) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to4.O) {
                        to4.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to4, c6060nO, b);
                    YQ2.c(to4, c6060nO2, n3);
                    if (to4.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to4, i7, c6060nO3);
                    }
                    YQ2.c(to4, c6060nO4, h4);
                    to4.b0(913710776);
                    if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue() && enumC2163Uu14 == enumC2163Uu16) {
                        AbstractC3940ev1.a(M03.L(), p13.g(R.string.settings_safety_applock_m_finger, to4), new C0442Eg(context, g, g2, g3, interfaceC1367Nd14, interfaceC0259Cm0, as, interfaceC0543Ff0, interfaceC1367Nd112, applicationContext, interfaceC1367Nd113, 1), to4, r14);
                    }
                    to4.r(r14);
                    to4.b0(913716106);
                    if (z6) {
                        AbstractC3940ev1.a(M03.Z(), p13.g(R.string.settings_safety_applock_m_voice, to4), interfaceC0439Ef0, to4, (i >> 6) & 896);
                    }
                    if (((Boolean) AT0.c(to4, r14, 913720008, interfaceC1367Nd115)).booleanValue()) {
                        AbstractC3940ev1.a(M03.K(), p13.g(R.string.settings_safety_applock_m_face, to4), interfaceC0439Ef02, to4, (i >> 9) & 896);
                    }
                    to4.r(r14);
                    to4.r(true);
                } else {
                    c9113zb15 = c9113zb14;
                }
                to4.r(r14);
                AbstractC8216w03.a(to4, d.f(c9113zb15, 8));
                RX2.c(interfaceC0439Ef03, null, false, null, null, null, null, null, null, AbstractC7801uM.c, to, ((i >> 18) & 14) | 805306368, 510);
                to4.b0(1588276493);
                if (interfaceC0439Ef04 != null) {
                    RX2.c(interfaceC0439Ef04, null, false, null, null, null, null, null, null, AbstractC7801uM.d, to, ((i >> 21) & 14) | 805306368, 510);
                }
                C5276kF1 f5 = AbstractC4244g8.f(to4, r14, true);
                if (f5 != null) {
                    f5.d = new C0754Hg(c2313Wg, str, z, interfaceC0543Ff0, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0439Ef03, interfaceC0439Ef04, i);
                    return;
                }
                return;
            }
            to2.b0(1588192211);
            long h5 = c2918aq1.h();
            float f6 = AbstractC3940ev1.a;
            to2.b0(1386637734);
            long f7 = BU2.f((h5 + 999) / 1000, 1L);
            if (f7 < 60) {
                to2.b0(77627545);
                h = p13.h(R.string.settings_safety_applock_secs, new Object[]{String.valueOf(f7)}, to2);
                to2.r(r3);
            } else if (f7 < 3600) {
                to2.b0(77630375);
                h = p13.h(R.string.settings_safety_applock_mins, new Object[]{String.valueOf((f7 + 59) / 60)}, to2);
                to2.r(r3);
            } else {
                to2.b0(77633516);
                h = p13.h(R.string.settings_safety_applock_hours, new Object[]{String.valueOf((f7 + 3599) / 3600)}, to2);
                to2.r(r3);
            }
            to2.r(r3);
            c(r3, to2, p13.h(R.string.settings_safety_applock_wait, new Object[]{h}, to2));
            to2.r(r3);
        }
        f = f4;
        r14 = r3;
        c9113zb12 = c9113zb18;
        interfaceC1367Nd15 = interfaceC1367Nd111;
        i3 = 14;
        to4 = to2;
        C9113zb1 c9113zb192 = c9113zb12;
        AbstractC8216w03.a(to4, d.f(c9113zb192, i3));
        enumC2163Uu13 = enumC2163Uu1;
        if (enumC2163Uu13 != enumC2163Uu12) {
        }
        to4.b0(1588251817);
        if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
        }
        c9113zb15 = c9113zb14;
        AbstractC8216w03.a(to4, d.f(c9113zb15, 16));
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(8), C7363sb1.X, to4, 6);
        int i72 = to4.P;
        InterfaceC3431ct1 n32 = to.n();
        InterfaceC0216Cb1 h42 = CP0.h(to4, c9113zb15);
        if (z7) {
        }
    }

    public static final boolean e(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final void f(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        CS cs;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C9113zb1 c9113zb1;
        float f;
        boolean z;
        boolean z2;
        float f2;
        int i3;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        long j;
        int i4;
        long j2;
        float f3;
        boolean z3;
        int i5;
        boolean z4;
        TO to2 = to;
        to2.d0(-1952989628);
        if ((i & 14) == 0) {
            i2 = (to2.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to2.i(interfaceC0439Ef02) ? 32 : 16;
        }
        int i6 = i2;
        if ((i6 & 91) == 18 && to.F()) {
            to.V();
            i3 = i;
            interfaceC0439Ef03 = interfaceC0439Ef02;
        } else {
            Context applicationContext = ((Context) to2.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to2);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            InterfaceC0259Cm0 interfaceC0259Cm0 = (InterfaceC0259Cm0) to2.l(AbstractC3560dP.j);
            to2.b0(1551532);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC9086zU2.b(System.nanoTime());
                to2.l0(Q2);
            }
            DE1 de1 = (DE1) Q2;
            Object k = AbstractC2628Zg2.k(1553375, to2, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(AbstractC4260gC.d(de1, null), c7562tO2);
                to2.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1555774, to2, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to2.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1558116, to2, false);
            if (k3 == c0767Hj0) {
                k3 = IB0.f(0, c7562tO2, to2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1560932, to2, false);
            if (k4 == c0767Hj0) {
                cs = null;
                k4 = AbstractC6217o03.g(null, c7562tO2);
                to2.l0(k4);
            } else {
                cs = null;
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            to2.r(false);
            AbstractC6793qJ2.e(to2, new C1481Og(cs, interfaceC1367Nd13, applicationContext), C0589Fq2.a);
            C9113zb1 c9113zb12 = C9113zb1.b;
            float f4 = 18;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(FY2.e(XT2.d(d.c), FY2.d(0, to2, 0, 1)), 22, f4);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to2, 48);
            int i7 = to2.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to2, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to2.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, a);
            YQ2.c(to2, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to2, i7, c6060nO);
            }
            YQ2.c(to2, JO.d, h);
            b(0, to2, p13.g(R.string.settings_safety_applock_voice_heading, to2));
            float f5 = 14;
            EnumC2943aw2 enumC2943aw2 = (EnumC2943aw2) AbstractC4244g8.i(c9113zb12, f5, to2, interfaceC1367Nd13);
            int i8 = enumC2943aw2 == null ? -1 : AbstractC2001Tg.a[enumC2943aw2.ordinal()];
            if (i8 != -1) {
                if (i8 != 1) {
                    to2.b0(129877962);
                    if (enumC2943aw2 == null) {
                        enumC2943aw2 = EnumC2943aw2.R;
                    }
                    c(0, to2, p13.g(l(enumC2943aw2), to2));
                    to2.r(false);
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                    c9113zb1 = c9113zb12;
                    f = f5;
                } else {
                    to2.b0(-270283174);
                    String g = p13.g(R.string.settings_safety_applock_voice_say, to2);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    float f6 = 10;
                    String R = SK.R(((C4009fC) AbstractC4244g8.i(c9113zb12, f6, to2, interfaceC1367Nd12)).a, " ", null, null, null, 62);
                    long e = UO2.e(40);
                    C3370ce0 c3370ce0 = C3370ce0.U;
                    if (JZ2.i()) {
                        j = AbstractC2772aG.d();
                    } else {
                        c1589Ph.a();
                        j = C1589Ph.c().p;
                    }
                    AbstractC2020Tk2.b(R, null, j, e, null, c3370ce0, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 199680, 0, 131026);
                    to2 = to;
                    EnumC3758eC enumC3758eC = ((C4009fC) AbstractC4244g8.i(c9113zb12, 4, to2, interfaceC1367Nd12)).b;
                    to2.b0(194712487);
                    int ordinal = enumC3758eC.ordinal();
                    if (ordinal == 0) {
                        i4 = R.string.settings_safety_applock_colour_red;
                    } else if (ordinal == 1) {
                        i4 = R.string.settings_safety_applock_colour_blue;
                    } else if (ordinal == 2) {
                        i4 = R.string.settings_safety_applock_colour_green;
                    } else if (ordinal == 3) {
                        i4 = R.string.settings_safety_applock_colour_yellow;
                    } else if (ordinal == 4) {
                        i4 = R.string.settings_safety_applock_colour_white;
                    } else {
                        if (ordinal != 5) {
                            throw new RuntimeException();
                        }
                        i4 = R.string.settings_safety_applock_colour_black;
                    }
                    String g2 = p13.g(i4, to2);
                    String str = enumC3758eC.N;
                    String j3 = AbstractC2396Xa2.o(g2, str) ? g2 : AbstractC3830eU.j(g2, " · ", str);
                    to2.r(false);
                    long e2 = UO2.e(26);
                    C3370ce0 c3370ce02 = C3370ce0.T;
                    if (JZ2.i()) {
                        f = f5;
                        j2 = AbstractC2772aG.c();
                    } else {
                        c1589Ph.a();
                        f = f5;
                        j2 = C1589Ph.c().k;
                    }
                    AbstractC2020Tk2.b(j3, null, j2, e2, null, c3370ce02, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, null, to, 199680, 0, 130514);
                    String h2 = IB0.h(c9113zb12, 8, to2, R.string.settings_safety_applock_voice_how, to2);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65018);
                    if (((Number) AbstractC4244g8.i(c9113zb12, f4, to2, interfaceC1367Nd14)).intValue() == 0) {
                        f3 = 0.86f;
                        z3 = true;
                    } else {
                        f3 = 0.86f;
                        z3 = false;
                    }
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                    c9113zb1 = c9113zb12;
                    AbstractC6028nG.c(new C1585Pg((AS) interfaceC7329sT, interfaceC1367Nd14, interfaceC1367Nd15, applicationContext, interfaceC0259Cm0, interfaceC0439Ef0, de1, interfaceC1367Nd12, 0), d.d(c9113zb12, f3), z3, null, null, null, null, null, null, AbstractC1416Np2.o(-1558310137, to2, new C1689Qg(interfaceC1367Nd1, 0)), to, 805306416, 504);
                    EnumC8456wy2 enumC8456wy2 = (EnumC8456wy2) interfaceC1367Nd15.getValue();
                    if (enumC8456wy2 == null) {
                        z4 = false;
                    } else {
                        AbstractC8216w03.a(to2, d.f(c9113zb1, f6));
                        switch (enumC8456wy2.ordinal()) {
                            case 0:
                                i5 = R.string.settings_safety_applock_voice_ready;
                                break;
                            case 1:
                                i5 = R.string.settings_safety_applock_voice_no_owner;
                                break;
                            case 2:
                                i5 = R.string.settings_safety_applock_voice_no_model;
                                break;
                            case 3:
                                i5 = R.string.settings_safety_applock_voice_no_ear;
                                break;
                            case 4:
                                i5 = R.string.settings_safety_applock_voice_mic_failed;
                                break;
                            case 5:
                                i5 = R.string.settings_safety_applock_voice_too_short;
                                break;
                            case 6:
                                i5 = R.string.settings_safety_applock_voice_not_sure;
                                break;
                            case 7:
                                i5 = R.string.settings_safety_applock_voice_not_owner;
                                break;
                            case 8:
                                i5 = R.string.settings_safety_applock_voice_words_wrong;
                                break;
                            case 9:
                                i5 = R.string.settings_safety_applock_voice_colour_wrong;
                                break;
                            case 10:
                                i5 = R.string.settings_safety_applock_voice_nothing;
                                break;
                            case 11:
                                i5 = R.string.settings_safety_applock_voice_too_many;
                                break;
                            default:
                                throw new RuntimeException();
                        }
                        z4 = false;
                        c(0, to2, p13.g(i5, to2));
                    }
                    to2.r(z4);
                }
                z = false;
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd14;
                c9113zb1 = c9113zb12;
                f = f5;
                to2.b0(-270492734);
                String g3 = p13.g(R.string.settings_safety_applock_checking, to2);
                C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65530);
                z = false;
                to2.r(false);
            }
            String h3 = IB0.h(c9113zb1, f, to2, R.string.settings_safety_applock_voice_clone_note, to2);
            C6655pl2 D = C1779Rc1.D();
            C1589Ph.a.a();
            AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, D, to, 0, 0, 65018);
            if (((Number) AbstractC4244g8.i(c9113zb1, 10, to2, interfaceC1367Nd1)).intValue() == 0) {
                f2 = 0.86f;
                z2 = true;
            } else {
                z2 = z;
                f2 = 0.86f;
            }
            i3 = i;
            interfaceC0439Ef03 = interfaceC0439Ef02;
            AbstractC6028nG.g(interfaceC0439Ef02, d.d(c9113zb1, f2), z2, null, null, null, null, null, null, AbstractC7801uM.e, to, ((i6 >> 3) & 14) | 805306416, 504);
            to2.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(interfaceC0439Ef0, interfaceC0439Ef03, i3, 3);
        }
    }

    public static final void g(int i, TO to) {
        to.d0(-1288669095);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(1443529744);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = CJ1.f.p(context);
                to.l0(Q);
            }
            CJ1 cj1 = (CJ1) Q;
            Object k = AbstractC2628Zg2.k(1443531574, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(cj1.c(), c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1443533657, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(cj1.h(), c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1443535786, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1443537437, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k4);
            }
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-630216285, to, new C2975b4(interfaceC1367Nd1, cj1, interfaceC1367Nd13, interfaceC1367Nd12, (InterfaceC1367Nd1) k4, 14)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 25);
        }
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [vd2, Jf0] */
    public static final void h(InterfaceC0259Cm0 interfaceC0259Cm0, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, String str) {
        ((C7447sw1) interfaceC0259Cm0).a(0);
        Long l = (Long) interfaceC1367Nd1.getValue();
        if (l != null) {
            KX2.d(as, AbstractC7349sY.b, 0, new C0962Jg(context, l.longValue(), null), 2);
        }
        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue() && str.equals("pin")) {
            KX2.d(as, AbstractC7349sY.b, 0, new AbstractC8122vd2(2, null), 2);
        }
        interfaceC0543Ff0.l(str);
    }

    public static final void i(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC0259Cm0 interfaceC0259Cm0, Context context2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd15, C2918aq1 c2918aq1, InterfaceC1367Nd1 interfaceC1367Nd16, String str) {
        if (e(interfaceC1367Nd1) || str.length() == 0) {
            return;
        }
        interfaceC1367Nd1.setValue(Boolean.TRUE);
        interfaceC1367Nd12.setValue(null);
        KX2.d(as, null, 0, new C1377Ng(context, str, interfaceC0259Cm0, context2, as, interfaceC0543Ff0, interfaceC1367Nd13, interfaceC1367Nd14, c2663Zp1, interfaceC1367Nd15, interfaceC1367Nd12, c2918aq1, interfaceC1367Nd16, interfaceC1367Nd1, null), 3);
    }

    public static final void j(DJ1 dj1, List list, InterfaceC0439Ef0 interfaceC0439Ef0, C5480l4 c5480l4, TO to, int i) {
        int i2;
        int i3;
        to.d0(-1222918477);
        to.b0(-944416910);
        String str = dj1.a;
        boolean g = to.g(str);
        Object Q = to.Q();
        Object obj = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (g || Q == obj) {
            Q = AbstractC6217o03.g(dj1.b, c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        to.b0(-944414701);
        boolean g2 = to.g(str);
        Object Q2 = to.Q();
        if (g2 || Q2 == obj) {
            Q2 = AbstractC6217o03.g(dj1.c, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q2;
        to.r(false);
        to.b0(-944412461);
        boolean g3 = to.g(str);
        Object Q3 = to.Q();
        if (g3 || Q3 == obj) {
            Q3 = AbstractC6217o03.g(dj1.e, c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q3;
        to.r(false);
        C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
        List e = AbstractC8791yJ1.e((String) interfaceC1367Nd13.getValue());
        C1854Rv0 b = MN2.b();
        if (str.length() == 0) {
            i2 = 788182222;
            i3 = R.string.settings_safety_wagroups_editor_new;
        } else {
            i2 = 788271533;
            i3 = R.string.settings_safety_wagroups_editor_edit;
        }
        AbstractC5106jZ2.k(b, AT0.f(to, i2, i3, to, false), null, p13.g(R.string.settings_safety_wagroups_editor_subtitle, to), 0L, null, false, "", AbstractC1416Np2.o(2134399252, to, new C6480p4(interfaceC1367Nd1, interfaceC1367Nd12, list, interfaceC1367Nd13, e, interfaceC0439Ef0, c5480l4, dj1)), to, 113246208, 116);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) dj1, (Object) list, interfaceC0439Ef0, (InterfaceC0751Hf0) c5480l4, i, 23);
        }
    }

    public static final void k(DJ1 dj1, VZ1 vz1, C5241k62 c5241k62, TO to, int i) {
        C9113zb1 c9113zb1;
        boolean z;
        boolean z2;
        to.d0(-709142227);
        C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
        List e = AbstractC8791yJ1.e(dj1.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj : e) {
            if (AbstractC8791yJ1.a((String) obj) == null) {
                arrayList.add(obj);
            }
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
        C3841eW2 c3841eW2 = AbstractC3385ci.c;
        C2449Xo c2449Xo = C7363sb1.a0;
        C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, d);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z3 = to.a instanceof InterfaceC1693Qh;
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        C6060nO c6060nO = JO.f;
        YQ2.c(to, c6060nO, a);
        C6060nO c6060nO2 = JO.e;
        YQ2.c(to, c6060nO2, n);
        C6060nO c6060nO3 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO3);
        }
        C6060nO c6060nO4 = JO.d;
        YQ2.c(to, c6060nO4, h);
        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i3 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb12);
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO, b);
        YQ2.c(to, c6060nO2, n2);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
            AbstractC4244g8.n(i3, to, i3, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h2);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
        C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
        int i4 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
        if (!z3) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO, a2);
        YQ2.c(to, c6060nO2, n3);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to, i4, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h3);
        C6655pl2 z4 = C1779Rc1.z();
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        AbstractC2020Tk2.b(dj1.b, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z4, to, 0, 0, 65530);
        String h4 = p13.h(dj1.d ? R.string.settings_safety_wagroups_to_target_group : R.string.settings_safety_wagroups_to_target, new Object[]{dj1.c}, to);
        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
        c1589Ph.a();
        AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
        to.r(true);
        LU2.a(vz1, null, false, null, null, AbstractC7059rO.c, to, ((i >> 3) & 14) | 196608, 30);
        LU2.a(c5241k62, null, false, null, null, AbstractC7059rO.d, to, ((i >> 6) & 14) | 196608, 30);
        to.r(true);
        to.b0(-200503109);
        if (!arrayList.isEmpty()) {
            c9113zb1 = c9113zb12;
            AbstractC8216w03.a(to, d.f(c9113zb1, 8));
            AbstractC6617pc0.a(null, AbstractC3385ci.g(6), null, 0, 0, null, AbstractC1416Np2.o(-11828617, to, new C1903Sh1(2, arrayList)), to, 1572912, 61);
        } else {
            c9113zb1 = c9113zb12;
        }
        to.r(false);
        to.b0(-200489632);
        long j = dj1.g;
        if (j > 0) {
            AbstractC8216w03.a(to, d.f(c9113zb1, 8));
            String h5 = p13.h(R.string.settings_safety_wagroups_last_sent, new Object[]{AbstractC3830eU.i(j, new SimpleDateFormat("dd MMM, hh:mm a", Locale.ENGLISH))}, to);
            C6655pl2 D = C1779Rc1.D();
            c1589Ph.a();
            AbstractC2020Tk2.b(h5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65530);
            Map map = dj1.f;
            if (!map.isEmpty()) {
                String R = SK.R(map.entrySet(), "  ", null, null, C4514hC2.T, 30);
                C6655pl2 D2 = C1779Rc1.D();
                c1589Ph.a();
                AbstractC2020Tk2.b(R, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D2, to, 0, 0, 65530);
                z = false;
                z2 = true;
            } else {
                z2 = true;
                z = false;
            }
        } else {
            z = false;
            z2 = true;
        }
        C5276kF1 f = AbstractC4244g8.f(to, z, z2);
        if (f != null) {
            f.d = new C3835eV0((Object) dj1, (InterfaceC0439Ef0) vz1, (InterfaceC0751Hf0) c5241k62, i, 28);
        }
    }

    public static final int l(EnumC2943aw2 enumC2943aw2) {
        int ordinal = enumC2943aw2.ordinal();
        if (ordinal == 0) {
            return R.string.settings_safety_applock_voice_ready;
        }
        if (ordinal == 1) {
            return R.string.settings_safety_applock_voice_no_mic;
        }
        if (ordinal == 2) {
            return R.string.settings_safety_applock_voice_no_owner;
        }
        if (ordinal == 3) {
            return R.string.settings_safety_applock_voice_no_model;
        }
        if (ordinal == 4) {
            return R.string.settings_safety_applock_voice_no_ear;
        }
        throw new RuntimeException();
    }
}
