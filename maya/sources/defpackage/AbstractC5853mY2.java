package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: mY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5853mY2 {
    public static boolean a = false;
    public static Method b;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, String str2, long j, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        to.d0(1439719074);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            z2 = z;
            i3 |= to.h(z2) ? 2048 : 1024;
            if ((i & 57344) == 0) {
                i3 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
            }
            if ((46811 & i3) == 9362 || !to.F()) {
                boolean z4 = i4 == 0 ? true : z2;
                C2449Xo c2449Xo = C7363sb1.b0;
                C9113zb1 c9113zb1 = C9113zb1.b;
                C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
                int i5 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                z3 = to.a instanceof InterfaceC1693Qh;
                if (z3) {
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
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO3);
                }
                C6060nO c6060nO4 = JO.d;
                YQ2.c(to, c6060nO4, h);
                InterfaceC0216Cb1 b2 = a.b(LZ2.f(d.l(c9113zb1, 56), AbstractC6304oM1.a), AbstractC5216k03.d(3003121664L), PO2.a);
                to.b0(-685757671);
                boolean z5 = (57344 & i3) == 16384;
                Object Q = to.Q();
                if (z5 || Q == OO.a) {
                    Q = new D4(interfaceC0439Ef0, 15);
                    to.l0(Q);
                }
                to.r(false);
                InterfaceC0216Cb1 e = a.e(b2, z4, null, null, (InterfaceC0439Ef0) Q, 6);
                I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                int i6 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, e);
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
                YQ2.c(to, c6060nO, e2);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h2);
                AbstractC2020Tk2.b(str, null, 0L, UO2.e(22), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, (i3 & 14) | 3072, 0, 131062);
                to.r(true);
                AbstractC8216w03.a(to, d.f(c9113zb1, 4));
                AbstractC2020Tk2.b(str2, null, j, UO2.e(9), null, C3370ce0.U, AbstractC0223Cd0.Q, UO2.d(1.5d), null, null, 0L, 0, false, 0, 0, null, null, to, ((i3 >> 3) & 14) | 12782592 | (i3 & 896), 0, 130834);
                to.r(true);
                z2 = z4;
            } else {
                to.V();
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new IN1(str, str2, j, z2, interfaceC0439Ef0, i, i2);
                return;
            }
            return;
        }
        z2 = z;
        if ((i & 57344) == 0) {
        }
        if ((46811 & i3) == 9362) {
        }
        if (i4 == 0) {
        }
        C2449Xo c2449Xo2 = C7363sb1.b0;
        C9113zb1 c9113zb12 = C9113zb1.b;
        C7547tL a22 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo2, to, 48);
        int i52 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb12);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        z3 = to.a instanceof InterfaceC1693Qh;
        if (z3) {
        }
    }

    public static final void b(long j, boolean z, boolean z2, TO to, int i) {
        int i2;
        int i3;
        to.d0(995151389);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z2) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C3696dx0 e = BX2.e(0, to, "hud");
            C3229c5 c3229c5 = AbstractC5473l20.d;
            C2945ax0 a2 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(2800, 0, c3229c5, 2), 2, 4), "sweep", to, 29112, 0);
            C2945ax0 a3 = BX2.a(e, 0.0f, 360.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(6000, 0, c3229c5, 2), 0, 6), "rot", to, 29112, 0);
            C2945ax0 a4 = BX2.a(e, 0.35f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(900, 0, null, 6), 2, 4), "pulse", to, 29112, 0);
            FillElement fillElement = d.c;
            to.b0(1893356645);
            boolean g = ((i4 & 14) == 4) | ((i4 & 112) == 32) | to.g(a4) | to.g(a3) | to.g(a2) | ((i4 & 896) == 256);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                i3 = 6;
                Q = new JN1(j, z, z2, a4, a3, a2);
                to.l0(Q);
            } else {
                i3 = 6;
            }
            to.r(false);
            FY2.a(fillElement, (InterfaceC0543Ff0) Q, to, i3);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new KN1(j, z, z2, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0330, code lost:
    
        if (defpackage.TX2.b(r79.Q(), java.lang.Integer.valueOf(r9)) == false) goto L96;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(long j, TO to, int i) {
        int i2;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        long j2;
        long j3;
        long j4;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        C6060nO c6060nO3;
        C6060nO c6060nO4;
        C2366Wt0 c2366Wt0;
        C9113zb1 c9113zb1;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        C6060nO c6060nO5;
        C6060nO c6060nO6;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        long j5;
        int i3;
        long j6;
        int i4 = 19;
        int i5 = 6;
        to.d0(-235914571);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
            j5 = j;
            i3 = 6;
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(MayaForegroundService.G5, to);
            boolean z = ((EnumC5732m41) d.getValue()) == EnumC5732m41.P || ((EnumC5732m41) d.getValue()) == EnumC5732m41.Q;
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(MayaForegroundService.f6, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(MayaForegroundService.h6, to);
            to.b0(1515515198);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == obj) {
                Q2 = AbstractC6454oy.c(RQ2.b(context, "android.permission.CAMERA") == 0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q2;
            to.r(false);
            H2 h2 = new H2(i5);
            to.b0(1515524814);
            Object Q3 = to.Q();
            if (Q3 == obj) {
                Q3 = new TR0(interfaceC1367Nd12, i4);
                to.l0(Q3);
            }
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q3, to, 56);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            AbstractC6793qJ2.e(to, new MN1(r, interfaceC1367Nd12, null), c0589Fq2);
            to.b0(1515530275);
            boolean booleanValue = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
            C2657Zo c2657Zo = C7363sb1.S;
            C2366Wt0 c2366Wt02 = PO2.a;
            if (!booleanValue) {
                InterfaceC0216Cb1 b2 = a.b(d.c, ZK.b, c2366Wt02);
                I61 e = AbstractC5426kr.e(c2657Zo, false);
                int i6 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, b2);
                KO.f.getClass();
                InterfaceC0439Ef0 interfaceC0439Ef03 = JO.b;
                if (!(to.a instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef03);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, e);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO7 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO7);
                }
                YQ2.c(to, JO.d, h);
                String g = p13.g(R.string.shell_scan_permission, to);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, UO2.e(14), null, null, null, 0L, null, C1496Oj2.a(), UO2.e(22), 0, false, 0, 0, null, null, to, 3072, 6, 129522);
                C5276kF1 f = AbstractC4244g8.f(to, true, false);
                if (f != null) {
                    f.d = new KC(j, i, 7);
                    return;
                }
                return;
            }
            Object k = AbstractC2628Zg2.k(1515543654, to, false);
            if (k == obj) {
                k = AbstractC6217o03.g(MayaForegroundService.Z5, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1515546215, to, false);
            if (k2 == obj) {
                k2 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1515547942, to, false);
            if (k3 == obj) {
                k3 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1515549818, to, false);
            Object obj2 = k4;
            if (k4 == obj) {
                C6264oC1 c6264oC1 = new C6264oC1(context);
                c6264oC1.setImplementationMode(EnumC5264kC1.COMPATIBLE);
                to.l0(c6264oC1);
                obj2 = c6264oC1;
            }
            C6264oC1 c6264oC12 = (C6264oC1) obj2;
            to.r(false);
            AbstractC6793qJ2.e(to, new NN1(context, c6264oC12, interfaceC1367Nd13, interfaceC1367Nd14, null), (String) interfaceC1367Nd13.getValue());
            AbstractC6793qJ2.b(c0589Fq2, C8307wN1.g0, to);
            AbstractC6793qJ2.e(to, new PN1(z, c6264oC12, context, interfaceC1367Nd13, null), Boolean.valueOf(z));
            Boolean valueOf = Boolean.valueOf(d(d2));
            to.b0(1515664026);
            boolean g2 = to.g(d2);
            Object Q4 = to.Q();
            if (g2 || Q4 == obj) {
                Q4 = new QN1(interfaceC1367Nd15, d2, null);
                to.l0(Q4);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, valueOf);
            String str = (String) d3.getValue();
            to.b0(1515669548);
            boolean g3 = to.g(d3);
            Object Q5 = to.Q();
            if (g3 || Q5 == obj) {
                Q5 = new RN1(d3, interfaceC1367Nd14, null);
                to.l0(Q5);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q5, str);
            String str2 = (String) interfaceC1367Nd14.getValue();
            to.b0(1515674605);
            Object Q6 = to.Q();
            if (Q6 == obj) {
                Q6 = new SN1(interfaceC1367Nd14, null);
                to.l0(Q6);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q6, str2);
            to.b0(1515679017);
            Object Q7 = to.Q();
            if (Q7 == obj) {
                Q7 = IB0.f(4096, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) Q7;
            Object k5 = AbstractC2628Zg2.k(1515680943, to, false);
            if (k5 == obj) {
                k5 = new LN1(interfaceC1367Nd16, null);
                to.l0(k5);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) k5, c0589Fq2);
            C9113zb1 c9113zb12 = C9113zb1.b;
            FillElement fillElement = d.c;
            InterfaceC0216Cb1 b3 = a.b(fillElement, ZK.b, c2366Wt02);
            I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
            int i7 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, b3);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef04 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef04);
            } else {
                to.o0();
            }
            C6060nO c6060nO8 = JO.f;
            YQ2.c(to, c6060nO8, e2);
            C6060nO c6060nO9 = JO.e;
            YQ2.c(to, c6060nO9, n2);
            C6060nO c6060nO10 = JO.g;
            if (to.O) {
                c6060nO = c6060nO8;
            } else {
                c6060nO = c6060nO8;
            }
            AbstractC4244g8.n(i7, to, i7, c6060nO10);
            C6060nO c6060nO11 = JO.d;
            YQ2.c(to, c6060nO11, h3);
            b bVar = b.a;
            androidx.compose.ui.viewinterop.a.a(new C4743i70(c6264oC12, 2), fillElement, null, to, 48);
            C6060nO c6060nO12 = c6060nO;
            b(j, z, d(d2), to, i2 & 14);
            float f2 = 20;
            InterfaceC0216Cb1 n3 = androidx.compose.foundation.layout.a.n(c9113zb12, f2, 14);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i8 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, n3);
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef04);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO12, a2);
            YQ2.c(to, c6060nO9, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO10);
            }
            YQ2.c(to, c6060nO11, h4);
            C2553Yo c2553Yo = C7363sb1.Y;
            C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i9 = to.P;
            InterfaceC3431ct1 n5 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb12);
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef04);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO12, b4);
            YQ2.c(to, c6060nO9, n5);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                AbstractC4244g8.n(i9, to, i9, c6060nO10);
            }
            YQ2.c(to, c6060nO11, h5);
            float f3 = 7;
            InterfaceC0216Cb1 l = d.l(c9113zb12, f3);
            C6054nM1 c6054nM1 = AbstractC6304oM1.a;
            InterfaceC0216Cb1 f4 = LZ2.f(l, c6054nM1);
            if (z) {
                C1589Ph.a.a();
                c6060nO2 = c6060nO12;
                j2 = C1589Ph.c().n;
            } else {
                c6060nO2 = c6060nO12;
                C1589Ph.a.a();
                j2 = C1589Ph.c().r;
            }
            AbstractC5426kr.a(a.b(f4, j2, c2366Wt02), to, 0);
            AbstractC8216w03.a(to, d.p(c9113zb12, f3));
            long e3 = UO2.e(13);
            C3370ce0 c3370ce0 = C3370ce0.W;
            C1694Qh0 c1694Qh0 = AbstractC0223Cd0.Q;
            int i10 = (i2 << 6) & 896;
            C6060nO c6060nO13 = c6060nO2;
            AbstractC2020Tk2.b("MAYA VISION", null, j, e3, null, c3370ce0, c1694Qh0, UO2.e(3), null, null, 0L, 0, false, 0, 0, null, null, to, i10 | 12782598, 0, 130834);
            AbstractC8216w03.a(to, d.p(c9113zb12, 0));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC5426kr.a(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), to, 0);
            String format = d(d2) ? String.format(AbstractC5894mj.i("● REC ", ((Number) interfaceC1367Nd15.getValue()).intValue() / 60, ":%02d"), Arrays.copyOf(new Object[]{Integer.valueOf(((Number) interfaceC1367Nd15.getValue()).intValue() % 60)}, 1)) : ((String) interfaceC1367Nd13.getValue()).toUpperCase(Locale.ROOT).concat(" CAM");
            if (d(d2)) {
                C1589Ph.a.a();
                j3 = C1589Ph.c().o;
            } else {
                C1589Ph.a.a();
                j3 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(format, null, j3, UO2.e(11), null, C3370ce0.U, c1694Qh0, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 199680, 0, 130962);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb12, 3));
            String g4 = p13.g(d(d2) ? R.string.shell_scan_status_recording : z ? R.string.shell_scan_status_live : R.string.shell_scan_status_standby, to);
            if (z || d(d2)) {
                C1589Ph.a.a();
                j4 = C1589Ph.c().n;
            } else {
                C1589Ph.a.a();
                j4 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(g4, null, j4, UO2.e(10), null, null, c1694Qh0, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 3072, 0, 130994);
            to.r(true);
            InterfaceC0216Cb1 q = androidx.compose.foundation.layout.a.q(bVar.b(c9113zb12, C7363sb1.U), f2, 0.0f, 0.0f, 118, 6);
            C7547tL a3 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i11 = to.P;
            InterfaceC3431ct1 n6 = to.n();
            InterfaceC0216Cb1 h6 = CP0.h(to, q);
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                interfaceC0439Ef0 = interfaceC0439Ef04;
                to.m(interfaceC0439Ef0);
            } else {
                interfaceC0439Ef0 = interfaceC0439Ef04;
                to.o0();
            }
            YQ2.c(to, c6060nO13, a3);
            YQ2.c(to, c6060nO9, n6);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                c6060nO3 = c6060nO10;
                AbstractC4244g8.n(i11, to, i11, c6060nO3);
                c6060nO4 = c6060nO11;
            } else {
                c6060nO4 = c6060nO11;
                c6060nO3 = c6060nO10;
            }
            YQ2.c(to, c6060nO4, h6);
            C6060nO c6060nO14 = c6060nO4;
            C6060nO c6060nO15 = c6060nO3;
            InterfaceC0439Ef0 interfaceC0439Ef05 = interfaceC0439Ef0;
            AbstractC2020Tk2.b(AbstractC3830eU.k("FRM ", String.format("%06d", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) interfaceC1367Nd16.getValue()).intValue())}, 1)), "  SIG ", String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) interfaceC1367Nd16.getValue()).intValue() % 255)}, 1))), null, ZK.b(0.75f, j), UO2.e(9), null, null, c1694Qh0, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 3072, 0, 130994);
            String str3 = z ? "AI-FEED 0.8 FPS  LATENCY OK" : "AI-FEED OFFLINE";
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str3, null, ZK.b(0.8f, C1589Ph.c().q), UO2.e(9), null, null, c1694Qh0, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 3072, 0, 130994);
            to.b0(-1459301869);
            if (!AbstractC2396Xa2.p((String) interfaceC1367Nd14.getValue())) {
                float f5 = 4;
                String str4 = (String) AbstractC4244g8.i(c9113zb12, f5, to, interfaceC1367Nd14);
                c1589Ph.a();
                c2366Wt0 = c2366Wt02;
                c9113zb1 = c9113zb12;
                AbstractC2020Tk2.b(str4, androidx.compose.foundation.layout.a.n(a.b(LZ2.f(c9113zb12, AbstractC6304oM1.b(6)), AbstractC5216k03.d(3422552064L), c2366Wt02), 8, f5), C1589Ph.c().p, UO2.e(11), null, null, c1694Qh0, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 3072, 0, 130992);
            } else {
                c2366Wt0 = c2366Wt02;
                c9113zb1 = c9113zb12;
            }
            to.r(false);
            to.r(true);
            C9113zb1 c9113zb13 = c9113zb1;
            InterfaceC0216Cb1 q2 = androidx.compose.foundation.layout.a.q(bVar.b(c9113zb13, C7363sb1.V), 0.0f, 0.0f, 0.0f, 24, 7);
            C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.g(30), c2553Yo, to, 54);
            int i12 = to.P;
            InterfaceC3431ct1 n7 = to.n();
            InterfaceC0216Cb1 h7 = CP0.h(to, q2);
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                interfaceC0439Ef02 = interfaceC0439Ef05;
                to.m(interfaceC0439Ef02);
            } else {
                interfaceC0439Ef02 = interfaceC0439Ef05;
                to.o0();
            }
            YQ2.c(to, c6060nO13, b5);
            YQ2.c(to, c6060nO9, n7);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                c6060nO5 = c6060nO15;
                AbstractC4244g8.n(i12, to, i12, c6060nO5);
                c6060nO6 = c6060nO14;
            } else {
                c6060nO6 = c6060nO14;
                c6060nO5 = c6060nO15;
            }
            YQ2.c(to, c6060nO6, h7);
            String g5 = p13.g(R.string.shell_scan_flip, to);
            boolean z2 = !d(d2);
            to.b0(-1459275724);
            Object Q8 = to.Q();
            if (Q8 == obj) {
                interfaceC1367Nd1 = interfaceC1367Nd13;
                Q8 = new A71(interfaceC1367Nd1, 19);
                to.l0(Q8);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd13;
            }
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd17 = interfaceC1367Nd1;
            C6060nO c6060nO16 = c6060nO6;
            C6060nO c6060nO17 = c6060nO5;
            a("🔄", g5, j, z2, (InterfaceC0439Ef0) Q8, to, i10 | 24582, 0);
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(a.b(LZ2.f(d.l(c9113zb13, 74), c6054nM1), AbstractC5216k03.b(855638016), c2366Wt0), 4);
            I61 e4 = AbstractC5426kr.e(c2657Zo, false);
            int i13 = to.P;
            InterfaceC3431ct1 n8 = to.n();
            InterfaceC0216Cb1 h8 = CP0.h(to, m);
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef02);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO13, e4);
            YQ2.c(to, c6060nO9, n8);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i13))) {
                AbstractC4244g8.n(i13, to, i13, c6060nO17);
            }
            YQ2.c(to, c6060nO16, h8);
            InterfaceC0216Cb1 f6 = LZ2.f(fillElement, c6054nM1);
            long j7 = ZK.d;
            j5 = j;
            i3 = 6;
            AbstractC5426kr.a(a.e(a.a(f6, UG.T(TK.m(new ZK(j7), new ZK(j7), new ZK(ZK.b(0.55f, j5))), 0L, 0.0f, 14), null, 6), false, null, null, new JA(interfaceC7329sT, interfaceC1367Nd17, 5), 7), to, 0);
            to.r(true);
            String str5 = !d(d2) ? "🎥" : "⏹";
            String g6 = p13.g(!d(d2) ? R.string.shell_scan_rec : R.string.shell_scan_stop, to);
            if (d(d2)) {
                c1589Ph.a();
                j6 = C1589Ph.c().o;
            } else {
                j6 = j5;
            }
            a(str5, g6, j6, false, new GR0(interfaceC7329sT, d2, interfaceC1367Nd17, 20), to, 0, 8);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new KC(j5, i, i3);
        }
    }

    public static final boolean d(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v8, types: [int[]] */
    public static final int[] e(Bitmap bitmap) {
        ?? rk1;
        try {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 48, 48, true);
            int[] iArr = new int[2304];
            createScaledBitmap.getPixels(iArr, 0, 48, 0, 0, 48, 48);
            if (createScaledBitmap != bitmap) {
                createScaledBitmap.recycle();
            }
            rk1 = new int[144];
            int i = 0;
            while (true) {
                if (i >= 12) {
                    break;
                }
                int i2 = (i * 48) / 12;
                int i3 = i + 1;
                int i4 = (i3 * 48) / 12;
                int i5 = 0;
                for (int i6 = 12; i5 < i6; i6 = 12) {
                    int i7 = (i5 * 48) / i6;
                    int i8 = i5 + 1;
                    int i9 = (i8 * 48) / i6;
                    long j = 0;
                    int i10 = i2;
                    while (i10 < i4) {
                        int i11 = i10 * 48;
                        int i12 = i7;
                        while (i12 < i9) {
                            int i13 = iArr[i11 + i12];
                            j += (((i13 & 255) * 114) + ((((i13 >> 8) & 255) * 587) + (((i13 >> 16) & 255) * 299))) / 1000;
                            i12++;
                            i7 = i7;
                            i3 = i3;
                            i8 = i8;
                        }
                        i10++;
                        i3 = i3;
                    }
                    int i14 = i3;
                    int i15 = i8;
                    rk1[(i * 12) + i5] = (int) (j / ((i9 - i7) * (i4 - i2)));
                    i3 = i14;
                    i5 = i15;
                }
                i = i3;
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        int[] iArr2 = new int[0];
        boolean z = rk1 instanceof RK1;
        int[] iArr3 = rk1;
        if (z) {
            iArr3 = iArr2;
        }
        return iArr3;
    }

    public static final byte[] f(Bitmap bitmap, int i, int i2) {
        float min = Math.min(1.0f, i / Math.max(bitmap.getWidth(), bitmap.getHeight()));
        Bitmap createScaledBitmap = min < 1.0f ? Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true) : bitmap;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                PZ2.s(byteArrayOutputStream, null);
                return byteArray;
            } finally {
            }
        } finally {
            if (createScaledBitmap != bitmap) {
                createScaledBitmap.recycle();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [dv2, java.lang.Object] */
    public static boolean g(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int indexOfKey;
        Field field = AbstractC3941ev2.a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = C3690dv2.d;
        C3690dv2 c3690dv2 = (C3690dv2) view.getTag(R.id.tag_unhandled_key_event_manager);
        C3690dv2 c3690dv22 = c3690dv2;
        if (c3690dv2 == null) {
            ?? obj = new Object();
            obj.a = null;
            obj.b = null;
            obj.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, obj);
            c3690dv22 = obj;
        }
        WeakReference weakReference2 = c3690dv22.c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c3690dv22.c = new WeakReference(keyEvent);
        if (c3690dv22.b == null) {
            c3690dv22.b = new SparseArray();
        }
        SparseArray sparseArray = c3690dv22.b;
        if (keyEvent.getAction() != 1 || (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        AbstractC8232w42.l(arrayList.get(size));
        throw null;
    }
}
