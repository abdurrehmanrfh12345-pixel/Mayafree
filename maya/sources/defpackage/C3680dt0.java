package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ImageReader;
import android.os.Looper;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.security.crypto.MasterKey;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: dt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3680dt0 extends AbstractC5933ms2 {
    public static final C2929at0 v = new Object();
    public final int m;
    public final AtomicReference n;
    public final int o;
    public final int p;
    public Rational q;
    public C4083fU1 r;
    public C4911in1 s;
    public C9130zf2 t;
    public final C0123Be0 u;

    public C3680dt0(C3931et0 c3931et0) {
        super(c3931et0);
        this.n = new AtomicReference(null);
        this.p = -1;
        this.q = null;
        this.u = new C0123Be0(this, 6);
        C3931et0 c3931et02 = (C3931et0) this.f;
        C2641Zk c2641Zk = C3931et0.O;
        if (c3931et02.a(c2641Zk)) {
            this.m = ((Integer) c3931et02.h(c2641Zk)).intValue();
        } else {
            this.m = 1;
        }
        this.o = ((Integer) c3931et02.d(C3931et0.U, 0)).intValue();
    }

    public static boolean F(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void C(boolean z) {
        C9130zf2 c9130zf2;
        AbstractC2811aP2.a();
        C4911in1 c4911in1 = this.s;
        if (c4911in1 != null) {
            c4911in1.g();
            this.s = null;
        }
        if (z || (c9130zf2 = this.t) == null) {
            return;
        }
        c9130zf2.a();
        this.t = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [Yr0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, in1] */
    public final C4083fU1 D(String str, C3931et0 c3931et0, C1086Kl c1086Kl) {
        boolean z;
        Object c8953yy;
        C7700tx0 c7700tx0;
        AbstractC2811aP2.a();
        Objects.toString(c1086Kl);
        Size size = c1086Kl.a;
        InterfaceC1030Jx c = c();
        Objects.requireNonNull(c);
        if (c.g()) {
            G();
            z = false;
        } else {
            z = true;
        }
        if (this.s != null) {
            AbstractC9082zT2.h(null, z);
            this.s.g();
        }
        ?? obj = new Object();
        AbstractC2811aP2.a();
        obj.a = c3931et0;
        C0402Dw c0402Dw = (C0402Dw) c3931et0.d(InterfaceC6683ps2.F, null);
        if (c0402Dw == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) c3931et0.d(InterfaceC5134jg2.z, c3931et0.toString())));
        }
        C5207jz c5207jz = new C5207jz();
        c0402Dw.a(c3931et0, c5207jz);
        obj.b = c5207jz.d();
        final C6484p5 c6484p5 = new C6484p5(6);
        obj.c = c6484p5;
        final WW ww = new WW(16, false);
        obj.d = ww;
        Executor executor = (Executor) c3931et0.d(InterfaceC1039Jz0.v, AbstractC7102rY2.m());
        Objects.requireNonNull(executor);
        LC1 lc1 = new LC1(executor);
        obj.e = lc1;
        int n = c3931et0.n();
        Integer num = (Integer) c3931et0.d(C3931et0.R, null);
        int intValue = num != null ? num.intValue() : MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        AbstractC8232w42.l(c3931et0.d(C3931et0.S, null));
        C7222s20 c7222s20 = new C7222s20();
        C7222s20 c7222s202 = new C7222s20();
        C2329Wk c2329Wk = new C2329Wk(size, n, intValue, z, c7222s20, c7222s202);
        obj.f = c2329Wk;
        AbstractC9082zT2.h("CaptureNode does not support recreation yet.", ((C2329Wk) c6484p5.f) == null && ((NM1) c6484p5.d) == null);
        c6484p5.f = c2329Wk;
        if (!z) {
            D91 d91 = new D91(size.getWidth(), size.getHeight(), n, 4);
            c2329Wk.a = d91.O;
            final int i = 0;
            c8953yy = new PQ() { // from class: mz
                @Override // defpackage.PQ
                public final void a(Object obj2) {
                    switch (i) {
                        case 0:
                            c6484p5.v((MC1) obj2);
                            return;
                        default:
                            c6484p5.z((C4182ft0) obj2);
                            return;
                    }
                }
            };
            c7700tx0 = d91;
        } else {
            C7700tx0 c7700tx02 = new C7700tx0(new C4862ib(ImageReader.newInstance(size.getWidth(), size.getHeight(), n, 4)));
            c8953yy = new C8953yy(1, c6484p5, c7700tx02);
            c7700tx0 = c7700tx02;
        }
        Surface f = c7700tx0.f();
        Objects.requireNonNull(f);
        AbstractC9082zT2.h("The surface is already set.", c2329Wk.b == null);
        c2329Wk.b = new C5447kw0(f, size, n);
        c6484p5.d = new NM1(c7700tx0);
        c7700tx0.q(new N2(c6484p5, 9), AbstractC7102rY2.n());
        c7222s20.b = c8953yy;
        final int i2 = 1;
        c7222s202.b = new PQ() { // from class: mz
            @Override // defpackage.PQ
            public final void a(Object obj2) {
                switch (i2) {
                    case 0:
                        c6484p5.v((MC1) obj2);
                        return;
                    default:
                        c6484p5.z((C4182ft0) obj2);
                        return;
                }
            }
        };
        C7222s20 c7222s203 = new C7222s20();
        C7222s20 c7222s204 = new C7222s20();
        c6484p5.e = new C2433Xk(c7222s203, c7222s204, n, intValue);
        final int i3 = 0;
        c7222s203.b = new PQ() { // from class: bZ1
            @Override // defpackage.PQ
            public final void a(Object obj2) {
                switch (i3) {
                    case 0:
                        InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) obj2;
                        WW ww2 = ww;
                        ww2.getClass();
                        AbstractC2811aP2.a();
                        AbstractC9082zT2.h(null, ((MC1) ww2.O) != null);
                        Object obj3 = interfaceC7188ru0.p().d().a.get(((MC1) ww2.O).g);
                        Objects.requireNonNull(obj3);
                        AbstractC9082zT2.h(null, ((Integer) obj3).intValue() == ((Integer) ((MC1) ww2.O).h.get(0)).intValue());
                        ((C9151zl) ww2.P).a.a(new C0046Al((MC1) ww2.O, interfaceC7188ru0));
                        ww2.O = null;
                        return;
                    default:
                        MC1 mc1 = (MC1) obj2;
                        WW ww3 = ww;
                        ww3.getClass();
                        AbstractC2811aP2.a();
                        AbstractC9082zT2.h("Cannot handle multi-image capture.", mc1.h.size() == 1);
                        AbstractC9082zT2.h("Already has an existing request.", ((MC1) ww3.O) == null);
                        ww3.O = mc1;
                        OJ2.a(mc1.i, new C6527pF2(13, ww3, mc1), AbstractC7102rY2.k());
                        return;
                }
            }
        };
        final int i4 = 1;
        c7222s204.b = new PQ() { // from class: bZ1
            @Override // defpackage.PQ
            public final void a(Object obj2) {
                switch (i4) {
                    case 0:
                        InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) obj2;
                        WW ww2 = ww;
                        ww2.getClass();
                        AbstractC2811aP2.a();
                        AbstractC9082zT2.h(null, ((MC1) ww2.O) != null);
                        Object obj3 = interfaceC7188ru0.p().d().a.get(((MC1) ww2.O).g);
                        Objects.requireNonNull(obj3);
                        AbstractC9082zT2.h(null, ((Integer) obj3).intValue() == ((Integer) ((MC1) ww2.O).h.get(0)).intValue());
                        ((C9151zl) ww2.P).a.a(new C0046Al((MC1) ww2.O, interfaceC7188ru0));
                        ww2.O = null;
                        return;
                    default:
                        MC1 mc1 = (MC1) obj2;
                        WW ww3 = ww;
                        ww3.getClass();
                        AbstractC2811aP2.a();
                        AbstractC9082zT2.h("Cannot handle multi-image capture.", mc1.h.size() == 1);
                        AbstractC9082zT2.h("Already has an existing request.", ((MC1) ww3.O) == null);
                        ww3.O = mc1;
                        OJ2.a(mc1.i, new C6527pF2(13, ww3, mc1), AbstractC7102rY2.k());
                        return;
                }
            }
        };
        C7222s20 c7222s205 = new C7222s20();
        C9151zl c9151zl = new C9151zl(c7222s205, n, intValue);
        ww.P = c9151zl;
        lc1.b = c9151zl;
        c7222s205.b = new C1653Px(lc1, 1);
        lc1.c = new C5435kt0(9);
        lc1.d = new C0123Be0(lc1.j);
        lc1.g = new C3160bo0(1);
        lc1.e = new C7562tO2(20);
        lc1.f = new C1310Mp0(1);
        lc1.h = new C3180bt0(1);
        if (n == 35 || lc1.k) {
            lc1.i = new Object();
        }
        this.s = obj;
        if (this.t == null) {
            this.t = new C9130zf2(this.u);
        }
        C9130zf2 c9130zf2 = this.t;
        C4911in1 c4911in1 = this.s;
        c9130zf2.getClass();
        AbstractC2811aP2.a();
        c9130zf2.P = c4911in1;
        c4911in1.getClass();
        AbstractC2811aP2.a();
        C6484p5 c6484p52 = (C6484p5) c4911in1.c;
        c6484p52.getClass();
        AbstractC2811aP2.a();
        AbstractC9082zT2.h("The ImageReader is not initialized.", ((NM1) c6484p52.d) != null);
        NM1 nm1 = (NM1) c6484p52.d;
        synchronized (nm1.N) {
            nm1.S = c9130zf2;
        }
        C4911in1 c4911in12 = this.s;
        C4083fU1 e = C4083fU1.e((C3931et0) c4911in12.a, c1086Kl.a);
        C5447kw0 c5447kw0 = ((C2329Wk) c4911in12.f).b;
        Objects.requireNonNull(c5447kw0);
        V10 v10 = V10.d;
        C6484p5 a = C0774Hl.a(c5447kw0);
        a.f = v10;
        e.a.add(a.h());
        if (this.m == 2) {
            d().n(e);
        }
        InterfaceC5814mP interfaceC5814mP = c1086Kl.d;
        if (interfaceC5814mP != null) {
            e.b.c(interfaceC5814mP);
        }
        e.a(new C1011Js0(this, str, c3931et0, c1086Kl, 1));
        return e;
    }

    public final int E() {
        int i;
        synchronized (this.n) {
            i = this.p;
            if (i == -1) {
                i = ((Integer) ((C3931et0) this.f).d(C3931et0.P, 2)).intValue();
            }
        }
        return i;
    }

    public final void G() {
        if (c() == null) {
            return;
        }
        AbstractC8232w42.l(c().m().d(InterfaceC7449sx.c, null));
    }

    public final void H(C1476Oe2 c1476Oe2, Executor executor, InterfaceC3430ct0 interfaceC3430ct0) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            AbstractC7102rY2.n().execute(new RunnableC6946qw(this, c1476Oe2, executor, interfaceC3430ct0, 5));
        } else {
            J(executor, null, interfaceC3430ct0, c1476Oe2);
        }
    }

    public final void I(Executor executor, TU2 tu2) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            AbstractC7102rY2.n().execute(new RunnableC3221c3(this, executor, tu2, 14));
        } else {
            J(executor, tu2, null, null);
        }
    }

    public final void J(Executor executor, TU2 tu2, InterfaceC3430ct0 interfaceC3430ct0, C1476Oe2 c1476Oe2) {
        Rect rect;
        int round;
        int i;
        int i2;
        int i3;
        int i4;
        AbstractC2811aP2.a();
        InterfaceC1030Jx c = c();
        Rect rect2 = null;
        if (c == null) {
            C4182ft0 c4182ft0 = new C4182ft0(4, "Not bound to a valid Camera [" + this + "]", null);
            if (tu2 != null) {
                tu2.i(c4182ft0);
                return;
            } else {
                if (interfaceC3430ct0 == null) {
                    throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
                }
                interfaceC3430ct0.m(c4182ft0);
                return;
            }
        }
        C9130zf2 c9130zf2 = this.t;
        Objects.requireNonNull(c9130zf2);
        Rect rect3 = this.i;
        C1086Kl c1086Kl = this.g;
        Size size = c1086Kl != null ? c1086Kl.a : null;
        Objects.requireNonNull(size);
        if (rect3 != null) {
            rect = rect3;
        } else {
            Rational rational = this.q;
            if (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) {
                rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
            } else {
                InterfaceC1030Jx c2 = c();
                Objects.requireNonNull(c2);
                int h = h(c2, false);
                Rational rational2 = new Rational(this.q.getDenominator(), this.q.getNumerator());
                if (!AbstractC0373Do2.c(h)) {
                    rational2 = this.q;
                }
                if (rational2 != null && rational2.floatValue() > 0.0f && !rational2.isNaN()) {
                    int width = size.getWidth();
                    int height = size.getHeight();
                    float f = width;
                    float f2 = height;
                    float f3 = f / f2;
                    int numerator = rational2.getNumerator();
                    int denominator = rational2.getDenominator();
                    if (rational2.floatValue() > f3) {
                        int round2 = Math.round((f / numerator) * denominator);
                        i3 = (height - round2) / 2;
                        i2 = round2;
                        round = width;
                        i = 0;
                    } else {
                        round = Math.round((f2 / denominator) * numerator);
                        i = (width - round) / 2;
                        i2 = height;
                        i3 = 0;
                    }
                    rect2 = new Rect(i, i3, round + i, i2 + i3);
                }
                Objects.requireNonNull(rect2);
            }
            rect = rect2;
        }
        Matrix matrix = this.j;
        int h2 = h(c, false);
        C3931et0 c3931et0 = (C3931et0) this.f;
        C2641Zk c2641Zk = C3931et0.V;
        if (c3931et0.a(c2641Zk)) {
            i4 = ((Integer) c3931et0.h(c2641Zk)).intValue();
        } else {
            int i5 = this.m;
            if (i5 == 0) {
                i4 = 100;
            } else {
                if (i5 != 1 && i5 != 2) {
                    throw new IllegalStateException(AbstractC5894mj.i("CaptureMode ", i5, " is invalid"));
                }
                i4 = 95;
            }
        }
        int i6 = i4;
        List unmodifiableList = Collections.unmodifiableList(this.r.f);
        AbstractC9082zT2.d("onDiskCallback and outputFileOptions should be both null or both non-null.", (interfaceC3430ct0 == null) == (c1476Oe2 == null));
        AbstractC9082zT2.d("One and only one on-disk or in-memory callback should be present.", (interfaceC3430ct0 == null) ^ (tu2 == null));
        C2021Tl c2021Tl = new C2021Tl(executor, tu2, interfaceC3430ct0, c1476Oe2, rect, matrix, h2, i6, this.m, unmodifiableList);
        AbstractC2811aP2.a();
        c9130zf2.N.offer(c2021Tl);
        c9130zf2.b();
    }

    public final void K() {
        synchronized (this.n) {
            try {
                if (this.n.get() != null) {
                    return;
                }
                d().l(E());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 f(boolean z, InterfaceC7432ss2 interfaceC7432ss2) {
        v.getClass();
        C3931et0 c3931et0 = C2929at0.a;
        InterfaceC5814mP a = interfaceC7432ss2.a(c3931et0.l(), this.m);
        if (z) {
            a = InterfaceC5814mP.t(a, c3931et0);
        }
        if (a == null) {
            return null;
        }
        return new C3931et0(C7411sn1.e(((C1322Ms0) j(a)).b));
    }

    @Override // defpackage.AbstractC5933ms2
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6433os2 j(InterfaceC5814mP interfaceC5814mP) {
        return new C1322Ms0(C0120Bd1.m(interfaceC5814mP), 1);
    }

    @Override // defpackage.AbstractC5933ms2
    public final void q() {
        AbstractC9082zT2.g(c(), "Attached camera cannot be null");
    }

    @Override // defpackage.AbstractC5933ms2
    public final void r() {
        K();
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 s(InterfaceC0822Hx interfaceC0822Hx, InterfaceC6433os2 interfaceC6433os2) {
        Object obj;
        Object obj2;
        if (interfaceC0822Hx.l().a(H62.class)) {
            Boolean bool = Boolean.FALSE;
            InterfaceC5814mP a = interfaceC6433os2.a();
            C2641Zk c2641Zk = C3931et0.T;
            Object obj3 = Boolean.TRUE;
            C7411sn1 c7411sn1 = (C7411sn1) a;
            c7411sn1.getClass();
            try {
                obj3 = c7411sn1.h(c2641Zk);
            } catch (IllegalArgumentException unused) {
            }
            if (!bool.equals(obj3)) {
                ((C0120Bd1) interfaceC6433os2.a()).p(C3931et0.T, Boolean.TRUE);
            }
        }
        InterfaceC5814mP a2 = interfaceC6433os2.a();
        Boolean bool2 = Boolean.TRUE;
        C2641Zk c2641Zk2 = C3931et0.T;
        Object obj4 = Boolean.FALSE;
        C7411sn1 c7411sn12 = (C7411sn1) a2;
        c7411sn12.getClass();
        try {
            obj4 = c7411sn12.h(c2641Zk2);
        } catch (IllegalArgumentException unused2) {
        }
        Object obj5 = null;
        if (bool2.equals(obj4)) {
            G();
            try {
                obj2 = c7411sn12.h(C3931et0.R);
            } catch (IllegalArgumentException unused3) {
                obj2 = null;
            }
            Integer num = (Integer) obj2;
            r4 = num == null || num.intValue() == 256;
            if (!r4) {
                ((C0120Bd1) a2).p(C3931et0.T, Boolean.FALSE);
            }
        }
        InterfaceC5814mP a3 = interfaceC6433os2.a();
        C2641Zk c2641Zk3 = C3931et0.R;
        C7411sn1 c7411sn13 = (C7411sn1) a3;
        c7411sn13.getClass();
        try {
            obj = c7411sn13.h(c2641Zk3);
        } catch (IllegalArgumentException unused4) {
            obj = null;
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            G();
            ((C0120Bd1) interfaceC6433os2.a()).p(InterfaceC3684du0.j, Integer.valueOf(r4 ? 35 : num2.intValue()));
        } else if (r4) {
            ((C0120Bd1) interfaceC6433os2.a()).p(InterfaceC3684du0.j, 35);
        } else {
            InterfaceC5814mP a4 = interfaceC6433os2.a();
            C2641Zk c2641Zk4 = InterfaceC4186fu0.s;
            C7411sn1 c7411sn14 = (C7411sn1) a4;
            c7411sn14.getClass();
            try {
                obj5 = c7411sn14.h(c2641Zk4);
            } catch (IllegalArgumentException unused5) {
            }
            List list = (List) obj5;
            if (list == null) {
                ((C0120Bd1) interfaceC6433os2.a()).p(InterfaceC3684du0.j, Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
            } else if (F(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, list)) {
                ((C0120Bd1) interfaceC6433os2.a()).p(InterfaceC3684du0.j, Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
            } else if (F(35, list)) {
                ((C0120Bd1) interfaceC6433os2.a()).p(InterfaceC3684du0.j, 35);
            }
        }
        return interfaceC6433os2.b();
    }

    public final String toString() {
        return "ImageCapture:".concat(g());
    }

    @Override // defpackage.AbstractC5933ms2
    public final void u() {
        C9130zf2 c9130zf2 = this.t;
        if (c9130zf2 != null) {
            c9130zf2.a();
        }
    }

    @Override // defpackage.AbstractC5933ms2
    public final C1086Kl v(InterfaceC5814mP interfaceC5814mP) {
        this.r.b(interfaceC5814mP);
        B(this.r.d());
        C1476Oe2 a = this.g.a();
        a.R = interfaceC5814mP;
        return a.g();
    }

    @Override // defpackage.AbstractC5933ms2
    public final C1086Kl w(C1086Kl c1086Kl) {
        C4083fU1 D = D(e(), (C3931et0) this.f, c1086Kl);
        this.r = D;
        B(D.d());
        n();
        return c1086Kl;
    }

    @Override // defpackage.AbstractC5933ms2
    public final void x() {
        C9130zf2 c9130zf2 = this.t;
        if (c9130zf2 != null) {
            c9130zf2.a();
        }
        C(false);
    }
}
