package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: rF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7025rF1 extends VO {
    public static final M92 v = AbstractC8066vP2.b(C6436ot1.Q);
    public static final AtomicReference w = new AtomicReference(Boolean.FALSE);
    public final C5430ks a;
    public final Object b;
    public InterfaceC1974Sz0 c;
    public Throwable d;
    public final ArrayList e;
    public List f;
    public C1056Kd1 g;
    public final C2199Vd1 h;
    public final ArrayList i;
    public final ArrayList j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public ArrayList m;
    public Set n;
    public InterfaceC1761Qy o;
    public C0123Be0 p;
    public boolean q;
    public final M92 r;
    public final C2494Xz0 s;
    public final InterfaceC5580lT t;
    public final C5435kt0 u;

    public C7025rF1(InterfaceC5580lT interfaceC5580lT) {
        C5430ks c5430ks = new C5430ks(new C5776mF1(this, 0));
        this.a = c5430ks;
        this.b = new Object();
        this.e = new ArrayList();
        this.g = new C1056Kd1();
        this.h = new C2199Vd1(new YO[16]);
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.r = AbstractC8066vP2.b(EnumC5526lF1.P);
        C2494Xz0 c2494Xz0 = new C2494Xz0((InterfaceC1974Sz0) interfaceC5580lT.P(C1779Rc1.S));
        c2494Xz0.V(new C6428or1(this, 8));
        this.s = c2494Xz0;
        this.t = interfaceC5580lT.I(c5430ks).I(c2494Xz0);
        this.u = new C5435kt0(10);
    }

    public static /* synthetic */ void C(C7025rF1 c7025rF1, Exception exc, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        c7025rF1.B(exc, null, z);
    }

    public static final YO q(C7025rF1 c7025rF1, YO yo, C1056Kd1 c1056Kd1) {
        C1263Md1 B;
        c7025rF1.getClass();
        if (yo.f0.E || yo.g0) {
            return null;
        }
        Set set = c7025rF1.n;
        if (set != null && set.contains(yo)) {
            return null;
        }
        C6428or1 c6428or1 = new C6428or1(yo, 9);
        C6916qo1 c6916qo1 = new C6916qo1(9, yo, c1056Kd1);
        V42 k = AbstractC2731a52.k();
        C1263Md1 c1263Md1 = k instanceof C1263Md1 ? (C1263Md1) k : null;
        if (c1263Md1 == null || (B = c1263Md1.B(c6428or1, c6916qo1)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
        }
        try {
            V42 j = B.j();
            if (c1056Kd1 != null) {
                try {
                    if (c1056Kd1.h()) {
                        C5982n41 c5982n41 = new C5982n41(23, c1056Kd1, yo);
                        TO to = yo.f0;
                        if (!(!to.E)) {
                            ZE2.c("Preparing a composition while composing is not supported");
                            throw null;
                        }
                        to.E = true;
                        try {
                            c5982n41.a();
                            to.E = false;
                        } catch (Throwable th) {
                            to.E = false;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    V42.p(j);
                    throw th2;
                }
            }
            boolean w2 = yo.w();
            V42.p(j);
            if (!w2) {
                yo = null;
            }
            return yo;
        } finally {
            s(B);
        }
    }

    public static final boolean r(C7025rF1 c7025rF1) {
        boolean z;
        List x;
        synchronized (c7025rF1.b) {
            z = true;
            if (!c7025rF1.g.g()) {
                ZN1 zn1 = new ZN1(c7025rF1.g);
                c7025rF1.g = new C1056Kd1();
                synchronized (c7025rF1.b) {
                    x = c7025rF1.x();
                }
                try {
                    int size = x.size();
                    for (int i = 0; i < size; i++) {
                        ((YO) x.get(i)).y(zn1);
                        if (((EnumC5526lF1) c7025rF1.r.getValue()).compareTo(EnumC5526lF1.O) <= 0) {
                            break;
                        }
                    }
                    synchronized (c7025rF1.b) {
                        c7025rF1.g = new C1056Kd1();
                    }
                    synchronized (c7025rF1.b) {
                        if (c7025rF1.u() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
                        }
                        if (!c7025rF1.h.m() && !c7025rF1.v()) {
                            z = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (c7025rF1.b) {
                        C1056Kd1 c1056Kd1 = c7025rF1.g;
                        int i2 = c1056Kd1.d;
                        Iterator it = zn1.iterator();
                        while (true) {
                            WT1 wt1 = (WT1) it;
                            if (!wt1.hasNext()) {
                                break;
                            }
                            Object next = wt1.next();
                            c1056Kd1.b[c1056Kd1.d(next)] = next;
                        }
                        throw th;
                    }
                }
            } else if (!c7025rF1.h.m() && !c7025rF1.v()) {
                z = false;
            }
        }
        return z;
    }

    public static void s(C1263Md1 c1263Md1) {
        try {
            if (c1263Md1.v() instanceof W42) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
        } finally {
            c1263Md1.c();
        }
    }

    public static final void z(ArrayList arrayList, C7025rF1 c7025rF1, YO yo) {
        arrayList.clear();
        synchronized (c7025rF1.b) {
            Iterator it = c7025rF1.j.iterator();
            while (it.hasNext()) {
                AbstractC0324Dc1 abstractC0324Dc1 = (AbstractC0324Dc1) it.next();
                abstractC0324Dc1.getClass();
                if (TX2.b(null, yo)) {
                    arrayList.add(abstractC0324Dc1);
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e1, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e6, code lost:
    
        if (r4 >= r3) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f0, code lost:
    
        if (((defpackage.C1727Qp1) r10.get(r4)).O == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f2, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f5, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0103, code lost:
    
        if (r8 >= r4) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0105, code lost:
    
        r11 = (defpackage.C1727Qp1) r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010d, code lost:
    
        if (r11.O != null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010f, code lost:
    
        r11 = (defpackage.AbstractC0324Dc1) r11.N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0119, code lost:
    
        r4 = r18.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011b, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x011c, code lost:
    
        defpackage.YK.w(r3, r18.j);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0121, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0122, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0130, code lost:
    
        if (r8 >= r4) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0132, code lost:
    
        r11 = r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013b, code lost:
    
        if (((defpackage.C1727Qp1) r11).O == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013d, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0140, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0143, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List A(List list, C1056Kd1 c1056Kd1) {
        C1263Md1 B;
        ArrayList arrayList;
        Object obj;
        HashMap hashMap = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = list.get(i);
            ((AbstractC0324Dc1) obj2).getClass();
            Object obj3 = hashMap.get(null);
            if (obj3 == null) {
                obj3 = new ArrayList();
                hashMap.put(null, obj3);
            }
            ((ArrayList) obj3).add(obj2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            YO yo = (YO) entry.getKey();
            List list2 = (List) entry.getValue();
            ZE2.j(!yo.f0.E);
            C6428or1 c6428or1 = new C6428or1(yo, 9);
            C6916qo1 c6916qo1 = new C6916qo1(9, yo, c1056Kd1);
            V42 k = AbstractC2731a52.k();
            C1263Md1 c1263Md1 = k instanceof C1263Md1 ? (C1263Md1) k : null;
            if (c1263Md1 == null || (B = c1263Md1.B(c6428or1, c6916qo1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                V42 j = B.j();
                try {
                    synchronized (this.b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            AbstractC0324Dc1 abstractC0324Dc1 = (AbstractC0324Dc1) list2.get(i2);
                            LinkedHashMap linkedHashMap = this.k;
                            abstractC0324Dc1.getClass();
                            List list3 = (List) linkedHashMap.get(null);
                            if (list3 != null) {
                                Object z = YK.z(list3);
                                if (list3.isEmpty()) {
                                    linkedHashMap.remove(null);
                                }
                                obj = z;
                            } else {
                                obj = null;
                            }
                            arrayList.add(new C1727Qp1(abstractC0324Dc1, obj));
                        }
                    }
                    int size3 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size3) {
                            break;
                        }
                        if (((C1727Qp1) arrayList.get(i3)).O != null) {
                            break;
                        }
                        i3++;
                    }
                    yo.p(arrayList);
                    V42.p(j);
                } catch (Throwable th) {
                    V42.p(j);
                    throw th;
                }
            } finally {
                s(B);
            }
        }
        return SK.q0(hashMap.keySet());
    }

    public final void B(Exception exc, YO yo, boolean z) {
        int i = 22;
        if (!((Boolean) w.get()).booleanValue() || (exc instanceof CO)) {
            synchronized (this.b) {
                C0123Be0 c0123Be0 = this.p;
                if (c0123Be0 != null) {
                    throw ((Exception) c0123Be0.O);
                }
                this.p = new C0123Be0(exc, i);
            }
            throw exc;
        }
        synchronized (this.b) {
            try {
                int i2 = S2.b;
                this.i.clear();
                this.h.h();
                this.g = new C1056Kd1();
                this.j.clear();
                this.k.clear();
                this.l.clear();
                this.p = new C0123Be0(exc, i);
                if (yo != null) {
                    D(yo);
                }
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(YO yo) {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.m = arrayList;
        }
        if (!arrayList.contains(yo)) {
            arrayList.add(yo);
        }
        this.e.remove(yo);
        this.f = null;
    }

    @Override // defpackage.VO
    public final void a(YO yo, C5802mM c5802mM) {
        C1263Md1 B;
        boolean z = yo.f0.E;
        try {
            C6428or1 c6428or1 = new C6428or1(yo, 9);
            C6916qo1 c6916qo1 = new C6916qo1(9, yo, null);
            V42 k = AbstractC2731a52.k();
            C1263Md1 c1263Md1 = k instanceof C1263Md1 ? (C1263Md1) k : null;
            if (c1263Md1 == null || (B = c1263Md1.B(c6428or1, c6916qo1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                V42 j = B.j();
                try {
                    yo.k(c5802mM);
                    if (!z) {
                        AbstractC2731a52.k().m();
                    }
                    synchronized (this.b) {
                        if (((EnumC5526lF1) this.r.getValue()).compareTo(EnumC5526lF1.O) > 0 && !x().contains(yo)) {
                            this.e.add(yo);
                            this.f = null;
                        }
                    }
                    try {
                        y(yo);
                        try {
                            yo.f();
                            yo.h();
                            if (z) {
                                return;
                            }
                            AbstractC2731a52.k().m();
                        } catch (Exception e) {
                            C(this, e, false, 6);
                        }
                    } catch (Exception e2) {
                        B(e2, yo, true);
                    }
                } finally {
                    V42.p(j);
                }
            } finally {
                s(B);
            }
        } catch (Exception e3) {
            B(e3, yo, true);
        }
    }

    @Override // defpackage.VO
    public final boolean c() {
        return ((Boolean) w.get()).booleanValue();
    }

    @Override // defpackage.VO
    public final boolean d() {
        return false;
    }

    @Override // defpackage.VO
    public final boolean e() {
        return false;
    }

    @Override // defpackage.VO
    public final int g() {
        return 1000;
    }

    @Override // defpackage.VO
    public final InterfaceC5580lT h() {
        return this.t;
    }

    @Override // defpackage.VO
    public final void i(YO yo) {
        InterfaceC1761Qy interfaceC1761Qy;
        synchronized (this.b) {
            if (this.h.i(yo)) {
                interfaceC1761Qy = null;
            } else {
                this.h.c(yo);
                interfaceC1761Qy = u();
            }
        }
        if (interfaceC1761Qy != null) {
            interfaceC1761Qy.k(C0589Fq2.a);
        }
    }

    @Override // defpackage.VO
    public final AbstractC0220Cc1 j(AbstractC0324Dc1 abstractC0324Dc1) {
        AbstractC0220Cc1 abstractC0220Cc1;
        synchronized (this.b) {
            abstractC0220Cc1 = (AbstractC0220Cc1) this.l.remove(abstractC0324Dc1);
        }
        return abstractC0220Cc1;
    }

    @Override // defpackage.VO
    public final void k(Set set) {
    }

    @Override // defpackage.VO
    public final void m(YO yo) {
        synchronized (this.b) {
            try {
                Set set = this.n;
                if (set == null) {
                    set = new LinkedHashSet();
                    this.n = set;
                }
                set.add(yo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.VO
    public final void p(YO yo) {
        synchronized (this.b) {
            this.e.remove(yo);
            this.f = null;
            this.h.n(yo);
            this.i.remove(yo);
        }
    }

    public final void t() {
        synchronized (this.b) {
            if (((EnumC5526lF1) this.r.getValue()).compareTo(EnumC5526lF1.R) >= 0) {
                M92 m92 = this.r;
                EnumC5526lF1 enumC5526lF1 = EnumC5526lF1.O;
                m92.getClass();
                m92.j(null, enumC5526lF1);
            }
        }
        this.s.g(null);
    }

    public final InterfaceC1761Qy u() {
        M92 m92 = this.r;
        int compareTo = ((EnumC5526lF1) m92.getValue()).compareTo(EnumC5526lF1.O);
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.i;
        C2199Vd1 c2199Vd1 = this.h;
        if (compareTo <= 0) {
            this.e.clear();
            this.f = H30.N;
            this.g = new C1056Kd1();
            c2199Vd1.h();
            arrayList2.clear();
            arrayList.clear();
            this.m = null;
            InterfaceC1761Qy interfaceC1761Qy = this.o;
            if (interfaceC1761Qy != null) {
                interfaceC1761Qy.p(null);
            }
            this.o = null;
            this.p = null;
            return null;
        }
        C0123Be0 c0123Be0 = this.p;
        EnumC5526lF1 enumC5526lF1 = EnumC5526lF1.S;
        EnumC5526lF1 enumC5526lF12 = EnumC5526lF1.P;
        if (c0123Be0 == null) {
            if (this.c == null) {
                this.g = new C1056Kd1();
                c2199Vd1.h();
                if (v()) {
                    enumC5526lF12 = EnumC5526lF1.Q;
                }
            } else {
                enumC5526lF12 = (c2199Vd1.m() || this.g.h() || (arrayList2.isEmpty() ^ true) || (arrayList.isEmpty() ^ true) || v()) ? enumC5526lF1 : EnumC5526lF1.R;
            }
        }
        m92.getClass();
        m92.j(null, enumC5526lF12);
        if (enumC5526lF12 != enumC5526lF1) {
            return null;
        }
        InterfaceC1761Qy interfaceC1761Qy2 = this.o;
        this.o = null;
        return interfaceC1761Qy2;
    }

    public final boolean v() {
        return (this.q || this.a.S.get() == 0) ? false : true;
    }

    public final boolean w() {
        boolean z;
        synchronized (this.b) {
            if (!this.g.h() && !this.h.m()) {
                z = v();
            }
        }
        return z;
    }

    public final List x() {
        List list = this.f;
        if (list == null) {
            ArrayList arrayList = this.e;
            list = arrayList.isEmpty() ? H30.N : new ArrayList(arrayList);
            this.f = list;
        }
        return list;
    }

    public final void y(YO yo) {
        synchronized (this.b) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((AbstractC0324Dc1) arrayList.get(i)).getClass();
                if (TX2.b(null, yo)) {
                    ArrayList arrayList2 = new ArrayList();
                    z(arrayList2, this, yo);
                    while (!arrayList2.isEmpty()) {
                        A(arrayList2, null);
                        z(arrayList2, this, yo);
                    }
                    return;
                }
            }
        }
    }
}
