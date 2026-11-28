package defpackage;

import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: kE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5271kE0 implements BO {
    public final UD0 N;
    public VO O;
    public InterfaceC1360Nb2 P;
    public int Q;
    public int R;
    public int a0;
    public int b0;
    public final HashMap S = new HashMap();
    public final HashMap T = new HashMap();
    public final C4018fE0 U = new C4018fE0(this);
    public final C3517dE0 V = new C3517dE0(this);
    public final HashMap W = new HashMap();
    public final C1256Mb2 X = new C1256Mb2();
    public final LinkedHashMap Y = new LinkedHashMap();
    public final C2199Vd1 Z = new C2199Vd1(new Object[16]);
    public final String c0 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public C5271kE0(UD0 ud0, InterfaceC1360Nb2 interfaceC1360Nb2) {
        this.N = ud0;
        this.P = interfaceC1360Nb2;
    }

    public static YO i(YO yo, UD0 ud0, boolean z, VO vo, C5802mM c5802mM) {
        if (yo == null || yo.g0) {
            ViewGroup.LayoutParams layoutParams = DF2.a;
            yo = new YO(vo, new C5174jq2(ud0));
        }
        if (z) {
            TO to = yo.f0;
            to.y = 100;
            to.x = true;
            yo.l(c5802mM);
            if (to.E || to.y != 100) {
                BT2.f("Cannot disable reuse from root if it was caused by other groups");
                throw null;
            }
            to.y = -1;
            to.x = false;
        } else {
            yo.l(c5802mM);
        }
        return yo;
    }

    public final void a(int i) {
        boolean z;
        boolean z2 = false;
        this.a0 = 0;
        int size = (this.N.p().size() - this.b0) - 1;
        if (i <= size) {
            this.X.clear();
            if (i <= size) {
                int i2 = i;
                while (true) {
                    this.X.N.add(((C3266cE0) this.S.get((UD0) this.N.p().get(i2))).a);
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.P.a(this.X);
            V42 c = AbstractC4965j03.c();
            InterfaceC0543Ff0 f = c != null ? c.f() : null;
            V42 d = AbstractC4965j03.d(c);
            z = false;
            while (size >= i) {
                try {
                    UD0 ud0 = (UD0) this.N.p().get(size);
                    C3266cE0 c3266cE0 = (C3266cE0) this.S.get(ud0);
                    Object obj = c3266cE0.a;
                    if (this.X.N.contains(obj)) {
                        this.a0++;
                        if (((Boolean) c3266cE0.f.getValue()).booleanValue()) {
                            C3016bE0 c3016bE0 = ud0.k0;
                            c3016bE0.r.X = 3;
                            ZD0 zd0 = c3016bE0.s;
                            if (zd0 != null) {
                                zd0.V = 3;
                            }
                            c3266cE0.f.setValue(Boolean.FALSE);
                            z = true;
                        }
                    } else {
                        UD0 ud02 = this.N;
                        ud02.Y = true;
                        this.S.remove(ud0);
                        YO yo = c3266cE0.c;
                        if (yo != null) {
                            yo.a();
                        }
                        this.N.P(size, 1);
                        ud02.Y = false;
                    }
                    this.T.remove(obj);
                    size--;
                } catch (Throwable th) {
                    AbstractC4965j03.f(c, d, f);
                    throw th;
                }
            }
            AbstractC4965j03.f(c, d, f);
        } else {
            z = false;
        }
        if (z) {
            synchronized (AbstractC2731a52.b) {
                C1056Kd1 c1056Kd1 = ((C8144vj0) AbstractC2731a52.i.get()).h;
                if (c1056Kd1 != null) {
                    if (c1056Kd1.h()) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                AbstractC2731a52.a();
            }
        }
        b();
    }

    public final void b() {
        int size = this.N.p().size();
        HashMap hashMap = this.S;
        if (hashMap.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + hashMap.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.a0) - this.b0 < 0) {
            StringBuilder h = AbstractC1815Rl1.h("Incorrect state. Total children ", size, ". Reusable children ");
            h.append(this.a0);
            h.append(". Precomposed children ");
            h.append(this.b0);
            throw new IllegalArgumentException(h.toString().toString());
        }
        HashMap hashMap2 = this.W;
        if (hashMap2.size() == this.b0) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.b0 + ". Map size " + hashMap2.size()).toString());
    }

    @Override // defpackage.BO
    public final void c() {
        f(false);
    }

    @Override // defpackage.BO
    public final void d() {
        UD0 ud0 = this.N;
        ud0.Y = true;
        HashMap hashMap = this.S;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            YO yo = ((C3266cE0) it.next()).c;
            if (yo != null) {
                yo.a();
            }
        }
        ud0.O();
        ud0.Y = false;
        hashMap.clear();
        this.T.clear();
        this.b0 = 0;
        this.a0 = 0;
        this.W.clear();
        b();
    }

    @Override // defpackage.BO
    public final void e() {
        f(true);
    }

    public final void f(boolean z) {
        this.b0 = 0;
        this.W.clear();
        UD0 ud0 = this.N;
        int size = ud0.p().size();
        if (this.a0 != size) {
            this.a0 = size;
            V42 c = AbstractC4965j03.c();
            InterfaceC0543Ff0 f = c != null ? c.f() : null;
            V42 d = AbstractC4965j03.d(c);
            for (int i = 0; i < size; i++) {
                try {
                    UD0 ud02 = (UD0) ud0.p().get(i);
                    C3266cE0 c3266cE0 = (C3266cE0) this.S.get(ud02);
                    if (c3266cE0 != null && ((Boolean) c3266cE0.f.getValue()).booleanValue()) {
                        C3016bE0 c3016bE0 = ud02.k0;
                        c3016bE0.r.X = 3;
                        ZD0 zd0 = c3016bE0.s;
                        if (zd0 != null) {
                            zd0.V = 3;
                        }
                        if (z) {
                            YO yo = c3266cE0.c;
                            if (yo != null) {
                                yo.m();
                            }
                            c3266cE0.f = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                        } else {
                            c3266cE0.f.setValue(Boolean.FALSE);
                        }
                        c3266cE0.a = BP2.a;
                    }
                } catch (Throwable th) {
                    AbstractC4965j03.f(c, d, f);
                    throw th;
                }
            }
            AbstractC4965j03.f(c, d, f);
            this.T.clear();
        }
        b();
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [Ib2, java.lang.Object] */
    public final InterfaceC0841Ib2 g(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        UD0 ud0 = this.N;
        if (!ud0.E()) {
            return new Object();
        }
        b();
        if (!this.T.containsKey(obj)) {
            this.Y.remove(obj);
            HashMap hashMap = this.W;
            Object obj2 = hashMap.get(obj);
            if (obj2 == null) {
                obj2 = j(obj);
                if (obj2 != null) {
                    int indexOf = ud0.p().indexOf(obj2);
                    int size = ud0.p().size();
                    ud0.Y = true;
                    ud0.I(indexOf, size, 1);
                    ud0.Y = false;
                    this.b0++;
                } else {
                    int size2 = ud0.p().size();
                    UD0 ud02 = new UD0(2, 0, true);
                    ud0.Y = true;
                    ud0.x(size2, ud02);
                    ud0.Y = false;
                    this.b0++;
                    obj2 = ud02;
                }
                hashMap.put(obj, obj2);
            }
            h((UD0) obj2, obj, interfaceC0959Jf0);
        }
        return new C5020jE0(this, obj);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, cE0] */
    public final void h(UD0 ud0, Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        boolean z;
        HashMap hashMap = this.S;
        Object obj2 = hashMap.get(ud0);
        Object obj3 = obj2;
        if (obj2 == null) {
            C5802mM c5802mM = AbstractC3305cO.a;
            ?? obj4 = new Object();
            obj4.a = obj;
            obj4.b = c5802mM;
            obj4.c = null;
            obj4.f = AbstractC6217o03.g(Boolean.TRUE, C7562tO2.d0);
            hashMap.put(ud0, obj4);
            obj3 = obj4;
        }
        C3266cE0 c3266cE0 = (C3266cE0) obj3;
        YO yo = c3266cE0.c;
        if (yo != null) {
            synchronized (yo.Q) {
                z = ((C0640Gd1) yo.a0.O).e > 0;
            }
        } else {
            z = true;
        }
        if (c3266cE0.b != interfaceC0959Jf0 || z || c3266cE0.d) {
            c3266cE0.b = interfaceC0959Jf0;
            V42 c = AbstractC4965j03.c();
            InterfaceC0543Ff0 f = c != null ? c.f() : null;
            V42 d = AbstractC4965j03.d(c);
            try {
                UD0 ud02 = this.N;
                ud02.Y = true;
                InterfaceC0959Jf0 interfaceC0959Jf02 = c3266cE0.b;
                YO yo2 = c3266cE0.c;
                VO vo = this.O;
                if (vo == null) {
                    throw new IllegalStateException("parent composition reference not set".toString());
                }
                c3266cE0.c = i(yo2, ud0, c3266cE0.e, vo, new C5802mM(new K8(13, c3266cE0, interfaceC0959Jf02), true, -1750409193));
                c3266cE0.e = false;
                ud02.Y = false;
                AbstractC4965j03.f(c, d, f);
                c3266cE0.d = false;
            } catch (Throwable th) {
                AbstractC4965j03.f(c, d, f);
                throw th;
            }
        }
    }

    public final UD0 j(Object obj) {
        HashMap hashMap;
        int i;
        if (this.a0 == 0) {
            return null;
        }
        UD0 ud0 = this.N;
        int size = ud0.p().size() - this.b0;
        int i2 = size - this.a0;
        int i3 = size - 1;
        int i4 = i3;
        while (true) {
            hashMap = this.S;
            if (i4 < i2) {
                i = -1;
                break;
            }
            if (TX2.b(((C3266cE0) hashMap.get((UD0) ud0.p().get(i4))).a, obj)) {
                i = i4;
                break;
            }
            i4--;
        }
        if (i == -1) {
            while (i3 >= i2) {
                C3266cE0 c3266cE0 = (C3266cE0) hashMap.get((UD0) ud0.p().get(i3));
                Object obj2 = c3266cE0.a;
                if (obj2 == BP2.a || this.P.g(obj, obj2)) {
                    c3266cE0.a = obj;
                    i4 = i3;
                    i = i4;
                    break;
                }
                i3--;
            }
            i4 = i3;
        }
        if (i == -1) {
            return null;
        }
        if (i4 != i2) {
            ud0.Y = true;
            ud0.I(i4, i2, 1);
            ud0.Y = false;
        }
        this.a0--;
        UD0 ud02 = (UD0) ud0.p().get(i2);
        C3266cE0 c3266cE02 = (C3266cE0) hashMap.get(ud02);
        c3266cE02.f = AbstractC6217o03.g(Boolean.TRUE, C7562tO2.d0);
        c3266cE02.e = true;
        c3266cE02.d = true;
        return ud02;
    }
}
