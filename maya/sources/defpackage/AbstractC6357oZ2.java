package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6357oZ2 {
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0142, code lost:
    
        if (defpackage.TX2.b(r54.Q(), java.lang.Integer.valueOf(r12)) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0488, code lost:
    
        if (((java.lang.Boolean) r0.getValue()).booleanValue() != false) goto L115;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(long j, TO to, int i) {
        int i2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C9113zb1 c9113zb1;
        long j2;
        String h;
        long j3;
        C2366Wt0 c2366Wt0;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C9113zb1 c9113zb12;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        Throwable th;
        boolean z;
        Object obj;
        boolean z2;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        C6315oP0 c6315oP0;
        Context context;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        boolean z3;
        C6457oy2 c6457oy2;
        InterfaceC1367Nd1 interfaceC1367Nd17;
        to.d0(-464841548);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-1859924860);
            Object Q = to.Q();
            Object obj2 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == obj2) {
                Q = AbstractC6217o03.g("", c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-1859923124, to, false);
            if (k == obj2) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-1859921116, to, false);
            if (k2 == obj2) {
                k2 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-1859919417, to, false);
            if (k3 == obj2) {
                k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k3;
            to.r(false);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(MayaForegroundService.U5, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(MayaForegroundService.S5, to);
            C6457oy2 c6457oy22 = (C6457oy2) d.getValue();
            to.b0(-1859901971);
            boolean g = to.g(d);
            Object Q2 = to.Q();
            if (g || Q2 == obj2) {
                Q2 = new RC(d, interfaceC1367Nd111, null);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, c6457oy22);
            C6315oP0 r = AbstractC2819aR2.r(new H2(1), new SC(context2, interfaceC1367Nd19, interfaceC1367Nd110), to, 8);
            C1531Os1 c1531Os1 = (C1531Os1) d2.getValue();
            to.b0(-1859871264);
            if (c1531Os1 != null) {
                i(c1531Os1, j, new C3417cq(1, interfaceC1367Nd111, context2), new C3417cq(2, interfaceC1367Nd111, context2), to, (i2 << 3) & 112);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new KC(j, i, 1);
                    return;
                }
                return;
            }
            to.r(false);
            C9113zb1 c9113zb13 = C9113zb1.b;
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb13);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            boolean z4 = to.a instanceof InterfaceC1693Qh;
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            C6060nO c6060nO3 = JO.f;
            YQ2.c(to, c6060nO3, a);
            C6060nO c6060nO4 = JO.e;
            YQ2.c(to, c6060nO4, n);
            C6060nO c6060nO5 = JO.g;
            InterfaceC1367Nd1 interfaceC1367Nd112 = interfaceC1367Nd110;
            if (to.O) {
                interfaceC1367Nd1 = interfaceC1367Nd19;
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd19;
            }
            AbstractC4244g8.n(i3, to, i3, c6060nO5);
            C6060nO c6060nO6 = JO.d;
            YQ2.c(to, c6060nO6, h2);
            C6457oy2 c6457oy23 = (C6457oy2) d.getValue();
            to.b0(758349253);
            C2553Yo c2553Yo = C7363sb1.Y;
            C2366Wt0 c2366Wt02 = PO2.a;
            if (c6457oy23 == null) {
                interfaceC1367Nd12 = interfaceC1367Nd111;
                c9113zb12 = c9113zb13;
                c2366Wt0 = c2366Wt02;
                c6060nO = c6060nO4;
                c6060nO2 = c6060nO5;
                interfaceC1367Nd13 = d;
                z = true;
                th = null;
            } else {
                InterfaceC0216Cb1 f = LZ2.f(c9113zb13, AbstractC6304oM1.a());
                if (((Boolean) interfaceC1367Nd111.getValue()).booleanValue()) {
                    c9113zb1 = c9113zb13;
                    j2 = ZK.b(0.18f, j);
                } else {
                    c9113zb1 = c9113zb13;
                    C1589Ph.a.a();
                    j2 = C1589Ph.c().i;
                }
                InterfaceC0216Cb1 b = a.b(f, j2, c2366Wt02);
                to.b0(-1849195619);
                Object Q3 = to.Q();
                if (Q3 == obj2) {
                    Q3 = new HA(interfaceC1367Nd111, 8);
                    to.l0(Q3);
                }
                to.r(false);
                InterfaceC0216Cb1 n2 = androidx.compose.foundation.layout.a.n(a.e(b, false, null, null, (InterfaceC0439Ef0) Q3, 7), X51.c, X51.b);
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                int i4 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, n2);
                if (!z4) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO3, b2);
                YQ2.c(to, c6060nO4, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                    AbstractC4244g8.n(i4, to, i4, c6060nO5);
                }
                YQ2.c(to, c6060nO6, h3);
                boolean booleanValue = ((Boolean) interfaceC1367Nd111.getValue()).booleanValue();
                String str = c6457oy23.b;
                String str2 = c6457oy23.a;
                if (booleanValue) {
                    to.b0(-1923708955);
                    h = p13.h(R.string.shell_chat_replying_to, new Object[]{str2, str}, to);
                    to.r(false);
                } else {
                    to.b0(-1923705982);
                    h = p13.h(R.string.shell_chat_reply_to, new Object[]{str2, str}, to);
                    to.r(false);
                }
                String str3 = h;
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                if (((Boolean) interfaceC1367Nd111.getValue()).booleanValue()) {
                    C1589Ph.a.a();
                    j3 = C1589Ph.c().p;
                } else {
                    C1589Ph.a.a();
                    j3 = C1589Ph.c().q;
                }
                c2366Wt0 = c2366Wt02;
                interfaceC1367Nd12 = interfaceC1367Nd111;
                c9113zb12 = c9113zb1;
                c6060nO = c6060nO4;
                c6060nO2 = c6060nO5;
                interfaceC1367Nd13 = d;
                th = null;
                AbstractC2020Tk2.b(str3, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I, to, 0, 3072, 57338);
                z = true;
                to.r(true);
                AbstractC8216w03.a(to, d.f(c9113zb12, 6));
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = interfaceC1367Nd1;
            if (((Uri) AT0.c(to, false, 758378399, interfaceC1367Nd113)) != null) {
                InterfaceC0216Cb1 f2 = LZ2.f(c9113zb12, AbstractC6304oM1.a());
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                InterfaceC0216Cb1 b3 = a.b(f2, C1589Ph.c().i, c2366Wt0);
                to.b0(758383851);
                Object Q4 = to.Q();
                if (Q4 == obj2) {
                    interfaceC1367Nd17 = interfaceC1367Nd112;
                    Q4 = new C3131bh(interfaceC1367Nd113, interfaceC1367Nd17, 5);
                    to.l0(Q4);
                } else {
                    interfaceC1367Nd17 = interfaceC1367Nd112;
                }
                to.r(false);
                InterfaceC0216Cb1 e = a.e(b3, false, null, null, (InterfaceC0439Ef0) Q4, 7);
                float f3 = X51.c;
                float f4 = X51.b;
                InterfaceC0216Cb1 n4 = androidx.compose.foundation.layout.a.n(e, f3, f4);
                C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                int i5 = to.P;
                InterfaceC3431ct1 n5 = to.n();
                InterfaceC0216Cb1 h4 = CP0.h(to, n4);
                if (!z4) {
                    AbstractC7216s03.c();
                    throw th;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO3, b4);
                YQ2.c(to, c6060nO, n5);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO2);
                }
                YQ2.c(to, c6060nO6, h4);
                interfaceC1367Nd14 = interfaceC1367Nd113;
                C9113zb1 c9113zb14 = c9113zb12;
                InterfaceC1367Nd1 interfaceC1367Nd114 = interfaceC1367Nd12;
                interfaceC1367Nd112 = interfaceC1367Nd17;
                c6315oP0 = r;
                z3 = false;
                obj = obj2;
                context = context2;
                AbstractC0699Gs0.a(M03.k(), null, d.l(c9113zb12, 13), j, to, ((i2 << 9) & 7168) | 432, 0);
                AbstractC8216w03.a(to, d.p(c9113zb14, f4));
                to.b0(-1849148955);
                String str4 = (String) interfaceC1367Nd112.getValue();
                if (AbstractC2396Xa2.p(str4)) {
                    str4 = p13.g(R.string.shell_chat_attachment_default, to);
                }
                to.r(false);
                String h5 = p13.h(R.string.shell_chat_attachment_remove, new Object[]{str4}, to);
                C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                interfaceC1367Nd16 = interfaceC1367Nd114;
                interfaceC1367Nd15 = interfaceC1367Nd18;
                AbstractC2020Tk2.b(h5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I2, to, 0, 3072, 57338);
                z2 = true;
                to.r(true);
                AbstractC8216w03.a(to, d.f(c9113zb14, 6));
            } else {
                obj = obj2;
                z2 = z;
                interfaceC1367Nd14 = interfaceC1367Nd113;
                interfaceC1367Nd15 = interfaceC1367Nd18;
                c6315oP0 = r;
                context = context2;
                interfaceC1367Nd16 = interfaceC1367Nd12;
                z3 = false;
            }
            to.r(z3);
            String str5 = (String) interfaceC1367Nd15.getValue();
            to.b0(758413554);
            Object Q5 = to.Q();
            if (Q5 == obj) {
                Q5 = new C6975r3(interfaceC1367Nd15, 17);
                to.l0(Q5);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q5;
            to.r(z3);
            InterfaceC1367Nd1 interfaceC1367Nd115 = interfaceC1367Nd16;
            C1461Ob c1461Ob = new C1461Ob(context, interfaceC1367Nd15, interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd112, 2);
            boolean z5 = ((Uri) interfaceC1367Nd14.getValue()) != null ? z2 : z3;
            C4885ih c4885ih = new C4885ih(c6315oP0, 5);
            C6457oy2 c6457oy24 = (C6457oy2) interfaceC1367Nd13.getValue();
            if (c6457oy24 != null) {
                c6457oy2 = c6457oy24;
            }
            c6457oy2 = th;
            to.b0(758422055);
            Object h6 = c6457oy2 == 0 ? th : p13.h(R.string.shell_chat_reply_hint, new Object[]{c6457oy2.b}, to);
            to.r(z3);
            to.b0(758420170);
            String g2 = h6 == null ? p13.g(R.string.shell_chat_ask_anything, to) : h6;
            to.r(z3);
            N03.a(str5, interfaceC0543Ff0, c1461Ob, j, z5, c4885ih, g2, false, 0, false, 0L, 0L, to, ((i2 << 9) & 7168) | 48, 0, 3968);
            to.r(true);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new KC(j, i, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c6, code lost:
    
        if (defpackage.TX2.b(r70.Q(), java.lang.Integer.valueOf(r13)) == false) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(long j, TO to, int i) {
        Context context;
        ArrayList arrayList;
        C0767Hj0 c0767Hj0;
        InterfaceC7329sT interfaceC7329sT;
        int i2;
        int i3;
        OC oc;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C0767Hj0 c0767Hj02;
        float f;
        boolean z;
        long j2;
        TO to2;
        TO to3;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C6060nO c6060nO;
        boolean z2;
        C6060nO c6060nO2;
        long j3;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        C6060nO c6060nO3;
        C2553Yo c2553Yo;
        C6060nO c6060nO4;
        C0767Hj0 c0767Hj03;
        C6060nO c6060nO5;
        boolean z3;
        boolean z4;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        long j4 = j;
        to.d0(1997263735);
        int i4 = (i & 14) == 0 ? (to.f(j4) ? 4 : 2) | i : i;
        if ((i4 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(1569513235);
            Object Q = to.Q();
            C0767Hj0 c0767Hj04 = OO.a;
            if (Q == c0767Hj04) {
                Q = OC.k.v(context2);
                to.l0(Q);
            }
            OC oc2 = (OC) Q;
            to.r(false);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(oc2.f, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(oc2.h, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(MayaForegroundService.O5, to);
            InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(MayaForegroundService.G5, to);
            InterfaceC1367Nd1 d5 = AbstractC6571pQ2.d(MayaForegroundService.Q5, to);
            boolean z5 = (((EnumC5732m41) d4.getValue()) == EnumC5732m41.N || ((EnumC5732m41) d4.getValue()) == EnumC5732m41.R) ? false : true;
            to.b0(1569535928);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj04) {
                Q2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(1569538218, to, false);
            if (k == c0767Hj04) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1569540106, to, false);
            if (k2 == c0767Hj04) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k2;
            to.r(false);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj04) {
                Q3 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q3).N;
            if (((FS) interfaceC1367Nd16.getValue()) != null) {
                List<PC> list = ((FS) interfaceC1367Nd16.getValue()).c;
                ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
                for (PC pc : list) {
                    arrayList2.add(new QC(pc.b, pc.a, false));
                    context2 = context2;
                }
                context = context2;
                arrayList = arrayList2;
            } else {
                context = context2;
                if (z5) {
                    arrayList = (List) d3.getValue();
                } else {
                    List<PC> list2 = (List) d.getValue();
                    arrayList = new ArrayList(UK.t(list2, 10));
                    for (PC pc2 : list2) {
                        arrayList.add(new QC(pc2.b, pc2.a, false));
                    }
                }
            }
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(XT2.b(d.c), 14, 0.0f, 2);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            InterfaceC1693Qh interfaceC1693Qh = to.a;
            if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO6 = JO.f;
            YQ2.c(to, c6060nO6, a);
            C6060nO c6060nO7 = JO.e;
            YQ2.c(to, c6060nO7, n);
            C6060nO c6060nO8 = JO.g;
            if (to.O) {
                c0767Hj0 = c0767Hj04;
            } else {
                c0767Hj0 = c0767Hj04;
            }
            AbstractC4244g8.n(i5, to, i5, c6060nO8);
            C6060nO c6060nO9 = JO.d;
            YQ2.c(to, c6060nO9, h);
            float f2 = 6;
            InterfaceC0216Cb1 o2 = androidx.compose.foundation.layout.a.o(d.d(c9113zb1, 1.0f), 0.0f, f2, 1);
            C2553Yo c2553Yo2 = C7363sb1.Y;
            C7562tO2 c7562tO22 = AbstractC3385ci.a;
            InterfaceC1367Nd1 interfaceC1367Nd19 = interfaceC1367Nd18;
            ArrayList arrayList3 = arrayList;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO22, c2553Yo2, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, o2);
            if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO6, b);
            YQ2.c(to, c6060nO7, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO8);
            }
            YQ2.c(to, c6060nO9, h2);
            if (((FS) interfaceC1367Nd16.getValue()) == null) {
                to.b0(1622690758);
                to.b0(1022174408);
                if (z5) {
                    InterfaceC0216Cb1 f3 = LZ2.f(d.l(c9113zb1, f2), AbstractC6304oM1.a);
                    C1589Ph.a.a();
                    c6060nO = c6060nO7;
                    z2 = false;
                    AbstractC5426kr.a(a.b(f3, C1589Ph.c().n, PO2.a), to, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, X51.b));
                } else {
                    c6060nO = c6060nO7;
                    z2 = false;
                }
                to.r(z2);
                String g = p13.g(z5 ? R.string.shell_chat_live : R.string.shell_chat_title, to);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                if (z5) {
                    C1589Ph.a.a();
                    c6060nO2 = c6060nO9;
                    j3 = C1589Ph.c().p;
                } else {
                    c6060nO2 = c6060nO9;
                    C1589Ph.a.a();
                    j3 = C1589Ph.c().q;
                }
                C6060nO c6060nO10 = c6060nO;
                interfaceC7329sT = interfaceC7329sT2;
                i3 = 6;
                i2 = 14;
                C0767Hj0 c0767Hj05 = c0767Hj0;
                C6060nO c6060nO11 = c6060nO2;
                oc = oc2;
                AbstractC2020Tk2.b(g, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
                to.b0(1022201031);
                if ((!((List) d2.getValue()).isEmpty()) || (!arrayList3.isEmpty())) {
                    InterfaceC0216Cb1 f4 = LZ2.f(c9113zb1, AbstractC6304oM1.a);
                    to.b0(1022208957);
                    Object Q4 = to.Q();
                    if (Q4 == c0767Hj05) {
                        interfaceC1367Nd13 = interfaceC1367Nd19;
                        Q4 = new HA(interfaceC1367Nd13, 9);
                        to.l0(Q4);
                    } else {
                        interfaceC1367Nd13 = interfaceC1367Nd19;
                    }
                    to.r(false);
                    InterfaceC0216Cb1 e = a.e(f4, false, null, null, (InterfaceC0439Ef0) Q4, 7);
                    float f5 = X51.c;
                    float f6 = X51.b;
                    InterfaceC0216Cb1 n3 = androidx.compose.foundation.layout.a.n(e, f5, f6);
                    C8803yM1 b2 = AbstractC8553xM1.b(c7562tO22, c2553Yo2, to, 48);
                    int i7 = to.P;
                    InterfaceC3431ct1 n4 = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, n3);
                    if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO6, b2);
                    YQ2.c(to, c6060nO10, n4);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                        c6060nO3 = c6060nO8;
                        AbstractC4244g8.n(i7, to, i7, c6060nO3);
                    } else {
                        c6060nO3 = c6060nO8;
                    }
                    YQ2.c(to, c6060nO11, h3);
                    C1854Rv0 E = M03.E();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    c2553Yo = c2553Yo2;
                    interfaceC1367Nd19 = interfaceC1367Nd13;
                    c6060nO4 = c6060nO11;
                    c0767Hj03 = c0767Hj05;
                    c6060nO5 = c6060nO10;
                    AbstractC0699Gs0.a(E, null, d.l(c9113zb1, 15), C1589Ph.c().q, to, 432, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, f6));
                    String g2 = p13.g(R.string.shell_chat_clear, to);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                    z3 = true;
                    to.r(true);
                } else {
                    z3 = true;
                    c6060nO3 = c6060nO8;
                    c0767Hj03 = c0767Hj05;
                    c6060nO5 = c6060nO10;
                    c6060nO4 = c6060nO11;
                    c2553Yo = c2553Yo2;
                }
                to.r(false);
                if (((List) d2.getValue()).isEmpty() ^ z3) {
                    InterfaceC0216Cb1 f7 = LZ2.f(c9113zb1, AbstractC6304oM1.a);
                    to.b0(1022236476);
                    Object Q5 = to.Q();
                    C0767Hj0 c0767Hj06 = c0767Hj03;
                    if (Q5 == c0767Hj06) {
                        interfaceC1367Nd15 = interfaceC1367Nd17;
                        Q5 = new HA(interfaceC1367Nd15, 10);
                        to.l0(Q5);
                    } else {
                        interfaceC1367Nd15 = interfaceC1367Nd17;
                    }
                    to.r(false);
                    InterfaceC0216Cb1 e2 = a.e(f7, false, null, null, (InterfaceC0439Ef0) Q5, 7);
                    float f8 = X51.c;
                    float f9 = X51.b;
                    InterfaceC0216Cb1 n5 = androidx.compose.foundation.layout.a.n(e2, f8, f9);
                    C8803yM1 b3 = AbstractC8553xM1.b(c7562tO22, c2553Yo, to, 48);
                    int i8 = to.P;
                    InterfaceC3431ct1 n6 = to.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to, n5);
                    if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO6, b3);
                    YQ2.c(to, c6060nO5, n6);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to, i8, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h4);
                    C1854Rv0 P = M03.P();
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    interfaceC1367Nd14 = interfaceC1367Nd15;
                    c0767Hj02 = c0767Hj06;
                    z4 = false;
                    AbstractC0699Gs0.a(P, null, d.l(c9113zb1, 15), C1589Ph.c().q, to, 432, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, f9));
                    String h5 = p13.h(R.string.shell_chat_history, new Object[]{String.valueOf(((List) d2.getValue()).size())}, to);
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(h5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65530);
                    to.r(true);
                } else {
                    z4 = false;
                    interfaceC1367Nd14 = interfaceC1367Nd17;
                    c0767Hj02 = c0767Hj03;
                }
                to.r(z4);
                interfaceC1367Nd1 = interfaceC1367Nd14;
                f = Float.MAX_VALUE;
                z = true;
            } else {
                interfaceC7329sT = interfaceC7329sT2;
                C0767Hj0 c0767Hj07 = c0767Hj0;
                i2 = 14;
                i3 = 6;
                oc = oc2;
                to.b0(1625301733);
                String h6 = p13.h(R.string.shell_chat_old_chat, new Object[]{OC.g(((FS) interfaceC1367Nd16.getValue()).a)}, to);
                interfaceC1367Nd1 = interfaceC1367Nd17;
                C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph c1589Ph3 = C1589Ph.a;
                c1589Ph3.a();
                AbstractC2020Tk2.b(h6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to, 0, 0, 65530);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
                InterfaceC0216Cb1 f10 = LZ2.f(c9113zb1, AbstractC6304oM1.a);
                to.b0(1022274392);
                Object Q6 = to.Q();
                if (Q6 == c0767Hj07) {
                    Q6 = new HA(interfaceC1367Nd16, 11);
                    to.l0(Q6);
                }
                to.r(false);
                InterfaceC0216Cb1 e3 = a.e(f10, false, null, null, (InterfaceC0439Ef0) Q6, 7);
                float f11 = X51.c;
                float f12 = X51.b;
                InterfaceC0216Cb1 n7 = androidx.compose.foundation.layout.a.n(e3, f11, f12);
                C8803yM1 b4 = AbstractC8553xM1.b(c7562tO22, c2553Yo2, to, 48);
                int i9 = to.P;
                InterfaceC3431ct1 n8 = to.n();
                InterfaceC0216Cb1 h7 = CP0.h(to, n7);
                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO6, b4);
                YQ2.c(to, c6060nO7, n8);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                    AbstractC4244g8.n(i9, to, i9, c6060nO8);
                }
                YQ2.c(to, c6060nO9, h7);
                C1854Rv0 y = M03.y();
                c1589Ph3.a();
                c0767Hj02 = c0767Hj07;
                f = Float.MAX_VALUE;
                AbstractC0699Gs0.a(y, null, d.l(c9113zb1, 15), C1589Ph.c().q, to, 432, 0);
                AbstractC8216w03.a(to, d.p(c9113zb1, f12));
                String g3 = p13.g(R.string.shell_common_close, to);
                C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph3.a();
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to, 0, 0, 65530);
                z = true;
                to.r(true);
                to.r(false);
            }
            to.r(z);
            JF0 a2 = KF0.a(to);
            Integer valueOf = Integer.valueOf(arrayList3.size());
            FS fs = (FS) interfaceC1367Nd16.getValue();
            Boolean bool = (Boolean) d5.getValue();
            bool.getClass();
            AbstractC6793qJ2.g(valueOf, fs, bool, new TC(arrayList3, a2, d5, interfaceC1367Nd16, null), to);
            EnumC7733u5 i10 = AbstractC8324wR2.i(to);
            InterfaceC0216Cb1 d6 = d.d(c9113zb1, 1.0f);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            C0767Hj0 c0767Hj08 = c0767Hj02;
            int i11 = i2;
            Context context3 = context;
            InterfaceC1367Nd1 interfaceC1367Nd110 = interfaceC1367Nd19;
            int i12 = i3;
            TY2.a(d6.k(new LayoutWeightElement(BU2.h(1.0f, f), true)), a2, null, false, null, null, null, false, new VC(arrayList3, j, d5, interfaceC1367Nd16, i10), to, 0, 252);
            if (((FS) interfaceC1367Nd16.getValue()) == null) {
                to2 = to;
                to2.b0(-5668211);
                j2 = j;
                a(j2, to2, i4 & 14);
                List list3 = AbstractC0163Bo0.a;
                AbstractC8216w03.a(to2, d.f(c9113zb1, JZ2.i() ? 8 : 34));
                to2.r(false);
            } else {
                j2 = j;
                to2 = to;
                to2.b0(-5493123);
                List list4 = AbstractC0163Bo0.a;
                AbstractC8216w03.a(to2, d.f(c9113zb1, JZ2.i() ? 8 : 34));
                to2.r(false);
            }
            to2.r(true);
            to2.b0(1569782814);
            if (((Boolean) interfaceC1367Nd110.getValue()).booleanValue()) {
                to2.b0(1569784384);
                Object Q7 = to.Q();
                if (Q7 == c0767Hj08) {
                    Q7 = new HA(interfaceC1367Nd110, 12);
                    to2.l0(Q7);
                }
                to2.r(false);
                j4 = j2;
                to3 = to2;
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q7, AbstractC1416Np2.o(2136124164, to2, new Q6((AS) interfaceC7329sT, interfaceC1367Nd110, interfaceC1367Nd16, context3, 3)), null, AbstractC1416Np2.o(-2040401658, to2, new C7225s3(interfaceC1367Nd110, i12)), null, IM.d, IM.e, null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
            } else {
                to3 = to2;
                j4 = j2;
            }
            to3.r(false);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                to3.b0(1569808959);
                Object Q8 = to.Q();
                if (Q8 == c0767Hj08) {
                    interfaceC1367Nd12 = interfaceC1367Nd1;
                    Q8 = new HA(interfaceC1367Nd12, i11);
                    to3.l0(Q8);
                } else {
                    interfaceC1367Nd12 = interfaceC1367Nd1;
                }
                to3.r(false);
                C1589Ph.a.a();
                AbstractC6114nb1.a((InterfaceC0439Ef0) Q8, null, null, 0.0f, null, C1589Ph.c().h, 0L, 0.0f, 0L, null, null, null, AbstractC1416Np2.o(-78450328, to3, new C8225w3(d2, interfaceC1367Nd16, interfaceC1367Nd12, oc, 6)), to, 6, 384, 4062);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new KC(j4, i, 3);
        }
    }

    public static final void c(IW1 iw1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, TO to, int i) {
        to.d0(1395236018);
        Object Q = to.Q();
        Object obj = OO.a;
        if (Q == obj) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(879840678);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == obj) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(879842595, to, false);
        if (k == obj) {
            k = AbstractC6217o03.g("", c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(879844263, to, false);
        if (k2 == obj) {
            k2 = AbstractC6217o03.g("maya", c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(879847076, to, false);
        if (k3 == obj) {
            k3 = AbstractC6217o03.g("hinglish", c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(879849893, to, false);
        if (k4 == obj) {
            k4 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(879851718, to, false);
        if (k5 == obj) {
            k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(879856133, to, false);
        if (k6 == obj) {
            k6 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(879862341, to, false);
        if (k7 == obj) {
            k7 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
        to.r(false);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(879873394);
        boolean g = to.g(context);
        Object Q3 = to.Q();
        if (g || Q3 == obj) {
            Q3 = C6719q10.c.D(context);
            to.l0(Q3);
        }
        C6719q10 c6719q10 = (C6719q10) Q3;
        Object k8 = AbstractC2628Zg2.k(879875494, to, false);
        if (k8 == obj) {
            k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k8;
        Object k9 = AbstractC2628Zg2.k(879877443, to, false);
        if (k9 == obj) {
            k9 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k9);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k9;
        Object k10 = AbstractC2628Zg2.k(879879238, to, false);
        if (k10 == obj) {
            k10 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k10);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k10;
        to.r(false);
        boolean z = ((EnumC4787iI0) AbstractC6571pQ2.d(C4536hI0.w.r(context).g, to).getValue()) == EnumC4787iI0.P;
        to.b0(879898629);
        Object Q4 = to.Q();
        if (Q4 == obj) {
            Q4 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
            to.l0(Q4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) Q4;
        Object k11 = AbstractC2628Zg2.k(879903558, to, false);
        if (k11 == obj) {
            k11 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k11);
        }
        InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k11;
        to.r(false);
        AbstractC6793qJ2.e(to, new C3093bX1(iw1, c6719q10, context, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd112, interfaceC1367Nd113, interfaceC1367Nd1, null), C0589Fq2.a);
        InterfaceC0216Cb1 n = n(to);
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i2 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, n);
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
        YQ2.c(to, JO.f, a);
        YQ2.c(to, JO.e, n2);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(1030043237);
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            AS as = (AS) interfaceC7329sT;
            AbstractC5106jZ2.k(M03.f0(), p13.g(R.string.settings_core_maya_name_title, to), null, p13.g(R.string.settings_core_maya_name_sub, to), 0L, null, false, "maya.name", AbstractC1416Np2.o(-1054862489, to, new N4(1, as, interfaceC1367Nd12, iw1)), to, 113246208, 116);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 16;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(RP2.d(), p13.g(R.string.settings_core_maya_persona_title, to), null, p13.g(R.string.settings_core_maya_persona_sub, to), 0L, null, false, "maya.persona", AbstractC1416Np2.o(-705148706, to, new N4(2, as, interfaceC1367Nd13, iw1)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_core_hub_secret_title, to), null, p13.g(R.string.settings_core_hub_secret_sub, to), 0L, null, false, "page.secret", AbstractC1416Np2.o(549633311, to, new C8725y3(interfaceC0439Ef0, 14)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(AbstractC3082bU2.d(), p13.g(R.string.settings_core_maya_memory_title, to), null, p13.g(R.string.settings_core_maya_memory_sub, to), 0L, null, false, "maya.memory", AbstractC1416Np2.o(1804415328, to, new N4(3, as, interfaceC1367Nd18, iw1)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.i(RP2.d(), p13.g(R.string.settings_core_hub_voice_engine_title, to), p13.g(R.string.settings_core_hub_voice_engine_sub, to), interfaceC0439Ef02, null, 0L, "page.voice_engine", to, ((i << 3) & 7168) | 1572864);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.i(M03.k0(), p13.g(R.string.settings_core_hub_messages_title, to), p13.g(R.string.settings_core_maya_messages_sub, to), interfaceC0439Ef03, null, 0L, "page.messages", to, (i & 7168) | 1572864);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.g0(), p13.g(R.string.settings_core_maya_reels_title, to), null, p13.g(R.string.settings_core_maya_reels_sub, to), 0L, null, false, "maya.reels_auto", AbstractC1416Np2.o(-1235769951, to, new C5980n4(2, as, interfaceC1367Nd113, context)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.V(), p13.g(R.string.settings_core_maya_language_title, to), null, p13.g(R.string.settings_core_maya_language_sub, to), 0L, null, false, "maya.language", AbstractC1416Np2.o(19012066, to, new N4(4, as, interfaceC1367Nd14, iw1)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.f("update"), p13.g(R.string.settings_core_maya_updates_title, to), null, p13.g(R.string.settings_core_maya_updates_sub, to), 0L, null, false, "maya.auto_update", AbstractC1416Np2.o(1273794083, to, new C5980n4(3, as, interfaceC1367Nd112, context)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.n(), p13.g(R.string.settings_core_maya_call_title, to), null, p13.g(R.string.settings_core_maya_call_sub, to), 0L, null, false, "maya.calls", AbstractC1416Np2.o(-1766391196, to, new C2975b4(interfaceC1367Nd15, as, context, interfaceC1367Nd16, interfaceC1367Nd17, 11)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.G(), p13.g(R.string.settings_core_maya_driving_title, to), null, p13.g(R.string.settings_core_maya_driving_sub, to), 0L, null, false, "maya.driving", AbstractC1416Np2.o(-511609179, to, new C5258kB(z, interfaceC1367Nd19, c6719q10, context, interfaceC1367Nd110, interfaceC1367Nd111)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, 8));
            to.r(false);
        } else {
            to.r(false);
        }
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) iw1, (Object) interfaceC0439Ef0, (InterfaceC0751Hf0) interfaceC0439Ef02, (InterfaceC0751Hf0) interfaceC0439Ef03, i, 16);
        }
    }

    public static final void d(IW1 iw1, TO to, int i) {
        IW1 iw12;
        TO to2;
        to.d0(-1827197238);
        to.b0(1836017578);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(1836019303, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g("", c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(1836021002, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(1836022762, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(1836024583, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(1836026247, to, false);
        if (k5 == c0767Hj0) {
            k5 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(1836027879, to, false);
        if (k6 == c0767Hj0) {
            k6 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(1836029642, to, false);
        if (k7 == c0767Hj0) {
            k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
        Object k8 = AbstractC2628Zg2.k(1836031466, to, false);
        if (k8 == c0767Hj0) {
            k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k8;
        Object k9 = AbstractC2628Zg2.k(1836033287, to, false);
        if (k9 == c0767Hj0) {
            k9 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k9);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k9;
        Object k10 = AbstractC2628Zg2.k(1836034986, to, false);
        if (k10 == c0767Hj0) {
            k10 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k10);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k10;
        Object k11 = AbstractC2628Zg2.k(1836036746, to, false);
        if (k11 == c0767Hj0) {
            k11 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k11);
        }
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k11;
        to.r(false);
        AbstractC6793qJ2.e(to, new C5598lX1(iw1, interfaceC1367Nd12, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd110, interfaceC1367Nd1, null), C0589Fq2.a);
        InterfaceC0216Cb1 n = n(to);
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i2 = to.P;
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
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(641109689);
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            iw12 = iw1;
            to2 = to;
            AbstractC5106jZ2.k(M03.g(), p13.g(R.string.settings_core_optional_maps_title, to), null, p13.g(R.string.settings_core_optional_maps_sub, to), 0L, null, false, "optional.maps", AbstractC1416Np2.o(1852186047, to, new C6098nX1(interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, iw12)), to, 113246208, 116);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 8;
            AbstractC8216w03.a(to2, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(IY2.e(), p13.g(R.string.settings_core_optional_search_title, to2), null, p13.g(R.string.settings_core_optional_search_sub, to2), 0L, null, false, "optional.search", AbstractC1416Np2.o(580827638, to2, new C8475x3(interfaceC1367Nd15, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd16, interfaceC1367Nd17, iw1, 9)), to, 113246208, 116);
            AbstractC8216w03.a(to2, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(RP2.d(), p13.g(R.string.settings_core_optional_image_title, to2), null, p13.g(R.string.settings_core_optional_image_sub, to2), 0L, null, false, "optional.images", AbstractC1416Np2.o(-380797577, to2, new C6098nX1(iw12, interfaceC1367Nd110, interfaceC1367Nd111, interfaceC1367Nd112)), to, 113246208, 116);
            AbstractC8216w03.a(to2, d.f(c9113zb1, f));
            to2.r(false);
        } else {
            to.r(false);
            iw12 = iw1;
            to2 = to;
        }
        to2.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw12, i, 9);
        }
    }

    public static final void e(IW1 iw1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        to.d0(584193910);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-1439921910);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(-1439920153, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g("", c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-1439918358, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-1439916502, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(-1439914713, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(-1439912957, to, false);
        if (k5 == c0767Hj0) {
            k5 = AbstractC6217o03.g("male", c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(-1439910201, to, false);
        if (k6 == c0767Hj0) {
            k6 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(-1439908409, to, false);
        if (k7 == c0767Hj0) {
            k7 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
        Object k8 = AbstractC2628Zg2.k(-1439906809, to, false);
        if (k8 == c0767Hj0) {
            k8 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k8;
        Object k9 = AbstractC2628Zg2.k(-1439905046, to, false);
        if (k9 == c0767Hj0) {
            k9 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k9);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k9;
        Object k10 = AbstractC2628Zg2.k(-1439903318, to, false);
        if (k10 == c0767Hj0) {
            k10 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k10);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k10;
        Object k11 = AbstractC2628Zg2.k(-1439892985, to, false);
        if (k11 == c0767Hj0) {
            k11 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k11);
        }
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k11;
        Object k12 = AbstractC2628Zg2.k(-1439886522, to, false);
        if (k12 == c0767Hj0) {
            k12 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k12);
        }
        InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k12;
        Object k13 = AbstractC2628Zg2.k(-1439882742, to, false);
        if (k13 == c0767Hj0) {
            k13 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k13);
        }
        InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k13;
        Object k14 = AbstractC2628Zg2.k(-1439880953, to, false);
        if (k14 == c0767Hj0) {
            k14 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k14);
        }
        InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k14;
        Object k15 = AbstractC2628Zg2.k(-1439879289, to, false);
        if (k15 == c0767Hj0) {
            k15 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k15);
        }
        InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) k15;
        Object k16 = AbstractC2628Zg2.k(-1439877654, to, false);
        if (k16 == c0767Hj0) {
            k16 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k16);
        }
        InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) k16;
        Object k17 = AbstractC2628Zg2.k(-1439875958, to, false);
        if (k17 == c0767Hj0) {
            k17 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k17);
        }
        InterfaceC1367Nd1 interfaceC1367Nd118 = (InterfaceC1367Nd1) k17;
        to.r(false);
        AbstractC6793qJ2.e(to, new C6598pX1(iw1, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd112, interfaceC1367Nd115, interfaceC1367Nd116, interfaceC1367Nd1, null), C0589Fq2.a);
        InterfaceC0216Cb1 n = n(to);
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i2 = to.P;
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
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(-826720035);
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            AS as = (AS) interfaceC7329sT;
            AbstractC5106jZ2.k(M03.f0(), p13.g(R.string.settings_core_personal_name_title, to), null, p13.g(R.string.settings_core_personal_name_sub, to), 0L, null, false, "personal.name", AbstractC1416Np2.o(-777086933, to, new C2975b4(as, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, iw1)), to, 113246208, 116);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 16;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.f0(), p13.g(R.string.settings_core_personal_gender_title, to), null, p13.g(R.string.settings_core_personal_gender_sub, to), 0L, null, false, "personal.gender", AbstractC1416Np2.o(-101278814, to, new N4(6, as, interfaceC1367Nd16, iw1)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.n(), p13.g(R.string.settings_core_personal_phone_title, to), null, p13.g(R.string.settings_core_personal_phone_sub, to), 0L, null, false, "personal.phone", AbstractC1416Np2.o(-91508253, to, new N4(7, as, interfaceC1367Nd15, iw1)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(M03.b0(), p13.g(R.string.settings_core_personal_music_title, to), null, p13.g(R.string.settings_core_personal_music_sub, to), 0L, null, false, "personal.music", AbstractC1416Np2.o(-81737692, to, new C8097vX1(interfaceC1367Nd17, as, iw1, interfaceC1367Nd18)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_core_personal_key_title, to), null, p13.g(R.string.settings_core_personal_key_sub, to), 0L, null, false, "personal.api_key", AbstractC1416Np2.o(-71967131, to, new V4(interfaceC0439Ef0, interfaceC1367Nd19, interfaceC1367Nd112, context, interfaceC1367Nd110, interfaceC1367Nd113, interfaceC1367Nd111, iw1, as, interfaceC1367Nd114)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            AbstractC5106jZ2.k(AbstractC7542tJ2.e(), "YouTube", null, p13.g(R.string.settings_core_personal_yt_sub, to), 0L, null, false, "personal.youtube", AbstractC1416Np2.o(-62196570, to, new C8475x3(interfaceC1367Nd115, as, iw1, interfaceC1367Nd116, interfaceC1367Nd117, interfaceC1367Nd118, 10)), to, 113246256, 116);
            AbstractC8216w03.a(to, d.f(c9113zb1, 8));
            to.r(false);
        } else {
            to.r(false);
        }
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3977f4(iw1, interfaceC0439Ef0, i, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(boolean z, boolean z2, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i5;
        boolean z4;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        int i6 = 3;
        to.d0(-1291103672);
        if ((i & 14) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            z3 = z2;
            i3 |= to.h(z3) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                interfaceC0216Cb12 = interfaceC0216Cb1;
                i3 |= to.g(interfaceC0216Cb12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                if ((i & 7168) == 0) {
                    i3 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
                }
                i5 = i3;
                if ((i5 & 5851) == 1170 || !to.F()) {
                    boolean z5 = i7 != 0 ? true : z3;
                    InterfaceC0216Cb1 interfaceC0216Cb14 = i4 != 0 ? C9113zb1.b : interfaceC0216Cb12;
                    to.b0(1874635531);
                    if (JZ2.i()) {
                        AbstractC6028nG.a(p13.g(z ? R.string.settings_core_saved : R.string.settings_core_save, to), interfaceC0439Ef0, interfaceC0216Cb14, true, z ? AbstractC7106rZ2.m() : null, z5, false, to, ((i5 >> 6) & 112) | 3072 | (i5 & 896) | ((i5 << 12) & 458752), 64);
                        to.r(false);
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C9097zX1(z, z5, interfaceC0216Cb14, interfaceC0439Ef0, i, i2, 0);
                            return;
                        }
                        return;
                    }
                    to.r(false);
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(interfaceC0439Ef0, interfaceC0216Cb14, z5, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC1416Np2.o(1857235060, to, new C8135vh(z, i6)), to, ((i5 >> 9) & 14) | 805306368 | ((i5 >> 3) & 112) | ((i5 << 3) & 896), 488);
                    z4 = z5;
                    interfaceC0216Cb13 = interfaceC0216Cb14;
                } else {
                    to.V();
                    z4 = z3;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                }
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new C9097zX1(z, z4, interfaceC0216Cb13, interfaceC0439Ef0, i, i2, 1);
                    return;
                }
                return;
            }
            interfaceC0216Cb12 = interfaceC0216Cb1;
            if ((i & 7168) == 0) {
            }
            i5 = i3;
            if ((i5 & 5851) == 1170) {
            }
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            to.b0(1874635531);
            if (JZ2.i()) {
            }
        }
        z3 = z2;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        if ((i & 7168) == 0) {
        }
        i5 = i3;
        if ((i5 & 5851) == 1170) {
        }
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        to.b0(1874635531);
        if (JZ2.i()) {
        }
    }

    public static final void g(String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(876078093);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.h(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && to.F()) {
            to.V();
        } else {
            AbstractC6028nG.i(str, interfaceC0543Ff0, d.d(C9113zb1.b, 1.0f), false, false, null, null, AbstractC1416Np2.o(-1061105268, to, new C4909in(str2, 22)), null, AbstractC1416Np2.o(-722817718, to, new C2353Wq(3, interfaceC0439Ef0, z)), null, null, null, false, z ? C7363sb1.o0 : new C4923iq1(), null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 817889664 | (i2 & 14) | (i2 & 112), 12582912, 0, 1949048);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4173fr(str, interfaceC0543Ff0, str2, z, interfaceC0439Ef0, i);
        }
    }

    public static final void h(IW1 iw1, TO to, int i) {
        to.d0(851085336);
        Object Q = to.Q();
        if (Q == OO.a) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        ((C3810eP) Q).getClass();
        InterfaceC0216Cb1 n = n(to);
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i2 = to.P;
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
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        AbstractC4508hB0.a(iw1, to, 8);
        AbstractC8216w03.a(to, d.f(C9113zb1.b, 8));
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw1, i, 10);
        }
    }

    public static final void i(C1531Os1 c1531Os1, long j, C3417cq c3417cq, C3417cq c3417cq2, TO to, int i) {
        int i2;
        to.d0(472895769);
        if ((i & 14) == 0) {
            i2 = (to.g(c1531Os1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c3417cq) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c3417cq2) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 f = LZ2.f(d.d(c9113zb1, 1.0f), AbstractC6304oM1.b(18));
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j2 = C1589Ph.c().i;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 b = a.b(f, j2, c2366Wt0);
            float f2 = X51.c;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(b, f2);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            int i4 = i2;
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
            YQ2.c(to, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            String h2 = p13.h(R.string.shell_chat_reply_target, new Object[]{c1531Os1.a, c1531Os1.b}, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I, to, 0, 3072, 57338);
            float f3 = X51.b;
            AbstractC8216w03.a(to, d.f(c9113zb1, f3));
            String h3 = p13.h(R.string.shell_chat_meaning, new Object[]{c1531Os1.e}, to);
            C6655pl2 I2 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(h3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, f3));
            C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(c1531Os1.d, null, C1589Ph.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 4, 0, null, I3, to, 0, 3072, 57338);
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO4, h4);
            String g = p13.g(R.string.shell_common_cancel, to);
            C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            long j3 = C1589Ph.c().q;
            InterfaceC0216Cb1 f4 = LZ2.f(c9113zb1, AbstractC6304oM1.a());
            to.b0(-213604709);
            boolean z2 = (i4 & 7168) == 2048;
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (z2 || Q == c0767Hj0) {
                Q = new D4(c3417cq2, 2);
                to.l0(Q);
            }
            to.r(false);
            AbstractC2020Tk2.b(g, androidx.compose.foundation.layout.a.n(a.e(f4, false, null, null, (InterfaceC0439Ef0) Q, 7), X51.d, f3), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to, 0, 0, 65528);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
            String g2 = p13.g(R.string.shell_common_send, to);
            C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            long j4 = C1589Ph.c().f;
            C3370ce0 c3370ce0 = C3370ce0.T;
            InterfaceC0216Cb1 b3 = a.b(LZ2.f(c9113zb1, AbstractC6304oM1.a()), j, c2366Wt0);
            to.b0(-213587943);
            boolean z3 = (i4 & 896) == 256;
            Object Q2 = to.Q();
            if (z3 || Q2 == c0767Hj0) {
                Q2 = new D4(c3417cq, 3);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC2020Tk2.b(g2, androidx.compose.foundation.layout.a.n(a.e(b3, false, null, null, (InterfaceC0439Ef0) Q2, 7), X51.e, f3), j4, 0L, null, c3370ce0, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to, 196608, 0, 65496);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new HC(c1531Os1, j, c3417cq, c3417cq2, i, 1);
        }
    }

    public static final void j(String str, ArrayList arrayList, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        to.d0(1982929515);
        to.b0(472224082);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
        to.b0(472227329);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = new TR0(interfaceC1367Nd1, 28);
            to.l0(Q2);
        }
        to.r(false);
        B60.a(booleanValue, (InterfaceC0543Ff0) Q2, null, AbstractC1416Np2.o(308019585, to, new C8225w3(str, interfaceC1367Nd1, arrayList, interfaceC0543Ff0, 17)), to, 3120);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(str, arrayList, interfaceC0543Ff0, i, 15);
        }
    }

    public static final boolean k(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final OR1 l(TO to) {
        to.b0(-1897803190);
        float f = AbstractC2186Va0.a;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        long j = C1589Ph.c().k;
        c1589Ph.a();
        OR1 a = AbstractC2186Va0.a(0L, 0L, j, C1589Ph.c().p, to, 3455);
        to.r(false);
        return a;
    }

    public static final void m(AbstractC0089Av2 abstractC0089Av2, H50 h50, BI0 bi0) {
        AutoCloseable autoCloseable;
        C0193Bv2 c0193Bv2 = abstractC0089Av2.a;
        if (c0193Bv2 != null) {
            synchronized (c0193Bv2.a) {
                autoCloseable = (AutoCloseable) c0193Bv2.b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        C5558lN1 c5558lN1 = (C5558lN1) autoCloseable;
        if (c5558lN1 == null || c5558lN1.P) {
            return;
        }
        c5558lN1.c(h50, bi0);
        o(h50, bi0);
    }

    public static final InterfaceC0216Cb1 n(TO to) {
        to.b0(1713155380);
        FillElement fillElement = d.c;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        ZK zk = new ZK(C1589Ph.c().f);
        c1589Ph.a();
        InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(FY2.e(XT2.b(a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6)), FY2.d(0, to, 0, 1)), 18, 16);
        to.r(false);
        return n;
    }

    public static void o(H50 h50, BI0 bi0) {
        EnumC6037nI0 enumC6037nI0 = bi0.d;
        if (enumC6037nI0 == EnumC6037nI0.O || enumC6037nI0.a(EnumC6037nI0.Q)) {
            h50.f();
        } else {
            bi0.a(new QV(1, bi0, h50));
        }
    }
}
