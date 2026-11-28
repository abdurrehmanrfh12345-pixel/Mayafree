package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: tT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7581tT1 {
    public final AbstractC0112Bb1 a;
    public final boolean b;
    public final UD0 c;
    public final C6332oT1 d;
    public boolean e;
    public C7581tT1 f;
    public final int g;

    public C7581tT1(AbstractC0112Bb1 abstractC0112Bb1, boolean z, UD0 ud0, C6332oT1 c6332oT1) {
        this.a = abstractC0112Bb1;
        this.b = z;
        this.c = ud0;
        this.d = c6332oT1;
        this.g = ud0.O;
    }

    public static /* synthetic */ List h(C7581tT1 c7581tT1, boolean z, int i) {
        boolean z2 = (i & 1) != 0 ? !c7581tT1.b : false;
        if ((i & 2) != 0) {
            z = false;
        }
        return c7581tT1.g(z2, z, false);
    }

    public final C7581tT1 a(JL1 jl1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C6332oT1 c6332oT1 = new C6332oT1();
        c6332oT1.O = false;
        c6332oT1.P = false;
        interfaceC0543Ff0.l(c6332oT1);
        C7581tT1 c7581tT1 = new C7581tT1(new C7331sT1(interfaceC0543Ff0), false, new UD0(true, this.g + (jl1 != null ? 1000000000 : 2000000000)), c6332oT1);
        c7581tT1.e = true;
        c7581tT1.f = this;
        return c7581tT1;
    }

    public final void b(UD0 ud0, ArrayList arrayList, boolean z) {
        C2199Vd1 u = ud0.u();
        int i = u.P;
        if (i > 0) {
            Object[] objArr = u.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if (ud02.E() && (z || !ud02.t0)) {
                    if (ud02.j0.f(8)) {
                        arrayList.add(AbstractC3352cZ2.b(ud02, this.b));
                    } else {
                        b(ud02, arrayList, z);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final AbstractC8883yg1 c() {
        if (this.e) {
            C7581tT1 j = j();
            if (j != null) {
                return j.c();
            }
            return null;
        }
        InterfaceC8341wW g = AbstractC3352cZ2.g(this.c);
        if (g == null) {
            g = this.a;
        }
        return AbstractC4793iJ2.e(g, 8);
    }

    public final void d(List list) {
        List p = p(false, false);
        int size = p.size();
        for (int i = 0; i < size; i++) {
            C7581tT1 c7581tT1 = (C7581tT1) p.get(i);
            if (c7581tT1.m()) {
                list.add(c7581tT1);
            } else if (!c7581tT1.d.P) {
                c7581tT1.d(list);
            }
        }
    }

    public final WF1 e() {
        AbstractC8883yg1 c = c();
        if (c != null) {
            if (!c.Z0().Z) {
                c = null;
            }
            if (c != null) {
                return IY2.d(c).N(c, true);
            }
        }
        return WF1.e;
    }

    public final WF1 f() {
        AbstractC8883yg1 c = c();
        if (c != null) {
            if (!c.Z0().Z) {
                c = null;
            }
            if (c != null) {
                return IY2.c(c);
            }
        }
        return WF1.e;
    }

    public final List g(boolean z, boolean z2, boolean z3) {
        if (!z && this.d.P) {
            return H30.N;
        }
        if (!m()) {
            return p(z2, z3);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final C6332oT1 i() {
        boolean m = m();
        C6332oT1 c6332oT1 = this.d;
        if (!m) {
            return c6332oT1;
        }
        c6332oT1.getClass();
        C6332oT1 c6332oT12 = new C6332oT1();
        c6332oT12.O = c6332oT1.O;
        c6332oT12.P = c6332oT1.P;
        c6332oT12.N.putAll(c6332oT1.N);
        o(c6332oT12);
        return c6332oT12;
    }

    public final C7581tT1 j() {
        UD0 ud0;
        C7581tT1 c7581tT1 = this.f;
        if (c7581tT1 != null) {
            return c7581tT1;
        }
        UD0 ud02 = this.c;
        boolean z = this.b;
        if (z) {
            ud0 = ud02.s();
            while (ud0 != null) {
                C6332oT1 o = ud0.o();
                boolean z2 = false;
                if (o != null && o.O) {
                    z2 = true;
                }
                if (z2) {
                    break;
                }
                ud0 = ud0.s();
            }
        }
        ud0 = null;
        if (ud0 == null) {
            UD0 s = ud02.s();
            while (true) {
                if (s == null) {
                    ud0 = null;
                    break;
                }
                if (s.j0.f(8)) {
                    ud0 = s;
                    break;
                }
                s = s.s();
            }
        }
        if (ud0 == null) {
            return null;
        }
        return AbstractC3352cZ2.b(ud0, z);
    }

    public final List k() {
        return h(this, true, 4);
    }

    public final C6332oT1 l() {
        return this.d;
    }

    public final boolean m() {
        return this.b && this.d.O;
    }

    public final boolean n() {
        if (this.e || !k().isEmpty()) {
            return false;
        }
        UD0 s = this.c.s();
        while (true) {
            if (s == null) {
                s = null;
                break;
            }
            C6332oT1 o = s.o();
            if (Boolean.valueOf(o != null && o.O).booleanValue()) {
                break;
            }
            s = s.s();
        }
        return s == null;
    }

    public final void o(C6332oT1 c6332oT1) {
        if (this.d.P) {
            return;
        }
        List p = p(false, false);
        int size = p.size();
        for (int i = 0; i < size; i++) {
            C7581tT1 c7581tT1 = (C7581tT1) p.get(i);
            if (!c7581tT1.m()) {
                for (Map.Entry entry : c7581tT1.d.N.entrySet()) {
                    AT1 at1 = (AT1) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = c6332oT1.N;
                    Object j = at1.b.j(linkedHashMap.get(at1), value);
                    if (j != null) {
                        linkedHashMap.put(at1, j);
                    }
                }
                c7581tT1.o(c6332oT1);
            }
        }
    }

    public final List p(boolean z, boolean z2) {
        if (this.e) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList();
        b(this.c, arrayList, z2);
        if (z) {
            AT1 at1 = C8581xT1.s;
            C6332oT1 c6332oT1 = this.d;
            JL1 jl1 = (JL1) AbstractC2851aZ2.b(c6332oT1, at1);
            if (jl1 != null && c6332oT1.O && (!arrayList.isEmpty())) {
                arrayList.add(a(jl1, new C6428or1(jl1, 19)));
            }
            AT1 at12 = C8581xT1.a;
            LinkedHashMap linkedHashMap = c6332oT1.N;
            if (linkedHashMap.containsKey(at12) && (!arrayList.isEmpty()) && c6332oT1.O) {
                Object obj = linkedHashMap.get(at12);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                String str = list != null ? (String) SK.M(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new C3334cV0(str, 23)));
                }
            }
        }
        return arrayList;
    }
}
