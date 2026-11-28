package defpackage;

import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class TO {
    public int A;
    public boolean B;
    public final SO C;
    public final C6522pE1 D;
    public boolean E;
    public C5971n12 F;
    public C6221o12 G;
    public C6721q12 H;
    public boolean I;
    public InterfaceC3431ct1 J;
    public C4511hC K;
    public final PO L;
    public C3245c9 M;
    public C7612tb0 N;
    public boolean O;
    public int P;
    public final InterfaceC1693Qh a;
    public final VO b;
    public final C6221o12 c;
    public final Set d;
    public final C4511hC e;
    public final C4511hC f;
    public final YO g;
    public C1323Ms1 i;
    public int j;
    public int k;
    public int l;
    public int[] n;
    public C6122nd1 o;
    public boolean p;
    public boolean q;
    public C0123Be0 u;
    public boolean v;
    public boolean x;
    public int z;
    public final C6522pE1 h = new C6522pE1();
    public final C0655Gh0 m = new C0655Gh0(2, false);
    public final ArrayList r = new ArrayList();
    public final C0655Gh0 s = new C0655Gh0(2, false);
    public InterfaceC3431ct1 t = C3181bt1.Q;
    public final C0655Gh0 w = new C0655Gh0(2, false);
    public int y = -1;

    public TO(C5174jq2 c5174jq2, VO vo, C6221o12 c6221o12, C0952Jd1 c0952Jd1, C4511hC c4511hC, C4511hC c4511hC2, YO yo) {
        this.a = c5174jq2;
        this.b = vo;
        this.c = c6221o12;
        this.d = c0952Jd1;
        this.e = c4511hC;
        this.f = c4511hC2;
        this.g = yo;
        this.B = vo.e() || vo.c();
        this.C = new SO(this, 0);
        this.D = new C6522pE1();
        C5971n12 f = c6221o12.f();
        f.c();
        this.F = f;
        C6221o12 c6221o122 = new C6221o12();
        if (vo.e()) {
            c6221o122.e();
        }
        if (vo.c()) {
            c6221o122.W = new C6622pd1();
        }
        this.G = c6221o122;
        C6721q12 h = c6221o122.h();
        h.e(true);
        this.H = h;
        this.L = new PO(this, c4511hC);
        C5971n12 f2 = this.G.f();
        try {
            C3245c9 a = f2.a(0);
            f2.c();
            this.M = a;
            this.N = new C7612tb0();
        } catch (Throwable th) {
            f2.c();
            throw th;
        }
    }

    public static final int S(int i, int i2, TO to, boolean z) {
        C5971n12 c5971n12 = to.F;
        int[] iArr = c5971n12.b;
        int i3 = i * 5;
        if ((iArr[i3 + 1] & 134217728) != 0) {
            int i4 = iArr[i3];
            Object j = c5971n12.j(i, iArr);
            if (i4 != 206 || !TX2.b(j, ZE2.e)) {
                if (PZ2.l(i, iArr)) {
                    return 1;
                }
                return PZ2.n(i, iArr);
            }
            Object g = c5971n12.g(i, 0);
            QO qo = g instanceof QO ? (QO) g : null;
            if (qo != null) {
                for (TO to2 : qo.N.e) {
                    to2.R();
                    to.b.m(to2.g);
                }
            }
            return PZ2.n(i, iArr);
        }
        if (!PZ2.g(i, iArr)) {
            if (PZ2.l(i, iArr)) {
                return 1;
            }
            return PZ2.n(i, iArr);
        }
        int i5 = iArr[i3 + 3] + i;
        int i6 = 0;
        for (int i7 = i + 1; i7 < i5; i7 += iArr[(i7 * 5) + 3]) {
            boolean l = PZ2.l(i7, iArr);
            PO po = to.L;
            if (l) {
                po.g();
                Object i8 = c5971n12.i(i7);
                po.g();
                po.h.N.add(i8);
            }
            i6 += S(i7, l ? 0 : i2 + i6, to, l || z);
            if (l) {
                po.g();
                po.e();
            }
        }
        if (PZ2.l(i, iArr)) {
            return 1;
        }
        return i6;
    }

    public static final void b(TO to, InterfaceC3431ct1 interfaceC3431ct1, Object obj) {
        to.Z(126665345, null);
        to.I();
        to.m0(obj);
        int i = to.P;
        try {
            to.P = 126665345;
            if (to.O) {
                C6721q12.u(to.H);
            }
            boolean z = (to.O || TX2.b(to.F.e(), interfaceC3431ct1)) ? false : true;
            if (z) {
                to.O(interfaceC3431ct1);
            }
            to.W(ZE2.c, 202, 0, interfaceC3431ct1);
            to.J = null;
            boolean z2 = to.v;
            to.v = z;
            C5802mM c5802mM = new C5802mM(new K(obj, 11), true, 316014703);
            AbstractC1416Np2.h(2, c5802mM);
            c5802mM.j(to, 1);
            to.v = z2;
            to.r(false);
            to.J = null;
            to.P = i;
            to.r(false);
        } catch (Throwable th) {
            to.r(false);
            to.J = null;
            to.P = i;
            to.r(false);
            throw th;
        }
    }

    public final InterfaceC1693Qh A() {
        return this.a;
    }

    public final InterfaceC3431ct1 B() {
        return n();
    }

    public final C5276kF1 C() {
        if (this.z == 0) {
            C6522pE1 c6522pE1 = this.D;
            if (!c6522pE1.N.isEmpty()) {
                return (C5276kF1) AbstractC6454oy.d(c6522pE1.N, 1);
            }
        }
        return null;
    }

    public final boolean D() {
        C5276kF1 C;
        return (F() && !this.v && ((C = C()) == null || (C.a & 4) == 0)) ? false : true;
    }

    public final boolean E() {
        return this.O;
    }

    public final boolean F() {
        C5276kF1 C;
        return (this.O || this.x || this.v || (C = C()) == null || (C.a & 8) != 0) ? false : true;
    }

    public final void G(ArrayList arrayList) {
        C4511hC c4511hC = this.f;
        PO po = this.L;
        C4511hC c4511hC2 = po.b;
        try {
            po.b = c4511hC;
            c4511hC.getClass();
            c4511hC.c.h(C1507Om1.c);
            if (arrayList.size() <= 0) {
                C4511hC c4511hC3 = po.b;
                c4511hC3.getClass();
                c4511hC3.c.h(C0364Dm1.c);
                po.f = 0;
                return;
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) arrayList.get(0);
            AbstractC0324Dc1 abstractC0324Dc1 = (AbstractC0324Dc1) c1727Qp1.N;
            abstractC0324Dc1.getClass();
            abstractC0324Dc1.getClass();
            throw null;
        } finally {
            po.b = c4511hC2;
        }
    }

    public final Object H(Long l, Integer num) {
        C5971n12 c5971n12 = this.F;
        int i = c5971n12.g;
        Object h = ZE2.h(i < c5971n12.h ? c5971n12.j(i, c5971n12.b) : null, l, num);
        return h == null ? new C6505pA0(l, num) : h;
    }

    public final Object I() {
        boolean z = this.O;
        C0767Hj0 c0767Hj0 = OO.a;
        if (z) {
            p0();
            return c0767Hj0;
        }
        Object h = this.F.h();
        return (!this.x || (h instanceof QO)) ? h : c0767Hj0;
    }

    public final int J(int i) {
        int o = PZ2.o(i, this.F.b) + 1;
        int i2 = 0;
        while (o < i) {
            if (!PZ2.k(o, this.F.b)) {
                i2++;
            }
            o += PZ2.i(o, this.F.b);
        }
        return i2;
    }

    public final boolean K(C2258Vs0 c2258Vs0) {
        C4511hC c4511hC = this.e;
        if (!c4511hC.c.f()) {
            ZE2.c("Expected applyChanges() to have been called");
            throw null;
        }
        if (((C0640Gd1) c2258Vs0.O).e <= 0 && !(!this.r.isEmpty())) {
            return false;
        }
        p(c2258Vs0, null);
        return c4511hC.c.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r10 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object L(YO yo, YO yo2, Integer num, List list, InterfaceC0439Ef0 interfaceC0439Ef0) {
        Object a;
        boolean z = this.E;
        int i = this.j;
        try {
            this.E = true;
            this.j = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1727Qp1 c1727Qp1 = (C1727Qp1) list.get(i2);
                C5276kF1 c5276kF1 = (C5276kF1) c1727Qp1.N;
                Object obj = c1727Qp1.O;
                if (obj != null) {
                    h0(c5276kF1, obj);
                } else {
                    h0(c5276kF1, null);
                }
            }
            if (yo != null) {
                int intValue = num != null ? num.intValue() : -1;
                if (yo2 == null || yo2.equals(yo) || intValue < 0) {
                    a = interfaceC0439Ef0.a();
                } else {
                    yo.c0 = yo2;
                    yo.d0 = intValue;
                    try {
                        a = interfaceC0439Ef0.a();
                        yo.c0 = null;
                        yo.d0 = 0;
                    } catch (Throwable th) {
                        yo.c0 = null;
                        yo.d0 = 0;
                        throw th;
                    }
                }
            }
            a = interfaceC0439Ef0.a();
            this.E = z;
            this.j = i;
            return a;
        } catch (Throwable th2) {
            this.E = z;
            this.j = i;
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
    
        if (r10.b < r3) goto L11;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M() {
        C0207Bz0 c0207Bz0;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        C5276kF1 c5276kF1;
        boolean z2;
        Object[] objArr;
        Object[] objArr2;
        int i5;
        boolean z3;
        TO to;
        C8871yd1 c8871yd1;
        long[] jArr;
        long[] jArr2;
        ArrayList arrayList2;
        int f;
        int i6;
        C0589Fq2 c0589Fq2;
        TO to2 = this;
        boolean z4 = to2.E;
        boolean z5 = true;
        to2.E = true;
        C5971n12 c5971n12 = to2.F;
        int i7 = c5971n12.i;
        int i8 = PZ2.i(i7, c5971n12.b) + i7;
        int i9 = to2.j;
        int i10 = to2.P;
        int i11 = to2.k;
        int i12 = to2.l;
        ArrayList arrayList3 = to2.r;
        int f2 = ZE2.f(to2.F.g, arrayList3);
        if (f2 < 0) {
            f2 = -(f2 + 1);
        }
        if (f2 < arrayList3.size()) {
            c0207Bz0 = (C0207Bz0) arrayList3.get(f2);
        }
        c0207Bz0 = null;
        int i13 = i7;
        boolean z6 = false;
        while (c0207Bz0 != null) {
            int i14 = c0207Bz0.b;
            int f3 = ZE2.f(i14, arrayList3);
            if (f3 >= 0) {
            }
            Object obj = c0207Bz0.c;
            C5276kF1 c5276kF12 = c0207Bz0.a;
            if (obj == null) {
                c5276kF12.getClass();
            } else {
                C0640Gd1 c0640Gd1 = c5276kF12.g;
                if (c0640Gd1 != null) {
                    boolean z7 = obj instanceof C2840aX;
                    C7562tO2 c7562tO2 = C7562tO2.d0;
                    if (z7) {
                        C2840aX c2840aX = (C2840aX) obj;
                        InterfaceC4486h52 interfaceC4486h52 = c2840aX.P;
                        z = z4;
                        if (interfaceC4486h52 == null) {
                            interfaceC4486h52 = c7562tO2;
                        }
                        z2 = !interfaceC4486h52.f(c2840aX.i().f, c0640Gd1.e(c2840aX));
                        i = i8;
                        i2 = i9;
                        i3 = i11;
                        i4 = i12;
                        arrayList = arrayList3;
                        c5276kF1 = c5276kF12;
                    } else {
                        z = z4;
                        if (obj instanceof C1056Kd1) {
                            C1056Kd1 c1056Kd1 = (C1056Kd1) obj;
                            if (c1056Kd1.h()) {
                                Object[] objArr3 = c1056Kd1.b;
                                long[] jArr3 = c1056Kd1.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    i4 = i12;
                                    arrayList = arrayList3;
                                    c5276kF1 = c5276kF12;
                                    int i15 = 0;
                                    while (true) {
                                        long j = jArr3[i15];
                                        long[] jArr4 = jArr3;
                                        i = i8;
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i16 = 8 - ((~(i15 - length)) >>> 31);
                                            int i17 = 0;
                                            while (i17 < i16) {
                                                if ((j & 255) < 128) {
                                                    i3 = i11;
                                                    Object obj2 = objArr3[(i15 << 3) + i17];
                                                    objArr2 = objArr3;
                                                    if (!(obj2 instanceof C2840aX)) {
                                                        i2 = i9;
                                                        break;
                                                    }
                                                    InterfaceC4486h52 interfaceC4486h522 = ((C2840aX) obj2).P;
                                                    i2 = i9;
                                                    if (interfaceC4486h522 == null) {
                                                        interfaceC4486h522 = c7562tO2;
                                                    }
                                                    if (!interfaceC4486h522.f(r7.i().f, c0640Gd1.e(r7))) {
                                                        break;
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    i2 = i9;
                                                    i3 = i11;
                                                }
                                                j >>= 8;
                                                i17++;
                                                objArr3 = objArr2;
                                                i11 = i3;
                                                i9 = i2;
                                            }
                                            objArr = objArr3;
                                            i2 = i9;
                                            i3 = i11;
                                            if (i16 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            i2 = i9;
                                            i3 = i11;
                                        }
                                        if (i15 == length) {
                                            break;
                                        }
                                        i15++;
                                        i8 = i;
                                        jArr3 = jArr4;
                                        objArr3 = objArr;
                                        i11 = i3;
                                        i9 = i2;
                                    }
                                    z2 = false;
                                }
                            }
                            i = i8;
                            i2 = i9;
                            i3 = i11;
                            i4 = i12;
                            arrayList = arrayList3;
                            c5276kF1 = c5276kF12;
                            z2 = false;
                        } else {
                            i = i8;
                            i2 = i9;
                            i3 = i11;
                            i4 = i12;
                            arrayList = arrayList3;
                            c5276kF1 = c5276kF12;
                        }
                        z2 = true;
                    }
                    z5 = z2;
                    if (z5) {
                        C5276kF1 c5276kF13 = c5276kF1;
                        C6522pE1 c6522pE1 = to2.D;
                        c6522pE1.N.add(c5276kF13);
                        YO yo = c5276kF13.b;
                        if (yo == null || (c8871yd1 = c5276kF13.f) == null) {
                            i5 = i10;
                        } else {
                            c5276kF13.d(true);
                            try {
                                Object[] objArr4 = c8871yd1.b;
                                int[] iArr = c8871yd1.c;
                                long[] jArr5 = c8871yd1.a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    int i18 = 0;
                                    while (true) {
                                        long j2 = jArr5[i18];
                                        i5 = i10;
                                        long[] jArr6 = jArr5;
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                            int i20 = 0;
                                            while (i20 < i19) {
                                                if ((j2 & 255) < 128) {
                                                    int i21 = (i18 << 3) + i20;
                                                    jArr2 = jArr6;
                                                    Object obj3 = objArr4[i21];
                                                    int i22 = iArr[i21];
                                                    yo.z(obj3);
                                                } else {
                                                    jArr2 = jArr6;
                                                }
                                                j2 >>= 8;
                                                i20++;
                                                jArr6 = jArr2;
                                            }
                                            jArr = jArr6;
                                            if (i19 != 8) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr6;
                                        }
                                        if (i18 == length2) {
                                            break;
                                        }
                                        i18++;
                                        i10 = i5;
                                        jArr5 = jArr;
                                    }
                                } else {
                                    i5 = i10;
                                }
                                c5276kF13.d(false);
                            } catch (Throwable th) {
                                c5276kF13.d(false);
                                throw th;
                            }
                        }
                        ArrayList arrayList4 = c6522pE1.N;
                        z3 = true;
                        arrayList4.remove(arrayList4.size() - 1);
                        to = this;
                    } else {
                        to2.F.k(i14);
                        int i23 = to2.F.g;
                        to2.P(i13, i23, i7);
                        int o = PZ2.o(i23, to2.F.b);
                        while (o != i7 && !PZ2.l(o, to2.F.b)) {
                            o = PZ2.o(o, to2.F.b);
                        }
                        int i24 = PZ2.l(o, to2.F.b) ? 0 : i2;
                        if (o != i23) {
                            int n0 = (to2.n0(o) - PZ2.n(i23, to2.F.b)) + i24;
                            while (i24 < n0 && o != i14) {
                                o++;
                                while (o < i14) {
                                    int i25 = PZ2.i(o, to2.F.b) + o;
                                    if (i14 >= i25) {
                                        i24 += PZ2.l(o, to2.F.b) ? 1 : to2.n0(o);
                                        o = i25;
                                    }
                                }
                                break;
                            }
                        }
                        to2.j = i24;
                        to2.l = to2.J(i23);
                        int o2 = PZ2.o(i23, to2.F.b);
                        to2.P = to2.k(o2, to2.J(o2), i7, i10);
                        to2.J = null;
                        InterfaceC0959Jf0 interfaceC0959Jf0 = c5276kF1.d;
                        if (interfaceC0959Jf0 != null) {
                            interfaceC0959Jf0.j(to2, 1);
                            c0589Fq2 = C0589Fq2.a;
                        } else {
                            c0589Fq2 = null;
                        }
                        if (c0589Fq2 == null) {
                            throw new IllegalStateException("Invalid restart scope".toString());
                        }
                        to2.J = null;
                        C5971n12 c5971n122 = to2.F;
                        int i26 = PZ2.i(i7, c5971n122.b) + i7;
                        int i27 = c5971n122.g;
                        if (!(i27 >= i7 && i27 <= i26)) {
                            ZE2.c("Index " + i7 + " is not a parent of " + i27);
                            throw null;
                        }
                        c5971n122.i = i7;
                        c5971n122.h = i26;
                        c5971n122.l = 0;
                        c5971n122.m = 0;
                        i13 = i23;
                        to = to2;
                        i5 = i10;
                        z3 = true;
                        z6 = true;
                    }
                    arrayList2 = arrayList;
                    f = ZE2.f(to.F.g, arrayList2);
                    if (f < 0) {
                        f = -(f + 1);
                    }
                    if (f >= arrayList2.size()) {
                        C0207Bz0 c0207Bz02 = (C0207Bz0) arrayList2.get(f);
                        i6 = i;
                        if (c0207Bz02.b < i6) {
                            c0207Bz0 = c0207Bz02;
                            to2 = to;
                            z5 = z3;
                            arrayList3 = arrayList2;
                            i8 = i6;
                            i10 = i5;
                            z4 = z;
                            i12 = i4;
                            i11 = i3;
                            i9 = i2;
                        }
                    } else {
                        i6 = i;
                    }
                    c0207Bz0 = null;
                    to2 = to;
                    z5 = z3;
                    arrayList3 = arrayList2;
                    i8 = i6;
                    i10 = i5;
                    z4 = z;
                    i12 = i4;
                    i11 = i3;
                    i9 = i2;
                }
            }
            z = z4;
            i = i8;
            i2 = i9;
            i3 = i11;
            i4 = i12;
            arrayList = arrayList3;
            c5276kF1 = c5276kF12;
            if (z5) {
            }
            arrayList2 = arrayList;
            f = ZE2.f(to.F.g, arrayList2);
            if (f < 0) {
            }
            if (f >= arrayList2.size()) {
            }
            c0207Bz0 = null;
            to2 = to;
            z5 = z3;
            arrayList3 = arrayList2;
            i8 = i6;
            i10 = i5;
            z4 = z;
            i12 = i4;
            i11 = i3;
            i9 = i2;
        }
        boolean z8 = z4;
        TO to3 = to2;
        int i28 = i9;
        int i29 = i10;
        int i30 = i11;
        int i31 = i12;
        if (z6) {
            to3.P(i13, i7, i7);
            to3.F.m();
            int n02 = to3.n0(i7);
            to3.j = i28 + n02;
            to3.k = i30 + n02;
            to3.l = i31;
        } else {
            U();
        }
        to3.P = i29;
        to3.E = z8;
    }

    public final void N() {
        S(this.F.g, 0, this, false);
        PO po = this.L;
        po.g();
        po.h(false);
        TO to = po.a;
        C5971n12 c5971n12 = to.F;
        if (c5971n12.c > 0) {
            int i = c5971n12.i;
            C0655Gh0 c0655Gh0 = po.d;
            int i2 = c0655Gh0.b;
            if ((i2 > 0 ? c0655Gh0.a[i2 - 1] : -2) != i) {
                if (!po.c && po.e) {
                    po.h(false);
                    C4511hC c4511hC = po.b;
                    c4511hC.getClass();
                    c4511hC.c.h(C0572Fm1.c);
                    po.c = true;
                }
                if (i > 0) {
                    C3245c9 a = c5971n12.a(i);
                    c0655Gh0.b(i);
                    po.h(false);
                    C4511hC c4511hC2 = po.b;
                    c4511hC2.getClass();
                    C0468Em1 c0468Em1 = C0468Em1.c;
                    C2906an1 c2906an1 = c4511hC2.c;
                    c2906an1.i(c0468Em1);
                    AbstractC6067nP2.b(c2906an1, 0, a);
                    int i3 = c2906an1.i;
                    int i4 = c0468Em1.a;
                    int c = C2906an1.c(c2906an1, i4);
                    int i5 = c0468Em1.b;
                    if (i3 != c || c2906an1.j != C2906an1.c(c2906an1, i5)) {
                        StringBuilder sb = new StringBuilder();
                        int i6 = 0;
                        for (int i7 = 0; i7 < i4; i7++) {
                            if (((1 << i7) & c2906an1.i) != 0) {
                                if (i6 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(c0468Em1.b(i7));
                                i6++;
                            }
                        }
                        String sb2 = sb.toString();
                        StringBuilder sb3 = new StringBuilder();
                        int i8 = 0;
                        for (int i9 = 0; i9 < i5; i9++) {
                            if (((1 << i9) & c2906an1.j) != 0) {
                                if (i6 > 0) {
                                    sb3.append(", ");
                                }
                                sb3.append(c0468Em1.c(i9));
                                i8++;
                            }
                        }
                        String sb4 = sb3.toString();
                        StringBuilder sb5 = new StringBuilder("Error while pushing ");
                        sb5.append(c0468Em1);
                        sb5.append(". Not all arguments were provided. Missing ");
                        sb5.append(i6);
                        sb5.append(" int arguments (");
                        AbstractC6454oy.h(i8, sb2, ") and ", " object arguments (", sb5);
                        AbstractC6454oy.i(sb5, sb4, ").");
                        throw null;
                    }
                    po.c = true;
                }
            }
        }
        C4511hC c4511hC3 = po.b;
        c4511hC3.getClass();
        c4511hC3.c.h(C1299Mm1.c);
        int i10 = po.f;
        C5971n12 c5971n122 = to.F;
        po.f = PZ2.i(c5971n122.g, c5971n122.b) + i10;
    }

    public final void O(InterfaceC3431ct1 interfaceC3431ct1) {
        C0123Be0 c0123Be0 = this.u;
        if (c0123Be0 == null) {
            c0123Be0 = new C0123Be0(8);
            this.u = c0123Be0;
        }
        ((SparseArray) c0123Be0.O).put(this.F.g, interfaceC3431ct1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(int i, int i2, int i3) {
        C5971n12 c5971n12 = this.F;
        if (i != i2) {
            if (i != i3 && i2 != i3) {
                if (PZ2.o(i, c5971n12.b) == i2) {
                    i3 = i2;
                } else {
                    int[] iArr = c5971n12.b;
                    if (PZ2.o(i2, iArr) != i) {
                        int i4 = iArr[(i * 5) + 2];
                        if (i4 == iArr[(i2 * 5) + 2]) {
                            i3 = i4;
                        } else {
                            int i5 = i;
                            int i6 = 0;
                            while (i5 > 0 && i5 != i3) {
                                i5 = PZ2.o(i5, iArr);
                                i6++;
                            }
                            int i7 = i2;
                            int i8 = 0;
                            while (i7 > 0 && i7 != i3) {
                                i7 = PZ2.o(i7, iArr);
                                i8++;
                            }
                            int i9 = i6 - i8;
                            int i10 = i;
                            for (int i11 = 0; i11 < i9; i11++) {
                                i10 = iArr[(i10 * 5) + 2];
                            }
                            int i12 = i8 - i6;
                            int i13 = i2;
                            for (int i14 = 0; i14 < i12; i14++) {
                                i13 = iArr[(i13 * 5) + 2];
                            }
                            i3 = i10;
                            for (int i15 = i13; i3 != i15; i15 = iArr[(i15 * 5) + 2]) {
                                i3 = iArr[(i3 * 5) + 2];
                            }
                        }
                    }
                }
            }
            while (i > 0 && i != i3) {
                if (!PZ2.l(i, c5971n12.b)) {
                    this.L.e();
                }
                i = PZ2.o(i, c5971n12.b);
            }
            q(i2, i3);
        }
        i3 = i;
        while (i > 0) {
            if (!PZ2.l(i, c5971n12.b)) {
            }
            i = PZ2.o(i, c5971n12.b);
        }
        q(i2, i3);
    }

    public final Object Q() {
        boolean z = this.O;
        C0767Hj0 c0767Hj0 = OO.a;
        if (z) {
            p0();
            return c0767Hj0;
        }
        Object h = this.F.h();
        return (!this.x || (h instanceof QO)) ? h instanceof JI1 ? ((JI1) h).a : h : c0767Hj0;
    }

    public final void R() {
        PO po = this.L;
        C6221o12 c6221o12 = this.c;
        if (c6221o12.O <= 0 || !PZ2.g(0, c6221o12.N)) {
            return;
        }
        C4511hC c4511hC = new C4511hC();
        this.K = c4511hC;
        C5971n12 f = c6221o12.f();
        try {
            this.F = f;
            C4511hC c4511hC2 = po.b;
            try {
                po.b = c4511hC;
                S(0, 0, this, false);
                po.g();
                po.f();
                if (po.c) {
                    C4511hC c4511hC3 = po.b;
                    c4511hC3.getClass();
                    c4511hC3.c.h(C1715Qm1.c);
                    if (po.c) {
                        po.h(false);
                        po.h(false);
                        C4511hC c4511hC4 = po.b;
                        c4511hC4.getClass();
                        c4511hC4.c.h(C0260Cm1.c);
                        po.c = false;
                    }
                }
            } finally {
                po.b = c4511hC2;
            }
        } finally {
            f.c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T() {
        int rotateLeft;
        int hashCode;
        if (this.r.isEmpty()) {
            this.k = this.F.l() + this.k;
            return;
        }
        C5971n12 c5971n12 = this.F;
        int f = c5971n12.f();
        int i = c5971n12.g;
        int i2 = c5971n12.h;
        int[] iArr = c5971n12.b;
        Object j = i < i2 ? c5971n12.j(i, iArr) : null;
        Object e = c5971n12.e();
        int i3 = this.l;
        C0767Hj0 c0767Hj0 = OO.a;
        if (j != null) {
            rotateLeft = Integer.rotateLeft((j instanceof Enum ? ((Enum) j).ordinal() : j.hashCode()) ^ Integer.rotateLeft(this.P, 3), 3);
        } else {
            if (e != null && f == 207 && !e.equals(c0767Hj0)) {
                this.P = Integer.rotateLeft(e.hashCode() ^ Integer.rotateLeft(this.P, 3), 3) ^ i3;
                a0(null, PZ2.l(c5971n12.g, iArr));
                M();
                c5971n12.d();
                if (j == null) {
                    hashCode = Integer.hashCode(j instanceof Enum ? ((Enum) j).ordinal() : j.hashCode()) ^ Integer.rotateRight(this.P, 3);
                } else {
                    if (e != null && f == 207 && !e.equals(c0767Hj0)) {
                        this.P = Integer.rotateRight(Integer.hashCode(e.hashCode()) ^ Integer.rotateRight(this.P ^ i3, 3), 3);
                        return;
                    }
                    hashCode = Integer.rotateRight(this.P ^ i3, 3) ^ Integer.hashCode(f);
                }
                this.P = Integer.rotateRight(hashCode, 3);
            }
            rotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ f, 3) ^ i3;
        }
        this.P = rotateLeft;
        a0(null, PZ2.l(c5971n12.g, iArr));
        M();
        c5971n12.d();
        if (j == null) {
        }
        this.P = Integer.rotateRight(hashCode, 3);
    }

    public final void U() {
        C5971n12 c5971n12 = this.F;
        int i = c5971n12.i;
        this.k = i >= 0 ? PZ2.n(i, c5971n12.b) : 0;
        this.F.m();
    }

    public final void V() {
        if (this.k != 0) {
            ZE2.c("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C5276kF1 C = C();
        if (C != null) {
            C.a |= 16;
        }
        if (this.r.isEmpty()) {
            U();
        } else {
            M();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(Object obj, int i, int i2, Object obj2) {
        int rotateLeft;
        C1323Ms1 c1323Ms1;
        Object obj3;
        int i3;
        int i4;
        int i5;
        Object obj4 = obj;
        p0();
        int i6 = this.l;
        C0767Hj0 c0767Hj0 = OO.a;
        if (obj4 != null) {
            rotateLeft = Integer.rotateLeft((obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(this.P, 3), 3);
        } else {
            if (obj2 != null && i == 207 && !obj2.equals(c0767Hj0)) {
                this.P = i6 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(this.P, 3), 3);
                if (obj4 == null) {
                    this.l++;
                }
                boolean z = i2 == 0;
                if (!this.O) {
                    this.F.k++;
                    C6721q12 c6721q12 = this.H;
                    int i7 = c6721q12.t;
                    if (z) {
                        c6721q12.L(c0767Hj0, c0767Hj0, true, i);
                    } else if (obj2 != null) {
                        if (obj4 == null) {
                            obj4 = c0767Hj0;
                        }
                        c6721q12.L(obj4, obj2, false, i);
                    } else {
                        if (obj4 == null) {
                            obj4 = c0767Hj0;
                        }
                        c6721q12.L(obj4, c0767Hj0, false, i);
                    }
                    C1323Ms1 c1323Ms12 = this.i;
                    if (c1323Ms12 != null) {
                        int i8 = (-2) - i7;
                        CB0 cb0 = new CB0(-1, i, i8, -1);
                        c1323Ms12.e.i(i8, new C3394ck0(-1, this.j - c1323Ms12.b, 0));
                        c1323Ms12.d.add(cb0);
                    }
                    y(z, null);
                    return;
                }
                boolean z2 = i2 == 1 && this.x;
                if (this.i == null) {
                    int f = this.F.f();
                    if (!z2 && f == i) {
                        C5971n12 c5971n12 = this.F;
                        int i9 = c5971n12.g;
                        if (TX2.b(obj4, i9 < c5971n12.h ? c5971n12.j(i9, c5971n12.b) : null)) {
                            a0(obj2, z);
                        }
                    }
                    C5971n12 c5971n122 = this.F;
                    c5971n122.getClass();
                    ArrayList arrayList = new ArrayList();
                    if (c5971n122.k <= 0) {
                        int i10 = c5971n122.g;
                        while (i10 < c5971n122.h) {
                            int i11 = i10 * 5;
                            int[] iArr = c5971n122.b;
                            arrayList.add(new CB0(c5971n122.j(i10, iArr), iArr[i11], i10, PZ2.l(i10, iArr) ? 1 : PZ2.n(i10, iArr)));
                            i10 += iArr[i11 + 3];
                        }
                    }
                    this.i = new C1323Ms1(arrayList, this.j);
                }
                C1323Ms1 c1323Ms13 = this.i;
                if (c1323Ms13 != null) {
                    Object c6505pA0 = obj4 != null ? new C6505pA0(Integer.valueOf(i), obj4) : Integer.valueOf(i);
                    C0640Gd1 c0640Gd1 = ((C0744Hd1) c1323Ms13.f.getValue()).a;
                    Object e = c0640Gd1.e(c6505pA0);
                    if (e == null) {
                        obj3 = null;
                    } else if (!(e instanceof List) || ((e instanceof PA0) && !(e instanceof RA0))) {
                        c0640Gd1.g(c6505pA0);
                        obj3 = e;
                    } else {
                        List f2 = AbstractC1416Np2.f(e);
                        obj3 = f2.remove(0);
                        if (f2.isEmpty()) {
                            c0640Gd1.g(c6505pA0);
                        }
                    }
                    CB0 cb02 = (CB0) obj3;
                    ArrayList arrayList2 = c1323Ms13.d;
                    C6622pd1 c6622pd1 = c1323Ms13.e;
                    int i12 = c1323Ms13.b;
                    if (z2 || cb02 == null) {
                        this.F.k++;
                        this.O = true;
                        this.J = null;
                        if (this.H.w) {
                            C6721q12 h = this.G.h();
                            this.H = h;
                            h.G();
                            this.I = false;
                            this.J = null;
                        }
                        this.H.d();
                        C6721q12 c6721q122 = this.H;
                        int i13 = c6721q122.t;
                        if (z) {
                            c6721q122.L(c0767Hj0, c0767Hj0, true, i);
                        } else if (obj2 != null) {
                            if (obj4 == null) {
                                obj4 = c0767Hj0;
                            }
                            c6721q122.L(obj4, obj2, false, i);
                        } else {
                            if (obj4 == null) {
                                obj4 = c0767Hj0;
                            }
                            c6721q122.L(obj4, c0767Hj0, false, i);
                        }
                        this.M = this.H.b(i13);
                        int i14 = (-2) - i13;
                        CB0 cb03 = new CB0(-1, i, i14, -1);
                        c6622pd1.i(i14, new C3394ck0(-1, this.j - i12, 0));
                        arrayList2.add(cb03);
                        c1323Ms1 = new C1323Ms1(new ArrayList(), z ? 0 : this.j);
                        y(z, c1323Ms1);
                        return;
                    }
                    arrayList2.add(cb02);
                    int i15 = cb02.c;
                    C3394ck0 c3394ck0 = (C3394ck0) c6622pd1.f(i15);
                    this.j = (c3394ck0 != null ? c3394ck0.b : -1) + i12;
                    C3394ck0 c3394ck02 = (C3394ck0) c6622pd1.f(i15);
                    int i16 = c3394ck02 != null ? c3394ck02.a : -1;
                    int i17 = c1323Ms13.c;
                    int i18 = i16 - i17;
                    char c = 7;
                    int i19 = 8;
                    if (i16 > i17) {
                        Object[] objArr = c6622pd1.c;
                        long[] jArr = c6622pd1.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i20 = 0;
                            while (true) {
                                long j = jArr[i20];
                                i3 = i18;
                                if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i21 = 8 - ((~(i20 - length)) >>> 31);
                                    for (int i22 = 0; i22 < i21; i22++) {
                                        if ((j & 255) < 128) {
                                            C3394ck0 c3394ck03 = (C3394ck0) objArr[(i20 << 3) + i22];
                                            int i23 = c3394ck03.a;
                                            if (i23 == i16) {
                                                c3394ck03.a = i17;
                                            } else if (i17 <= i23 && i23 < i16) {
                                                c3394ck03.a = i23 + 1;
                                            }
                                        }
                                        j >>= 8;
                                    }
                                    if (i21 != 8) {
                                        break;
                                    }
                                }
                                if (i20 == length) {
                                    break;
                                }
                                i20++;
                                i18 = i3;
                                c = 7;
                            }
                        } else {
                            i3 = i18;
                        }
                    } else {
                        i3 = i18;
                        if (i17 > i16) {
                            Object[] objArr2 = c6622pd1.c;
                            long[] jArr2 = c6622pd1.a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i24 = 0;
                                while (true) {
                                    long j2 = jArr2[i24];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i25 = 8 - ((~(i24 - length2)) >>> 31);
                                        int i26 = 0;
                                        while (i26 < i25) {
                                            if ((j2 & 255) < 128) {
                                                C3394ck0 c3394ck04 = (C3394ck0) objArr2[(i24 << 3) + i26];
                                                int i27 = c3394ck04.a;
                                                if (i27 == i16) {
                                                    c3394ck04.a = i17;
                                                } else if (i16 + 1 <= i27 && i27 < i17) {
                                                    c3394ck04.a = i27 - 1;
                                                }
                                                i5 = 8;
                                            } else {
                                                i5 = i19;
                                            }
                                            j2 >>= i5;
                                            i26++;
                                            i19 = i5;
                                        }
                                        i4 = i19;
                                        if (i25 != i4) {
                                            break;
                                        }
                                    } else {
                                        i4 = i19;
                                    }
                                    if (i24 == length2) {
                                        break;
                                    }
                                    i24++;
                                    i19 = i4;
                                }
                            }
                        }
                    }
                    PO po = this.L;
                    int i28 = po.f;
                    TO to = po.a;
                    po.f = (i15 - to.F.g) + i28;
                    this.F.k(i15);
                    if (i3 > 0) {
                        po.h(false);
                        C5971n12 c5971n123 = to.F;
                        if (c5971n123.c > 0) {
                            int i29 = c5971n123.i;
                            C0655Gh0 c0655Gh0 = po.d;
                            int i30 = c0655Gh0.b;
                            if ((i30 > 0 ? c0655Gh0.a[i30 - 1] : -2) != i29) {
                                if (!po.c && po.e) {
                                    po.h(false);
                                    C4511hC c4511hC = po.b;
                                    c4511hC.getClass();
                                    c4511hC.c.h(C0572Fm1.c);
                                    po.c = true;
                                }
                                if (i29 > 0) {
                                    C3245c9 a = c5971n123.a(i29);
                                    c0655Gh0.b(i29);
                                    po.h(false);
                                    C4511hC c4511hC2 = po.b;
                                    c4511hC2.getClass();
                                    C0468Em1 c0468Em1 = C0468Em1.c;
                                    C2906an1 c2906an1 = c4511hC2.c;
                                    c2906an1.i(c0468Em1);
                                    AbstractC6067nP2.b(c2906an1, 0, a);
                                    int i31 = c2906an1.i;
                                    int i32 = c0468Em1.a;
                                    int c2 = C2906an1.c(c2906an1, i32);
                                    int i33 = c0468Em1.b;
                                    if (i31 != c2 || c2906an1.j != C2906an1.c(c2906an1, i33)) {
                                        int i34 = 1;
                                        StringBuilder sb = new StringBuilder();
                                        int i35 = 0;
                                        int i36 = 0;
                                        while (i35 < i32) {
                                            if (((i34 << i35) & c2906an1.i) != 0) {
                                                if (i36 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(c0468Em1.b(i35));
                                                i36++;
                                            }
                                            i35++;
                                            i34 = 1;
                                        }
                                        String sb2 = sb.toString();
                                        StringBuilder sb3 = new StringBuilder();
                                        int i37 = 0;
                                        int i38 = 0;
                                        while (i37 < i33) {
                                            int i39 = i33;
                                            if (((1 << i37) & c2906an1.j) != 0) {
                                                if (i36 > 0) {
                                                    sb3.append(", ");
                                                }
                                                sb3.append(c0468Em1.c(i37));
                                                i38++;
                                            }
                                            i37++;
                                            i33 = i39;
                                        }
                                        String sb4 = sb3.toString();
                                        StringBuilder sb5 = new StringBuilder("Error while pushing ");
                                        sb5.append(c0468Em1);
                                        sb5.append(". Not all arguments were provided. Missing ");
                                        sb5.append(i36);
                                        sb5.append(" int arguments (");
                                        AbstractC6454oy.h(i38, sb2, ") and ", " object arguments (", sb5);
                                        AbstractC6454oy.i(sb5, sb4, ").");
                                        throw null;
                                    }
                                    po.c = true;
                                }
                            }
                        }
                        C4511hC c4511hC3 = po.b;
                        c4511hC3.getClass();
                        C0988Jm1 c0988Jm1 = C0988Jm1.c;
                        C2906an1 c2906an12 = c4511hC3.c;
                        c2906an12.i(c0988Jm1);
                        AbstractC6067nP2.a(c2906an12, 0, i3);
                        int i40 = c2906an12.i;
                        int i41 = c0988Jm1.a;
                        int c3 = C2906an1.c(c2906an12, i41);
                        int i42 = c0988Jm1.b;
                        if (i40 != c3 || c2906an12.j != C2906an1.c(c2906an12, i42)) {
                            StringBuilder sb6 = new StringBuilder();
                            int i43 = 0;
                            for (int i44 = 0; i44 < i41; i44++) {
                                if (((1 << i44) & c2906an12.i) != 0) {
                                    if (i43 > 0) {
                                        sb6.append(", ");
                                    }
                                    sb6.append(c0988Jm1.b(i44));
                                    i43++;
                                }
                            }
                            String sb7 = sb6.toString();
                            StringBuilder sb8 = new StringBuilder();
                            int i45 = 0;
                            int i46 = 0;
                            while (i45 < i42) {
                                int i47 = i42;
                                if (((1 << i45) & c2906an12.j) != 0) {
                                    if (i43 > 0) {
                                        sb8.append(", ");
                                    }
                                    sb8.append(c0988Jm1.c(i45));
                                    i46++;
                                }
                                i45++;
                                i42 = i47;
                            }
                            String sb9 = sb8.toString();
                            StringBuilder sb10 = new StringBuilder("Error while pushing ");
                            sb10.append(c0988Jm1);
                            sb10.append(". Not all arguments were provided. Missing ");
                            sb10.append(i43);
                            sb10.append(" int arguments (");
                            AbstractC6454oy.h(i46, sb7, ") and ", " object arguments (", sb10);
                            AbstractC6454oy.i(sb10, sb9, ").");
                            throw null;
                        }
                    }
                    a0(obj2, z);
                }
                c1323Ms1 = null;
                y(z, c1323Ms1);
                return;
            }
            rotateLeft = i6 ^ Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ i, 3);
        }
        this.P = rotateLeft;
        if (obj4 == null) {
        }
        if (i2 == 0) {
        }
        if (!this.O) {
        }
    }

    public final void X() {
        W(null, -127, 0, null);
    }

    public final void Y(int i, C1711Ql1 c1711Ql1) {
        W(c1711Ql1, i, 0, null);
    }

    public final void Z(int i, Object obj) {
        W(obj, i, 0, null);
    }

    public final void a() {
        j();
        this.h.N.clear();
        this.m.b = 0;
        this.s.b = 0;
        this.w.b = 0;
        this.u = null;
        C7612tb0 c7612tb0 = this.N;
        c7612tb0.d.d();
        c7612tb0.c.d();
        this.P = 0;
        this.z = 0;
        this.q = false;
        this.O = false;
        this.x = false;
        this.E = false;
        this.y = -1;
        C5971n12 c5971n12 = this.F;
        if (!c5971n12.f) {
            c5971n12.c();
        }
        if (this.H.w) {
            return;
        }
        z();
    }

    public final void a0(Object obj, boolean z) {
        if (z) {
            C5971n12 c5971n12 = this.F;
            if (c5971n12.k <= 0) {
                if (PZ2.l(c5971n12.g, c5971n12.b)) {
                    c5971n12.n();
                    return;
                } else {
                    BT2.f("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.F.e() != obj) {
            PO po = this.L;
            po.getClass();
            po.h(false);
            C4511hC c4511hC = po.b;
            c4511hC.getClass();
            C2235Vm1 c2235Vm1 = C2235Vm1.c;
            C2906an1 c2906an1 = c4511hC.c;
            c2906an1.i(c2235Vm1);
            AbstractC6067nP2.b(c2906an1, 0, obj);
            int i = c2906an1.i;
            int i2 = c2235Vm1.a;
            int c = C2906an1.c(c2906an1, i2);
            int i3 = c2235Vm1.b;
            if (i != c || c2906an1.j != C2906an1.c(c2906an1, i3)) {
                StringBuilder sb = new StringBuilder();
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    if (((1 << i5) & c2906an1.i) != 0) {
                        if (i4 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c2235Vm1.b(i5));
                        i4++;
                    }
                }
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    if (((1 << i7) & c2906an1.j) != 0) {
                        if (i4 > 0) {
                            sb3.append(", ");
                        }
                        sb3.append(c2235Vm1.c(i7));
                        i6++;
                    }
                }
                String sb4 = sb3.toString();
                StringBuilder sb5 = new StringBuilder("Error while pushing ");
                sb5.append(c2235Vm1);
                sb5.append(". Not all arguments were provided. Missing ");
                sb5.append(i4);
                sb5.append(" int arguments (");
                AbstractC6454oy.h(i6, sb2, ") and ", " object arguments (", sb5);
                AbstractC6454oy.i(sb5, sb4, ").");
                throw null;
            }
        }
        this.F.n();
    }

    public final void b0(int i) {
        int i2;
        int i3;
        if (this.i != null) {
            W(null, i, 0, null);
            return;
        }
        p0();
        this.P = this.l ^ Integer.rotateLeft(Integer.rotateLeft(this.P, 3) ^ i, 3);
        this.l++;
        C5971n12 c5971n12 = this.F;
        boolean z = this.O;
        C0767Hj0 c0767Hj0 = OO.a;
        if (z) {
            c5971n12.k++;
            this.H.L(c0767Hj0, c0767Hj0, false, i);
            y(false, null);
            return;
        }
        if (c5971n12.f() == i && ((i3 = c5971n12.g) >= c5971n12.h || !PZ2.k(i3, c5971n12.b))) {
            c5971n12.n();
            y(false, null);
            return;
        }
        if (c5971n12.k <= 0 && (i2 = c5971n12.g) != c5971n12.h) {
            int i4 = this.j;
            N();
            this.L.i(i4, c5971n12.l());
            ZE2.a(this.r, i2, c5971n12.g);
        }
        c5971n12.k++;
        this.O = true;
        this.J = null;
        if (this.H.w) {
            C6721q12 h = this.G.h();
            this.H = h;
            h.G();
            this.I = false;
            this.J = null;
        }
        C6721q12 c6721q12 = this.H;
        c6721q12.d();
        int i5 = c6721q12.t;
        c6721q12.L(c0767Hj0, c0767Hj0, false, i);
        this.M = c6721q12.b(i5);
        y(false, null);
    }

    public final void c(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        int i = 1;
        if (!this.O) {
            PO po = this.L;
            po.f();
            C4511hC c4511hC = po.b;
            c4511hC.getClass();
            C2339Wm1 c2339Wm1 = C2339Wm1.c;
            C2906an1 c2906an1 = c4511hC.c;
            c2906an1.i(c2339Wm1);
            AbstractC6067nP2.b(c2906an1, 0, obj);
            AbstractC1416Np2.h(2, interfaceC0959Jf0);
            AbstractC6067nP2.b(c2906an1, 1, interfaceC0959Jf0);
            int i2 = c2906an1.i;
            int i3 = c2339Wm1.a;
            int c = C2906an1.c(c2906an1, i3);
            int i4 = c2339Wm1.b;
            if (i2 == c && c2906an1.j == C2906an1.c(c2906an1, i4)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                if (((1 << i6) & c2906an1.i) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c2339Wm1.b(i6));
                    i5++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                if (((1 << i8) & c2906an1.j) != 0) {
                    if (i5 > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(c2339Wm1.c(i8));
                    i7++;
                }
            }
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder("Error while pushing ");
            sb5.append(c2339Wm1);
            sb5.append(". Not all arguments were provided. Missing ");
            sb5.append(i5);
            sb5.append(" int arguments (");
            AbstractC6454oy.h(i7, sb2, ") and ", " object arguments (", sb5);
            AbstractC6454oy.i(sb5, sb4, ").");
            throw null;
        }
        C7612tb0 c7612tb0 = this.N;
        c7612tb0.getClass();
        C2339Wm1 c2339Wm12 = C2339Wm1.c;
        C2906an1 c2906an12 = c7612tb0.c;
        c2906an12.i(c2339Wm12);
        AbstractC6067nP2.b(c2906an12, 0, obj);
        AbstractC1416Np2.h(2, interfaceC0959Jf0);
        AbstractC6067nP2.b(c2906an12, 1, interfaceC0959Jf0);
        int i9 = c2906an12.i;
        int i10 = c2339Wm12.a;
        int c2 = C2906an1.c(c2906an12, i10);
        int i11 = c2339Wm12.b;
        if (i9 == c2 && c2906an12.j == C2906an1.c(c2906an12, i11)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        int i12 = 0;
        int i13 = 0;
        while (i13 < i10) {
            if (((i << i13) & c2906an12.i) != 0) {
                if (i12 > 0) {
                    sb6.append(", ");
                }
                sb6.append(c2339Wm12.b(i13));
                i12++;
            }
            i13++;
            i = 1;
        }
        String sb7 = sb6.toString();
        StringBuilder sb8 = new StringBuilder();
        int i14 = 0;
        int i15 = 0;
        while (i14 < i11) {
            int i16 = i11;
            if (((1 << i14) & c2906an12.j) != 0) {
                if (i12 > 0) {
                    sb8.append(", ");
                }
                sb8.append(c2339Wm12.c(i14));
                i15++;
            }
            i14++;
            i11 = i16;
        }
        String sb9 = sb8.toString();
        StringBuilder sb10 = new StringBuilder("Error while pushing ");
        sb10.append(c2339Wm12);
        sb10.append(". Not all arguments were provided. Missing ");
        sb10.append(i12);
        sb10.append(" int arguments (");
        AbstractC6454oy.h(i15, sb7, ") and ", " object arguments (", sb10);
        AbstractC6454oy.i(sb10, sb9, ").");
        throw null;
    }

    public final void c0(int i) {
        W(null, i, 0, null);
    }

    public final boolean d(float f) {
        Object I = I();
        if ((I instanceof Float) && f == ((Number) I).floatValue()) {
            return false;
        }
        m0(Float.valueOf(f));
        return true;
    }

    public final TO d0(int i) {
        C5276kF1 c5276kF1;
        b0(i);
        boolean z = this.O;
        C6522pE1 c6522pE1 = this.D;
        YO yo = this.g;
        if (z) {
            C5276kF1 c5276kF12 = new C5276kF1(yo);
            c6522pE1.N.add(c5276kF12);
            m0(c5276kF12);
            c5276kF12.e = this.A;
            c5276kF12.a &= -17;
        } else {
            ArrayList arrayList = this.r;
            int f = ZE2.f(this.F.i, arrayList);
            C0207Bz0 c0207Bz0 = f >= 0 ? (C0207Bz0) arrayList.remove(f) : null;
            Object h = this.F.h();
            if (TX2.b(h, OO.a)) {
                c5276kF1 = new C5276kF1(yo);
                m0(c5276kF1);
            } else {
                c5276kF1 = (C5276kF1) h;
            }
            if (c0207Bz0 == null) {
                int i2 = c5276kF1.a;
                boolean z2 = (i2 & 64) != 0;
                if (z2) {
                    c5276kF1.a = i2 & (-65);
                }
                if (!z2) {
                    c5276kF1.a &= -9;
                    c6522pE1.N.add(c5276kF1);
                    c5276kF1.e = this.A;
                    c5276kF1.a &= -17;
                }
            }
            c5276kF1.a |= 8;
            c6522pE1.N.add(c5276kF1);
            c5276kF1.e = this.A;
            c5276kF1.a &= -17;
        }
        return this;
    }

    public final boolean e(int i) {
        Object I = I();
        if ((I instanceof Integer) && i == ((Number) I).intValue()) {
            return false;
        }
        m0(Integer.valueOf(i));
        return true;
    }

    public final void e0(Object obj) {
        if (!this.O && this.F.f() == 207 && !TX2.b(this.F.e(), obj) && this.y < 0) {
            this.y = this.F.g;
            this.x = true;
        }
        W(null, 207, 0, obj);
    }

    public final boolean f(long j) {
        Object I = I();
        if ((I instanceof Long) && j == ((Number) I).longValue()) {
            return false;
        }
        m0(Long.valueOf(j));
        return true;
    }

    public final void f0() {
        W(null, 125, 2, null);
        this.q = true;
    }

    public final boolean g(Object obj) {
        if (TX2.b(I(), obj)) {
            return false;
        }
        m0(obj);
        return true;
    }

    public final void g0() {
        this.l = 0;
        C6221o12 c6221o12 = this.c;
        this.F = c6221o12.f();
        W(null, 100, 0, null);
        VO vo = this.b;
        vo.n();
        this.t = vo.f();
        this.w.b(this.v ? 1 : 0);
        this.v = g(this.t);
        this.J = null;
        if (!this.p) {
            this.p = vo.d();
        }
        if (!this.B) {
            this.B = vo.e();
        }
        Set set = (Set) AbstractC8716y03.b(this.t, AbstractC0927Ix0.a);
        if (set != null) {
            set.add(c6221o12);
            vo.k(set);
        }
        W(null, vo.g(), 0, null);
    }

    public final boolean h(boolean z) {
        Object I = I();
        if ((I instanceof Boolean) && z == ((Boolean) I).booleanValue()) {
            return false;
        }
        m0(Boolean.valueOf(z));
        return true;
    }

    public final boolean h0(C5276kF1 c5276kF1, Object obj) {
        C3245c9 c3245c9 = c5276kF1.c;
        if (c3245c9 == null) {
            return false;
        }
        int d = this.F.a.d(c3245c9);
        if (!this.E || d < this.F.g) {
            return false;
        }
        ArrayList arrayList = this.r;
        int f = ZE2.f(d, arrayList);
        if (f < 0) {
            int i = -(f + 1);
            if (!(obj instanceof C2840aX)) {
                obj = null;
            }
            arrayList.add(i, new C0207Bz0(c5276kF1, d, obj));
        } else {
            C0207Bz0 c0207Bz0 = (C0207Bz0) arrayList.get(f);
            if (obj instanceof C2840aX) {
                Object obj2 = c0207Bz0.c;
                if (obj2 == null) {
                    c0207Bz0.c = obj;
                } else if (obj2 instanceof C1056Kd1) {
                    ((C1056Kd1) obj2).a(obj);
                } else {
                    int i2 = XN1.a;
                    C1056Kd1 c1056Kd1 = new C1056Kd1(2);
                    c1056Kd1.b[c1056Kd1.d(obj2)] = obj2;
                    c1056Kd1.b[c1056Kd1.d(obj)] = obj;
                    c0207Bz0.c = c1056Kd1;
                }
            } else {
                c0207Bz0.c = null;
            }
        }
        return true;
    }

    public final boolean i(Object obj) {
        if (I() == obj) {
            return false;
        }
        m0(obj);
        return true;
    }

    public final void i0(int i, int i2) {
        if (n0(i) != i2) {
            if (i < 0) {
                C6122nd1 c6122nd1 = this.o;
                if (c6122nd1 == null) {
                    c6122nd1 = new C6122nd1();
                    this.o = c6122nd1;
                }
                c6122nd1.g(i, i2);
                return;
            }
            int[] iArr = this.n;
            if (iArr == null) {
                int i3 = this.F.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.n = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void j() {
        this.i = null;
        this.j = 0;
        this.k = 0;
        this.P = 0;
        this.q = false;
        PO po = this.L;
        po.c = false;
        po.d.b = 0;
        po.f = 0;
        this.D.N.clear();
        this.n = null;
        this.o = null;
    }

    public final void j0(int i, int i2) {
        int n0 = n0(i);
        if (n0 != i2) {
            int i3 = i2 - n0;
            C6522pE1 c6522pE1 = this.h;
            int size = c6522pE1.N.size() - 1;
            while (i != -1) {
                int n02 = n0(i) + i3;
                i0(i, n02);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        C1323Ms1 c1323Ms1 = (C1323Ms1) c6522pE1.N.get(i4);
                        if (c1323Ms1 != null && c1323Ms1.a(i, n02)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                if (i < 0) {
                    i = this.F.i;
                } else if (PZ2.l(i, this.F.b)) {
                    return;
                } else {
                    i = PZ2.o(i, this.F.b);
                }
            }
        }
    }

    public final int k(int i, int i2, int i3, int i4) {
        int i5;
        Object b;
        if (i == i3) {
            return i4;
        }
        C5971n12 c5971n12 = this.F;
        boolean k = PZ2.k(i, c5971n12.b);
        int[] iArr = c5971n12.b;
        if (k) {
            Object j = c5971n12.j(i, iArr);
            i5 = j != null ? j instanceof Enum ? ((Enum) j).ordinal() : j.hashCode() : 0;
        } else {
            int i6 = iArr[i * 5];
            if (i6 == 207 && (b = c5971n12.b(i, iArr)) != null && !b.equals(OO.a)) {
                i6 = b.hashCode();
            }
            i5 = i6;
        }
        if (i5 == 126665345) {
            return i5;
        }
        int o = PZ2.o(i, this.F.b);
        if (o != i3) {
            i4 = k(o, J(o), i3, i4);
        }
        if (PZ2.k(i, this.F.b)) {
            i2 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i4, 3) ^ i5, 3) ^ i2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ft1, at1] */
    public final C3181bt1 k0(InterfaceC3431ct1 interfaceC3431ct1, C3181bt1 c3181bt1) {
        C3181bt1 c3181bt12 = (C3181bt1) interfaceC3431ct1;
        c3181bt12.getClass();
        ?? c4183ft1 = new C4183ft1(c3181bt12);
        c4183ft1.T = c3181bt12;
        c4183ft1.putAll(c3181bt1);
        C3181bt1 build = c4183ft1.build();
        Y(204, ZE2.d);
        I();
        m0(build);
        I();
        m0(c3181bt1);
        r(false);
        return build;
    }

    public final Object l(PD1 pd1) {
        return AbstractC8716y03.b(n(), pd1);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [JI1, java.lang.Object] */
    public final void l0(Object obj) {
        int i;
        C5971n12 c5971n12;
        int i2;
        C6721q12 c6721q12;
        if (obj instanceof II1) {
            C3245c9 c3245c9 = null;
            if (this.O) {
                C4511hC c4511hC = this.L.b;
                c4511hC.getClass();
                C1196Lm1 c1196Lm1 = C1196Lm1.c;
                C2906an1 c2906an1 = c4511hC.c;
                c2906an1.i(c1196Lm1);
                AbstractC6067nP2.b(c2906an1, 0, (II1) obj);
                int i3 = c2906an1.i;
                int i4 = c1196Lm1.a;
                int c = C2906an1.c(c2906an1, i4);
                int i5 = c1196Lm1.b;
                if (i3 != c || c2906an1.j != C2906an1.c(c2906an1, i5)) {
                    StringBuilder sb = new StringBuilder();
                    int i6 = 0;
                    for (int i7 = 0; i7 < i4; i7++) {
                        if (((1 << i7) & c2906an1.i) != 0) {
                            if (i6 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c1196Lm1.b(i7));
                            i6++;
                        }
                    }
                    String sb2 = sb.toString();
                    StringBuilder sb3 = new StringBuilder();
                    int i8 = 0;
                    for (int i9 = 0; i9 < i5; i9++) {
                        if (((1 << i9) & c2906an1.j) != 0) {
                            if (i6 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(c1196Lm1.c(i9));
                            i8++;
                        }
                    }
                    String sb4 = sb3.toString();
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(c1196Lm1);
                    sb5.append(". Not all arguments were provided. Missing ");
                    sb5.append(i6);
                    sb5.append(" int arguments (");
                    AbstractC6454oy.h(i8, sb2, ") and ", " object arguments (", sb5);
                    AbstractC6454oy.i(sb5, sb4, ").");
                    throw null;
                }
            }
            this.d.add(obj);
            II1 ii1 = (II1) obj;
            if (this.O) {
                C6721q12 c6721q122 = this.H;
                int i10 = c6721q122.t;
                if (i10 > c6721q122.v + 1) {
                    int i11 = i10 - 1;
                    int z = c6721q122.z(i11, c6721q122.b);
                    while (true) {
                        i2 = i11;
                        i11 = z;
                        c6721q12 = this.H;
                        if (i11 == c6721q12.v || i11 < 0) {
                            break;
                        } else {
                            z = c6721q12.z(i11, c6721q12.b);
                        }
                    }
                    c3245c9 = c6721q12.b(i2);
                }
            } else {
                C5971n12 c5971n122 = this.F;
                int i12 = c5971n122.g;
                if (i12 > c5971n122.i + 1) {
                    int i13 = i12 - 1;
                    int o = PZ2.o(i13, c5971n122.b);
                    while (true) {
                        i = i13;
                        i13 = o;
                        c5971n12 = this.F;
                        if (i13 == c5971n12.i || i13 < 0) {
                            break;
                        } else {
                            o = PZ2.o(i13, c5971n12.b);
                        }
                    }
                    c3245c9 = c5971n12.a(i);
                }
            }
            ?? obj2 = new Object();
            obj2.a = ii1;
            obj2.b = c3245c9;
            obj = obj2;
        }
        m0(obj);
    }

    public final void m(InterfaceC0439Ef0 interfaceC0439Ef0) {
        if (!this.q) {
            ZE2.c("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.q = false;
        if (!this.O) {
            ZE2.c("createNode() can only be called when inserting");
            throw null;
        }
        C0655Gh0 c0655Gh0 = this.m;
        int i = c0655Gh0.a[c0655Gh0.b - 1];
        C6721q12 c6721q12 = this.H;
        C3245c9 b = c6721q12.b(c6721q12.v);
        this.k++;
        C7612tb0 c7612tb0 = this.N;
        C0676Gm1 c0676Gm1 = C0676Gm1.d;
        C2906an1 c2906an1 = c7612tb0.c;
        c2906an1.i(c0676Gm1);
        AbstractC6067nP2.b(c2906an1, 0, interfaceC0439Ef0);
        AbstractC6067nP2.a(c2906an1, 0, i);
        AbstractC6067nP2.b(c2906an1, 1, b);
        if (!(c2906an1.i == C2906an1.c(c2906an1, 1) && c2906an1.j == C2906an1.c(c2906an1, 2))) {
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 1; i2 < i4; i4 = 1) {
                if ((c2906an1.i & (i4 << i2)) != 0) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0676Gm1.b(i2));
                    i3++;
                }
                i2++;
            }
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 2; i5 < i7; i7 = 2) {
                if (((1 << i5) & c2906an1.j) != 0) {
                    if (i3 > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(c0676Gm1.c(i5));
                    i6++;
                }
                i5++;
            }
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder("Error while pushing ");
            sb5.append(c0676Gm1);
            sb5.append(". Not all arguments were provided. Missing ");
            sb5.append(i3);
            sb5.append(" int arguments (");
            AbstractC6454oy.h(i6, sb2, ") and ", " object arguments (", sb5);
            AbstractC6454oy.i(sb5, sb4, ").");
            throw null;
        }
        C0676Gm1 c0676Gm12 = C0676Gm1.e;
        C2906an1 c2906an12 = c7612tb0.d;
        c2906an12.i(c0676Gm12);
        AbstractC6067nP2.a(c2906an12, 0, i);
        AbstractC6067nP2.b(c2906an12, 0, b);
        if (c2906an12.i == C2906an1.c(c2906an12, 1) && c2906an12.j == C2906an1.c(c2906an12, 1)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 1; i8 < i10; i10 = 1) {
            if ((c2906an12.i & (i10 << i8)) != 0) {
                if (i9 > 0) {
                    sb6.append(", ");
                }
                sb6.append(c0676Gm12.b(i8));
                i9++;
            }
            i8++;
        }
        String sb7 = sb6.toString();
        StringBuilder sb8 = new StringBuilder();
        int i11 = 0;
        for (int i12 = 0; i12 < 1; i12++) {
            if (((1 << i12) & c2906an12.j) != 0) {
                if (i9 > 0) {
                    sb8.append(", ");
                }
                sb8.append(c0676Gm12.c(i12));
                i11++;
            }
        }
        String sb9 = sb8.toString();
        StringBuilder sb10 = new StringBuilder("Error while pushing ");
        sb10.append(c0676Gm12);
        sb10.append(". Not all arguments were provided. Missing ");
        sb10.append(i9);
        sb10.append(" int arguments (");
        AbstractC6454oy.h(i11, sb7, ") and ", " object arguments (", sb10);
        AbstractC6454oy.i(sb10, sb9, ").");
        throw null;
    }

    public final void m0(Object obj) {
        if (this.O) {
            this.H.N(obj);
            return;
        }
        C5971n12 c5971n12 = this.F;
        boolean z = c5971n12.n;
        PO po = this.L;
        int i = 0;
        if (!z) {
            C3245c9 a = c5971n12.a(c5971n12.i);
            C4511hC c4511hC = po.b;
            c4511hC.getClass();
            C7907um1 c7907um1 = C7907um1.c;
            C2906an1 c2906an1 = c4511hC.c;
            c2906an1.i(c7907um1);
            AbstractC6067nP2.b(c2906an1, 0, a);
            AbstractC6067nP2.b(c2906an1, 1, obj);
            int i2 = c2906an1.i;
            int i3 = c7907um1.a;
            int c = C2906an1.c(c2906an1, i3);
            int i4 = c7907um1.b;
            if (i2 == c && c2906an1.j == C2906an1.c(c2906an1, i4)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                if (((1 << i6) & c2906an1.i) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c7907um1.b(i6));
                    i5++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                if (((1 << i8) & c2906an1.j) != 0) {
                    if (i5 > 0) {
                        sb3.append(", ");
                    }
                    sb3.append(c7907um1.c(i8));
                    i7++;
                }
            }
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder("Error while pushing ");
            sb5.append(c7907um1);
            sb5.append(". Not all arguments were provided. Missing ");
            sb5.append(i5);
            sb5.append(" int arguments (");
            AbstractC6454oy.h(i7, sb2, ") and ", " object arguments (", sb5);
            AbstractC6454oy.i(sb5, sb4, ").");
            throw null;
        }
        int p = (c5971n12.l - PZ2.p(c5971n12.i, c5971n12.b)) - 1;
        if (po.a.F.i - po.f >= 0) {
            po.h(true);
            C4511hC c4511hC2 = po.b;
            C0676Gm1 c0676Gm1 = C0676Gm1.g;
            C2906an1 c2906an12 = c4511hC2.c;
            c2906an12.i(c0676Gm1);
            AbstractC6067nP2.b(c2906an12, 0, obj);
            AbstractC6067nP2.a(c2906an12, 0, p);
            if (c2906an12.i == C2906an1.c(c2906an12, 1) && c2906an12.j == C2906an1.c(c2906an12, 1)) {
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            int i9 = 0;
            for (int i10 = 0; i10 < 1; i10++) {
                if (((1 << i10) & c2906an12.i) != 0) {
                    if (i9 > 0) {
                        sb6.append(", ");
                    }
                    sb6.append(c0676Gm1.b(i10));
                    i9++;
                }
            }
            String sb7 = sb6.toString();
            StringBuilder sb8 = new StringBuilder();
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 1; i12 < i13; i13 = 1) {
                if ((c2906an12.j & (i13 << i12)) != 0) {
                    if (i9 > 0) {
                        sb8.append(", ");
                    }
                    sb8.append(c0676Gm1.c(i12));
                    i11++;
                }
                i12++;
            }
            String sb9 = sb8.toString();
            StringBuilder sb10 = new StringBuilder("Error while pushing ");
            sb10.append(c0676Gm1);
            sb10.append(". Not all arguments were provided. Missing ");
            sb10.append(i9);
            sb10.append(" int arguments (");
            AbstractC6454oy.h(i11, sb7, ") and ", " object arguments (", sb10);
            AbstractC6454oy.i(sb10, sb9, ").");
            throw null;
        }
        C5971n12 c5971n122 = this.F;
        C3245c9 a2 = c5971n122.a(c5971n122.i);
        C4511hC c4511hC3 = po.b;
        C0676Gm1 c0676Gm12 = C0676Gm1.f;
        C2906an1 c2906an13 = c4511hC3.c;
        c2906an13.i(c0676Gm12);
        AbstractC6067nP2.b(c2906an13, 0, obj);
        AbstractC6067nP2.b(c2906an13, 1, a2);
        AbstractC6067nP2.a(c2906an13, 0, p);
        if (c2906an13.i == C2906an1.c(c2906an13, 1) && c2906an13.j == C2906an1.c(c2906an13, 2)) {
            return;
        }
        StringBuilder sb11 = new StringBuilder();
        for (int i14 = 0; i14 < 1; i14++) {
            if (((1 << i14) & c2906an13.i) != 0) {
                if (i > 0) {
                    sb11.append(", ");
                }
                sb11.append(c0676Gm12.b(i14));
                i++;
            }
        }
        String sb12 = sb11.toString();
        StringBuilder sb13 = new StringBuilder();
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 2; i16 < i17; i17 = 2) {
            if (((1 << i16) & c2906an13.j) != 0) {
                if (i > 0) {
                    sb13.append(", ");
                }
                sb13.append(c0676Gm12.c(i16));
                i15++;
            }
            i16++;
        }
        String sb14 = sb13.toString();
        StringBuilder sb15 = new StringBuilder("Error while pushing ");
        sb15.append(c0676Gm12);
        sb15.append(". Not all arguments were provided. Missing ");
        sb15.append(i);
        sb15.append(" int arguments (");
        AbstractC6454oy.h(i15, sb12, ") and ", " object arguments (", sb15);
        AbstractC6454oy.i(sb15, sb14, ").");
        throw null;
    }

    public final InterfaceC3431ct1 n() {
        InterfaceC3431ct1 interfaceC3431ct1;
        InterfaceC3431ct1 interfaceC3431ct12;
        Object obj;
        Object obj2;
        InterfaceC3431ct1 interfaceC3431ct13 = this.J;
        if (interfaceC3431ct13 != null) {
            return interfaceC3431ct13;
        }
        int i = this.F.i;
        boolean z = this.O;
        C1711Ql1 c1711Ql1 = ZE2.c;
        if (z && this.I) {
            int i2 = this.H.v;
            while (i2 > 0) {
                C6721q12 c6721q12 = this.H;
                if (c6721q12.b[c6721q12.p(i2) * 5] == 202) {
                    C6721q12 c6721q122 = this.H;
                    int p = c6721q122.p(i2);
                    if (PZ2.k(p, c6721q122.b)) {
                        Object[] objArr = c6721q122.c;
                        int[] iArr = c6721q122.b;
                        int i3 = p * 5;
                        obj = objArr[PZ2.t(iArr[i3 + 1] >> 30) + iArr[i3 + 4]];
                    } else {
                        obj = null;
                    }
                    if (TX2.b(obj, c1711Ql1)) {
                        C6721q12 c6721q123 = this.H;
                        int p2 = c6721q123.p(i2);
                        if (PZ2.j(p2, c6721q123.b)) {
                            Object[] objArr2 = c6721q123.c;
                            int[] iArr2 = c6721q123.b;
                            obj2 = objArr2[PZ2.t(iArr2[(p2 * 5) + 1] >> 29) + c6721q123.f(p2, iArr2)];
                        } else {
                            obj2 = OO.a;
                        }
                        InterfaceC3431ct1 interfaceC3431ct14 = (InterfaceC3431ct1) obj2;
                        this.J = interfaceC3431ct14;
                        return interfaceC3431ct14;
                    }
                }
                C6721q12 c6721q124 = this.H;
                i2 = c6721q124.z(i2, c6721q124.b);
            }
        }
        if (this.F.c > 0) {
            while (i > 0) {
                C5971n12 c5971n12 = this.F;
                int[] iArr3 = c5971n12.b;
                if (iArr3[i * 5] == 202 && TX2.b(c5971n12.j(i, iArr3), c1711Ql1)) {
                    C0123Be0 c0123Be0 = this.u;
                    if (c0123Be0 == null || (interfaceC3431ct12 = (InterfaceC3431ct1) ((SparseArray) c0123Be0.O).get(i)) == null) {
                        C5971n12 c5971n122 = this.F;
                        interfaceC3431ct1 = (InterfaceC3431ct1) c5971n122.b(i, c5971n122.b);
                    } else {
                        interfaceC3431ct1 = interfaceC3431ct12;
                    }
                    this.J = interfaceC3431ct1;
                    return interfaceC3431ct1;
                }
                i = PZ2.o(i, this.F.b);
            }
        }
        InterfaceC3431ct1 interfaceC3431ct15 = this.t;
        this.J = interfaceC3431ct15;
        return interfaceC3431ct15;
    }

    public final int n0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.n;
            return (iArr == null || (i2 = iArr[i]) < 0) ? PZ2.n(i, this.F.b) : i2;
        }
        C6122nd1 c6122nd1 = this.o;
        if (c6122nd1 == null || c6122nd1.c(i) < 0) {
            return 0;
        }
        return c6122nd1.d(i);
    }

    public final void o(boolean z) {
        if (!(this.k == 0)) {
            ZE2.c("No nodes can be emitted before calling dactivateToEndGroup");
            throw null;
        }
        if (this.O) {
            return;
        }
        if (!z) {
            U();
            return;
        }
        C5971n12 c5971n12 = this.F;
        int i = c5971n12.g;
        int i2 = c5971n12.h;
        PO po = this.L;
        po.getClass();
        po.h(false);
        C4511hC c4511hC = po.b;
        c4511hC.getClass();
        c4511hC.c.h(C8907ym1.c);
        ZE2.a(this.r, i, i2);
        this.F.m();
    }

    public final void o0() {
        if (!this.q) {
            ZE2.c("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.q = false;
        if (!(!this.O)) {
            ZE2.c("useNode() called while inserting");
            throw null;
        }
        C5971n12 c5971n12 = this.F;
        Object i = c5971n12.i(c5971n12.i);
        PO po = this.L;
        po.g();
        po.h.N.add(i);
        if (this.x && (i instanceof BO)) {
            po.f();
            C4511hC c4511hC = po.b;
            c4511hC.getClass();
            if (i instanceof BO) {
                c4511hC.c.h(C2547Ym1.c);
            }
        }
    }

    public final void p(C2258Vs0 c2258Vs0, C5802mM c5802mM) {
        int i;
        if (!(!this.E)) {
            ZE2.c("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.A = AbstractC2731a52.k().d();
            this.u = null;
            C0640Gd1 c0640Gd1 = (C0640Gd1) c2258Vs0.O;
            Object[] objArr = c0640Gd1.b;
            Object[] objArr2 = c0640Gd1.c;
            long[] jArr = c0640Gd1.a;
            int length = jArr.length - 2;
            ArrayList arrayList = this.r;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j & 255) < 128) {
                                int i6 = (i2 << 3) + i5;
                                Object obj = objArr[i6];
                                Object obj2 = objArr2[i6];
                                C3245c9 c3245c9 = ((C5276kF1) obj).c;
                                if (c3245c9 != null) {
                                    int i7 = c3245c9.a;
                                    C5276kF1 c5276kF1 = (C5276kF1) obj;
                                    if (obj2 == C1779Rc1.Y) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new C0207Bz0(c5276kF1, i7, obj2));
                                }
                                i = 8;
                            } else {
                                i = i3;
                            }
                            j >>= i;
                            i5++;
                            i3 = i;
                        }
                        if (i4 != i3) {
                            break;
                        }
                    }
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            XK.v(arrayList, ZE2.f);
            this.j = 0;
            this.E = true;
            try {
                g0();
                Object I = I();
                if (I != c5802mM && c5802mM != null) {
                    m0(c5802mM);
                }
                SO so = this.C;
                C2199Vd1 d = AbstractC6217o03.d();
                try {
                    d.c(so);
                    C1711Ql1 c1711Ql1 = ZE2.a;
                    if (c5802mM != null) {
                        Y(200, c1711Ql1);
                        AbstractC1416Np2.h(2, c5802mM);
                        c5802mM.j(this, 1);
                        r(false);
                    } else if (!this.v || I == null || I.equals(OO.a)) {
                        T();
                    } else {
                        Y(200, c1711Ql1);
                        AbstractC1416Np2.h(2, I);
                        InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) I;
                        AbstractC1416Np2.h(2, interfaceC0959Jf0);
                        interfaceC0959Jf0.j(this, 1);
                        r(false);
                    }
                    d.o(d.P - 1);
                    x();
                    this.E = false;
                    arrayList.clear();
                    ZE2.j(this.H.w);
                    z();
                    Trace.endSection();
                } finally {
                    d.o(d.P - 1);
                }
            } catch (Throwable th) {
                this.E = false;
                arrayList.clear();
                a();
                ZE2.j(this.H.w);
                z();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void p0() {
        if (!this.q) {
            return;
        }
        ZE2.c("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final void q(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        q(PZ2.o(i, this.F.b), i2);
        if (PZ2.l(i, this.F.b)) {
            Object i3 = this.F.i(i);
            PO po = this.L;
            po.g();
            po.h.N.add(i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x093d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(boolean z) {
        int hashCode;
        C0655Gh0 c0655Gh0;
        ArrayList arrayList;
        PO po;
        int i;
        C5971n12 c5971n12;
        boolean z2;
        TO to;
        boolean z3;
        int i2;
        C2131Um1 c2131Um1;
        int i3;
        int i4;
        int c;
        int i5;
        int i6;
        int i7;
        C1323Ms1 c1323Ms1;
        String str;
        int i8;
        int i9;
        C7612tb0 c7612tb0;
        C0884Im1 c0884Im1;
        int i10;
        int i11;
        int c2;
        int i12;
        int i13;
        int i14;
        C0780Hm1 c0780Hm1;
        int i15;
        int i16;
        int c3;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        C0655Gh0 c0655Gh02;
        CB0 cb0;
        LinkedHashSet linkedHashSet;
        C1323Ms1 c1323Ms12;
        ArrayList arrayList2;
        PO po2;
        List list;
        ArrayList arrayList3;
        int i23;
        Object[] objArr;
        long[] jArr;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        Object obj;
        Object obj2;
        int hashCode2;
        TO to2 = this;
        C0655Gh0 c0655Gh03 = to2.m;
        int i24 = c0655Gh03.a[c0655Gh03.b - 2] - 1;
        boolean z4 = to2.O;
        C0767Hj0 c0767Hj0 = OO.a;
        if (z4) {
            C6721q12 c6721q12 = to2.H;
            int i25 = c6721q12.v;
            int i26 = c6721q12.b[c6721q12.p(i25) * 5];
            C6721q12 c6721q122 = to2.H;
            int p = c6721q122.p(i25);
            if (PZ2.k(p, c6721q122.b)) {
                Object[] objArr5 = c6721q122.c;
                int[] iArr = c6721q122.b;
                int i27 = p * 5;
                obj = objArr5[PZ2.t(iArr[i27 + 1] >> 30) + iArr[i27 + 4]];
            } else {
                obj = null;
            }
            C6721q12 c6721q123 = to2.H;
            int p2 = c6721q123.p(i25);
            if (PZ2.j(p2, c6721q123.b)) {
                Object[] objArr6 = c6721q123.c;
                int[] iArr2 = c6721q123.b;
                obj2 = objArr6[PZ2.t(iArr2[(p2 * 5) + 1] >> 29) + c6721q123.f(p2, iArr2)];
            } else {
                obj2 = c0767Hj0;
            }
            if (obj != null) {
                hashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(to2.P, 3);
            } else if (obj2 == null || i26 != 207 || obj2.equals(c0767Hj0)) {
                hashCode2 = Integer.rotateRight(i24 ^ to2.P, 3) ^ Integer.hashCode(i26);
            } else {
                to2.P = Integer.rotateRight(Integer.rotateRight(i24 ^ to2.P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            to2.P = Integer.rotateRight(hashCode2, 3);
        } else {
            C5971n12 c5971n122 = to2.F;
            int i28 = c5971n122.i;
            int[] iArr3 = c5971n122.b;
            int i29 = iArr3[i28 * 5];
            Object j = c5971n122.j(i28, iArr3);
            C5971n12 c5971n123 = to2.F;
            Object b = c5971n123.b(i28, c5971n123.b);
            if (j != null) {
                hashCode = Integer.hashCode(j instanceof Enum ? ((Enum) j).ordinal() : j.hashCode()) ^ Integer.rotateRight(to2.P, 3);
            } else if (b == null || i29 != 207 || b.equals(c0767Hj0)) {
                hashCode = Integer.rotateRight(i24 ^ to2.P, 3) ^ Integer.hashCode(i29);
            } else {
                to2.P = Integer.rotateRight(Integer.rotateRight(i24 ^ to2.P, 3) ^ Integer.hashCode(b.hashCode()), 3);
            }
            to2.P = Integer.rotateRight(hashCode, 3);
        }
        int i30 = to2.k;
        C1323Ms1 c1323Ms13 = to2.i;
        ArrayList arrayList4 = to2.r;
        PO po3 = to2.L;
        if (c1323Ms13 != null) {
            List list2 = c1323Ms13.a;
            if (list2.size() > 0) {
                ArrayList arrayList5 = c1323Ms13.d;
                HashSet hashSet = new HashSet(arrayList5.size());
                int size = arrayList5.size();
                for (int i31 = 0; i31 < size; i31++) {
                    hashSet.add(arrayList5.get(i31));
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList5.size();
                int size3 = list2.size();
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (i34 < size3) {
                    CB0 cb02 = (CB0) list2.get(i34);
                    boolean contains = hashSet.contains(cb02);
                    HashSet hashSet2 = hashSet;
                    C6622pd1 c6622pd1 = c1323Ms13.e;
                    int i35 = size3;
                    int i36 = c1323Ms13.b;
                    if (contains) {
                        c0655Gh02 = c0655Gh03;
                        if (!linkedHashSet2.contains(cb02)) {
                            if (i33 < size2) {
                                CB0 cb03 = (CB0) arrayList5.get(i33);
                                if (cb03 != cb02) {
                                    C3394ck0 c3394ck0 = (C3394ck0) c6622pd1.f(cb03.c);
                                    int i37 = c3394ck0 != null ? c3394ck0.b : -1;
                                    linkedHashSet2.add(cb03);
                                    if (i37 != i32) {
                                        linkedHashSet = linkedHashSet2;
                                        C3394ck0 c3394ck02 = (C3394ck0) c6622pd1.f(cb03.c);
                                        int i38 = c3394ck02 != null ? c3394ck02.c : cb03.d;
                                        c1323Ms12 = c1323Ms13;
                                        int i39 = i37 + i36;
                                        int i40 = i36 + i32;
                                        if (i38 > 0) {
                                            arrayList3 = arrayList5;
                                            int i41 = po3.l;
                                            if (i41 > 0) {
                                                i23 = size2;
                                                arrayList2 = arrayList4;
                                                if (po3.j == i39 - i41 && po3.k == i40 - i41) {
                                                    po3.l = i41 + i38;
                                                }
                                            } else {
                                                arrayList2 = arrayList4;
                                                i23 = size2;
                                            }
                                            po3.g();
                                            po3.j = i39;
                                            po3.k = i40;
                                            po3.l = i38;
                                        } else {
                                            arrayList2 = arrayList4;
                                            arrayList3 = arrayList5;
                                            i23 = size2;
                                            po3.getClass();
                                        }
                                        char c4 = 7;
                                        if (i37 > i32) {
                                            Object[] objArr7 = c6622pd1.c;
                                            long[] jArr5 = c6622pd1.a;
                                            int length = jArr5.length - 2;
                                            if (length >= 0) {
                                                po2 = po3;
                                                list = list2;
                                                int i42 = 0;
                                                while (true) {
                                                    long j2 = jArr5[i42];
                                                    cb0 = cb03;
                                                    if ((((~j2) << c4) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i43 = 8 - ((~(i42 - length)) >>> 31);
                                                        int i44 = 0;
                                                        while (i44 < i43) {
                                                            if ((j2 & 255) < 128) {
                                                                C3394ck0 c3394ck03 = (C3394ck0) objArr7[(i42 << 3) + i44];
                                                                objArr4 = objArr7;
                                                                int i45 = c3394ck03.b;
                                                                jArr4 = jArr5;
                                                                if (i37 <= i45 && i45 < i37 + i38) {
                                                                    c3394ck03.b = (i45 - i37) + i32;
                                                                } else if (i32 <= i45 && i45 < i37) {
                                                                    c3394ck03.b = i45 + i38;
                                                                }
                                                            } else {
                                                                objArr4 = objArr7;
                                                                jArr4 = jArr5;
                                                            }
                                                            j2 >>= 8;
                                                            i44++;
                                                            objArr7 = objArr4;
                                                            jArr5 = jArr4;
                                                        }
                                                        objArr3 = objArr7;
                                                        jArr3 = jArr5;
                                                        if (i43 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr7;
                                                        jArr3 = jArr5;
                                                    }
                                                    if (i42 == length) {
                                                        break;
                                                    }
                                                    i42++;
                                                    cb03 = cb0;
                                                    objArr7 = objArr3;
                                                    jArr5 = jArr3;
                                                    c4 = 7;
                                                }
                                            } else {
                                                cb0 = cb03;
                                                po2 = po3;
                                                list = list2;
                                            }
                                        } else {
                                            cb0 = cb03;
                                            po2 = po3;
                                            list = list2;
                                            if (i32 > i37) {
                                                Object[] objArr8 = c6622pd1.c;
                                                long[] jArr6 = c6622pd1.a;
                                                int length2 = jArr6.length - 2;
                                                if (length2 >= 0) {
                                                    int i46 = 0;
                                                    while (true) {
                                                        long j3 = jArr6[i46];
                                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i47 = 8 - ((~(i46 - length2)) >>> 31);
                                                            int i48 = 0;
                                                            while (i48 < i47) {
                                                                if ((j3 & 255) < 128) {
                                                                    C3394ck0 c3394ck04 = (C3394ck0) objArr8[(i46 << 3) + i48];
                                                                    objArr2 = objArr8;
                                                                    int i49 = c3394ck04.b;
                                                                    jArr2 = jArr6;
                                                                    if (i37 <= i49 && i49 < i37 + i38) {
                                                                        c3394ck04.b = (i49 - i37) + i32;
                                                                    } else if (i37 + 1 <= i49 && i49 < i32) {
                                                                        c3394ck04.b = i49 - i38;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr8;
                                                                    jArr2 = jArr6;
                                                                }
                                                                j3 >>= 8;
                                                                i48++;
                                                                objArr8 = objArr2;
                                                                jArr6 = jArr2;
                                                            }
                                                            objArr = objArr8;
                                                            jArr = jArr6;
                                                            if (i47 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr8;
                                                            jArr = jArr6;
                                                        }
                                                        if (i46 == length2) {
                                                            break;
                                                        }
                                                        i46++;
                                                        objArr8 = objArr;
                                                        jArr6 = jArr;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        cb0 = cb03;
                                        linkedHashSet = linkedHashSet2;
                                        c1323Ms12 = c1323Ms13;
                                        arrayList2 = arrayList4;
                                        po2 = po3;
                                        list = list2;
                                        arrayList3 = arrayList5;
                                        i23 = size2;
                                    }
                                } else {
                                    cb0 = cb03;
                                    linkedHashSet = linkedHashSet2;
                                    c1323Ms12 = c1323Ms13;
                                    arrayList2 = arrayList4;
                                    po2 = po3;
                                    list = list2;
                                    arrayList3 = arrayList5;
                                    i23 = size2;
                                    i34++;
                                }
                                i33++;
                                CB0 cb04 = cb0;
                                C3394ck0 c3394ck05 = (C3394ck0) c6622pd1.f(cb04.c);
                                i32 += c3394ck05 != null ? c3394ck05.c : cb04.d;
                                to2 = this;
                                c0655Gh03 = c0655Gh02;
                                hashSet = hashSet2;
                                size3 = i35;
                                linkedHashSet2 = linkedHashSet;
                                c1323Ms13 = c1323Ms12;
                                arrayList5 = arrayList3;
                                size2 = i23;
                                arrayList4 = arrayList2;
                                po3 = po2;
                                list2 = list;
                            } else {
                                to2 = this;
                                c0655Gh03 = c0655Gh02;
                                hashSet = hashSet2;
                                size3 = i35;
                            }
                        }
                    } else {
                        c0655Gh02 = c0655Gh03;
                        C3394ck0 c3394ck06 = (C3394ck0) c6622pd1.f(cb02.c);
                        po3.i((c3394ck06 != null ? c3394ck06.b : -1) + i36, cb02.d);
                        int i50 = cb02.c;
                        c1323Ms13.a(i50, 0);
                        po3.f = (i50 - po3.a.F.g) + po3.f;
                        to2.F.k(i50);
                        N();
                        to2.F.l();
                        ZE2.a(arrayList4, i50, PZ2.i(i50, to2.F.b) + i50);
                    }
                    i34++;
                    c0655Gh03 = c0655Gh02;
                    hashSet = hashSet2;
                    size3 = i35;
                }
                c0655Gh0 = c0655Gh03;
                arrayList = arrayList4;
                PO po4 = po3;
                po4.g();
                if (list2.size() > 0) {
                    to2 = this;
                    C5971n12 c5971n124 = to2.F;
                    po = po4;
                    po.f = (c5971n124.h - po.a.F.g) + po.f;
                    c5971n124.m();
                } else {
                    to2 = this;
                    po = po4;
                }
                i = to2.j;
                while (true) {
                    c5971n12 = to2.F;
                    if (c5971n12.k > 0 && (i22 = c5971n12.g) != c5971n12.h) {
                        TO to3 = to2;
                        N();
                        po.i(i, to3.F.l());
                        ArrayList arrayList6 = arrayList;
                        ZE2.a(arrayList6, i22, to3.F.g);
                        arrayList = arrayList6;
                        to2 = to3;
                    }
                }
                z2 = to2.O;
                String str2 = ").";
                if (z2) {
                    to = to2;
                    z3 = z2;
                    if (z) {
                        po.e();
                    }
                    C5971n12 c5971n125 = to.F;
                    int i51 = c5971n125.m - c5971n125.l;
                    if (i51 <= 0) {
                        i2 = i30;
                    } else {
                        if (i51 > 0) {
                            po.h(false);
                            C5971n12 c5971n126 = po.a.F;
                            if (c5971n126.c > 0) {
                                int i52 = c5971n126.i;
                                C0655Gh0 c0655Gh04 = po.d;
                                int i53 = c0655Gh04.b;
                                if ((i53 > 0 ? c0655Gh04.a[i53 - 1] : -2) != i52) {
                                    if (!po.c && po.e) {
                                        po.h(false);
                                        C4511hC c4511hC = po.b;
                                        c4511hC.getClass();
                                        c4511hC.c.h(C0572Fm1.c);
                                        po.c = true;
                                    }
                                    if (i52 > 0) {
                                        C3245c9 a = c5971n126.a(i52);
                                        c0655Gh04.b(i52);
                                        po.h(false);
                                        C4511hC c4511hC2 = po.b;
                                        c4511hC2.getClass();
                                        C0468Em1 c0468Em1 = C0468Em1.c;
                                        C2906an1 c2906an1 = c4511hC2.c;
                                        c2906an1.i(c0468Em1);
                                        AbstractC6067nP2.b(c2906an1, 0, a);
                                        int i54 = c2906an1.i;
                                        int i55 = c0468Em1.a;
                                        int c5 = C2906an1.c(c2906an1, i55);
                                        i2 = i30;
                                        int i56 = c0468Em1.b;
                                        if (i54 != c5 || c2906an1.j != C2906an1.c(c2906an1, i56)) {
                                            int i57 = 1;
                                            StringBuilder sb = new StringBuilder();
                                            int i58 = 0;
                                            int i59 = 0;
                                            while (i58 < i55) {
                                                if (((i57 << i58) & c2906an1.i) != 0) {
                                                    if (i59 > 0) {
                                                        sb.append(", ");
                                                    }
                                                    sb.append(c0468Em1.b(i58));
                                                    i59++;
                                                }
                                                i58++;
                                                i57 = 1;
                                            }
                                            String sb2 = sb.toString();
                                            StringBuilder sb3 = new StringBuilder();
                                            int i60 = 0;
                                            int i61 = 0;
                                            while (i60 < i56) {
                                                int i62 = i56;
                                                if (((1 << i60) & c2906an1.j) != 0) {
                                                    if (i59 > 0) {
                                                        sb3.append(", ");
                                                    }
                                                    sb3.append(c0468Em1.c(i60));
                                                    i61++;
                                                }
                                                i60++;
                                                i56 = i62;
                                            }
                                            String sb4 = sb3.toString();
                                            StringBuilder sb5 = new StringBuilder("Error while pushing ");
                                            sb5.append(c0468Em1);
                                            sb5.append(". Not all arguments were provided. Missing ");
                                            sb5.append(i59);
                                            sb5.append(" int arguments (");
                                            AbstractC6454oy.h(i61, sb2, ") and ", " object arguments (", sb5);
                                            AbstractC6454oy.i(sb5, sb4, ").");
                                            throw null;
                                        }
                                        po.c = true;
                                        C4511hC c4511hC3 = po.b;
                                        c4511hC3.getClass();
                                        c2131Um1 = C2131Um1.c;
                                        C2906an1 c2906an12 = c4511hC3.c;
                                        c2906an12.i(c2131Um1);
                                        AbstractC6067nP2.a(c2906an12, 0, i51);
                                        i3 = c2906an12.i;
                                        i4 = c2131Um1.a;
                                        c = C2906an1.c(c2906an12, i4);
                                        i5 = c2131Um1.b;
                                        if (i3 == c || c2906an12.j != C2906an1.c(c2906an12, i5)) {
                                            StringBuilder sb6 = new StringBuilder();
                                            int i63 = 0;
                                            for (i6 = 0; i6 < i4; i6++) {
                                                if (((1 << i6) & c2906an12.i) != 0) {
                                                    if (i63 > 0) {
                                                        sb6.append(", ");
                                                    }
                                                    sb6.append(c2131Um1.b(i6));
                                                    i63++;
                                                }
                                            }
                                            String sb7 = sb6.toString();
                                            StringBuilder sb8 = new StringBuilder();
                                            i7 = 0;
                                            int i64 = 0;
                                            while (i7 < i5) {
                                                int i65 = i5;
                                                if (((1 << i7) & c2906an12.j) != 0) {
                                                    if (i63 > 0) {
                                                        sb8.append(", ");
                                                    }
                                                    sb8.append(c2131Um1.c(i7));
                                                    i64++;
                                                }
                                                i7++;
                                                i5 = i65;
                                            }
                                            String sb9 = sb8.toString();
                                            StringBuilder sb10 = new StringBuilder("Error while pushing ");
                                            sb10.append(c2131Um1);
                                            sb10.append(". Not all arguments were provided. Missing ");
                                            sb10.append(i63);
                                            sb10.append(" int arguments (");
                                            AbstractC6454oy.h(i64, sb7, ") and ", " object arguments (", sb10);
                                            AbstractC6454oy.i(sb10, sb9, ").");
                                            throw null;
                                        }
                                    }
                                }
                            }
                            i2 = i30;
                            C4511hC c4511hC32 = po.b;
                            c4511hC32.getClass();
                            c2131Um1 = C2131Um1.c;
                            C2906an1 c2906an122 = c4511hC32.c;
                            c2906an122.i(c2131Um1);
                            AbstractC6067nP2.a(c2906an122, 0, i51);
                            i3 = c2906an122.i;
                            i4 = c2131Um1.a;
                            c = C2906an1.c(c2906an122, i4);
                            i5 = c2131Um1.b;
                            if (i3 == c) {
                            }
                            StringBuilder sb62 = new StringBuilder();
                            int i632 = 0;
                            while (i6 < i4) {
                            }
                            String sb72 = sb62.toString();
                            StringBuilder sb82 = new StringBuilder();
                            i7 = 0;
                            int i642 = 0;
                            while (i7 < i5) {
                            }
                            String sb92 = sb82.toString();
                            StringBuilder sb102 = new StringBuilder("Error while pushing ");
                            sb102.append(c2131Um1);
                            sb102.append(". Not all arguments were provided. Missing ");
                            sb102.append(i632);
                            sb102.append(" int arguments (");
                            AbstractC6454oy.h(i642, sb72, ") and ", " object arguments (", sb102);
                            AbstractC6454oy.i(sb102, sb92, ").");
                            throw null;
                        }
                        i2 = i30;
                        po.getClass();
                    }
                    int i66 = po.a.F.i;
                    C0655Gh0 c0655Gh05 = po.d;
                    int i67 = c0655Gh05.b;
                    if ((i67 > 0 ? c0655Gh05.a[i67 - 1] : -1) > i66) {
                        ZE2.c("Missed recording an endGroup");
                        throw null;
                    }
                    if ((i67 > 0 ? c0655Gh05.a[i67 - 1] : -1) == i66) {
                        po.h(false);
                        c0655Gh05.a();
                        C4511hC c4511hC4 = po.b;
                        c4511hC4.getClass();
                        c4511hC4.c.h(C0260Cm1.c);
                    }
                    int i68 = to.F.i;
                    i30 = i2;
                    if (i30 != to.n0(i68)) {
                        to.j0(i68, i30);
                    }
                    if (z) {
                        i30 = 1;
                    }
                    to.F.d();
                    po.g();
                } else {
                    if (z) {
                        C7612tb0 c7612tb02 = to2.N;
                        C2906an1 c2906an13 = c7612tb02.d;
                        if (!c2906an13.g()) {
                            ZE2.c("Cannot end node insertion, there are no pending operations that can be realized.");
                            throw null;
                        }
                        if (c2906an13.f()) {
                            throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                        }
                        AbstractC2651Zm1[] abstractC2651Zm1Arr = c2906an13.c;
                        int i69 = c2906an13.d - 1;
                        c2906an13.d = i69;
                        AbstractC2651Zm1 abstractC2651Zm1 = abstractC2651Zm1Arr[i69];
                        abstractC2651Zm1Arr[i69] = null;
                        C2906an1 c2906an14 = c7612tb02.c;
                        c2906an14.i(abstractC2651Zm1);
                        int i70 = c2906an13.h;
                        int i71 = c2906an14.h;
                        z3 = z2;
                        int i72 = 0;
                        while (true) {
                            i20 = abstractC2651Zm1.b;
                            if (i72 >= i20) {
                                break;
                            }
                            i71--;
                            i70--;
                            Object[] objArr9 = c2906an14.g;
                            String str3 = str2;
                            Object[] objArr10 = c2906an13.g;
                            objArr9[i71] = objArr10[i70];
                            objArr10[i70] = null;
                            i72++;
                            str2 = str3;
                        }
                        str = str2;
                        int i73 = c2906an13.f;
                        int i74 = c2906an14.f;
                        int i75 = 0;
                        while (true) {
                            i21 = abstractC2651Zm1.a;
                            if (i75 >= i21) {
                                break;
                            }
                            i74--;
                            i73--;
                            int[] iArr4 = c2906an14.e;
                            C2906an1 c2906an15 = c2906an14;
                            int[] iArr5 = c2906an13.e;
                            iArr4[i74] = iArr5[i73];
                            iArr5[i73] = 0;
                            i75++;
                            c2906an14 = c2906an15;
                        }
                        c2906an13.h -= i20;
                        c2906an13.f -= i21;
                        i30 = 1;
                    } else {
                        z3 = z2;
                        str = ").";
                    }
                    C5971n12 c5971n127 = to2.F;
                    int i76 = c5971n127.k;
                    if (i76 <= 0) {
                        BT2.f("Unbalanced begin/end empty");
                        throw null;
                    }
                    c5971n127.k = i76 - 1;
                    C6721q12 c6721q124 = to2.H;
                    int i77 = c6721q124.v;
                    c6721q124.i();
                    if (to2.F.k > 0) {
                        to = to2;
                    } else {
                        int i78 = (-2) - i77;
                        to2.H.j();
                        to2.H.e(true);
                        C3245c9 c3245c9 = to2.M;
                        if (to2.N.c.f()) {
                            C6221o12 c6221o12 = to2.G;
                            po.f();
                            po.h(false);
                            C5971n12 c5971n128 = po.a.F;
                            if (c5971n128.c > 0) {
                                int i79 = c5971n128.i;
                                C0655Gh0 c0655Gh06 = po.d;
                                int i80 = c0655Gh06.b;
                                i8 = i30;
                                if ((i80 > 0 ? c0655Gh06.a[i80 - 1] : -2) != i79) {
                                    if (!po.c && po.e) {
                                        po.h(false);
                                        C4511hC c4511hC5 = po.b;
                                        c4511hC5.getClass();
                                        c4511hC5.c.h(C0572Fm1.c);
                                        po.c = true;
                                    }
                                    if (i79 > 0) {
                                        C3245c9 a2 = c5971n128.a(i79);
                                        c0655Gh06.b(i79);
                                        po.h(false);
                                        C4511hC c4511hC6 = po.b;
                                        c4511hC6.getClass();
                                        C0468Em1 c0468Em12 = C0468Em1.c;
                                        C2906an1 c2906an16 = c4511hC6.c;
                                        c2906an16.i(c0468Em12);
                                        AbstractC6067nP2.b(c2906an16, 0, a2);
                                        int i81 = c2906an16.i;
                                        int i82 = c0468Em12.a;
                                        int c6 = C2906an1.c(c2906an16, i82);
                                        i9 = i78;
                                        int i83 = c0468Em12.b;
                                        if (i81 != c6 || c2906an16.j != C2906an1.c(c2906an16, i83)) {
                                            int i84 = 1;
                                            StringBuilder sb11 = new StringBuilder();
                                            int i85 = 0;
                                            int i86 = 0;
                                            while (i85 < i82) {
                                                if ((c2906an16.i & (i84 << i85)) != 0) {
                                                    if (i86 > 0) {
                                                        sb11.append(", ");
                                                    }
                                                    sb11.append(c0468Em12.b(i85));
                                                    i86++;
                                                }
                                                i85++;
                                                i84 = 1;
                                            }
                                            String sb12 = sb11.toString();
                                            StringBuilder sb13 = new StringBuilder();
                                            int i87 = 0;
                                            for (int i88 = 0; i88 < i83; i88++) {
                                                if (((1 << i88) & c2906an16.j) != 0) {
                                                    if (i86 > 0) {
                                                        sb13.append(", ");
                                                    }
                                                    sb13.append(c0468Em12.c(i88));
                                                    i87++;
                                                }
                                            }
                                            String sb14 = sb13.toString();
                                            StringBuilder sb15 = new StringBuilder("Error while pushing ");
                                            sb15.append(c0468Em12);
                                            sb15.append(". Not all arguments were provided. Missing ");
                                            sb15.append(i86);
                                            sb15.append(" int arguments (");
                                            AbstractC6454oy.h(i87, sb12, ") and ", " object arguments (", sb15);
                                            AbstractC6454oy.i(sb15, sb14, str);
                                            throw null;
                                        }
                                        po.c = true;
                                        String str4 = str;
                                        po.g();
                                        C4511hC c4511hC7 = po.b;
                                        c4511hC7.getClass();
                                        c0780Hm1 = C0780Hm1.c;
                                        C2906an1 c2906an17 = c4511hC7.c;
                                        c2906an17.i(c0780Hm1);
                                        AbstractC6067nP2.b(c2906an17, 0, c3245c9);
                                        AbstractC6067nP2.b(c2906an17, 1, c6221o12);
                                        i15 = c2906an17.i;
                                        i16 = c0780Hm1.a;
                                        c3 = C2906an1.c(c2906an17, i16);
                                        i17 = c0780Hm1.b;
                                        if (i15 == c3 || c2906an17.j != C2906an1.c(c2906an17, i17)) {
                                            StringBuilder sb16 = new StringBuilder();
                                            int i89 = 0;
                                            for (i18 = 0; i18 < i16; i18++) {
                                                if (((1 << i18) & c2906an17.i) != 0) {
                                                    if (i89 > 0) {
                                                        sb16.append(", ");
                                                    }
                                                    sb16.append(c0780Hm1.b(i18));
                                                    i89++;
                                                }
                                            }
                                            String sb17 = sb16.toString();
                                            StringBuilder sb18 = new StringBuilder();
                                            i19 = 0;
                                            int i90 = 0;
                                            while (i19 < i17) {
                                                int i91 = i17;
                                                if (((1 << i19) & c2906an17.j) != 0) {
                                                    if (i89 > 0) {
                                                        sb18.append(", ");
                                                    }
                                                    sb18.append(c0780Hm1.c(i19));
                                                    i90++;
                                                }
                                                i19++;
                                                i17 = i91;
                                            }
                                            String sb19 = sb18.toString();
                                            StringBuilder sb20 = new StringBuilder("Error while pushing ");
                                            sb20.append(c0780Hm1);
                                            sb20.append(". Not all arguments were provided. Missing ");
                                            sb20.append(i89);
                                            sb20.append(" int arguments (");
                                            AbstractC6454oy.h(i90, sb17, ") and ", " object arguments (", sb20);
                                            AbstractC6454oy.i(sb20, sb19, str4);
                                            throw null;
                                        }
                                        to = to2;
                                    }
                                }
                            } else {
                                i8 = i30;
                            }
                            i9 = i78;
                            String str42 = str;
                            po.g();
                            C4511hC c4511hC72 = po.b;
                            c4511hC72.getClass();
                            c0780Hm1 = C0780Hm1.c;
                            C2906an1 c2906an172 = c4511hC72.c;
                            c2906an172.i(c0780Hm1);
                            AbstractC6067nP2.b(c2906an172, 0, c3245c9);
                            AbstractC6067nP2.b(c2906an172, 1, c6221o12);
                            i15 = c2906an172.i;
                            i16 = c0780Hm1.a;
                            c3 = C2906an1.c(c2906an172, i16);
                            i17 = c0780Hm1.b;
                            if (i15 == c3) {
                            }
                            StringBuilder sb162 = new StringBuilder();
                            int i892 = 0;
                            while (i18 < i16) {
                            }
                            String sb172 = sb162.toString();
                            StringBuilder sb182 = new StringBuilder();
                            i19 = 0;
                            int i902 = 0;
                            while (i19 < i17) {
                            }
                            String sb192 = sb182.toString();
                            StringBuilder sb202 = new StringBuilder("Error while pushing ");
                            sb202.append(c0780Hm1);
                            sb202.append(". Not all arguments were provided. Missing ");
                            sb202.append(i892);
                            sb202.append(" int arguments (");
                            AbstractC6454oy.h(i902, sb172, ") and ", " object arguments (", sb202);
                            AbstractC6454oy.i(sb202, sb192, str42);
                            throw null;
                        }
                        i8 = i30;
                        i9 = i78;
                        String str5 = str;
                        C6221o12 c6221o122 = to2.G;
                        C7612tb0 c7612tb03 = to2.N;
                        po.f();
                        po.h(false);
                        C5971n12 c5971n129 = po.a.F;
                        if (c5971n129.c > 0) {
                            int i92 = c5971n129.i;
                            C0655Gh0 c0655Gh07 = po.d;
                            int i93 = c0655Gh07.b;
                            if ((i93 > 0 ? c0655Gh07.a[i93 - 1] : -2) != i92) {
                                if (!po.c && po.e) {
                                    po.h(false);
                                    C4511hC c4511hC8 = po.b;
                                    c4511hC8.getClass();
                                    c4511hC8.c.h(C0572Fm1.c);
                                    po.c = true;
                                }
                                if (i92 > 0) {
                                    C3245c9 a3 = c5971n129.a(i92);
                                    c0655Gh07.b(i92);
                                    po.h(false);
                                    C4511hC c4511hC9 = po.b;
                                    c4511hC9.getClass();
                                    C0468Em1 c0468Em13 = C0468Em1.c;
                                    C2906an1 c2906an18 = c4511hC9.c;
                                    c2906an18.i(c0468Em13);
                                    AbstractC6067nP2.b(c2906an18, 0, a3);
                                    int i94 = c2906an18.i;
                                    int i95 = c0468Em13.a;
                                    int c7 = C2906an1.c(c2906an18, i95);
                                    c7612tb0 = c7612tb03;
                                    int i96 = c0468Em13.b;
                                    if (i94 != c7 || c2906an18.j != C2906an1.c(c2906an18, i96)) {
                                        int i97 = 1;
                                        StringBuilder sb21 = new StringBuilder();
                                        int i98 = 0;
                                        int i99 = 0;
                                        while (i98 < i95) {
                                            if ((c2906an18.i & (i97 << i98)) != 0) {
                                                if (i99 > 0) {
                                                    sb21.append(", ");
                                                }
                                                sb21.append(c0468Em13.b(i98));
                                                i99++;
                                            }
                                            i98++;
                                            i97 = 1;
                                        }
                                        String sb22 = sb21.toString();
                                        StringBuilder sb23 = new StringBuilder();
                                        int i100 = 0;
                                        for (int i101 = 0; i101 < i96; i101++) {
                                            if (((1 << i101) & c2906an18.j) != 0) {
                                                if (i99 > 0) {
                                                    sb23.append(", ");
                                                }
                                                sb23.append(c0468Em13.c(i101));
                                                i100++;
                                            }
                                        }
                                        String sb24 = sb23.toString();
                                        StringBuilder sb25 = new StringBuilder("Error while pushing ");
                                        sb25.append(c0468Em13);
                                        sb25.append(". Not all arguments were provided. Missing ");
                                        sb25.append(i99);
                                        sb25.append(" int arguments (");
                                        AbstractC6454oy.h(i100, sb22, ") and ", " object arguments (", sb25);
                                        AbstractC6454oy.i(sb25, sb24, str5);
                                        throw null;
                                    }
                                    po.c = true;
                                    po.g();
                                    C4511hC c4511hC10 = po.b;
                                    c4511hC10.getClass();
                                    c0884Im1 = C0884Im1.c;
                                    C2906an1 c2906an19 = c4511hC10.c;
                                    c2906an19.i(c0884Im1);
                                    AbstractC6067nP2.b(c2906an19, 0, c3245c9);
                                    AbstractC6067nP2.b(c2906an19, 1, c6221o122);
                                    AbstractC6067nP2.b(c2906an19, 2, c7612tb0);
                                    i10 = c2906an19.i;
                                    i11 = c0884Im1.a;
                                    c2 = C2906an1.c(c2906an19, i11);
                                    i12 = c0884Im1.b;
                                    if (i10 == c2 || c2906an19.j != C2906an1.c(c2906an19, i12)) {
                                        StringBuilder sb26 = new StringBuilder();
                                        int i102 = 0;
                                        for (i13 = 0; i13 < i11; i13++) {
                                            if (((1 << i13) & c2906an19.i) != 0) {
                                                if (i102 > 0) {
                                                    sb26.append(", ");
                                                }
                                                sb26.append(c0884Im1.b(i13));
                                                i102++;
                                            }
                                        }
                                        String sb27 = sb26.toString();
                                        StringBuilder sb28 = new StringBuilder();
                                        i14 = 0;
                                        int i103 = 0;
                                        while (i14 < i12) {
                                            int i104 = i12;
                                            if (((1 << i14) & c2906an19.j) != 0) {
                                                if (i102 > 0) {
                                                    sb28.append(", ");
                                                }
                                                sb28.append(c0884Im1.c(i14));
                                                i103++;
                                            }
                                            i14++;
                                            i12 = i104;
                                        }
                                        String sb29 = sb28.toString();
                                        StringBuilder sb30 = new StringBuilder("Error while pushing ");
                                        sb30.append(c0884Im1);
                                        sb30.append(". Not all arguments were provided. Missing ");
                                        sb30.append(i102);
                                        sb30.append(" int arguments (");
                                        AbstractC6454oy.h(i103, sb27, ") and ", " object arguments (", sb30);
                                        AbstractC6454oy.i(sb30, sb29, str5);
                                        throw null;
                                    }
                                    to = this;
                                    to.N = new C7612tb0();
                                }
                            }
                        }
                        c7612tb0 = c7612tb03;
                        po.g();
                        C4511hC c4511hC102 = po.b;
                        c4511hC102.getClass();
                        c0884Im1 = C0884Im1.c;
                        C2906an1 c2906an192 = c4511hC102.c;
                        c2906an192.i(c0884Im1);
                        AbstractC6067nP2.b(c2906an192, 0, c3245c9);
                        AbstractC6067nP2.b(c2906an192, 1, c6221o122);
                        AbstractC6067nP2.b(c2906an192, 2, c7612tb0);
                        i10 = c2906an192.i;
                        i11 = c0884Im1.a;
                        c2 = C2906an1.c(c2906an192, i11);
                        i12 = c0884Im1.b;
                        if (i10 == c2) {
                        }
                        StringBuilder sb262 = new StringBuilder();
                        int i1022 = 0;
                        while (i13 < i11) {
                        }
                        String sb272 = sb262.toString();
                        StringBuilder sb282 = new StringBuilder();
                        i14 = 0;
                        int i1032 = 0;
                        while (i14 < i12) {
                        }
                        String sb292 = sb282.toString();
                        StringBuilder sb302 = new StringBuilder("Error while pushing ");
                        sb302.append(c0884Im1);
                        sb302.append(". Not all arguments were provided. Missing ");
                        sb302.append(i1022);
                        sb302.append(" int arguments (");
                        AbstractC6454oy.h(i1032, sb272, ") and ", " object arguments (", sb302);
                        AbstractC6454oy.i(sb302, sb292, str5);
                        throw null;
                        to.O = false;
                        if (to.c.O == 0) {
                            i30 = i8;
                        } else {
                            int i105 = i9;
                            to.i0(i105, 0);
                            i30 = i8;
                            to.j0(i105, i30);
                        }
                    }
                }
                ArrayList arrayList7 = to.h.N;
                c1323Ms1 = (C1323Ms1) arrayList7.remove(arrayList7.size() - 1);
                if (c1323Ms1 != null && !z3) {
                    c1323Ms1.c++;
                }
                to.i = c1323Ms1;
                to.j = c0655Gh0.a() + i30;
                to.l = c0655Gh0.a();
                to.k = c0655Gh0.a() + i30;
            }
        }
        c0655Gh0 = c0655Gh03;
        arrayList = arrayList4;
        po = po3;
        i = to2.j;
        while (true) {
            c5971n12 = to2.F;
            if (c5971n12.k > 0) {
                break;
            }
            TO to32 = to2;
            N();
            po.i(i, to32.F.l());
            ArrayList arrayList62 = arrayList;
            ZE2.a(arrayList62, i22, to32.F.g);
            arrayList = arrayList62;
            to2 = to32;
        }
        z2 = to2.O;
        String str22 = ").";
        if (z2) {
        }
        ArrayList arrayList72 = to.h.N;
        c1323Ms1 = (C1323Ms1) arrayList72.remove(arrayList72.size() - 1);
        if (c1323Ms1 != null) {
            c1323Ms1.c++;
        }
        to.i = c1323Ms1;
        to.j = c0655Gh0.a() + i30;
        to.l = c0655Gh0.a();
        to.k = c0655Gh0.a() + i30;
    }

    public final void s() {
        r(false);
        C5276kF1 C = C();
        if (C != null) {
            int i = C.a;
            if ((i & 1) != 0) {
                C.a = i | 2;
            }
        }
    }

    public final void t() {
        r(true);
    }

    public final void u() {
        r(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5276kF1 v() {
        C5276kF1 c5276kF1;
        C5276kF1 c5276kF12;
        C3245c9 a;
        C8640xi0 c8640xi0;
        C6522pE1 c6522pE1 = this.D;
        if (!c6522pE1.N.isEmpty()) {
            ArrayList arrayList = c6522pE1.N;
            c5276kF1 = (C5276kF1) arrayList.remove(arrayList.size() - 1);
        } else {
            c5276kF1 = null;
        }
        if (c5276kF1 != null) {
            c5276kF1.a &= -9;
        }
        if (c5276kF1 != null) {
            int i = this.A;
            C8871yd1 c8871yd1 = c5276kF1.f;
            if (c8871yd1 != null && (c5276kF1.a & 16) == 0) {
                Object[] objArr = c8871yd1.b;
                int[] iArr = c8871yd1.c;
                long[] jArr = c8871yd1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    loop0: while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj = objArr[i5];
                                    if (iArr[i5] != i) {
                                        c8640xi0 = new C8640xi0(c5276kF1, i, c8871yd1, 2);
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                    if (c8640xi0 != null) {
                        C4511hC c4511hC = this.L.b;
                        c4511hC.getClass();
                        C0156Bm1 c0156Bm1 = C0156Bm1.c;
                        C2906an1 c2906an1 = c4511hC.c;
                        c2906an1.i(c0156Bm1);
                        AbstractC6067nP2.b(c2906an1, 0, c8640xi0);
                        AbstractC6067nP2.b(c2906an1, 1, this.g);
                        int i6 = c2906an1.i;
                        int i7 = c0156Bm1.a;
                        int c = C2906an1.c(c2906an1, i7);
                        int i8 = c0156Bm1.b;
                        if (i6 != c || c2906an1.j != C2906an1.c(c2906an1, i8)) {
                            StringBuilder sb = new StringBuilder();
                            int i9 = 0;
                            for (int i10 = 0; i10 < i7; i10++) {
                                if ((c2906an1.i & (1 << i10)) != 0) {
                                    if (i9 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(c0156Bm1.b(i10));
                                    i9++;
                                }
                            }
                            String sb2 = sb.toString();
                            StringBuilder sb3 = new StringBuilder();
                            int i11 = 0;
                            for (int i12 = 0; i12 < i8; i12++) {
                                if ((c2906an1.j & (1 << i12)) != 0) {
                                    if (i9 > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(c0156Bm1.c(i12));
                                    i11++;
                                }
                            }
                            String sb4 = sb3.toString();
                            StringBuilder sb5 = new StringBuilder("Error while pushing ");
                            sb5.append(c0156Bm1);
                            sb5.append(". Not all arguments were provided. Missing ");
                            sb5.append(i9);
                            sb5.append(" int arguments (");
                            AbstractC6454oy.h(i11, sb2, ") and ", " object arguments (", sb5);
                            AbstractC6454oy.i(sb5, sb4, ").");
                            throw null;
                        }
                    }
                }
            }
            c8640xi0 = null;
            if (c8640xi0 != null) {
            }
        }
        if (c5276kF1 != null) {
            int i13 = c5276kF1.a;
            if ((i13 & 16) == 0 && ((i13 & 1) != 0 || this.p)) {
                if (c5276kF1.c == null) {
                    if (this.O) {
                        C6721q12 c6721q12 = this.H;
                        a = c6721q12.b(c6721q12.v);
                    } else {
                        C5971n12 c5971n12 = this.F;
                        a = c5971n12.a(c5971n12.i);
                    }
                    c5276kF1.c = a;
                }
                c5276kF1.a &= -5;
                c5276kF12 = c5276kF1;
                r(false);
                return c5276kF12;
            }
        }
        c5276kF12 = null;
        r(false);
        return c5276kF12;
    }

    public final void w() {
        if (this.x && this.F.i == this.y) {
            this.y = -1;
            this.x = false;
        }
        r(false);
    }

    public final void x() {
        r(false);
        this.b.b();
        r(false);
        PO po = this.L;
        if (po.c) {
            po.h(false);
            po.h(false);
            C4511hC c4511hC = po.b;
            c4511hC.getClass();
            c4511hC.c.h(C0260Cm1.c);
            po.c = false;
        }
        po.f();
        if (!(po.d.b == 0)) {
            ZE2.c("Missed recording an endGroup()");
            throw null;
        }
        if (!this.h.N.isEmpty()) {
            ZE2.c("Start/end imbalance");
            throw null;
        }
        j();
        this.F.c();
        this.v = this.w.a() != 0;
    }

    public final void y(boolean z, C1323Ms1 c1323Ms1) {
        this.h.N.add(this.i);
        this.i = c1323Ms1;
        int i = this.k;
        C0655Gh0 c0655Gh0 = this.m;
        c0655Gh0.b(i);
        c0655Gh0.b(this.l);
        c0655Gh0.b(this.j);
        if (z) {
            this.j = 0;
        }
        this.k = 0;
        this.l = 0;
    }

    public final void z() {
        C6221o12 c6221o12 = new C6221o12();
        if (this.B) {
            c6221o12.e();
        }
        if (this.b.c()) {
            c6221o12.W = new C6622pd1();
        }
        this.G = c6221o12;
        C6721q12 h = c6221o12.h();
        h.e(true);
        this.H = h;
    }
}
