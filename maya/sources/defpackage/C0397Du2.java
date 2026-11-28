package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

/* renamed from: Du2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0397Du2 extends AbstractC5933ms2 {
    public static final boolean A;
    public static final boolean B;
    public static final C0293Cu2 z = new Object();
    public AbstractC4842iW m;
    public C2300Wc2 n;
    public C0982Jl o;
    public C4083fU1 p;
    public C2477Xv q;
    public C5373kd2 r;
    public int s;
    public C0556Fi1 t;
    public InterfaceC0917Iu2 u;
    public Rect v;
    public int w;
    public boolean x;
    public final C9190zu2 y;

    /* JADX WARN: Type inference failed for: r0v0, types: [Cu2, java.lang.Object] */
    static {
        boolean z2;
        C6522pE1 c6522pE1 = KX.a;
        boolean z3 = c6522pE1.b(C4513hC1.class) != null;
        boolean z4 = c6522pE1.b(C3009bC1.class) != null;
        boolean z5 = c6522pE1.b(C4684ht0.class) != null;
        Iterator it = c6522pE1.c(InterfaceC1644Pu2.class).iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            } else if (((InterfaceC1644Pu2) it.next()).b()) {
                z2 = true;
                break;
            }
        }
        boolean z6 = KX.a.b(K60.class) != null;
        B = z3 || z4 || z5;
        A = z4 || z5 || z2 || z6;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [eU1, fU1] */
    public C0397Du2(C0501Eu2 c0501Eu2) {
        super(c0501Eu2);
        this.o = C0982Jl.d;
        this.p = new AbstractC3832eU1();
        this.q = null;
        this.s = 3;
        this.x = false;
        this.y = new C9190zu2(this);
    }

    public static void C(HashSet hashSet, int i, int i2, Size size, InterfaceC0917Iu2 interfaceC0917Iu2) {
        if (i > size.getWidth() || i2 > size.getHeight()) {
            return;
        }
        try {
            hashSet.add(new Size(i, ((Integer) interfaceC0917Iu2.e(i).clamp(Integer.valueOf(i2))).intValue()));
        } catch (IllegalArgumentException unused) {
        }
        try {
            hashSet.add(new Size(((Integer) interfaceC0917Iu2.d(i2).clamp(Integer.valueOf(i))).intValue(), i2));
        } catch (IllegalArgumentException unused2) {
        }
    }

    public static int D(boolean z2, int i, int i2, Range range) {
        int i3 = i % i2;
        if (i3 != 0) {
            i = z2 ? i - i3 : i + (i2 - i3);
        }
        return ((Integer) range.clamp(Integer.valueOf(i))).intValue();
    }

    public static C0397Du2 K(EF1 ef1) {
        C1322Ms0 c1322Ms0 = new C1322Ms0(ef1);
        EnumC7182rs2 enumC7182rs2 = EnumC7182rs2.Q;
        C2641Zk c2641Zk = InterfaceC6683ps2.L;
        C0120Bd1 c0120Bd1 = c1322Ms0.b;
        c0120Bd1.p(c2641Zk, enumC7182rs2);
        return new C0397Du2(new C0501Eu2(C7411sn1.e(c0120Bd1)));
    }

    public final void E(C4083fU1 c4083fU1, C0982Jl c0982Jl, C1086Kl c1086Kl) {
        boolean z2 = c0982Jl.a == -1;
        boolean z3 = c0982Jl.b == 1;
        if (z2 && z3) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        c4083fU1.a.clear();
        c4083fU1.b.a.clear();
        V10 v10 = c1086Kl.b;
        if (!z2) {
            if (z3) {
                c4083fU1.c(this.m, v10);
            } else {
                C6484p5 a = C0774Hl.a(this.m);
                if (v10 == null) {
                    throw new NullPointerException("Null dynamicRange");
                }
                a.f = v10;
                c4083fU1.a.add(a.h());
            }
        }
        C2477Xv c2477Xv = this.q;
        if (c2477Xv != null) {
            c2477Xv.cancel(false);
        }
        C2477Xv b = AbstractC4853iY2.b(new C0922Iw(9, this, c4083fU1));
        this.q = b;
        OJ2.a(b, new C4862ib(this, b, z3), AbstractC7102rY2.n());
    }

    public final void F() {
        AbstractC2811aP2.a();
        AbstractC4842iW abstractC4842iW = this.m;
        if (abstractC4842iW != null) {
            abstractC4842iW.a();
            this.m = null;
        }
        C0556Fi1 c0556Fi1 = this.t;
        if (c0556Fi1 != null) {
            c0556Fi1.w();
            this.t = null;
        }
        C2300Wc2 c2300Wc2 = this.n;
        if (c2300Wc2 != null) {
            AbstractC2811aP2.a();
            c2300Wc2.d();
            c2300Wc2.o = true;
            this.n = null;
        }
        this.u = null;
        this.v = null;
        this.r = null;
        this.o = C0982Jl.d;
        this.w = 0;
        this.x = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C4083fU1 G(String str, C0501Eu2 c0501Eu2, C1086Kl c1086Kl) {
        Object obj;
        V10 v10;
        InterfaceC1478Of0 interfaceC1478Of0;
        InterfaceC2296Wb2 c0709Gu2;
        InterfaceC0917Iu2 interfaceC0917Iu2;
        Size size;
        InterfaceC0917Iu2 interfaceC0917Iu22;
        Range range;
        boolean z2;
        Rect rect;
        Size size2;
        C0556Fi1 c0556Fi1;
        Range range2;
        AbstractC2811aP2.a();
        InterfaceC1030Jx c = c();
        c.getClass();
        Size size3 = c1086Kl.a;
        WB1 wb1 = new WB1(this, 17);
        Range range3 = C1086Kl.e;
        Range range4 = c1086Kl.c;
        Range range5 = Objects.equals(range4, range3) ? C0293Cu2.b : range4;
        InterfaceFutureC8790yJ0 b = H().e().b();
        if (b.isDone()) {
            try {
                obj = b.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } else {
            obj = null;
        }
        C7401sl c7401sl = (C7401sl) obj;
        Objects.requireNonNull(c7401sl);
        InterfaceC8690xu2 d = H().d(c.h());
        InterfaceC1478Of0 interfaceC1478Of02 = (InterfaceC1478Of0) c0501Eu2.h(C0501Eu2.P);
        Objects.requireNonNull(interfaceC1478Of02);
        InterfaceC0917Iu2 interfaceC0917Iu23 = this.u;
        V10 v102 = c1086Kl.b;
        if (interfaceC0917Iu23 != null) {
            v10 = v102;
            interfaceC0917Iu22 = interfaceC0917Iu23;
        } else {
            C2900am b2 = d.b(size3, v102);
            C2541Yl b3 = AbstractC0605Fu2.b(c7401sl, v102, b2);
            C2645Zl c2645Zl = c7401sl.a;
            C3898el c3898el = b3.c;
            if (c3898el != null) {
                v10 = v102;
                interfaceC1478Of0 = interfaceC1478Of02;
                interfaceC0917Iu2 = null;
                c0709Gu2 = new C6169np0(b3.a, 1, c2645Zl, size3, c3898el, v10, range5);
            } else {
                v10 = v102;
                interfaceC1478Of0 = interfaceC1478Of02;
                interfaceC0917Iu2 = null;
                c0709Gu2 = new C0709Gu2(b3.a, 1, c2645Zl, size3, v10, range5);
            }
            InterfaceC0917Iu2 interfaceC0917Iu24 = (InterfaceC0917Iu2) interfaceC1478Of0.apply((C2333Wl) c0709Gu2.get());
            if (interfaceC0917Iu24 == null) {
                interfaceC0917Iu22 = interfaceC0917Iu2;
            } else {
                if (b2 != null) {
                    C3898el c3898el2 = b2.f;
                    size = new Size(c3898el2.e, c3898el2.f);
                } else {
                    size = interfaceC0917Iu2;
                }
                if (!(interfaceC0917Iu24 instanceof C1125Ku2)) {
                    if (KX.a.b(S61.class) == null) {
                        if (size != 0 && !interfaceC0917Iu24.j(size.getWidth(), size.getHeight())) {
                            Range i = interfaceC0917Iu24.i();
                            Range o = interfaceC0917Iu24.o();
                            size.toString();
                            Objects.toString(i);
                            Objects.toString(o);
                        }
                    }
                    interfaceC0917Iu22 = new C1125Ku2(interfaceC0917Iu24, size);
                    this.u = interfaceC0917Iu22;
                }
                interfaceC0917Iu22 = interfaceC0917Iu24;
                this.u = interfaceC0917Iu22;
            }
        }
        int h = h(c, l(c));
        C1813Rl c1813Rl = this.o.c;
        if (c1813Rl != null) {
            int i2 = h - c1813Rl.b;
            RectF rectF = AbstractC0373Do2.a;
            h = ((i2 % 360) + 360) % 360;
        }
        this.w = h;
        Rect rect2 = this.i;
        if (rect2 == null) {
            rect2 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
        }
        if (interfaceC0917Iu22 == null || interfaceC0917Iu22.j(rect2.width(), rect2.height())) {
            range = range4;
        } else {
            String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", AbstractC0373Do2.e(rect2), Integer.valueOf(interfaceC0917Iu22.a()), Integer.valueOf(interfaceC0917Iu22.g()), interfaceC0917Iu22.i(), interfaceC0917Iu22.o());
            int a = interfaceC0917Iu22.a();
            int g = interfaceC0917Iu22.g();
            Range i3 = interfaceC0917Iu22.i();
            Range o2 = interfaceC0917Iu22.o();
            int D = D(true, rect2.width(), a, i3);
            range = range4;
            int D2 = D(false, rect2.width(), a, i3);
            int D3 = D(true, rect2.height(), g, o2);
            int D4 = D(false, rect2.height(), g, o2);
            HashSet hashSet = new HashSet();
            C(hashSet, D, D3, size3, interfaceC0917Iu22);
            C(hashSet, D, D4, size3, interfaceC0917Iu22);
            C(hashSet, D2, D3, size3, interfaceC0917Iu22);
            C(hashSet, D2, D4, size3, interfaceC0917Iu22);
            if (!hashSet.isEmpty()) {
                ArrayList arrayList = new ArrayList(hashSet);
                arrayList.toString();
                Collections.sort(arrayList, new KL(rect2, 3));
                arrayList.toString();
                Size size4 = (Size) arrayList.get(0);
                int width = size4.getWidth();
                int height = size4.getHeight();
                if (width != rect2.width() || height != rect2.height()) {
                    AbstractC9082zT2.h(null, width % 2 == 0 && height % 2 == 0 && width <= size3.getWidth() && height <= size3.getHeight());
                    Rect rect3 = new Rect(rect2);
                    if (width != rect2.width()) {
                        int max = Math.max(0, rect2.centerX() - (width / 2));
                        rect3.left = max;
                        int i4 = max + width;
                        rect3.right = i4;
                        if (i4 > size3.getWidth()) {
                            int width2 = size3.getWidth();
                            rect3.right = width2;
                            rect3.left = width2 - width;
                        }
                    }
                    if (height != rect2.height()) {
                        int max2 = Math.max(0, rect2.centerY() - (height / 2));
                        rect3.top = max2;
                        int i5 = max2 + height;
                        rect3.bottom = i5;
                        if (i5 > size3.getHeight()) {
                            int height2 = size3.getHeight();
                            rect3.bottom = height2;
                            rect3.top = height2 - height;
                        }
                    }
                    AbstractC0373Do2.e(rect2);
                    AbstractC0373Do2.e(rect3);
                    rect2 = rect3;
                }
            }
        }
        int i6 = this.w;
        C1813Rl c1813Rl2 = this.o.c;
        if (c1813Rl2 != null) {
            c1813Rl2.getClass();
            RectF rectF2 = AbstractC0373Do2.a;
            Rect rect4 = c1813Rl2.a;
            Size f = AbstractC0373Do2.f(new Size(rect4.width(), rect4.height()), i6);
            z2 = false;
            rect = new Rect(0, 0, f.getWidth(), f.getHeight());
        } else {
            z2 = false;
            rect = rect2;
        }
        this.v = rect;
        if (this.o.c == null || rect.equals(rect2)) {
            size2 = size3;
        } else {
            float height3 = rect.height() / rect2.height();
            size2 = new Size((int) Math.ceil(size3.getWidth() * height3), (int) Math.ceil(size3.getHeight() * height3));
        }
        if (this.o.c != null) {
            this.x = true;
        }
        Rect rect5 = this.v;
        if (!(c.g() && A) && size3.getWidth() == rect5.width() && size3.getHeight() == rect5.height() && (!(c.g() && l(c)) && this.o.c == null)) {
            c0556Fi1 = null;
        } else {
            InterfaceC1030Jx c2 = c();
            Objects.requireNonNull(c2);
            c0556Fi1 = new C0556Fi1(c2, new C3087bW(v10));
        }
        this.t = c0556Fi1;
        int d2 = (c0556Fi1 == null && c.g()) ? 1 : c.h().d();
        c.h().d();
        C1476Oe2 a2 = c1086Kl.a();
        if (size2 == null) {
            throw new NullPointerException("Null resolution");
        }
        a2.O = size2;
        if (range5 == null) {
            throw new NullPointerException("Null expectedFrameRateRange");
        }
        a2.Q = range5;
        C1086Kl g2 = a2.g();
        AbstractC9082zT2.h(null, this.n == null ? true : z2);
        C2300Wc2 c2300Wc2 = new C2300Wc2(2, 34, g2, this.j, c.g(), this.v, this.w, b(), (c.g() && l(c)) ? true : z2);
        this.n = c2300Wc2;
        c2300Wc2.a(wb1);
        if (this.t != null) {
            C2300Wc2 c2300Wc22 = this.n;
            int i7 = c2300Wc22.f;
            int i8 = c2300Wc22.i;
            RectF rectF3 = AbstractC0373Do2.a;
            Rect rect6 = c2300Wc22.d;
            C1605Pl c1605Pl = new C1605Pl(UUID.randomUUID(), i7, c2300Wc22.a, rect6, AbstractC0373Do2.f(new Size(rect6.width(), rect6.height()), i8), c2300Wc22.i, c2300Wc22.e);
            C2300Wc2 c2300Wc23 = (C2300Wc2) this.t.A(new C1501Ol(this.n, Collections.singletonList(c1605Pl))).get(c1605Pl);
            Objects.requireNonNull(c2300Wc23);
            range2 = range;
            c2300Wc23.a(new RunnableC8940yu2(this, c2300Wc23, c, c0501Eu2, d2));
            this.r = c2300Wc23.c(c);
            C2300Wc2 c2300Wc24 = this.n;
            c2300Wc24.getClass();
            AbstractC2811aP2.a();
            c2300Wc24.b();
            AbstractC9082zT2.h("Consumer can only be linked once.", !c2300Wc24.k);
            c2300Wc24.k = true;
            C2196Vc2 c2196Vc2 = c2300Wc24.m;
            this.m = c2196Vc2;
            OJ2.g(c2196Vc2.e).a(new RunnableC3154bm2(2, this, c2196Vc2), AbstractC7102rY2.n());
        } else {
            range2 = range;
            C5373kd2 c3 = this.n.c(c);
            this.r = c3;
            this.m = c3.k;
        }
        ((InterfaceC1540Ou2) c0501Eu2.h(C0501Eu2.O)).c(this.r, d2);
        J();
        this.m.j = MediaCodec.class;
        C4083fU1 e2 = C4083fU1.e(c0501Eu2, c1086Kl.a);
        C5207jz c5207jz = e2.b;
        c5207jz.getClass();
        c5207jz.b.p(C5458kz.k, range2);
        e2.a(new C1011Js0(this, str, c0501Eu2, c1086Kl, 4));
        if (B) {
            c5207jz.c = 1;
        }
        InterfaceC5814mP interfaceC5814mP = c1086Kl.d;
        if (interfaceC5814mP != null) {
            c5207jz.c(interfaceC5814mP);
        }
        return e2;
    }

    public final InterfaceC1540Ou2 H() {
        return (InterfaceC1540Ou2) ((C0501Eu2) this.f).h(C0501Eu2.O);
    }

    public final void I(String str, C0501Eu2 c0501Eu2, C1086Kl c1086Kl) {
        F();
        if (k(str)) {
            C4083fU1 G = G(str, c0501Eu2, c1086Kl);
            this.p = G;
            E(G, this.o, c1086Kl);
            B(this.p.d());
            o();
        }
    }

    public final void J() {
        InterfaceC1030Jx c = c();
        C2300Wc2 c2300Wc2 = this.n;
        if (c == null || c2300Wc2 == null) {
            return;
        }
        int h = h(c, l(c));
        C1813Rl c1813Rl = this.o.c;
        if (c1813Rl != null) {
            int i = h - c1813Rl.b;
            RectF rectF = AbstractC0373Do2.a;
            h = ((i % 360) + 360) % 360;
        }
        this.w = h;
        c2300Wc2.g(h, b());
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 f(boolean z2, InterfaceC7432ss2 interfaceC7432ss2) {
        z.getClass();
        C0501Eu2 c0501Eu2 = C0293Cu2.a;
        InterfaceC5814mP a = interfaceC7432ss2.a(c0501Eu2.l(), 1);
        if (z2) {
            a = InterfaceC5814mP.t(a, c0501Eu2);
        }
        if (a == null) {
            return null;
        }
        return new C0501Eu2(C7411sn1.e(((C1322Ms0) j(a)).b));
    }

    @Override // defpackage.AbstractC5933ms2
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6433os2 j(InterfaceC5814mP interfaceC5814mP) {
        return new C1322Ms0(C0120Bd1.m(interfaceC5814mP), 3);
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 s(InterfaceC0822Hx interfaceC0822Hx, InterfaceC6433os2 interfaceC6433os2) {
        Object obj;
        V10 v10;
        ArrayList arrayList;
        InterfaceFutureC8790yJ0 b = H().e().b();
        if (b.isDone()) {
            try {
                obj = b.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } else {
            obj = null;
        }
        C7401sl c7401sl = (C7401sl) obj;
        AbstractC9082zT2.d("Unable to update target resolution by null MediaSpec.", c7401sl != null);
        InterfaceC6683ps2 interfaceC6683ps2 = this.f;
        C2641Zk c2641Zk = InterfaceC3684du0.k;
        if (interfaceC6683ps2.a(c2641Zk)) {
            v10 = (V10) this.f.d(c2641Zk, V10.c);
            v10.getClass();
        } else {
            v10 = C0293Cu2.c;
        }
        InterfaceC8690xu2 d = H().d(interfaceC0822Hx);
        ArrayList c = d.c(v10);
        if (!c.isEmpty()) {
            C2645Zl c2645Zl = c7401sl.a;
            WW ww = c2645Zl.a;
            ww.getClass();
            if (c.isEmpty()) {
                arrayList = new ArrayList();
            } else {
                c.toString();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = ((List) ww.O).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C0254Cl c0254Cl = (C0254Cl) it.next();
                    if (c0254Cl == C0254Cl.h) {
                        linkedHashSet.addAll(c);
                        break;
                    }
                    if (c0254Cl == C0254Cl.g) {
                        ArrayList arrayList2 = new ArrayList(c);
                        Collections.reverse(arrayList2);
                        linkedHashSet.addAll(arrayList2);
                        break;
                    }
                    if (c.contains(c0254Cl)) {
                        linkedHashSet.add(c0254Cl);
                    } else {
                        Objects.toString(c0254Cl);
                    }
                }
                if (!c.isEmpty() && !linkedHashSet.containsAll(c)) {
                    C4901il c4901il = (C4901il) ww.P;
                    Objects.toString(c4901il);
                    if (c4901il != C4901il.c) {
                        AbstractC9082zT2.h("Currently only support type RuleStrategy", c4901il instanceof C4901il);
                        ArrayList arrayList3 = new ArrayList(C0254Cl.k);
                        C0254Cl c0254Cl2 = c4901il.a;
                        if (c0254Cl2 == C0254Cl.h) {
                            c0254Cl2 = (C0254Cl) arrayList3.get(0);
                        } else if (c0254Cl2 == C0254Cl.g) {
                            c0254Cl2 = (C0254Cl) AbstractC6454oy.d(arrayList3, 1);
                        }
                        int indexOf = arrayList3.indexOf(c0254Cl2);
                        AbstractC9082zT2.h(null, indexOf != -1);
                        ArrayList arrayList4 = new ArrayList();
                        for (int i = indexOf - 1; i >= 0; i--) {
                            C0254Cl c0254Cl3 = (C0254Cl) arrayList3.get(i);
                            if (c.contains(c0254Cl3)) {
                                arrayList4.add(c0254Cl3);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (int i2 = indexOf + 1; i2 < arrayList3.size(); i2++) {
                            C0254Cl c0254Cl4 = (C0254Cl) arrayList3.get(i2);
                            if (c.contains(c0254Cl4)) {
                                arrayList5.add(c0254Cl4);
                            }
                        }
                        arrayList3.toString();
                        Objects.toString(c0254Cl2);
                        arrayList4.toString();
                        arrayList5.toString();
                        int i3 = c4901il.b;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                throw new AssertionError("Unhandled fallback strategy: " + c4901il);
                            }
                            linkedHashSet.addAll(arrayList4);
                            linkedHashSet.addAll(arrayList5);
                        }
                    }
                }
                arrayList = new ArrayList(linkedHashSet);
            }
            arrayList.toString();
            ww.toString();
            if (arrayList.isEmpty()) {
                throw new IllegalArgumentException("Unable to find supported quality by QualitySelector");
            }
            HashMap hashMap = new HashMap();
            for (C0254Cl c0254Cl5 : d.c(v10)) {
                C2900am a = d.a(c0254Cl5, v10);
                Objects.requireNonNull(a);
                C3898el c3898el = a.f;
                hashMap.put(c0254Cl5, new Size(c3898el.e, c3898el.f));
            }
            C4270gE1 c4270gE1 = new C4270gE1(interfaceC0822Hx.m(this.f.n()), hashMap);
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List list = (List) c4270gE1.a.get(new C0150Bl((C0254Cl) it2.next(), c2645Zl.d));
                arrayList6.addAll(list != null ? new ArrayList(list) : new ArrayList(0));
            }
            arrayList6.toString();
            ((C0120Bd1) interfaceC6433os2.a()).p(InterfaceC4186fu0.u, arrayList6);
        }
        return interfaceC6433os2.b();
    }

    @Override // defpackage.AbstractC5933ms2
    public final void t() {
        AbstractC9082zT2.g(this.g, "The suggested stream specification should be already updated and shouldn't be null.");
        AbstractC9082zT2.h("The surface request should be null when VideoCapture is attached.", this.r == null);
        C1086Kl c1086Kl = this.g;
        c1086Kl.getClass();
        InterfaceC3888ei1 b = H().b();
        Object obj = C0982Jl.d;
        InterfaceFutureC8790yJ0 b2 = b.b();
        if (b2.isDone()) {
            try {
                obj = b2.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        }
        this.o = (C0982Jl) obj;
        C4083fU1 G = G(e(), (C0501Eu2) this.f, c1086Kl);
        this.p = G;
        E(G, this.o, c1086Kl);
        B(this.p.d());
        n();
        H().b().c(AbstractC7102rY2.n(), this.y);
        if (2 != this.s) {
            this.s = 2;
            H().f(2);
        }
    }

    public final String toString() {
        return "VideoCapture:".concat(g());
    }

    @Override // defpackage.AbstractC5933ms2
    public final void u() {
        AbstractC9082zT2.h("VideoCapture can only be detached on the main thread.", AbstractC2811aP2.d());
        if (3 != this.s) {
            this.s = 3;
            H().f(3);
        }
        H().b().d(this.y);
        C2477Xv c2477Xv = this.q;
        if (c2477Xv != null) {
            c2477Xv.cancel(false);
        }
        F();
    }

    @Override // defpackage.AbstractC5933ms2
    public final C1086Kl v(InterfaceC5814mP interfaceC5814mP) {
        this.p.b(interfaceC5814mP);
        B(this.p.d());
        C1476Oe2 a = this.g.a();
        a.R = interfaceC5814mP;
        return a.g();
    }

    @Override // defpackage.AbstractC5933ms2
    public final C1086Kl w(C1086Kl c1086Kl) {
        Objects.toString(c1086Kl);
        List list = (List) ((C0501Eu2) this.f).d(InterfaceC4186fu0.u, null);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        if (arrayList != null && !arrayList.contains(c1086Kl.a)) {
            Objects.toString(c1086Kl.a);
            arrayList.toString();
        }
        return c1086Kl;
    }

    @Override // defpackage.AbstractC5933ms2
    public final void z(Rect rect) {
        this.i = rect;
        J();
    }
}
