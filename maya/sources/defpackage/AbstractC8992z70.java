package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: z70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8992z70 {
    public static final long a = AbstractC5216k03.d(4281652121L);
    public static final /* synthetic */ int b = 0;

    static {
        AbstractC5216k03.d(4294688548L);
    }

    public static final void a(int i, boolean z, InterfaceC9036zI0 interfaceC9036zI0, C1 c1, I i2, TO to, int i3) {
        to.d0(397731714);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-2106599800);
        Object Q = to.Q();
        Object obj = OO.a;
        Object obj2 = Q;
        if (Q == obj) {
            C6264oC1 c6264oC1 = new C6264oC1(context);
            c6264oC1.setScaleType(EnumC5764mC1.FILL_CENTER);
            to.l0(c6264oC1);
            obj2 = c6264oC1;
        }
        C6264oC1 c6264oC12 = (C6264oC1) obj2;
        Object k = AbstractC2628Zg2.k(-2106595981, to, false);
        if (k == obj) {
            k = Executors.newSingleThreadExecutor();
            to.l0(k);
        }
        ExecutorService executorService = (ExecutorService) k;
        to.r(false);
        AbstractC6793qJ2.b(C0589Fq2.a, new C3489d70(executorService, 0), to);
        AbstractC6793qJ2.c(Integer.valueOf(i), Boolean.valueOf(z), new C4492h70(z, context, c6264oC12, executorService, i, interfaceC9036zI0, i2, c1), to);
        a.a(new C4743i70(c6264oC12, 0), d.c, null, to, 48);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4992j70(i, z, interfaceC9036zI0, c1, i2, i3);
        }
    }

    public static final void b(C3417cq c3417cq, C8584xU0 c8584xU0, TO to, int i) {
        int i2;
        to.d0(-734456802);
        if ((i & 14) == 0) {
            i2 = (to.i(c3417cq) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c8584xU0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(c9113zb1, 24);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String g = p13.g(R.string.settings_safety_capture_consent, to);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
            AbstractC8216w03.a(to, d.f(c9113zb1, 14));
            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
            c1589Ph.a();
            AbstractC6028nG.c(c3417cq, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14), null, null, null, null, YM.l, to, (i3 & 14) | 805306368, 494);
            RX2.c(c8584xU0, null, false, null, null, null, null, null, null, YM.m, to, ((i3 >> 3) & 14) | 805306368, 510);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(c3417cq, c8584xU0, i, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0d16  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C8584xU0 c8584xU0, TO to, int i) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Context context;
        boolean z;
        String h;
        int i2;
        int i3;
        boolean z2;
        char c;
        int i4;
        String g;
        boolean z3;
        C2449Xo c2449Xo;
        C1779Rc1 c1779Rc1;
        boolean z4;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        boolean z5;
        TO to2;
        C8584xU0 c8584xU02;
        C0767Hj0 c0767Hj0;
        int i5;
        C9113zb1 c9113zb1;
        int i6;
        C6458oz c6458oz;
        C9113zb1 c9113zb12;
        int i7;
        int i8;
        int i9;
        int i10;
        C8584xU0 c8584xU03;
        int i11;
        String g2;
        to.d0(1835044575);
        int i12 = (i & 14) == 0 ? (to.i(c8584xU0) ? 4 : 2) | i : i;
        if ((i12 & 11) == 2 && to.F()) {
            to.V();
            c8584xU03 = c8584xU0;
        } else {
            Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context2.getApplicationContext();
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            InterfaceC0259Cm0 interfaceC0259Cm0 = (InterfaceC0259Cm0) to.l(AbstractC3560dP.j);
            to.b0(548582949);
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (Q == c0767Hj02) {
                Q = (C2737a70) AbstractC2988b70.a.getValue();
                if (Q == null) {
                    Q = new C2737a70(2, "", "", false);
                }
                to.l0(Q);
            }
            C2737a70 c2737a70 = (C2737a70) Q;
            Object k = AbstractC2628Zg2.k(548587741, to, false);
            if (k == c0767Hj02) {
                k = new C6458oz(c2737a70.b, c2737a70.a, c2737a70.c);
                to.l0(k);
            }
            C6458oz c6458oz2 = (C6458oz) k;
            to.r(false);
            InterfaceC1367Nd1 b2 = AbstractC6217o03.b(c6458oz2.h, to);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(Y80.f, to);
            to.b0(548593662);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj02) {
                Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) Q2;
            Object k2 = AbstractC2628Zg2.k(548595321, to, false);
            if (k2 == c0767Hj02) {
                k2 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(548597972, to, false);
            if (k3 == c0767Hj02) {
                interfaceC1367Nd1 = d;
                interfaceC1367Nd12 = interfaceC1367Nd15;
                k3 = AbstractC6454oy.c(context2.getSharedPreferences("maya_faces", 0).getLong("consent_v1", 0L) > 0, c7562tO2, to);
            } else {
                interfaceC1367Nd1 = d;
                interfaceC1367Nd12 = interfaceC1367Nd15;
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k3;
            to.r(false);
            boolean z6 = c2737a70.a == 1;
            to.b0(548602854);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj02) {
                Q3 = AbstractC6454oy.c(RQ2.b(context2, "android.permission.CAMERA") == 0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) Q3;
            to.r(false);
            H2 h2 = new H2(6);
            to.b0(548611442);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj02) {
                context = applicationContext;
                Q4 = new C6975r3(interfaceC1367Nd18, 26);
                to.l0(Q4);
            } else {
                context = applicationContext;
            }
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q4, to, 56);
            AbstractC6793qJ2.b(interfaceC9036zI0, new C5493l70(interfaceC9036zI0, context2, interfaceC1367Nd18, 0), to);
            to.b0(548641226);
            Object Q5 = to.Q();
            String str = c2737a70.c;
            if (Q5 == c0767Hj02) {
                Q5 = AbstractC6454oy.c(!z6 || TX2.b(str, "boss") || c2737a70.d, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) Q5;
            to.r(false);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            Context context3 = context;
            AbstractC6793qJ2.e(to, new C5993n70(r, interfaceC1367Nd18, context3, c6458oz2, interfaceC1367Nd12, null), c0589Fq2);
            AbstractC6793qJ2.b(c0589Fq2, new C0234Cg(z6, c6458oz2, c2737a70, 2), to);
            boolean z7 = ((U80) interfaceC1367Nd1.getValue()) instanceof T80;
            to.b0(548684414);
            Object Q6 = to.Q();
            if (Q6 == c0767Hj02) {
                Q6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) Q6;
            to.r(false);
            AbstractC6793qJ2.e(to, new C6743q70(z7, context3, interfaceC1367Nd110, null), Boolean.valueOf(z7));
            boolean z8 = ((Boolean) interfaceC1367Nd18.getValue()).booleanValue() && ((Boolean) interfaceC1367Nd12.getValue()).booleanValue() && z7 && !((Boolean) interfaceC1367Nd110.getValue()).booleanValue() && (((Boolean) interfaceC1367Nd17.getValue()).booleanValue() || !z6) && ((Boolean) interfaceC1367Nd19.getValue()).booleanValue();
            to.b0(548696567);
            Object Q7 = to.Q();
            if (Q7 == c0767Hj02) {
                Q7 = AbstractC6209nz0.a(0.0f);
                to.l0(Q7);
            }
            C1569Pc c1569Pc = (C1569Pc) Q7;
            to.r(false);
            AbstractC6793qJ2.e(to, new C6992r70(interfaceC0259Cm0, c1569Pc, b2, null), Integer.valueOf(((C8707xz) b2.getValue()).b));
            AbstractC6793qJ2.e(to, new C7242s70(interfaceC0259Cm0, b2, null), ((C8707xz) b2.getValue()).f);
            C9113zb1 c9113zb13 = C9113zb1.b;
            float f = 16;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.a(d.c, K03.d(), null, 6), 20, f);
            C2449Xo c2449Xo2 = C7363sb1.b0;
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo2, to, 48);
            int i13 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, n);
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
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i13))) {
                AbstractC4244g8.n(i13, to, i13, c6060nO);
            }
            YQ2.c(to, JO.d, h3);
            String g3 = p13.g(z6 ? R.string.settings_safety_capture_label_setup : R.string.settings_safety_capture_label_test, to);
            long j = K03.e().k;
            C1779Rc1 c1779Rc12 = C1779Rc1.T;
            AbstractC2020Tk2.b(g3, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb13, 4));
            if (z6) {
                z = false;
                if (TX2.b(str, "boss")) {
                    i2 = 1839718039;
                    i3 = R.string.settings_safety_capture_title_owner;
                } else {
                    to.b0(1839720550);
                    h = p13.h(R.string.settings_safety_capture_title_person, new Object[]{c2737a70.b}, to);
                    to.r(false);
                    AbstractC2020Tk2.b(h, null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, 0, 0, 65530);
                    float f2 = 6;
                    AbstractC8216w03.a(to, d.f(c9113zb13, f2));
                    if (z6) {
                        g = AT0.f(to, 1839728822, R.string.settings_safety_capture_test_intro, to, false);
                    } else if (((C8707xz) b2.getValue()).f != null) {
                        to.b0(1197109186);
                        to.r(false);
                        g = null;
                    } else {
                        to.b0(1839732572);
                        int ordinal = ((C8707xz) b2.getValue()).a.ordinal();
                        if (ordinal != 0) {
                            z2 = true;
                            if (ordinal != 1) {
                                c = 2;
                                if (ordinal == 2) {
                                    i4 = R.string.settings_safety_capture_step_right;
                                } else if (ordinal == 3) {
                                    i4 = R.string.settings_safety_capture_step_up;
                                } else if (ordinal == 4) {
                                    i4 = R.string.settings_safety_capture_step_down;
                                } else {
                                    if (ordinal != 5) {
                                        throw new RuntimeException();
                                    }
                                    i4 = R.string.settings_safety_capture_step_saving;
                                }
                            } else {
                                c = 2;
                                i4 = R.string.settings_safety_capture_step_left;
                            }
                        } else {
                            z2 = true;
                            c = 2;
                            i4 = R.string.settings_safety_capture_step_straight;
                        }
                        g = p13.g(i4, to);
                        to.r(false);
                        to.b0(1839734515);
                        if (g != null) {
                            z3 = true;
                            AbstractC2020Tk2.b(g, null, z6 ? K03.e().p : K03.e().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, z6 ? C1779Rc1.z() : c1779Rc12.w(), to, 0, 0, 65018);
                        } else {
                            z3 = z2;
                        }
                        to.r(false);
                        InterfaceC0216Cb1 b3 = androidx.compose.foundation.a.b(LZ2.f(androidx.compose.foundation.layout.a.e(AbstractC4244g8.d(c9113zb13, 12, to, c9113zb13, 1.0f), 0.75f), AbstractC6304oM1.b(28)), ZK.b, PO2.a);
                        I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                        int b4 = AbstractC7216s03.b(to);
                        InterfaceC3431ct1 n3 = to.n();
                        InterfaceC0216Cb1 h4 = CP0.h(to, b3);
                        C0995Jo0 a3 = JO.a();
                        boolean z9 = z6;
                        if (!(to.A() instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.E()) {
                            to.m(a3);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, JO.c(), e);
                        YQ2.c(to, JO.e(), n3);
                        C6060nO b5 = JO.b();
                        if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b4))) {
                            AbstractC4244g8.n(b4, to, b4, b5);
                        }
                        YQ2.c(to, JO.d(), h4);
                        if (((Boolean) interfaceC1367Nd18.getValue()).booleanValue()) {
                            c2449Xo = c2449Xo2;
                            c1779Rc1 = c1779Rc12;
                            z4 = z3;
                            interfaceC1367Nd13 = interfaceC1367Nd16;
                            interfaceC1367Nd14 = b2;
                            z5 = z9;
                            to2 = to;
                            if (z7) {
                                c8584xU02 = c8584xU0;
                                c0767Hj0 = c0767Hj02;
                                i5 = 14;
                                if (((Boolean) interfaceC1367Nd110.getValue()).booleanValue()) {
                                    to2.b0(816677310);
                                    c9113zb1 = c9113zb13;
                                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_engine_failed, to2), androidx.compose.foundation.layout.a.m(c9113zb1, 24), K03.e().o, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 48, 0, 65016);
                                    to.u();
                                } else {
                                    c9113zb1 = c9113zb13;
                                    if (z5 && !((Boolean) interfaceC1367Nd17.getValue()).booleanValue()) {
                                        to2.b0(-1359119090);
                                        b(new C3417cq(4, interfaceC1367Nd17, context2), c8584xU02, to2, (i12 << 3) & 112);
                                        to.u();
                                    } else if (((Boolean) interfaceC1367Nd19.getValue()).booleanValue()) {
                                        i6 = 6;
                                        to2.b0(817268697);
                                        int intValue = ((Number) interfaceC1367Nd13.getValue()).intValue();
                                        to2.b0(-1359107119);
                                        boolean z10 = (z8 && d(interfaceC1367Nd14).c() == null && !((Boolean) to2.l(AbstractC3242c80.a)).booleanValue()) ? z4 : false;
                                        to.u();
                                        c6458oz = c6458oz2;
                                        c9113zb12 = c9113zb1;
                                        i7 = 0;
                                        a(intValue, z10, interfaceC9036zI0, new C1(28, context3, c6458oz2), new I(c6458oz2, 23), to, 512);
                                        e(z5, d(interfaceC1367Nd14), ((Number) interfaceC1367Nd13.getValue()).intValue() == 0 ? z4 : false, ((Number) c1569Pc.d()).floatValue(), to, 70);
                                        to.u();
                                    } else {
                                        Object h5 = AbstractC4244g8.h(-1359113349, -1359112687, to2);
                                        if (h5 == c0767Hj0) {
                                            h5 = new XH(interfaceC1367Nd19, 18);
                                            to2.l0(h5);
                                        }
                                        to.u();
                                        i6 = 6;
                                        g((InterfaceC0439Ef0) h5, c8584xU02, to2, ((i12 << 3) & 112) | 6);
                                        to.u();
                                        c9113zb12 = c9113zb1;
                                        i7 = 0;
                                        c6458oz = c6458oz2;
                                    }
                                }
                                c9113zb12 = c9113zb1;
                                i7 = 0;
                                c6458oz = c6458oz2;
                            } else {
                                to2.b0(-1359134523);
                                U80 u80 = (U80) interfaceC1367Nd1.getValue();
                                E0 e0 = new E0(context3, 18);
                                to2.b0(-1359132385);
                                i5 = 14;
                                boolean z11 = (i12 & 14) == 4 ? z4 : false;
                                Object Q8 = to.Q();
                                c0767Hj0 = c0767Hj02;
                                if (z11 || Q8 == c0767Hj0) {
                                    c8584xU02 = c8584xU0;
                                    Q8 = new D4(c8584xU02, 4);
                                    to2.l0(Q8);
                                } else {
                                    c8584xU02 = c8584xU0;
                                }
                                to.u();
                                f(u80, e0, (InterfaceC0439Ef0) Q8, to2, 0);
                                to.u();
                                i7 = 0;
                                c6458oz = c6458oz2;
                                c9113zb12 = c9113zb13;
                            }
                            i6 = 6;
                        } else {
                            to.b0(814675392);
                            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(c9113zb13, f);
                            C7547tL a4 = AbstractC7047rL.a(c3841eW2, c2449Xo2, to, 48);
                            int b6 = AbstractC7216s03.b(to);
                            InterfaceC3431ct1 B = to.B();
                            InterfaceC0216Cb1 h6 = CP0.h(to, m);
                            C0995Jo0 a5 = JO.a();
                            if (!(to.A() instanceof InterfaceC1693Qh)) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.E()) {
                                to.m(a5);
                            } else {
                                to.o0();
                            }
                            YQ2.c(to, JO.c(), a4);
                            YQ2.c(to, JO.e(), B);
                            C6060nO b7 = JO.b();
                            if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b6))) {
                                AbstractC4244g8.n(b6, to, b6, b7);
                            }
                            YQ2.c(to, JO.d(), h6);
                            AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_need_camera, to), null, K03.h(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc12.w(), to, 0, 0, 65530);
                            AbstractC8216w03.a(to, d.f(c9113zb13, 10));
                            C4885ih c4885ih = new C4885ih(r, 11);
                            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                            interfaceC1367Nd14 = b2;
                            c2449Xo = c2449Xo2;
                            z5 = z9;
                            c1779Rc1 = c1779Rc12;
                            to2 = to;
                            AbstractC6028nG.c(c4885ih, null, false, null, AbstractC1429Nt.a(K03.f(), 0L, 0L, 0L, to, 14), null, null, null, null, YM.a, to, 805306368, 494);
                            AbstractC8216w03.a(to2, d.f(c9113zb13, f2));
                            RX2.c(new E0(context2, 17), null, false, null, null, null, null, null, null, YM.b, to, 805306368, 510);
                            interfaceC1367Nd13 = interfaceC1367Nd16;
                            z4 = true;
                            AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_need_camera_hint, to2), null, K03.h(), 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65018);
                            to.t();
                            to.u();
                            i5 = 14;
                            i7 = 0;
                            i6 = 6;
                            c8584xU02 = c8584xU0;
                            c6458oz = c6458oz2;
                            c0767Hj0 = c0767Hj02;
                            c9113zb12 = c9113zb13;
                        }
                        to.t();
                        float f3 = i5;
                        AbstractC8216w03.a(to2, d.f(c9113zb12, f3));
                        to2.b0(1839866320);
                        if (z5 && d(interfaceC1367Nd14).c() == null && z8) {
                            h(d(interfaceC1367Nd14).a, d(interfaceC1367Nd14).b, to2, i7);
                            i9 = 10;
                            AbstractC8216w03.a(to2, d.f(c9113zb12, 10));
                            int i14 = d(interfaceC1367Nd14).c;
                            to2.b0(1839871135);
                            if (i14 == 0) {
                                g2 = null;
                            } else {
                                switch (AbstractC8195vw.C(i14)) {
                                    case 0:
                                        i11 = R.string.settings_safety_capture_hint_no_face;
                                        break;
                                    case 1:
                                        i11 = R.string.settings_safety_capture_hint_many_faces;
                                        break;
                                    case 2:
                                        i11 = R.string.settings_safety_lock_come_closer;
                                        break;
                                    case 3:
                                        i11 = R.string.settings_safety_capture_hint_too_close;
                                        break;
                                    case 4:
                                        i11 = R.string.settings_safety_capture_hint_off_centre;
                                        break;
                                    case 5:
                                        i11 = R.string.settings_safety_capture_hint_hold_pose;
                                        break;
                                    case 6:
                                        i11 = R.string.settings_safety_capture_hint_hold_still;
                                        break;
                                    case 7:
                                        i11 = R.string.settings_safety_capture_hint_wait;
                                        break;
                                    default:
                                        throw new RuntimeException();
                                }
                                g2 = p13.g(i11, to2);
                            }
                            to.u();
                            if (g2 == null) {
                                g2 = " ";
                            }
                            String str2 = g2;
                            i8 = i6;
                            i10 = 3;
                            AbstractC2020Tk2.b(str2, null, d(interfaceC1367Nd14).c == 7 ? a : K03.h(), 0L, null, C3370ce0.T, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.v(), to, 196608, 0, 65498);
                        } else {
                            i8 = i6;
                            i9 = 10;
                            i10 = 3;
                        }
                        to.u();
                        to2.b0(1839881445);
                        if (!z5 && z8) {
                            to2.b0(1839882574);
                            if (d(interfaceC1367Nd14).g.isEmpty()) {
                                AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_no_face, to2), null, K03.h(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65530);
                            }
                            to.u();
                            for (String str3 : d(interfaceC1367Nd14).g) {
                                C1589Ph.a.a();
                                AbstractC2020Tk2.b(str3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, 0, 0, 65530);
                            }
                        }
                        to.u();
                        String b8 = d(interfaceC1367Nd14).b();
                        to2.b0(1839891551);
                        if (b8 != null) {
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(b8, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to, 0, 0, 65530);
                        }
                        to.u();
                        EnumC2343Wn1 c2 = d(interfaceC1367Nd14).c();
                        int i15 = c2 == null ? -1 : AbstractC8742y70.a[c2.ordinal()];
                        if (i15 == -1) {
                            to2.b0(1839924671);
                            to.u();
                        } else if (i15 == z4) {
                            to2.b0(1839895939);
                            C7547tL a6 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to2, 48);
                            int b9 = AbstractC7216s03.b(to);
                            InterfaceC3431ct1 B2 = to.B();
                            InterfaceC0216Cb1 h7 = CP0.h(to2, c9113zb12);
                            KO.f.getClass();
                            C0995Jo0 a7 = JO.a();
                            if (!(to.A() instanceof InterfaceC1693Qh)) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.E()) {
                                to2.m(a7);
                            } else {
                                to.o0();
                            }
                            YQ2.c(to2, JO.c(), a6);
                            YQ2.c(to2, JO.e(), B2);
                            C6060nO b10 = JO.b();
                            if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b9))) {
                                AbstractC4244g8.n(b9, to2, b9, b10);
                            }
                            YQ2.c(to2, JO.d(), h7);
                            AbstractC2020Tk2.b(p13.g(R.string.settings_safety_capture_saved, to2), null, a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, 384, 0, 65530);
                            String g4 = p13.g(R.string.settings_safety_capture_saved_hint, to2);
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65018);
                            to.t();
                            to.u();
                        } else if (i15 == 2) {
                            to2.b0(1202649538);
                            String g5 = p13.g(R.string.settings_safety_capture_inconsistent, to2);
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(g5, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65018);
                            to.u();
                        } else if (i15 != i10) {
                            to2.b0(1203103719);
                            to.u();
                        } else {
                            to2.b0(1202880643);
                            String g6 = p13.g(R.string.settings_safety_capture_save_failed, to2);
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(g6, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, c1779Rc1.w(), to, 0, 0, 65018);
                            to.u();
                        }
                        AbstractC8216w03.a(to2, d.f(c9113zb12, f3));
                        C8803yM1 b11 = AbstractC8553xM1.b(AbstractC3385ci.g(i9), C7363sb1.X, to2, i8);
                        int b12 = AbstractC7216s03.b(to);
                        InterfaceC3431ct1 B3 = to.B();
                        InterfaceC0216Cb1 h8 = CP0.h(to2, c9113zb12);
                        KO.f.getClass();
                        C0995Jo0 a8 = JO.a();
                        if (!(to.A() instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.E()) {
                            to2.m(a8);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to2, JO.c(), b11);
                        YQ2.c(to2, JO.e(), B3);
                        C6060nO b13 = JO.b();
                        if (to.E() || !TX2.b(to.Q(), Integer.valueOf(b12))) {
                            AbstractC4244g8.n(b12, to2, b12, b13);
                        }
                        YQ2.c(to2, JO.d(), h8);
                        to2.b0(-1359021746);
                        if (z8 && d(interfaceC1367Nd14).c() == null) {
                            to2.b0(-1359019376);
                            Object Q9 = to.Q();
                            if (Q9 == c0767Hj0) {
                                Q9 = new XH(interfaceC1367Nd13, 19);
                                to2.l0(Q9);
                            }
                            to.u();
                            c8584xU03 = c8584xU02;
                            AbstractC6028nG.g((InterfaceC0439Ef0) Q9, null, false, null, null, null, null, null, null, YM.c, to, 805306374, 510);
                        } else {
                            c8584xU03 = c8584xU02;
                        }
                        to.u();
                        to2.b0(-1359010445);
                        if (d(interfaceC1367Nd14).c() == EnumC2343Wn1.O || d(interfaceC1367Nd14).c() == EnumC2343Wn1.P) {
                            C8461x c8461x = new C8461x(c6458oz, 22);
                            C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                            C1589Ph.a.a();
                            AbstractC6028nG.c(c8461x, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14), null, null, null, null, YM.d, to, 805306368, 494);
                        }
                        to.u();
                        if (d(interfaceC1367Nd14).c() == EnumC2343Wn1.N) {
                            to2.b0(820732606);
                            C9169zp1 c9169zp13 = AbstractC1429Nt.a;
                            C1589Ph.a.a();
                            AbstractC6028nG.c(c8584xU0, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14), null, null, null, null, YM.e, to, (i12 & 14) | 805306368, 494);
                            to.u();
                        } else {
                            to2.b0(820967524);
                            AbstractC6028nG.g(c8584xU0, null, false, null, null, null, null, null, null, YM.f, to, (i12 & 14) | 805306368, 510);
                            to.u();
                        }
                        to.t();
                        to.t();
                    }
                    z2 = true;
                    c = 2;
                    to.b0(1839734515);
                    if (g != null) {
                    }
                    to.r(false);
                    InterfaceC0216Cb1 b32 = androidx.compose.foundation.a.b(LZ2.f(androidx.compose.foundation.layout.a.e(AbstractC4244g8.d(c9113zb13, 12, to, c9113zb13, 1.0f), 0.75f), AbstractC6304oM1.b(28)), ZK.b, PO2.a);
                    I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                    int b42 = AbstractC7216s03.b(to);
                    InterfaceC3431ct1 n32 = to.n();
                    InterfaceC0216Cb1 h42 = CP0.h(to, b32);
                    C0995Jo0 a32 = JO.a();
                    boolean z92 = z6;
                    if (!(to.A() instanceof InterfaceC1693Qh)) {
                    }
                }
            } else {
                i2 = 1839714230;
                i3 = R.string.settings_safety_capture_title_test;
                z = false;
            }
            h = AT0.f(to, i2, i3, to, z);
            AbstractC2020Tk2.b(h, null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, 0, 0, 65530);
            float f22 = 6;
            AbstractC8216w03.a(to, d.f(c9113zb13, f22));
            if (z6) {
            }
            z2 = true;
            c = 2;
            to.b0(1839734515);
            if (g != null) {
            }
            to.r(false);
            InterfaceC0216Cb1 b322 = androidx.compose.foundation.a.b(LZ2.f(androidx.compose.foundation.layout.a.e(AbstractC4244g8.d(c9113zb13, 12, to, c9113zb13, 1.0f), 0.75f), AbstractC6304oM1.b(28)), ZK.b, PO2.a);
            I61 e22 = AbstractC5426kr.e(C7363sb1.S, false);
            int b422 = AbstractC7216s03.b(to);
            InterfaceC3431ct1 n322 = to.n();
            InterfaceC0216Cb1 h422 = CP0.h(to, b322);
            C0995Jo0 a322 = JO.a();
            boolean z922 = z6;
            if (!(to.A() instanceof InterfaceC1693Qh)) {
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.e(new H4(i, 4, c8584xU03));
        }
    }

    public static final C8707xz d(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return (C8707xz) interfaceC1367Nd1.getValue();
    }

    public static final void e(boolean z, C8707xz c8707xz, boolean z2, float f, TO to, int i) {
        to.d0(-389026630);
        C3696dx0 e = BX2.e(0, to, "guide");
        C3229c5 c3229c5 = AbstractC5473l20.d;
        C2945ax0 a2 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1100, 0, c3229c5, 2), 1, 4), "arrows", to, 29112, 0);
        C2945ax0 a3 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(2200, 0, c3229c5, 2), 1, 4), "sweep", to, 29112, 0);
        J92 b2 = AbstractC1881Sc.b(c8707xz.d, AbstractC4833iT2.q(180, 0, null, 6), "progress", to, 3120, 20);
        C1589Ph.a.a();
        FY2.a(d.c, new C7492t70(z, C1589Ph.c().k, c8707xz.c == 7, c8707xz, z2, f, b2, a3, a2), to, 6);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7742u70(z, c8707xz, z2, f, i);
        }
    }

    public static final void f(U80 u80, E0 e0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1442036933);
        if ((i & 14) == 0) {
            i2 = (to.g(u80) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(e0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(c9113zb1, 24);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            if (u80 instanceof Q80) {
                to.b0(149652880);
                Q80 q80 = (Q80) u80;
                long j = 1000000;
                String h2 = p13.h(R.string.settings_safety_capture_model_downloading, new Object[]{String.valueOf(q80.a / j), String.valueOf(q80.b / j)}, to);
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                int i4 = i2;
                AbstractC2020Tk2.b(h2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
                AbstractC8216w03.a(to, d.f(c9113zb1, 10));
                C7992v70 c7992v70 = new C7992v70(u80, 0);
                InterfaceC0216Cb1 p = d.p(c9113zb1, 220);
                c1589Ph.a();
                AbstractC7517tD1.b(c7992v70, p, C1589Ph.c().k, 0L, 0, 0.0f, null, to, 48, 120);
                RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, YM.g, to, ((i4 >> 6) & 14) | 805306368, 510);
                to.r(false);
            } else {
                int i5 = i2;
                if (u80 instanceof R80) {
                    to.b0(150557088);
                    String h3 = p13.h(R.string.settings_safety_capture_model_failed, new Object[]{AbstractC2628Zg2.q(((R80) u80).a).toLowerCase(Locale.ROOT).replace('_', ' ')}, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h3, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
                    RX2.c(e0, null, false, null, null, null, null, null, null, YM.h, to, ((i5 >> 3) & 14) | 805306368, 510);
                    RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, YM.i, to, ((i5 >> 6) & 14) | 805306368, 510);
                    to.r(false);
                } else {
                    to.b0(151143670);
                    String g = p13.g(R.string.settings_safety_capture_model_getting_ready, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
                    RX2.c(e0, null, false, null, null, null, null, null, null, YM.j, to, ((i5 >> 3) & 14) | 805306368, 510);
                    RX2.c(interfaceC0439Ef0, null, false, null, null, null, null, null, null, YM.k, to, ((i5 >> 6) & 14) | 805306368, 510);
                    to.r(false);
                }
            }
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8242w70(u80, e0, interfaceC0439Ef0, i, 0);
        }
    }

    public static final void g(InterfaceC0439Ef0 interfaceC0439Ef0, C8584xU0 c8584xU0, TO to, int i) {
        int i2;
        to.d0(-1674213667);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c8584xU0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            to.b0(-820474924);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(c9113zb1, 24);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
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
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C2553Yo c2553Yo = C7363sb1.Y;
            to.b0(-193335099);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new XH(interfaceC1367Nd1, 20);
                to.l0(Q2);
            }
            to.r(false);
            InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(c9113zb1, false, null, null, (InterfaceC0439Ef0) Q2, 7);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, e);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            to.b0(2024129535);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new C6975r3(interfaceC1367Nd1, 27);
                to.l0(Q3);
            }
            to.r(false);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC4013fD.a(booleanValue, (InterfaceC0543Ff0) Q3, null, false, AbstractC7606tZ2.a(C1589Ph.c().k, to), null, to, 48);
            String g = p13.g(R.string.settings_safety_faces_present_consent, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
            to.r(true);
            boolean booleanValue2 = ((Boolean) AbstractC4244g8.i(c9113zb1, 14, to, interfaceC1367Nd1)).booleanValue();
            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
            c1589Ph.a();
            AbstractC6028nG.c(interfaceC0439Ef0, null, booleanValue2, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14), null, null, null, null, YM.n, to, (i3 & 14) | 805306368, 490);
            RX2.c(c8584xU0, null, false, null, null, null, null, null, null, YM.o, to, ((i3 >> 3) & 14) | 805306368, 510);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(interfaceC0439Ef0, c8584xU0, i, 7);
        }
    }

    public static final void h(I70 i70, int i, TO to, int i2) {
        int i3;
        long b2;
        long j;
        char c;
        char c2;
        int i4;
        TO to2 = to;
        to2.d0(937488332);
        if ((i2 & 14) == 0) {
            i3 = (to2.g(i70) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to2.e(i) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2980b50 c2980b50 = I70.Q;
            ArrayList arrayList = new ArrayList();
            c2980b50.getClass();
            C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
            while (c2957b0.hasNext()) {
                Object next = c2957b0.next();
                if (((I70) next) != I70.O) {
                    arrayList.add(next);
                }
            }
            C2525Yh g = AbstractC3385ci.g(6);
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b3 = AbstractC8553xM1.b(g, c2553Yo, to2, 54);
            int i5 = to2.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to2.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, b3);
            YQ2.c(to2, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to2, i5, c6060nO);
            }
            YQ2.c(to2, JO.d, h);
            to2.b0(1175280802);
            Iterator it = arrayList.iterator();
            boolean z2 = false;
            int i6 = 0;
            while (it.hasNext()) {
                Object next2 = it.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    TK.s();
                    throw null;
                }
                I70 i702 = (I70) next2;
                boolean z3 = i6 < i ? true : z2;
                boolean z4 = i702 == i70 ? true : z2;
                long j2 = a;
                if (z3) {
                    b2 = ZK.b(0.18f, j2);
                } else if (z4) {
                    C1589Ph.a.a();
                    b2 = ZK.b(0.22f, C1589Ph.c().k);
                } else {
                    b2 = ZK.b(0.06f, ZK.d);
                }
                if (!z3) {
                    if (z4) {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().p;
                    } else {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().q;
                    }
                }
                long j3 = j2;
                InterfaceC0216Cb1 b4 = androidx.compose.foundation.a.b(LZ2.f(c9113zb1, AbstractC6304oM1.a()), b2, PO2.a);
                float f = 1;
                if (z4) {
                    C1589Ph.a.a();
                    j = C1589Ph.c().k;
                } else {
                    j = ZK.g;
                }
                InterfaceC0216Cb1 n2 = androidx.compose.foundation.layout.a.n(BX2.c(f, j, b4, AbstractC6304oM1.a()), 10, 5);
                I61 e = AbstractC5426kr.e(C7363sb1.O, z2);
                int i8 = to2.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to2, n2);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to2.O) {
                    to2.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to2, JO.f, e);
                YQ2.c(to2, JO.e, n3);
                C6060nO c6060nO2 = JO.g;
                if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to2, i8, c6060nO2);
                }
                YQ2.c(to2, JO.d, h2);
                String str = z3 ? "✓ " : "";
                int ordinal = i702.ordinal();
                if (ordinal == 0) {
                    c = 4;
                    c2 = 2;
                    i4 = R.string.settings_safety_capture_chip_straight;
                } else if (ordinal != 1) {
                    c2 = 2;
                    if (ordinal == 2) {
                        c = 4;
                        i4 = R.string.settings_safety_capture_chip_right;
                    } else if (ordinal != 3) {
                        c = 4;
                        if (ordinal == 4) {
                            i4 = R.string.settings_safety_capture_chip_down;
                        } else {
                            if (ordinal != 5) {
                                throw new RuntimeException();
                            }
                            i4 = R.string.settings_safety_capture_step_saving;
                        }
                    } else {
                        c = 4;
                        i4 = R.string.settings_safety_capture_chip_up;
                    }
                } else {
                    c = 4;
                    c2 = 2;
                    i4 = R.string.settings_safety_capture_chip_left;
                }
                AbstractC2020Tk2.b(AbstractC5894mj.j(str, p13.g(i4, to2)), null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                to.r(true);
                to2 = to;
                i6 = i7;
                z = z;
                c9113zb1 = c9113zb1;
                z2 = false;
            }
            TO to3 = to2;
            to3.r(z2);
            to3.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8492x70(i70, i, i2, 0);
        }
    }

    public static final void i(C6458oz c6458oz, J70 j70) {
        Object rk1;
        Object value;
        Object value2;
        ArrayList arrayList;
        int i = 1;
        c6458oz.f = true;
        ArrayList arrayList2 = j70.b;
        int size = arrayList2.size();
        float f = 1.0f;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            int size2 = arrayList2.size();
            int i4 = i3;
            while (i4 < size2) {
                float[] fArr = (float[]) arrayList2.get(i2);
                float[] fArr2 = (float[]) arrayList2.get(i4);
                float f2 = 0.0f;
                if (fArr.length != fArr2.length || fArr.length == 0) {
                    arrayList = arrayList2;
                } else {
                    int length = fArr.length;
                    double d = 0.0d;
                    double d2 = 0.0d;
                    double d3 = 0.0d;
                    int i5 = 0;
                    while (i5 < length) {
                        float f3 = fArr[i5];
                        float f4 = fArr2[i5];
                        d2 += f3 * f4;
                        d += f3 * f3;
                        d3 += f4 * f4;
                        i5++;
                        arrayList2 = arrayList2;
                    }
                    arrayList = arrayList2;
                    if (d >= 1.0E-12d && d3 >= 1.0E-12d) {
                        f2 = (float) (d2 / (Math.sqrt(d3) * Math.sqrt(d)));
                    }
                }
                f = Math.min(f, f2);
                i = 1;
                i4++;
                arrayList2 = arrayList;
            }
            i2 = i3;
        }
        File file = W5.a;
        W5.c("FACE enrol views=" + j70.b.size() + " consistency=" + String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, i)));
        if (f < 0.45f) {
            M92 m92 = c6458oz.h;
            do {
                value2 = m92.getValue();
            } while (!m92.h(value2, C8707xz.a((C8707xz) value2, null, 0, 0, 0.0f, false, EnumC2343Wn1.O, null, null, 223)));
            Z60 z60 = Z60.O;
            M92 m922 = AbstractC2988b70.c;
            Y60 y60 = new Y60(z60, c6458oz.b, c6458oz.c, SystemClock.elapsedRealtime());
            m922.getClass();
            m922.j(null, y60);
            return;
        }
        String str = c6458oz.b;
        if (AbstractC2396Xa2.p(str)) {
            str = TX2.b(c6458oz.c, "boss") ? "Boss" : "Someone";
        }
        C5751m90 c5751m90 = C5751m90.a;
        try {
            rk1 = C5751m90.i(str, C5751m90.b.contains(c6458oz.c) ? c6458oz.c : "family", j70.b);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        boolean z = !(rk1 instanceof RK1);
        M92 m923 = c6458oz.h;
        do {
            value = m923.getValue();
        } while (!m923.h(value, C8707xz.a((C8707xz) value, null, 0, 0, 0.0f, false, z ? EnumC2343Wn1.N : EnumC2343Wn1.P, null, null, 223)));
        Z60 z602 = z ? Z60.N : Z60.P;
        M92 m924 = AbstractC2988b70.c;
        Y60 y602 = new Y60(z602, c6458oz.b, c6458oz.c, SystemClock.elapsedRealtime());
        m924.getClass();
        m924.j(null, y602);
    }

    public static final String j(Context context, C70 c70) {
        O80 o80 = c70.b;
        String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(o80.c)}, 1));
        N80 n80 = o80.b;
        String valueOf = String.valueOf(n80 != null ? n80.b : null);
        int ordinal = o80.a.ordinal();
        if (ordinal == 0) {
            return AbstractC8320wQ2.h(context, R.string.settings_safety_capture_live_sure, valueOf, format);
        }
        if (ordinal == 1) {
            return AbstractC8320wQ2.h(context, R.string.settings_safety_capture_live_maybe, valueOf, format);
        }
        if (ordinal == 2) {
            return AbstractC8320wQ2.h(context, R.string.settings_safety_capture_live_unknown, format);
        }
        if (ordinal == 3) {
            return AbstractC8320wQ2.h(context, R.string.settings_safety_capture_live_too_far, new Object[0]);
        }
        throw new RuntimeException();
    }
}
