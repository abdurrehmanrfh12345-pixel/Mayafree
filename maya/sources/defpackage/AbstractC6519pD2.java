package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: pD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6519pD2 {
    public static final long a = AbstractC5216k03.d(4279310375L);
    public static final long b;
    public static final long c;
    public static final long d;

    static {
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        b = C1589Ph.c().p;
        c1589Ph.a();
        c = C1589Ph.c().q;
        d = AbstractC5216k03.d(4285442303L);
    }

    public static final void a(C6422oq c6422oq, AbstractC8171vq abstractC8171vq, TO to, int i) {
        int i2;
        TO to2;
        boolean z;
        to.d0(-1669480852);
        if ((i & 14) == 0) {
            i2 = (to.g(c6422oq) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(abstractC8171vq) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 o = a.o(d.d(c9113zb1, 1.0f), 0.0f, 8, 1);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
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
            if (abstractC8171vq == null ? true : abstractC8171vq instanceof C7671tq) {
                to.b0(794028355);
                String str = c6422oq.c;
                if (AbstractC2396Xa2.p(str)) {
                    str = c6422oq.a;
                }
                f(0, to, str);
                to.r(false);
                to2 = to;
                z = true;
            } else {
                if (abstractC8171vq instanceof C7421sq) {
                    to.b0(-1154830932);
                    AbstractC2020Tk2.b(p13.g(R.string.shell_study_draw_failed, to), a.o(c9113zb1, 0.0f, 10, 1), c, UO2.e(14), null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, null, to, 3504, 0, 130544);
                    to.r(false);
                    to2 = to;
                } else if (abstractC8171vq instanceof C7921uq) {
                    to.b0(-1154504719);
                    Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
                    Object Q = to.Q();
                    if (Q == OO.a) {
                        Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
                    }
                    b(((C7921uq) abstractC8171vq).a, new C5241k62((AS) ((C3810eP) Q).N, context, c6422oq, 22), to, 8);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 6));
                    to.b0(794073645);
                    String str2 = c6422oq.c;
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = p13.g(R.string.shell_study_hold_to_save, to);
                    }
                    to.r(false);
                    AbstractC2020Tk2.b(str2, null, c, UO2.e(13), null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, null, to, 3456, 0, 130546);
                    to2 = to;
                    to2.r(false);
                } else {
                    to2 = to;
                    to2.b0(-1153294510);
                    to2.r(false);
                }
                z = true;
            }
            to2.r(z);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c6422oq, abstractC8171vq, i, 17);
        }
    }

    public static final void b(C4109fb c4109fb, C5241k62 c5241k62, TO to, int i) {
        float width;
        to.d0(1804270213);
        to.b0(-1821057237);
        boolean g = to.g(c4109fb);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = AbstractC6209nz0.a(0.0f);
            to.l0(Q);
        }
        C1569Pc c1569Pc = (C1569Pc) Q;
        to.r(false);
        AbstractC6793qJ2.e(to, new C6269oD2(c1569Pc, null), c4109fb);
        if (c4109fb.a.getHeight() == 0) {
            width = 1.0f;
        } else {
            Bitmap bitmap = c4109fb.a;
            width = bitmap.getWidth() / bitmap.getHeight();
        }
        FY2.a(CP0.a(LZ2.f(a.e(d.d(C9113zb1.b, 1.0f), BU2.k(width, 0.5f, 2.0f)), AbstractC6304oM1.b(14)), new KG(true, null, null, null, c5241k62, null)), new C6401ok2(15, c1569Pc, c4109fb), to, 0);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c4109fb, c5241k62, i, 18);
        }
    }

    public static final void c(AbstractC7171rq abstractC7171rq, Map map, TO to, int i) {
        long j;
        to.d0(759753623);
        boolean z = abstractC7171rq instanceof C6172nq;
        C9113zb1 c9113zb1 = C9113zb1.b;
        if (z) {
            to.b0(2084977288);
            C6172nq c6172nq = (C6172nq) abstractC7171rq;
            String str = c6172nq.a;
            boolean z2 = c6172nq.b;
            if (z2) {
                j = b;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().l;
            }
            AbstractC2020Tk2.b(str, a.q(c9113zb1, 0.0f, z2 ? 4 : 8, 0.0f, 0.0f, 13), j, UO2.e(z2 ? 28 : 20), null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 196608, 0, 131024);
            to.r(false);
        } else if (abstractC7171rq instanceof C6922qq) {
            to.b0(-1872395764);
            AbstractC2020Tk2.b(((C6922qq) abstractC7171rq).a, null, b, UO2.e(17), null, null, null, 0L, null, null, UO2.e(24), 0, false, 0, 0, null, null, to, 3456, 6, 130034);
            to.r(false);
        } else {
            boolean z3 = abstractC7171rq instanceof C5422kq;
            InterfaceC1693Qh interfaceC1693Qh = to.a;
            if (z3) {
                to.b0(-1872392407);
                InterfaceC0216Cb1 q = a.q(c9113zb1, 6, 0.0f, 0.0f, 0.0f, 14);
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
                int i2 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, q);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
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
                YQ2.c(to, JO.f, b2);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to, i2, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                C1589Ph.a.a();
                AbstractC2020Tk2.b("•", null, C1589Ph.c().k, UO2.e(17), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 3078, 0, 131058);
                AbstractC2020Tk2.b(((C5422kq) abstractC7171rq).a, null, b, UO2.e(17), null, null, null, 0L, null, null, UO2.e(24), 0, false, 0, 0, null, null, to, 3456, 6, 130034);
                to.r(true);
                to.r(false);
            } else if (abstractC7171rq instanceof C5922mq) {
                to.b0(-1872384904);
                InterfaceC0216Cb1 o = a.o(d.d(c9113zb1, 1.0f), 0.0f, 6, 1);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i3 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, o);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, e);
                YQ2.c(to, JO.e, n2);
                C6060nO c6060nO2 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                    AbstractC4244g8.n(i3, to, i3, c6060nO2);
                }
                YQ2.c(to, JO.d, h2);
                AbstractC2020Tk2.b(((C5922mq) abstractC7171rq).a, null, d, UO2.e(24), null, null, AbstractC0223Cd0.Q, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, null, to, 3456, 0, 130482);
                to.r(true);
                to.r(false);
            } else if (abstractC7171rq instanceof C6672pq) {
                to.b0(-1872371465);
                e((C6672pq) abstractC7171rq, to, 0);
                to.r(false);
            } else if (abstractC7171rq instanceof C6422oq) {
                to.b0(-1872369940);
                C6422oq c6422oq = (C6422oq) abstractC7171rq;
                a(c6422oq, (AbstractC8171vq) map.get(c6422oq.b), to, 0);
                to.r(false);
            } else if (TX2.b(abstractC7171rq, C5672lq.a)) {
                to.b0(2086143601);
                MJ2.a(0.0f, 390, 2, ZK.b(0.3f, c), to, a.o(c9113zb1, 0.0f, 6, 1));
                to.r(false);
            } else {
                to.b0(2086279288);
                to.r(false);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(abstractC7171rq, map, i, 19);
        }
    }

    public static final void d(int i, TO to, boolean z) {
        int i2;
        long j;
        to.d0(-1790208906);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C2945ax0 a2 = BX2.a(BX2.e(0, to, "dot"), 0.4f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(800, 0, null, 6), 2, 4), "dotAlpha", to, 29112, 0);
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i3 = to.P;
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            InterfaceC0216Cb1 f = LZ2.f(d.l(c9113zb1, 9), AbstractC6304oM1.a);
            if (z) {
                C1589Ph.a.a();
                j = C1589Ph.c().k;
            } else {
                j = c;
            }
            AbstractC5426kr.a(androidx.compose.foundation.a.b(f, ZK.b(z ? ((Number) a2.Q.getValue()).floatValue() : 0.5f, j), PO2.a), to, 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, 6));
            to.b0(-1777334454);
            String g = z ? p13.g(R.string.shell_study_listening, to) : "•";
            to.r(false);
            AbstractC2020Tk2.b(g, null, c, UO2.e(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 3456, 0, 131058);
            AbstractC8216w03.a(to, d.p(c9113zb1, 4));
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B3(i, 3, z);
        }
    }

    public static final void e(C6672pq c6672pq, TO to, int i) {
        int i2;
        TO to2;
        boolean z;
        to.d0(-718042207);
        if ((i & 14) == 0) {
            i2 = (to.g(c6672pq) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 o = a.o(d.d(c9113zb1, 1.0f), 0.0f, 4, 1);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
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
            InterfaceC0216Cb1 f = d.f(d.d(c9113zb1, 1.0f), 120);
            to.b0(1527214644);
            boolean z2 = (i2 & 14) == 4;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new C0121Bd2(c6672pq, 9);
                to.l0(Q);
            }
            to.r(false);
            FY2.a(f, (InterfaceC0543Ff0) Q, to, 6);
            to.b0(1527266839);
            if (!AbstractC2396Xa2.p(c6672pq.b)) {
                AbstractC2020Tk2.b(c6672pq.b, null, c, UO2.e(14), null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, null, to, 3456, 0, 130546);
                to2 = to;
                z = false;
            } else {
                to2 = to;
                z = false;
            }
            to2.r(z);
            to2.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(c6672pq, i, 20);
        }
    }

    public static final void f(int i, TO to, String str) {
        int i2;
        to.d0(37908498);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C2945ax0 a2 = BX2.a(BX2.e(0, to, "sketch"), 0.2f, 0.6f, AbstractC4833iT2.m(AbstractC4833iT2.q(900, 0, null, 6), 2, 4), "sketchAlpha", to, 29112, 0);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 f = d.f(d.d(c9113zb1, 1.0f), 170);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, f);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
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
            FillElement fillElement = d.c;
            to.b0(-1805682172);
            boolean g = to.g(a2);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new DX(a2, 11);
                to.l0(Q);
            }
            to.r(false);
            FY2.a(fillElement, (InterfaceC0543Ff0) Q, to, 6);
            AbstractC2020Tk2.b(p13.h(R.string.shell_study_drawing, new Object[]{AbstractC1564Pa2.p0(60, str)}, to), a.o(c9113zb1, 28, 0.0f, 2), c, UO2.e(13), null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, null, to, 3504, 0, 130544);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 14);
        }
    }

    public static final void g(C6769qD2 c6769qD2, boolean z, KU0 ku0, Map map, TO to, int i) {
        List list;
        boolean z2;
        to.d0(-82861641);
        C9113zb1 c9113zb1 = C9113zb1.b;
        FillElement fillElement = d.c;
        InterfaceC0216Cb1 m = a.m(androidx.compose.foundation.a.a(fillElement, K03.d(), null, 6), 12);
        I61 e = AbstractC5426kr.e(C7363sb1.O, false);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, m);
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
        YQ2.c(to, c6060nO, e);
        C6060nO c6060nO2 = JO.e;
        YQ2.c(to, c6060nO2, n);
        C6060nO c6060nO3 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO3);
        }
        C6060nO c6060nO4 = JO.d;
        YQ2.c(to, c6060nO4, h);
        float f = 20;
        InterfaceC0216Cb1 c2 = BX2.c(1, ZK.b(0.25f, K03.e().l), androidx.compose.foundation.a.b(LZ2.f(fillElement, AbstractC6304oM1.b(f)), a, PO2.a), AbstractC6304oM1.b(f));
        C3841eW2 c3841eW2 = AbstractC3385ci.c;
        C2449Xo c2449Xo = C7363sb1.a0;
        C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
        int i3 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, c2);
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
        YQ2.c(to, c6060nO2, n2);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
            AbstractC4244g8.n(i3, to, i3, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h2);
        InterfaceC0216Cb1 p = a.p(d.d(c9113zb1, 1.0f), 18, 8, 6, 4);
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i4 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, p);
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
        YQ2.c(to, c6060nO, b2);
        YQ2.c(to, c6060nO2, n3);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to, i4, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h3);
        to.b0(891974451);
        String str = c6769qD2.a;
        if (AbstractC2396Xa2.p(str)) {
            str = p13.g(R.string.shell_study_title, to);
        }
        to.r(false);
        long j = K03.e().k;
        long e2 = UO2.e(16);
        C3370ce0 c3370ce0 = C3370ce0.U;
        long e3 = UO2.e(1);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, e2, null, c3370ce0, null, e3, null, null, 0L, 0, false, 0, 0, null, null, to, 12782592, 0, 130896);
        d((i >> 3) & 14, to, z);
        LU2.a(ku0, null, false, null, null, AbstractC7309sO.a, to, ((i >> 6) & 14) | 196608, 30);
        to.r(true);
        MJ2.a(0.0f, 0, 3, ZK.b(0.15f, K03.e().l), to, null);
        InterfaceC0216Cb1 n4 = a.n(FY2.e(XT2.b(fillElement), FY2.d(0, to, 0, 1)), 22, 16);
        C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.g(10), c2449Xo, to, 6);
        int i5 = to.P;
        InterfaceC3431ct1 n5 = to.n();
        InterfaceC0216Cb1 h4 = CP0.h(to, n4);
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
        YQ2.c(to, c6060nO, a3);
        YQ2.c(to, c6060nO2, n5);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
            AbstractC4244g8.n(i5, to, i5, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h4);
        to.b0(892006646);
        List list2 = c6769qD2.b;
        if (list2.isEmpty()) {
            list = list2;
            AbstractC2020Tk2.b(p13.g(R.string.shell_study_empty, to), null, c, UO2.e(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 3456, 0, 131058);
            z2 = false;
        } else {
            list = list2;
            z2 = false;
        }
        to.r(z2);
        to.b0(892015424);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c((AbstractC7171rq) it.next(), map, to, 64);
        }
        to.r(z2);
        AbstractC8216w03.a(to, d.f(c9113zb1, 40));
        to.r(true);
        to.r(true);
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(c6769qD2, z, ku0, map, i, 14);
        }
    }
}
