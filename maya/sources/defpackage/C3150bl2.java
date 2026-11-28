package defpackage;

import androidx.compose.foundation.a;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* renamed from: bl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3150bl2 {
    public final C9119zd a;
    public final C3419cq1 b = AbstractC6217o03.g(null, C7562tO2.d0);
    public C9119zd c;
    public final C6986r52 d;

    public C3150bl2(C9119zd c9119zd) {
        C7494t72 c7494t72;
        this.a = c9119zd;
        C8619xd c8619xd = new C8619xd(c9119zd);
        List a = c9119zd.a(c9119zd.N.length());
        int size = a.size();
        for (int i = 0; i < size; i++) {
            C8869yd c8869yd = (C8869yd) a.get(i);
            C3400cl2 a2 = ((XI0) c8869yd.a).a();
            if (a2 != null && (c7494t72 = a2.a) != null) {
                c8619xd.a(c7494t72, c8869yd.b, c8869yd.c);
            }
        }
        this.c = c8619xd.f();
        this.d = new C6986r52();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [TO] */
    /* JADX WARN: Type inference failed for: r4v25, types: [Cb1] */
    public final void a(int i, TO to) {
        C0526Fb c0526Fb;
        char c;
        C7494t72 c7494t72;
        ?? f;
        C2332Wk2 c2332Wk2;
        C2228Vk2 c2228Vk2;
        to.d0(1154651354);
        int i2 = (i & 6) == 0 ? (to.i(this) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && to.F()) {
            to.V();
        } else {
            C8115vc c8115vc = (C8115vc) to.l(AbstractC3560dP.p);
            C9119zd c9119zd = this.c;
            List a = c9119zd.a(c9119zd.N.length());
            int size = a.size();
            for (int i3 = 0; i3 < size; i3++) {
                C8869yd c8869yd = (C8869yd) a.get(i3);
                C9119zd c9119zd2 = this.c;
                C3419cq1 c3419cq1 = this.b;
                C2332Wk2 c2332Wk22 = (C2332Wk2) c3419cq1.getValue();
                if (TX2.b(c9119zd2, (c2332Wk22 == null || (c2228Vk2 = c2332Wk22.a) == null) ? null : c2228Vk2.a) && (c2332Wk2 = (C2332Wk2) c3419cq1.getValue()) != null) {
                    int i4 = c8869yd.b;
                    int i5 = c8869yd.c;
                    c0526Fb = c2332Wk2.k(i4, i5);
                    int i6 = c8869yd.b;
                    WF1 b = c2332Wk2.b(i6);
                    c0526Fb.m(HO2.a(c2332Wk2.f(i6) == c2332Wk2.f(i5) ? Math.min(c2332Wk2.b(i5 - 1).a, b.a) : 0.0f, b.b) ^ (-9223372034707292160L));
                } else {
                    c0526Fb = null;
                }
                C2258Vs0 c2258Vs0 = c0526Fb != null ? new C2258Vs0(c0526Fb, 26) : null;
                C9113zb1 c9113zb1 = C9113zb1.b;
                if (c2258Vs0 != null && (f = LZ2.f(c9113zb1, c2258Vs0)) != 0) {
                    c9113zb1 = f;
                }
                Object Q = to.Q();
                Object obj = OO.a;
                if (Q == obj) {
                    Q = AbstractC6454oy.b(to);
                }
                C7121rd1 c7121rd1 = (C7121rd1) Q;
                InterfaceC0216Cb1 g = a.g(c9113zb1.k(new C5154jl2(new YV(this, c8869yd.b, c8869yd.c))), c7121rd1);
                LA1.a.getClass();
                InterfaceC0216Cb1 e = AbstractC4331gT2.e(g, EO2.b);
                boolean i7 = to.i(this) | to.g(c8869yd) | to.i(c8115vc);
                Object Q2 = to.Q();
                if (i7 || Q2 == obj) {
                    Q2 = new C5241k62(this, c8869yd, c8115vc, 3);
                    to.l0(Q2);
                }
                AbstractC5426kr.a(a.f(e, c7121rd1, null, true, null, null, null, null, null, (InterfaceC0439Ef0) Q2), to, 0);
                XI0 xi0 = (XI0) c8869yd.a;
                C3400cl2 a2 = xi0.a();
                if (a2 == null || (a2.a == null && a2.b == null && a2.c == null && a2.d == null)) {
                    c = 2;
                    to.b0(1385942062);
                    to.r(false);
                } else {
                    to.b0(1384210340);
                    Object Q3 = to.Q();
                    if (Q3 == obj) {
                        Q3 = new C2785aJ0();
                        to.l0(Q3);
                    }
                    C2785aJ0 c2785aJ0 = (C2785aJ0) Q3;
                    Object Q4 = to.Q();
                    if (Q4 == obj) {
                        c7494t72 = null;
                        Q4 = new C2899al2(c2785aJ0, c7121rd1, null);
                        to.l0(Q4);
                    } else {
                        c7494t72 = null;
                    }
                    AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, c7121rd1);
                    c = 2;
                    Boolean valueOf = Boolean.valueOf((c2785aJ0.a.h() & 2) != 0);
                    C2663Zp1 c2663Zp1 = c2785aJ0.a;
                    Boolean valueOf2 = Boolean.valueOf((c2663Zp1.h() & 1) != 0);
                    Boolean valueOf3 = Boolean.valueOf((c2663Zp1.h() & 4) != 0);
                    C3400cl2 a3 = xi0.a();
                    C7494t72 c7494t722 = a3 != null ? a3.a : c7494t72;
                    C3400cl2 a4 = xi0.a();
                    C7494t72 c7494t723 = a4 != null ? a4.b : c7494t72;
                    C3400cl2 a5 = xi0.a();
                    C7494t72 c7494t724 = a5 != null ? a5.c : c7494t72;
                    C3400cl2 a6 = xi0.a();
                    Object[] objArr = {valueOf, valueOf2, valueOf3, c7494t722, c7494t723, c7494t724, a6 != null ? a6.d : c7494t72};
                    boolean i8 = to.i(this) | to.g(c8869yd);
                    Object Q5 = to.Q();
                    if (i8 || Q5 == obj) {
                        Q5 = new C3721e22(this, c8869yd, c2785aJ0, 6);
                        to.l0(Q5);
                    }
                    b(objArr, (InterfaceC0543Ff0) Q5, to, (i2 << 6) & 896);
                    to.r(false);
                }
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(this, i, 19);
        }
    }

    public final void b(Object[] objArr, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        to.d0(-2083052099);
        int i2 = (i & 48) == 0 ? (to.i(interfaceC0543Ff0) ? 32 : 16) | i : i;
        if ((i & 384) == 0) {
            i2 |= to.i(this) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        to.Z(-416702999, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i2 |= to.i(obj) ? 4 : 0;
        }
        to.r(false);
        if ((i2 & 14) == 0) {
            i2 |= 2;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            C0622Fz c0622Fz = new C0622Fz(2);
            ArrayList arrayList = c0622Fz.a;
            arrayList.add(interfaceC0543Ff0);
            c0622Fz.c(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean i3 = to.i(this) | ((i2 & 112) == 32);
            Object Q = to.Q();
            if (i3 || Q == OO.a) {
                Q = new C0682Go(this, interfaceC0543Ff0, 1);
                to.l0(Q);
            }
            AbstractC6793qJ2.d(array, (InterfaceC0543Ff0) Q, to);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(this, objArr, interfaceC0543Ff0, i, 23);
        }
    }
}
