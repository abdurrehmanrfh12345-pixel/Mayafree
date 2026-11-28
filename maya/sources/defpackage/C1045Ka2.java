package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* renamed from: Ka2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1045Ka2 extends AbstractC5933ms2 {
    public final C1149La2 m;
    public final C1960Sv2 n;
    public C0556Fi1 o;
    public C2300Wc2 p;
    public C2300Wc2 q;
    public C4083fU1 r;

    public C1045Ka2(InterfaceC1030Jx interfaceC1030Jx, HashSet hashSet, InterfaceC7432ss2 interfaceC7432ss2) {
        super(E(hashSet));
        this.m = E(hashSet);
        this.n = new C1960Sv2(interfaceC1030Jx, hashSet, interfaceC7432ss2, new N2(this, 24));
    }

    public static C1149La2 E(HashSet hashSet) {
        C0120Bd1 g = C0120Bd1.g();
        new C2273Vw(g);
        g.p(InterfaceC3684du0.j, 34);
        g.p(InterfaceC6683ps2.L, EnumC7182rs2.R);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
            if (abstractC5933ms2.f.a(InterfaceC6683ps2.L)) {
                arrayList.add(abstractC5933ms2.f.l());
            }
        }
        g.p(C1149La2.O, arrayList);
        g.p(InterfaceC4186fu0.o, 2);
        return new C1149La2(C7411sn1.e(g));
    }

    public final void C() {
        C2300Wc2 c2300Wc2 = this.p;
        if (c2300Wc2 != null) {
            AbstractC2811aP2.a();
            c2300Wc2.d();
            c2300Wc2.o = true;
            this.p = null;
        }
        C2300Wc2 c2300Wc22 = this.q;
        if (c2300Wc22 != null) {
            AbstractC2811aP2.a();
            c2300Wc22.d();
            c2300Wc22.o = true;
            this.q = null;
        }
        C0556Fi1 c0556Fi1 = this.o;
        if (c0556Fi1 != null) {
            c0556Fi1.w();
            this.o = null;
        }
    }

    public final C4836iU1 D(String str, InterfaceC6683ps2 interfaceC6683ps2, C1086Kl c1086Kl) {
        AbstractC2811aP2.a();
        InterfaceC1030Jx c = c();
        c.getClass();
        Matrix matrix = this.j;
        boolean g = c.g();
        Size size = c1086Kl.a;
        Rect rect = this.i;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        C2300Wc2 c2300Wc2 = new C2300Wc2(3, 34, c1086Kl, matrix, g, rect, h(c, false), -1, l(c));
        this.p = c2300Wc2;
        this.q = c2300Wc2;
        this.o = new C0556Fi1(c, new C3087bW(c1086Kl.b));
        C2300Wc2 c2300Wc22 = this.q;
        C1960Sv2 c1960Sv2 = this.n;
        c1960Sv2.getClass();
        HashMap hashMap = new HashMap();
        Iterator it = c1960Sv2.N.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
            boolean z = abstractC5933ms2 instanceof ZB1;
            int h = z ? c1960Sv2.R.h().h(((Integer) ((InterfaceC4186fu0) ((ZB1) abstractC5933ms2).f).d(InterfaceC4186fu0.m, 0)).intValue()) : 0;
            int i = z ? 1 : abstractC5933ms2 instanceof C3680dt0 ? 4 : 2;
            int i2 = abstractC5933ms2 instanceof C3680dt0 ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 34;
            Rect rect2 = c2300Wc22.d;
            RectF rectF = AbstractC0373Do2.a;
            hashMap.put(abstractC5933ms2, new C1605Pl(UUID.randomUUID(), i, i2, rect2, AbstractC0373Do2.f(new Size(rect2.width(), rect2.height()), h), h, abstractC5933ms2.l(c1960Sv2)));
        }
        C3869ed2 A = this.o.A(new C1501Ol(this.q, new ArrayList(hashMap.values())));
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            hashMap2.put((AbstractC5933ms2) entry.getKey(), (C2300Wc2) A.get(entry.getValue()));
        }
        HashMap hashMap3 = c1960Sv2.O;
        hashMap3.clear();
        hashMap3.putAll(hashMap2);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            AbstractC5933ms2 abstractC5933ms22 = (AbstractC5933ms2) entry2.getKey();
            C2300Wc2 c2300Wc23 = (C2300Wc2) entry2.getValue();
            abstractC5933ms22.z(c2300Wc23.d);
            abstractC5933ms22.y(c2300Wc23.b);
            abstractC5933ms22.g = abstractC5933ms22.w(c2300Wc23.g);
            abstractC5933ms22.p();
        }
        C4083fU1 e = C4083fU1.e(interfaceC6683ps2, c1086Kl.a);
        C2300Wc2 c2300Wc24 = this.p;
        c2300Wc24.getClass();
        AbstractC2811aP2.a();
        c2300Wc24.b();
        AbstractC9082zT2.h("Consumer can only be linked once.", !c2300Wc24.k);
        c2300Wc24.k = true;
        e.c(c2300Wc24.m, V10.d);
        C5207jz c5207jz = e.b;
        c5207jz.b(c1960Sv2.S);
        InterfaceC5814mP interfaceC5814mP = c1086Kl.d;
        if (interfaceC5814mP != null) {
            c5207jz.c(interfaceC5814mP);
        }
        e.a(new C1011Js0(this, str, interfaceC6683ps2, c1086Kl, 3));
        this.r = e;
        return e.d();
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 f(boolean z, InterfaceC7432ss2 interfaceC7432ss2) {
        C1149La2 c1149La2 = this.m;
        InterfaceC5814mP a = interfaceC7432ss2.a(c1149La2.l(), 1);
        if (z) {
            a = InterfaceC5814mP.t(a, c1149La2.N);
        }
        if (a == null) {
            return null;
        }
        return ((C2273Vw) j(a)).b();
    }

    @Override // defpackage.AbstractC5933ms2
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6433os2 j(InterfaceC5814mP interfaceC5814mP) {
        return new C2273Vw(C0120Bd1.m(interfaceC5814mP));
    }

    @Override // defpackage.AbstractC5933ms2
    public final void q() {
        C1960Sv2 c1960Sv2 = this.n;
        for (AbstractC5933ms2 abstractC5933ms2 : c1960Sv2.N) {
            abstractC5933ms2.a(c1960Sv2, null, abstractC5933ms2.f(true, c1960Sv2.Q));
        }
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 s(InterfaceC0822Hx interfaceC0822Hx, InterfaceC6433os2 interfaceC6433os2) {
        InterfaceC1030Jx interfaceC1030Jx;
        InterfaceC5622ld1 a = interfaceC6433os2.a();
        C1960Sv2 c1960Sv2 = this.n;
        c1960Sv2.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = c1960Sv2.N.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            interfaceC1030Jx = c1960Sv2.R;
            if (!hasNext) {
                break;
            }
            AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
            hashSet.add(abstractC5933ms2.m(interfaceC1030Jx.h(), null, abstractC5933ms2.f(true, c1960Sv2.Q)));
        }
        Collection arrayList = new ArrayList(interfaceC1030Jx.h().m(34));
        Rect k = interfaceC1030Jx.k().k();
        RectF rectF = AbstractC0373Do2.a;
        new Size(k.width(), k.height());
        C2641Zk c2641Zk = InterfaceC4186fu0.u;
        Iterator it2 = hashSet.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Collection collection = (List) ((InterfaceC6683ps2) it2.next()).d(InterfaceC4186fu0.u, null);
            if (collection != null) {
                arrayList = collection;
                break;
            }
        }
        C0120Bd1 c0120Bd1 = (C0120Bd1) a;
        c0120Bd1.p(c2641Zk, arrayList);
        C2641Zk c2641Zk2 = InterfaceC6683ps2.G;
        Iterator it3 = hashSet.iterator();
        int i = 0;
        while (it3.hasNext()) {
            i = Math.max(i, ((Integer) ((InterfaceC6683ps2) it3.next()).h(InterfaceC6683ps2.G)).intValue());
        }
        c0120Bd1.p(c2641Zk2, Integer.valueOf(i));
        return interfaceC6433os2.b();
    }

    @Override // defpackage.AbstractC5933ms2
    public final void t() {
        Iterator it = this.n.N.iterator();
        while (it.hasNext()) {
            ((AbstractC5933ms2) it.next()).t();
        }
    }

    @Override // defpackage.AbstractC5933ms2
    public final void u() {
        Iterator it = this.n.N.iterator();
        while (it.hasNext()) {
            ((AbstractC5933ms2) it.next()).u();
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
        B(D(e(), this.f, c1086Kl));
        n();
        return c1086Kl;
    }

    @Override // defpackage.AbstractC5933ms2
    public final void x() {
        C();
        C1960Sv2 c1960Sv2 = this.n;
        Iterator it = c1960Sv2.N.iterator();
        while (it.hasNext()) {
            ((AbstractC5933ms2) it.next()).A(c1960Sv2);
        }
    }
}
