package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* renamed from: zf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9130zf2 implements InterfaceC7374se0 {
    public final C0123Be0 O;
    public C4911in1 P;
    public WJ1 Q;
    public final ArrayList R;
    public final ArrayDeque N = new ArrayDeque();
    public boolean S = false;

    public C9130zf2(C0123Be0 c0123Be0) {
        AbstractC2811aP2.a();
        this.O = c0123Be0;
        this.R = new ArrayList();
    }

    public final void a() {
        AbstractC2811aP2.a();
        C4182ft0 c4182ft0 = new C4182ft0(3, "Camera is closed.", null);
        ArrayDeque arrayDeque = this.N;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            C2021Tl c2021Tl = (C2021Tl) it.next();
            c2021Tl.getClass();
            c2021Tl.b.execute(new RunnableC4731i40(26, c2021Tl, c4182ft0));
        }
        arrayDeque.clear();
        Iterator it2 = new ArrayList(this.R).iterator();
        while (it2.hasNext()) {
            WJ1 wj1 = (WJ1) it2.next();
            wj1.getClass();
            AbstractC2811aP2.a();
            if (!wj1.d.O.isDone()) {
                AbstractC2811aP2.a();
                wj1.g = true;
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = wj1.h;
                Objects.requireNonNull(interfaceFutureC8790yJ0);
                interfaceFutureC8790yJ0.cancel(true);
                wj1.e.c(c4182ft0);
                wj1.f.b(null);
                AbstractC2811aP2.a();
                C2021Tl c2021Tl2 = wj1.a;
                c2021Tl2.getClass();
                c2021Tl2.b.execute(new RunnableC4731i40(26, c2021Tl2, c4182ft0));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        C2021Tl c2021Tl;
        int i = 0;
        AbstractC2811aP2.a();
        if (this.Q == null && !this.S) {
            C4911in1 c4911in1 = this.P;
            c4911in1.getClass();
            AbstractC2811aP2.a();
            if (((C6484p5) c4911in1.c).l() == 0 || (c2021Tl = (C2021Tl) this.N.poll()) == null) {
                return;
            }
            WJ1 wj1 = new WJ1(c2021Tl, this);
            AbstractC9082zT2.h(null, !(this.Q != null));
            this.Q = wj1;
            AbstractC2811aP2.a();
            wj1.c.O.a(new RunnableC8880yf2(this, i), AbstractC7102rY2.k());
            this.R.add(wj1);
            AbstractC2811aP2.a();
            wj1.d.O.a(new RunnableC4731i40(25, this, wj1), AbstractC7102rY2.k());
            C4911in1 c4911in12 = this.P;
            AbstractC2811aP2.a();
            C2477Xv c2477Xv = wj1.c;
            c4911in12.getClass();
            AbstractC2811aP2.a();
            C4707hz c4707hz = (C4707hz) ((C3931et0) c4911in12.a).d(C3931et0.Q, new C4707hz(Arrays.asList(new C8457wz())));
            Objects.requireNonNull(c4707hz);
            ArrayList arrayList = new ArrayList();
            String valueOf = String.valueOf(c4707hz.hashCode());
            List<C8457wz> list = c4707hz.a;
            Objects.requireNonNull(list);
            for (C8457wz c8457wz : list) {
                C5207jz c5207jz = new C5207jz();
                C5458kz c5458kz = (C5458kz) c4911in12.b;
                c5207jz.c = c5458kz.c;
                c5207jz.c(c5458kz.b);
                c5207jz.a(c2021Tl.k);
                C2329Wk c2329Wk = (C2329Wk) c4911in12.f;
                C5447kw0 c5447kw0 = c2329Wk.b;
                Objects.requireNonNull(c5447kw0);
                c5207jz.a.add(c5447kw0);
                if (c2329Wk.d == 256) {
                    if (((C5935mt0) JX.a.b(C5935mt0.class)) != null) {
                        C2641Zk c2641Zk = C5458kz.i;
                    } else {
                        c5207jz.b.p(C5458kz.i, Integer.valueOf(c2021Tl.h));
                    }
                    c5207jz.b.p(C5458kz.j, Integer.valueOf(((c2021Tl.d != null ? 1 : i) == 0 || !AbstractC0373Do2.b(c2021Tl.f, c2329Wk.c)) ? c2021Tl.i : c2021Tl.j == 0 ? 100 : 95));
                }
                c5207jz.c(c8457wz.a.b);
                c5207jz.g.a.put(valueOf, 0);
                c5207jz.b(c2329Wk.a);
                arrayList.add(c5207jz.d());
                i = 0;
            }
            int i2 = i;
            C6510pB1 c6510pB1 = new C6510pB1(4, arrayList, wj1);
            MC1 mc1 = new MC1(c4707hz, c2021Tl.e, c2021Tl.f, c2021Tl.h, c2021Tl.i, c2021Tl.g, wj1, c2477Xv);
            C4911in1 c4911in13 = this.P;
            c4911in13.getClass();
            AbstractC2811aP2.a();
            ((C2329Wk) c4911in13.f).g.a(mc1);
            AbstractC2811aP2.a();
            C3680dt0 c3680dt0 = (C3680dt0) this.O.O;
            synchronized (c3680dt0.n) {
                try {
                    if (c3680dt0.n.get() == null) {
                        c3680dt0.n.set(Integer.valueOf(c3680dt0.E()));
                    }
                } finally {
                }
            }
            C3680dt0 c3680dt02 = (C3680dt0) this.O.O;
            c3680dt02.getClass();
            AbstractC2811aP2.a();
            RunnableC3508dC j = OJ2.j(c3680dt02.d().m(c3680dt02.m, c3680dt02.o, arrayList), new C0123Be0(new C0574Fn(4), 1), AbstractC7102rY2.k());
            OJ2.a(j, new C6527pF2(14, this, c6510pB1), AbstractC7102rY2.n());
            AbstractC2811aP2.a();
            AbstractC9082zT2.h("CaptureRequestFuture can only be set once.", wj1.h == null ? 1 : i2);
            wj1.h = j;
        }
    }

    @Override // defpackage.InterfaceC7374se0
    public final void c(InterfaceC7188ru0 interfaceC7188ru0) {
        AbstractC7102rY2.n().execute(new RunnableC8880yf2(this, 1));
    }
}
