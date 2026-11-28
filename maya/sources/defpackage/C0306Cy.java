package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: Cy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0306Cy implements InterfaceC2689Zw {
    public final InterfaceC1030Jx N;
    public final C4275gF2 O;
    public final InterfaceC7432ss2 P;
    public final C0098Ay Q;
    public final C8861yb T;
    public C0921Iv2 U;
    public AbstractC5933ms2 a0;
    public C1045Ka2 b0;
    public final LK1 c0;
    public final MK1 d0;
    public final ArrayList R = new ArrayList();
    public final ArrayList S = new ArrayList();
    public List V = Collections.emptyList();
    public InterfaceC7449sx W = AbstractC7699tx.a;
    public final Object X = new Object();
    public boolean Y = true;
    public InterfaceC5814mP Z = null;

    /* JADX WARN: Type inference failed for: r3v2, types: [LK1, CP2] */
    public C0306Cy(LinkedHashSet linkedHashSet, C8861yb c8861yb, C4275gF2 c4275gF2, C2585Yw c2585Yw) {
        InterfaceC1030Jx interfaceC1030Jx = (InterfaceC1030Jx) linkedHashSet.iterator().next();
        this.N = interfaceC1030Jx;
        this.Q = new C0098Ay(new LinkedHashSet(linkedHashSet));
        this.T = c8861yb;
        this.O = c4275gF2;
        this.P = c2585Yw;
        this.c0 = new CP2(interfaceC1030Jx.k());
        this.d0 = new MK1(interfaceC1030Jx.h());
    }

    public static Matrix q(Rect rect, Size size) {
        AbstractC9082zT2.d("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    public static boolean x(C1086Kl c1086Kl, C4836iU1 c4836iU1) {
        InterfaceC5814mP interfaceC5814mP = c4836iU1.f.b;
        InterfaceC5814mP interfaceC5814mP2 = c1086Kl.d;
        if (interfaceC5814mP2.f().size() != c4836iU1.f.b.f().size()) {
            return true;
        }
        for (C2641Zk c2641Zk : interfaceC5814mP2.f()) {
            if (!interfaceC5814mP.a(c2641Zk) || !Objects.equals(interfaceC5814mP.h(c2641Zk), interfaceC5814mP2.h(c2641Zk))) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList z(ArrayList arrayList, List list) {
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC5933ms2) it.next()).getClass();
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                AbstractC8232w42.l(it2.next());
                throw null;
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [By, java.lang.Object] */
    public final void A(LinkedHashSet linkedHashSet, boolean z) {
        boolean z2;
        boolean z3;
        C1086Kl c1086Kl;
        InterfaceC5814mP interfaceC5814mP;
        synchronized (this.X) {
            try {
                AbstractC5933ms2 p = p(linkedHashSet);
                C1045Ka2 s = s(linkedHashSet, z);
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (p != null) {
                    arrayList.add(p);
                }
                if (s != null) {
                    arrayList.add(s);
                    arrayList.removeAll(s.n.N);
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList2.removeAll(this.S);
                ArrayList arrayList3 = new ArrayList(arrayList);
                arrayList3.retainAll(this.S);
                ArrayList arrayList4 = new ArrayList(this.S);
                arrayList4.removeAll(arrayList);
                InterfaceC7432ss2 interfaceC7432ss2 = (InterfaceC7432ss2) this.W.d(InterfaceC7449sx.a, InterfaceC7432ss2.a);
                InterfaceC7432ss2 interfaceC7432ss22 = this.P;
                HashMap hashMap = new HashMap();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
                    InterfaceC6683ps2 f = abstractC5933ms2.f(false, interfaceC7432ss2);
                    C1045Ka2 c1045Ka2 = s;
                    InterfaceC6683ps2 f2 = abstractC5933ms2.f(true, interfaceC7432ss22);
                    ?? obj = new Object();
                    obj.a = f;
                    obj.b = f2;
                    hashMap.put(abstractC5933ms2, obj);
                    s = c1045Ka2;
                }
                C1045Ka2 c1045Ka22 = s;
                try {
                    z2 = false;
                    try {
                        HashMap r = r(u(), this.N.h(), arrayList2, arrayList3, hashMap);
                        B(arrayList, r);
                        ArrayList z4 = z(arrayList, this.V);
                        ArrayList arrayList5 = new ArrayList(linkedHashSet);
                        arrayList5.removeAll(arrayList);
                        ArrayList z5 = z(arrayList5, z4);
                        if (z5.size() > 0) {
                            z5.toString();
                        }
                        Iterator it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            ((AbstractC5933ms2) it2.next()).A(this.N);
                        }
                        this.N.f(arrayList4);
                        if (!arrayList4.isEmpty()) {
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                AbstractC5933ms2 abstractC5933ms22 = (AbstractC5933ms2) it3.next();
                                if (r.containsKey(abstractC5933ms22) && (interfaceC5814mP = (c1086Kl = (C1086Kl) r.get(abstractC5933ms22)).d) != null && x(c1086Kl, abstractC5933ms22.l)) {
                                    abstractC5933ms22.g = abstractC5933ms22.v(interfaceC5814mP);
                                }
                            }
                        }
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            AbstractC5933ms2 abstractC5933ms23 = (AbstractC5933ms2) it4.next();
                            C0202By c0202By = (C0202By) hashMap.get(abstractC5933ms23);
                            Objects.requireNonNull(c0202By);
                            abstractC5933ms23.a(this.N, c0202By.a, c0202By.b);
                            C1086Kl c1086Kl2 = (C1086Kl) r.get(abstractC5933ms23);
                            c1086Kl2.getClass();
                            abstractC5933ms23.g = abstractC5933ms23.w(c1086Kl2);
                        }
                        if (this.Y) {
                            this.N.e(arrayList2);
                        }
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            ((AbstractC5933ms2) it5.next()).p();
                        }
                        this.R.clear();
                        this.R.addAll(linkedHashSet);
                        this.S.clear();
                        this.S.addAll(arrayList);
                        this.a0 = p;
                        this.b0 = c1045Ka22;
                    } catch (IllegalArgumentException e) {
                        e = e;
                        if (!z) {
                            synchronized (this.X) {
                                z3 = this.W == AbstractC7699tx.a ? true : z2;
                            }
                            if (z3 && this.T.N != 2) {
                                A(linkedHashSet, true);
                                return;
                            }
                        }
                        throw e;
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    z2 = false;
                }
            } finally {
            }
        }
    }

    public final void B(ArrayList arrayList, HashMap hashMap) {
        synchronized (this.X) {
            try {
                if (this.U != null) {
                    boolean z = this.N.h().c() == 0;
                    Rect k = this.N.k().k();
                    Rational rational = this.U.b;
                    int h = this.N.h().h(this.U.c);
                    C0921Iv2 c0921Iv2 = this.U;
                    HashMap d = AbstractC5579lS2.d(k, z, rational, h, c0921Iv2.a, c0921Iv2.d, hashMap);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
                        Rect rect = (Rect) d.get(abstractC5933ms2);
                        rect.getClass();
                        abstractC5933ms2.z(rect);
                        Rect k2 = this.N.k().k();
                        C1086Kl c1086Kl = (C1086Kl) hashMap.get(abstractC5933ms2);
                        c1086Kl.getClass();
                        abstractC5933ms2.y(q(k2, c1086Kl.a));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC2689Zw
    public final InterfaceC0822Hx a() {
        return this.d0;
    }

    public final void o() {
        synchronized (this.X) {
            try {
                if (!this.Y) {
                    this.N.e(this.S);
                    synchronized (this.X) {
                        try {
                            if (this.Z != null) {
                                this.N.k().f(this.Z);
                            }
                        } finally {
                        }
                    }
                    Iterator it = this.S.iterator();
                    while (it.hasNext()) {
                        ((AbstractC5933ms2) it.next()).p();
                    }
                    this.Y = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AbstractC5933ms2 p(LinkedHashSet linkedHashSet) {
        boolean z;
        boolean z2;
        AbstractC5933ms2 abstractC5933ms2;
        synchronized (this.X) {
            try {
                synchronized (this.X) {
                    z = false;
                    z2 = ((Integer) this.W.d(InterfaceC7449sx.b, 0)).intValue() == 1;
                }
                if (z2) {
                    Iterator it = linkedHashSet.iterator();
                    boolean z3 = false;
                    boolean z4 = false;
                    while (it.hasNext()) {
                        AbstractC5933ms2 abstractC5933ms22 = (AbstractC5933ms2) it.next();
                        if (abstractC5933ms22 instanceof ZB1) {
                            z4 = true;
                        } else if (abstractC5933ms22 instanceof C3680dt0) {
                            z3 = true;
                        }
                    }
                    if (!z3 || z4) {
                        Iterator it2 = linkedHashSet.iterator();
                        boolean z5 = false;
                        while (it2.hasNext()) {
                            AbstractC5933ms2 abstractC5933ms23 = (AbstractC5933ms2) it2.next();
                            if (abstractC5933ms23 instanceof ZB1) {
                                z = true;
                            } else if (abstractC5933ms23 instanceof C3680dt0) {
                                z5 = true;
                            }
                        }
                        if (z && !z5) {
                            AbstractC5933ms2 abstractC5933ms24 = this.a0;
                            if (abstractC5933ms24 instanceof C3680dt0) {
                                abstractC5933ms2 = abstractC5933ms24;
                            } else {
                                C1322Ms0 c1322Ms0 = new C1322Ms0(1);
                                c1322Ms0.b.p(InterfaceC5134jg2.z, "ImageCapture-Extra");
                                abstractC5933ms2 = c1322Ms0.d();
                            }
                        }
                    } else {
                        AbstractC5933ms2 abstractC5933ms25 = this.a0;
                        if (!(abstractC5933ms25 instanceof ZB1)) {
                            C1322Ms0 c1322Ms02 = new C1322Ms0(2);
                            c1322Ms02.b.p(InterfaceC5134jg2.z, "Preview-Extra");
                            ZB1 e = c1322Ms02.e();
                            e.E(new C3229c5(3));
                            abstractC5933ms2 = e;
                        }
                    }
                }
                abstractC5933ms2 = null;
            } finally {
            }
        }
        return abstractC5933ms2;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HashMap r(int i, InterfaceC0822Hx interfaceC0822Hx, ArrayList arrayList, ArrayList arrayList2, HashMap hashMap) {
        C4275gF2 c4275gF2;
        Rect rect;
        Size size;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        Iterator it;
        Size size2;
        Iterator it2;
        Rational rational;
        Rational rational2;
        int i2 = i;
        InterfaceC0822Hx interfaceC0822Hx2 = interfaceC0822Hx;
        ArrayList arrayList3 = new ArrayList();
        String e = interfaceC0822Hx.e();
        HashMap hashMap5 = new HashMap();
        HashMap hashMap6 = new HashMap();
        Iterator it3 = arrayList2.iterator();
        while (true) {
            boolean hasNext = it3.hasNext();
            c4275gF2 = this.O;
            if (!hasNext) {
                break;
            }
            AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it3.next();
            int n = abstractC5933ms2.f.n();
            C1086Kl c1086Kl = abstractC5933ms2.g;
            Size size3 = c1086Kl != null ? c1086Kl.a : null;
            C1572Pc2 c1572Pc2 = (C1572Pc2) ((HashMap) c4275gF2.O).get(e);
            C1293Ml a = c1572Pc2 != null ? C1293Ml.a(i2, n, size3, c1572Pc2.h(n)) : null;
            int n2 = abstractC5933ms2.f.n();
            C1086Kl c1086Kl2 = abstractC5933ms2.g;
            Size size4 = c1086Kl2 != null ? c1086Kl2.a : null;
            c1086Kl2.getClass();
            ArrayList arrayList4 = new ArrayList();
            if (abstractC5933ms2 instanceof C1045Ka2) {
                Iterator it4 = ((C1045Ka2) abstractC5933ms2).n.N.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((AbstractC5933ms2) it4.next()).f.l());
                }
            } else {
                arrayList4.add(abstractC5933ms2.f.l());
            }
            Iterator it5 = it3;
            C1082Kk c1082Kk = new C1082Kk(a, n2, size4, c1086Kl2.b, arrayList4, abstractC5933ms2.g.d, (Range) abstractC5933ms2.f.d(InterfaceC6683ps2.I, null));
            arrayList3.add(c1082Kk);
            hashMap6.put(c1082Kk, abstractC5933ms2);
            hashMap5.put(abstractC5933ms2, abstractC5933ms2.g);
            it3 = it5;
        }
        if (arrayList.isEmpty()) {
            return hashMap5;
        }
        HashMap hashMap7 = new HashMap();
        HashMap hashMap8 = new HashMap();
        try {
            rect = this.N.k().k();
        } catch (NullPointerException unused) {
            rect = null;
        }
        if (rect != null) {
            RectF rectF = AbstractC0373Do2.a;
            size = new Size(rect.width(), rect.height());
        } else {
            size = null;
        }
        C0311Cz0 c0311Cz0 = new C0311Cz0(interfaceC0822Hx2, size);
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            AbstractC5933ms2 abstractC5933ms22 = (AbstractC5933ms2) it6.next();
            C0202By c0202By = (C0202By) hashMap.get(abstractC5933ms22);
            InterfaceC6683ps2 m = abstractC5933ms22.m(interfaceC0822Hx2, c0202By.a, c0202By.b);
            hashMap7.put(m, abstractC5933ms22);
            InterfaceC4186fu0 interfaceC4186fu0 = (InterfaceC4186fu0) m;
            List list = (List) interfaceC4186fu0.d(InterfaceC4186fu0.u, null);
            ArrayList arrayList5 = list != null ? new ArrayList(list) : null;
            if (arrayList5 == null) {
                C2641Zk c2641Zk = InterfaceC4186fu0.t;
                if (((C5546lK1) interfaceC4186fu0.d(c2641Zk, null)) == null) {
                    arrayList5 = c0311Cz0.c(m);
                    MV mv = (MV) c0311Cz0.d;
                    mv.getClass();
                    if (!arrayList5.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList(arrayList5);
                        Collections.sort(arrayList6, new JL(true));
                        ArrayList arrayList7 = new ArrayList();
                        InterfaceC4186fu0 interfaceC4186fu02 = (InterfaceC4186fu0) m;
                        it = it6;
                        Size size5 = (Size) interfaceC4186fu02.d(InterfaceC4186fu0.r, null);
                        Size size6 = (Size) arrayList6.get(0);
                        hashMap3 = hashMap6;
                        if (size5 != null) {
                            if (AbstractC6716q02.a(size6) >= size5.getHeight() * size5.getWidth()) {
                                size2 = size5;
                                Size c = mv.c(interfaceC4186fu02);
                                Size size7 = AbstractC6716q02.c;
                                hashMap2 = hashMap5;
                                int a2 = AbstractC6716q02.a(size7);
                                Size size8 = AbstractC6716q02.a(size2) >= a2 ? AbstractC6716q02.a : (c == null || c.getWidth() * c.getHeight() >= a2) ? size7 : c;
                                it2 = arrayList6.iterator();
                                while (it2.hasNext()) {
                                    Iterator it7 = it2;
                                    Size size9 = (Size) it2.next();
                                    HashMap hashMap9 = hashMap7;
                                    if (AbstractC6716q02.a(size9) <= size2.getHeight() * size2.getWidth()) {
                                        if (size9.getHeight() * size9.getWidth() >= AbstractC6716q02.a(size8) && !arrayList7.contains(size9)) {
                                            arrayList7.add(size9);
                                        }
                                    }
                                    it2 = it7;
                                    hashMap7 = hashMap9;
                                }
                                hashMap4 = hashMap7;
                                if (!arrayList7.isEmpty()) {
                                    throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size8 + "\nmaxSize = " + size2 + "\ninitial size list: " + arrayList6);
                                }
                                C2641Zk c2641Zk2 = InterfaceC4186fu0.l;
                                if (interfaceC4186fu02.a(c2641Zk2)) {
                                    int intValue = ((Integer) interfaceC4186fu02.h(c2641Zk2)).intValue();
                                    boolean z = mv.c;
                                    rational = intValue != 0 ? intValue != 1 ? null : z ? AbstractC7889ui.c : AbstractC7889ui.d : z ? AbstractC7889ui.a : AbstractC7889ui.b;
                                } else {
                                    Size c2 = mv.c(interfaceC4186fu02);
                                    if (c2 != null) {
                                        Iterator it8 = C0311Cz0.d(arrayList7).iterator();
                                        while (true) {
                                            if (!it8.hasNext()) {
                                                rational2 = new Rational(c2.getWidth(), c2.getHeight());
                                                break;
                                            }
                                            Rational rational3 = (Rational) it8.next();
                                            if (AbstractC7889ui.a(c2, rational3, AbstractC6716q02.c)) {
                                                rational2 = rational3;
                                                break;
                                            }
                                        }
                                        rational = rational2;
                                    } else {
                                        rational = null;
                                    }
                                }
                                if (c == null) {
                                    c = (Size) interfaceC4186fu02.d(InterfaceC4186fu0.q, null);
                                }
                                ArrayList arrayList8 = new ArrayList();
                                new HashMap();
                                if (rational == null) {
                                    arrayList8.addAll(arrayList7);
                                    if (c != null) {
                                        C0311Cz0.h(arrayList8, c, true);
                                    }
                                } else {
                                    HashMap f = C0311Cz0.f(arrayList7);
                                    if (c != null) {
                                        Iterator it9 = f.keySet().iterator();
                                        while (it9.hasNext()) {
                                            C0311Cz0.h((List) f.get((Rational) it9.next()), c, true);
                                        }
                                    }
                                    ArrayList arrayList9 = new ArrayList(f.keySet());
                                    Collections.sort(arrayList9, new C7639ti(rational, (Rational) mv.d));
                                    Iterator it10 = arrayList9.iterator();
                                    while (it10.hasNext()) {
                                        for (Size size10 : (List) f.get((Rational) it10.next())) {
                                            if (!arrayList8.contains(size10)) {
                                                arrayList8.add(size10);
                                            }
                                        }
                                    }
                                }
                                arrayList5 = arrayList8;
                            }
                        }
                        size2 = size6;
                        Size c3 = mv.c(interfaceC4186fu02);
                        Size size72 = AbstractC6716q02.c;
                        hashMap2 = hashMap5;
                        int a22 = AbstractC6716q02.a(size72);
                        if (AbstractC6716q02.a(size2) >= a22) {
                        }
                        it2 = arrayList6.iterator();
                        while (it2.hasNext()) {
                        }
                        hashMap4 = hashMap7;
                        if (!arrayList7.isEmpty()) {
                        }
                    }
                } else {
                    hashMap2 = hashMap5;
                    hashMap3 = hashMap6;
                    hashMap4 = hashMap7;
                    it = it6;
                    C5546lK1 c5546lK1 = (C5546lK1) interfaceC4186fu0.h(c2641Zk);
                    ArrayList c4 = c0311Cz0.c(m);
                    if (!((Boolean) m.d(InterfaceC6683ps2.K, Boolean.FALSE)).booleanValue()) {
                        int n3 = m.n();
                        if (c5546lK1.c == 1) {
                            ArrayList arrayList10 = new ArrayList();
                            arrayList10.addAll(c4);
                            arrayList10.addAll(((InterfaceC0822Hx) c0311Cz0.b).g(n3));
                            Collections.sort(arrayList10, new JL(true));
                            c4 = arrayList10;
                        }
                    }
                    q13 q13Var = c5546lK1.a;
                    HashMap f2 = C0311Cz0.f(c4);
                    q13Var.getClass();
                    Rational rational4 = c0311Cz0.a ? AbstractC7889ui.a : AbstractC7889ui.b;
                    ArrayList arrayList11 = new ArrayList(f2.keySet());
                    Collections.sort(arrayList11, new C7639ti(rational4, (Rational) c0311Cz0.c));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it11 = arrayList11.iterator();
                    while (it11.hasNext()) {
                        Rational rational5 = (Rational) it11.next();
                        linkedHashMap.put(rational5, (List) f2.get(rational5));
                    }
                    InterfaceC4186fu0 interfaceC4186fu03 = (InterfaceC4186fu0) m;
                    Size size11 = (Size) interfaceC4186fu03.d(InterfaceC4186fu0.r, null);
                    if (size11 != null) {
                        Size size12 = AbstractC6716q02.a;
                        int height = size11.getHeight() * size11.getWidth();
                        Iterator it12 = linkedHashMap.keySet().iterator();
                        while (it12.hasNext()) {
                            List<Size> list2 = (List) linkedHashMap.get((Rational) it12.next());
                            ArrayList arrayList12 = new ArrayList();
                            for (Size size13 : list2) {
                                if (AbstractC6716q02.a(size13) <= height) {
                                    arrayList12.add(size13);
                                }
                            }
                            list2.clear();
                            list2.addAll(arrayList12);
                        }
                    }
                    C5796mK1 c5796mK1 = c5546lK1.b;
                    if (c5796mK1 != null) {
                        Iterator it13 = linkedHashMap.keySet().iterator();
                        while (it13.hasNext()) {
                            List list3 = (List) linkedHashMap.get((Rational) it13.next());
                            if (!list3.isEmpty() && !c5796mK1.equals(C5796mK1.c)) {
                                int i3 = c5796mK1.b;
                                Size size14 = c5796mK1.a;
                                if (i3 == 0) {
                                    boolean contains = list3.contains(size14);
                                    list3.clear();
                                    if (contains) {
                                        list3.add(size14);
                                    }
                                } else if (i3 == 1) {
                                    C0311Cz0.h(list3, size14, true);
                                } else if (i3 == 2) {
                                    C0311Cz0.h(list3, size14, false);
                                } else if (i3 == 3) {
                                    C0311Cz0.i(list3, size14, true);
                                } else if (i3 == 4) {
                                    C0311Cz0.i(list3, size14, false);
                                }
                            }
                        }
                    }
                    arrayList5 = new ArrayList();
                    Iterator it14 = linkedHashMap.values().iterator();
                    while (it14.hasNext()) {
                        for (Size size15 : (List) it14.next()) {
                            if (!arrayList5.contains(size15)) {
                                arrayList5.add(size15);
                            }
                        }
                    }
                    ((Integer) interfaceC4186fu03.d(InterfaceC4186fu0.m, 0)).getClass();
                }
                hashMap8.put(m, arrayList5);
                i2 = i;
                interfaceC0822Hx2 = interfaceC0822Hx;
                it6 = it;
                hashMap6 = hashMap3;
                hashMap5 = hashMap2;
                hashMap7 = hashMap4;
            }
            hashMap2 = hashMap5;
            hashMap3 = hashMap6;
            hashMap4 = hashMap7;
            it = it6;
            hashMap8.put(m, arrayList5);
            i2 = i;
            interfaceC0822Hx2 = interfaceC0822Hx;
            it6 = it;
            hashMap6 = hashMap3;
            hashMap5 = hashMap2;
            hashMap7 = hashMap4;
        }
        HashMap hashMap10 = hashMap5;
        HashMap hashMap11 = hashMap6;
        Pair l = c4275gF2.l(i2, e, arrayList3, hashMap8);
        for (Map.Entry entry : hashMap7.entrySet()) {
            hashMap10.put((AbstractC5933ms2) entry.getValue(), (C1086Kl) ((Map) l.first).get(entry.getKey()));
        }
        for (Map.Entry entry2 : ((Map) l.second).entrySet()) {
            HashMap hashMap12 = hashMap11;
            if (hashMap12.containsKey(entry2.getKey())) {
                hashMap10.put((AbstractC5933ms2) hashMap12.get(entry2.getKey()), (C1086Kl) entry2.getValue());
            }
            hashMap11 = hashMap12;
        }
        return hashMap10;
    }

    public final C1045Ka2 s(LinkedHashSet linkedHashSet, boolean z) {
        boolean z2;
        synchronized (this.X) {
            try {
                HashSet v = v(linkedHashSet, z);
                if (v.size() < 2) {
                    return null;
                }
                C1045Ka2 c1045Ka2 = this.b0;
                if (c1045Ka2 != null && c1045Ka2.n.N.equals(v)) {
                    C1045Ka2 c1045Ka22 = this.b0;
                    Objects.requireNonNull(c1045Ka22);
                    return c1045Ka22;
                }
                int[] iArr = {1, 2, 4};
                HashSet hashSet = new HashSet();
                Iterator it = v.iterator();
                while (it.hasNext()) {
                    AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it.next();
                    for (int i = 0; i < 3; i++) {
                        int i2 = iArr[i];
                        Iterator it2 = abstractC5933ms2.i().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z2 = false;
                                break;
                            }
                            int intValue = ((Integer) it2.next()).intValue();
                            if ((i2 & intValue) == intValue) {
                                z2 = true;
                                break;
                            }
                        }
                        if (z2) {
                            if (hashSet.contains(Integer.valueOf(i2))) {
                                return null;
                            }
                            hashSet.add(Integer.valueOf(i2));
                        }
                    }
                }
                return new C1045Ka2(this.N, v, this.P);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t() {
        synchronized (this.X) {
            if (this.Y) {
                this.N.f(new ArrayList(this.S));
                synchronized (this.X) {
                    InterfaceC8199vx k = this.N.k();
                    this.Z = k.c();
                    k.h();
                }
                this.Y = false;
            }
        }
    }

    public final int u() {
        synchronized (this.X) {
            try {
                return this.T.N == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet v(LinkedHashSet linkedHashSet, boolean z) {
        int i;
        HashSet hashSet = new HashSet();
        synchronized (this.X) {
            Iterator it = this.V.iterator();
            if (it.hasNext()) {
                AbstractC8232w42.l(it.next());
                throw null;
            }
            i = z ? 3 : 0;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            AbstractC5933ms2 abstractC5933ms2 = (AbstractC5933ms2) it2.next();
            AbstractC9082zT2.d("Only support one level of sharing for now.", !(abstractC5933ms2 instanceof C1045Ka2));
            Iterator it3 = abstractC5933ms2.i().iterator();
            while (true) {
                if (it3.hasNext()) {
                    int intValue = ((Integer) it3.next()).intValue();
                    if ((i & intValue) == intValue) {
                        hashSet.add(abstractC5933ms2);
                        break;
                    }
                }
            }
        }
        return hashSet;
    }

    public final List w() {
        ArrayList arrayList;
        synchronized (this.X) {
            arrayList = new ArrayList(this.R);
        }
        return arrayList;
    }

    public final void y(ArrayList arrayList) {
        synchronized (this.X) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.R);
            linkedHashSet.removeAll(arrayList);
            A(linkedHashSet, false);
        }
    }
}
