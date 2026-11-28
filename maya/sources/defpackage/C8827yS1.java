package defpackage;

import android.view.ActionMode;
import java.util.ArrayList;
import java.util.Comparator;

/* renamed from: yS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8827yS1 {
    public final DS1 a;
    public final C3419cq1 b;
    public final C3419cq1 c;
    public AbstractC5016jD0 d;
    public InterfaceC0259Cm0 e;
    public TG f;
    public InterfaceC6905ql2 g;
    public final C1466Oc0 h;
    public final C3419cq1 i;
    public C7891ui1 j;
    public GD0 k;
    public final C3419cq1 l;
    public final C3419cq1 m;
    public final C3419cq1 n;
    public final C3419cq1 o;
    public final C3419cq1 p;
    public final C3419cq1 q;
    public InterfaceC6578pS1 r;
    public boolean s;

    public C8827yS1(DS1 ds1) {
        this.a = ds1;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.b = AbstractC6217o03.g(null, c7562tO2);
        this.c = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
        this.d = new C3073bS1(this, 8);
        this.h = new C1466Oc0();
        this.i = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
        this.l = AbstractC6217o03.g(new C7891ui1(0L), c7562tO2);
        this.m = AbstractC6217o03.g(new C7891ui1(0L), c7562tO2);
        this.n = AbstractC6217o03.g(null, c7562tO2);
        this.o = AbstractC6217o03.g(null, c7562tO2);
        this.p = AbstractC6217o03.g(null, c7562tO2);
        this.q = AbstractC6217o03.g(null, c7562tO2);
        ds1.e = new C3073bS1(this, 1);
        ds1.f = new C0318Db(this, 4);
        ds1.g = new C7827uS1(this);
        ds1.h = new C2822aS1(this, 2);
        ds1.i = new C3073bS1(this, 2);
        ds1.j = new C3073bS1(this, 3);
    }

    public static final long a(C8827yS1 c8827yS1, GD0 gd0, long j) {
        GD0 gd02 = c8827yS1.k;
        if (gd02 == null || !gd02.I()) {
            return 9205357640488583168L;
        }
        return c8827yS1.j().t(gd0, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        C9119zd c9119zd;
        TG tg;
        if (e() != null) {
            DS1 ds1 = this.a;
            if (ds1.a().e != 0) {
                C8619xd c8619xd = new C8619xd();
                ArrayList c = ds1.c(j());
                int size = c.size();
                for (int i = 0; i < size; i++) {
                    C2507Yc1 c2507Yc1 = (C2507Yc1) c.get(i);
                    WR1 wr1 = (WR1) ds1.a().e(c2507Yc1.a);
                    if (wr1 != null) {
                        C9119zd d = c2507Yc1.d();
                        boolean z = wr1.c;
                        VR1 vr1 = wr1.a;
                        VR1 vr12 = wr1.b;
                        c8619xd.b(z ? d.subSequence(vr12.b, vr1.b) : d.subSequence(vr1.b, vr12.b));
                    }
                }
                c9119zd = c8619xd.f();
                if (c9119zd == null) {
                    C9119zd c9119zd2 = c9119zd.N.length() > 0 ? c9119zd : null;
                    if (c9119zd2 == null || (tg = this.f) == null) {
                        return;
                    }
                    ((L9) tg).b(c9119zd2);
                    return;
                }
                return;
            }
        }
        c9119zd = null;
        if (c9119zd == null) {
        }
    }

    public final EnumC2230Vl0 c() {
        return (EnumC2230Vl0) this.p.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final WR1 e() {
        return (WR1) this.b.getValue();
    }

    public final boolean f() {
        WR1 wr1;
        GD0 j = j();
        DS1 ds1 = this.a;
        ArrayList c = ds1.c(j);
        if (c.isEmpty()) {
            return true;
        }
        int size = c.size();
        for (int i = 0; i < size; i++) {
            C2507Yc1 c2507Yc1 = (C2507Yc1) c.get(i);
            C9119zd d = c2507Yc1.d();
            if (d.N.length() != 0 && ((wr1 = (WR1) ds1.a().e(c2507Yc1.a)) == null || Math.abs(wr1.a.b - wr1.b.b) != d.N.length())) {
                return false;
            }
        }
        return true;
    }

    public final boolean g() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final boolean h() {
        WR1 e = e();
        if (e == null) {
            return false;
        }
        VR1 vr1 = e.a;
        VR1 vr12 = e.b;
        if (TX2.b(vr1, vr12)) {
            return false;
        }
        if (vr1.c == vr12.c) {
            return true;
        }
        GD0 j = j();
        DS1 ds1 = this.a;
        ArrayList c = ds1.c(j);
        int size = c.size();
        for (int i = 0; i < size; i++) {
            WR1 wr1 = (WR1) ds1.a().e(((C2507Yc1) c.get(i)).a);
            if (wr1 != null && wr1.a.b != wr1.b.b) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [Ff0, jD0] */
    public final void i() {
        InterfaceC0259Cm0 interfaceC0259Cm0;
        this.a.k.setValue(AbstractC3799eM0.a);
        this.s = false;
        p();
        if (e() != null) {
            this.d.l(null);
            if (!g() || (interfaceC0259Cm0 = this.e) == null) {
                return;
            }
            ((C7447sw1) interfaceC0259Cm0).a(9);
        }
    }

    public final GD0 j() {
        GD0 gd0 = this.k;
        if (gd0 == null) {
            throw new IllegalArgumentException("null coordinates".toString());
        }
        if (gd0.I()) {
            return gd0;
        }
        throw new IllegalArgumentException("unattached coordinates".toString());
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [Ff0, jD0] */
    public final void k() {
        WR1 wr1;
        ArrayList arrayList;
        GD0 j = j();
        DS1 ds1 = this.a;
        ArrayList c = ds1.c(j);
        if (c.isEmpty()) {
            return;
        }
        C7871ud1 c7871ud1 = AbstractC3799eM0.a;
        C7871ud1 c7871ud12 = new C7871ud1();
        int size = c.size();
        int i = 0;
        WR1 wr12 = null;
        WR1 wr13 = null;
        while (i < size) {
            C2507Yc1 c2507Yc1 = (C2507Yc1) c.get(i);
            C2332Wk2 c2332Wk2 = (C2332Wk2) c2507Yc1.c.a();
            long j2 = c2507Yc1.a;
            if (c2332Wk2 == null) {
                arrayList = c;
                wr1 = null;
            } else {
                int length = c2332Wk2.a.a.N.length();
                arrayList = c;
                wr1 = new WR1(new VR1(c2332Wk2.a(0), 0, j2), new VR1(c2332Wk2.a(Math.max(length - 1, 0)), length, j2), false);
            }
            if (wr1 != null) {
                if (wr12 == null) {
                    wr12 = wr1;
                }
                int c2 = c7871ud12.c(j2);
                Object[] objArr = c7871ud12.c;
                Object obj = objArr[c2];
                c7871ud12.b[c2] = j2;
                objArr[c2] = wr1;
                wr13 = wr1;
            }
            i++;
            c = arrayList;
        }
        if (c7871ud12.e == 0) {
            return;
        }
        if (wr12 != wr13) {
            wr12 = new WR1(wr12.a, wr13.b, false);
        }
        ds1.k.setValue(c7871ud12);
        this.d.l(wr12);
        this.r = null;
    }

    public final void l(boolean z) {
        C3419cq1 c3419cq1 = this.c;
        if (((Boolean) c3419cq1.getValue()).booleanValue() != z) {
            c3419cq1.setValue(Boolean.valueOf(z));
            p();
        }
    }

    public final void m(WR1 wr1) {
        this.b.setValue(wr1);
        if (wr1 != null) {
            n();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (defpackage.AbstractC3312cP2.f(r9, r4) == false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n() {
        C7891ui1 c7891ui1;
        VR1 vr1;
        VR1 vr12;
        WR1 e = e();
        GD0 gd0 = this.k;
        DS1 ds1 = this.a;
        C7891ui1 c7891ui12 = null;
        C2507Yc1 c2507Yc1 = (e == null || (vr12 = e.a) == null) ? null : (C2507Yc1) ds1.c.e(vr12.c);
        C2507Yc1 c2507Yc12 = (e == null || (vr1 = e.b) == null) ? null : (C2507Yc1) ds1.c.e(vr1.c);
        GD0 c = c2507Yc1 != null ? c2507Yc1.c() : null;
        GD0 c2 = c2507Yc12 != null ? c2507Yc12.c() : null;
        C3419cq1 c3419cq1 = this.o;
        C3419cq1 c3419cq12 = this.n;
        if (e == null || gd0 == null || !gd0.I() || (c == null && c2 == null)) {
            c3419cq12.setValue(null);
            c3419cq1.setValue(null);
            return;
        }
        WF1 i = AbstractC3312cP2.i(gd0);
        if (c != null) {
            long a = c2507Yc1.a(e, true);
            if (!HO2.g(a)) {
                long t = gd0.t(c, a);
                c7891ui1 = new C7891ui1(t);
                if (c() != EnumC2230Vl0.O) {
                }
                c3419cq12.setValue(c7891ui1);
                if (c2 != null) {
                    long a2 = c2507Yc12.a(e, false);
                    if (!HO2.g(a2)) {
                        long t2 = gd0.t(c2, a2);
                        C7891ui1 c7891ui13 = new C7891ui1(t2);
                        if (c() == EnumC2230Vl0.P || AbstractC3312cP2.f(i, t2)) {
                            c7891ui12 = c7891ui13;
                        }
                    }
                }
                c3419cq1.setValue(c7891ui12);
            }
        }
        c7891ui1 = null;
        c3419cq12.setValue(c7891ui1);
        if (c2 != null) {
        }
        c3419cq1.setValue(c7891ui12);
    }

    /* JADX WARN: Type inference failed for: r2v17, types: [Ff0, jD0] */
    public final boolean o(long j, long j2, boolean z, XR1 xr1) {
        ArrayList arrayList;
        InterfaceC6578pS1 c4354gZ1;
        DS1 ds1;
        C2332Wk2 c2332Wk2;
        int i;
        DS1 ds12;
        ArrayList arrayList2;
        C6828qS1 c6828qS1;
        int f;
        int i2;
        int i3;
        ArrayList arrayList3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        VR1 vr1;
        VR1 vr12;
        VR1 vr13;
        int i9 = 1;
        this.p.setValue(z ? EnumC2230Vl0.O : EnumC2230Vl0.P);
        this.q.setValue(new C7891ui1(j));
        GD0 j3 = j();
        DS1 ds13 = this.a;
        ArrayList c = ds13.c(j3);
        int i10 = AbstractC3549dM0.a;
        C7621td1 c7621td1 = new C7621td1(6);
        int size = c.size();
        for (int i11 = 0; i11 < size; i11++) {
            c7621td1.d(i11, ((C2507Yc1) c.get(i11)).a);
        }
        C6828qS1 c6828qS12 = new C6828qS1(j, j2, j3, z, HO2.g(j2) ? null : e(), new F10(c7621td1, 8));
        int size2 = c.size();
        int i12 = 0;
        while (true) {
            arrayList = c6828qS12.h;
            if (i12 >= size2) {
                break;
            }
            C2507Yc1 c2507Yc1 = (C2507Yc1) c.get(i12);
            GD0 c2 = c2507Yc1.c();
            if (c2 == null || (c2332Wk2 = (C2332Wk2) c2507Yc1.c.a()) == null) {
                i = size2;
                i2 = i12;
                ds12 = ds13;
                arrayList2 = c;
                c6828qS1 = c6828qS12;
            } else {
                long t = c6828qS12.c.t(c2, 0L);
                long h = C7891ui1.h(c6828qS12.a, t);
                i = size2;
                long j4 = c6828qS12.b;
                long h2 = HO2.g(j4) ? 9205357640488583168L : C7891ui1.h(j4, t);
                long j5 = c2332Wk2.c;
                float f2 = (int) (j5 & 4294967295L);
                int i13 = C7891ui1.e(h) < 0.0f ? 1 : C7891ui1.e(h) > ((float) ((int) (j5 >> 32))) ? 3 : 2;
                int i14 = C7891ui1.f(h) < 0.0f ? 1 : C7891ui1.f(h) > f2 ? 3 : 2;
                boolean z2 = c6828qS12.d;
                ds12 = ds13;
                long j6 = c2507Yc1.a;
                WR1 wr1 = c6828qS12.e;
                if (z2) {
                    arrayList2 = c;
                    if (wr1 != null) {
                        vr13 = wr1.b;
                        c6828qS1 = c6828qS12;
                    } else {
                        c6828qS1 = c6828qS12;
                        vr13 = null;
                    }
                    f = HJ2.f(i13, i14, c6828qS1, j6, vr13);
                    i2 = i12;
                    i4 = i13;
                    i5 = i14;
                    arrayList3 = arrayList;
                    i6 = f;
                    i3 = i6;
                } else {
                    arrayList2 = c;
                    c6828qS1 = c6828qS12;
                    f = HJ2.f(i13, i14, c6828qS1, j6, wr1 != null ? wr1.a : null);
                    i2 = i12;
                    i3 = i14;
                    arrayList3 = arrayList;
                    i4 = f;
                    i5 = i4;
                    i6 = i13;
                }
                int f3 = ZY2.f(i13, i14);
                if (f3 == 2 || f3 != f) {
                    int length = c2332Wk2.a.a.N.length();
                    Comparator comparator = c6828qS1.f;
                    if (z2) {
                        int g = HJ2.g(h, c2332Wk2);
                        if (wr1 == null || (vr12 = wr1.b) == null) {
                            length = g;
                        } else {
                            int compare = ((F10) comparator).compare(Long.valueOf(vr12.c), Long.valueOf(j6));
                            if (compare < 0) {
                                length = 0;
                            } else if (compare <= 0) {
                                length = vr12.b;
                            }
                        }
                        i8 = length;
                        i7 = g;
                    } else {
                        int g2 = HJ2.g(h, c2332Wk2);
                        if (wr1 == null || (vr1 = wr1.a) == null) {
                            length = g2;
                        } else {
                            int compare2 = ((F10) comparator).compare(Long.valueOf(vr1.c), Long.valueOf(j6));
                            if (compare2 < 0) {
                                length = 0;
                            } else if (compare2 <= 0) {
                                length = vr1.b;
                            }
                        }
                        i7 = length;
                        i8 = g2;
                    }
                    int g3 = HO2.g(h2) ? -1 : HJ2.g(h2, c2332Wk2);
                    int i15 = c6828qS1.k + 2;
                    c6828qS1.k = i15;
                    SR1 sr1 = new SR1(j6, i15, i7, i8, g3, c2332Wk2);
                    c6828qS1.i = c6828qS1.a(c6828qS1.i, i4, i5);
                    c6828qS1.j = c6828qS1.a(c6828qS1.j, i6, i3);
                    c6828qS1.g.d(arrayList3.size(), j6);
                    arrayList3.add(sr1);
                }
                i9 = 1;
            }
            i12 = i2 + 1;
            size2 = i;
            c6828qS12 = c6828qS1;
            ds13 = ds12;
            c = arrayList2;
        }
        DS1 ds14 = ds13;
        C6828qS1 c6828qS13 = c6828qS12;
        int i16 = c6828qS13.k + i9;
        int size3 = arrayList.size();
        if (size3 == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size3 != i9) {
            int i17 = c6828qS13.i;
            int i18 = i17 == -1 ? i16 : i17;
            int i19 = c6828qS13.j;
            c4354gZ1 = new C2403Xc1(c6828qS13.g, arrayList, i18, i19 == -1 ? i16 : i19, c6828qS13.d, c6828qS13.e);
        } else {
            SR1 sr12 = (SR1) SK.h0(arrayList);
            int i20 = c6828qS13.i;
            int i21 = i20 == -1 ? i16 : i20;
            int i22 = c6828qS13.j;
            c4354gZ1 = new C4354gZ1(c6828qS13.d, i21, i22 == -1 ? i16 : i22, c6828qS13.e, sr12);
        }
        if (!c4354gZ1.g(this.r)) {
            return false;
        }
        WR1 a = xr1.a(c4354gZ1);
        if (!TX2.b(a, e())) {
            if (g()) {
                ds1 = ds14;
                ArrayList arrayList4 = ds1.b;
                int size4 = arrayList4.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size4) {
                        break;
                    }
                    if (((C2507Yc1) arrayList4.get(i23)).d().N.length() > 0) {
                        InterfaceC0259Cm0 interfaceC0259Cm0 = this.e;
                        if (interfaceC0259Cm0 != null) {
                            ((C7447sw1) interfaceC0259Cm0).a(9);
                        }
                    } else {
                        i23++;
                    }
                }
            } else {
                ds1 = ds14;
            }
            ds1.k.setValue(c4354gZ1.h(a));
            this.d.l(a);
        }
        this.r = c4354gZ1;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ea  */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        InterfaceC6905ql2 interfaceC6905ql2;
        GD0 gd0;
        InterfaceC6905ql2 interfaceC6905ql22;
        WF1 wf1;
        WF1 wf12;
        int i;
        WF1 wf13;
        ArrayList arrayList;
        InterfaceC6905ql2 interfaceC6905ql23;
        GD0 c;
        int[] iArr;
        C2507Yc1 c2507Yc1;
        WF1 wf14;
        WF1 b;
        WF1 b2;
        if (!d() || (interfaceC6905ql2 = this.g) == null) {
            return;
        }
        int i2 = 1;
        if (!this.s || !g()) {
            C6366oc c6366oc = (C6366oc) interfaceC6905ql2;
            if (c6366oc.d == 1) {
                c6366oc.d = 2;
                ActionMode actionMode = c6366oc.b;
                if (actionMode != null) {
                    actionMode.finish();
                }
                c6366oc.b = null;
                return;
            }
            return;
        }
        if (e() != null && (gd0 = this.k) != null && gd0.I()) {
            GD0 j = j();
            DS1 ds1 = this.a;
            ArrayList c2 = ds1.c(j);
            ArrayList arrayList2 = new ArrayList(c2.size());
            int size = c2.size();
            for (int i3 = 0; i3 < size; i3++) {
                C2507Yc1 c2507Yc12 = (C2507Yc1) c2.get(i3);
                WR1 wr1 = (WR1) ds1.a().e(c2507Yc12.a);
                C1727Qp1 c1727Qp1 = wr1 != null ? new C1727Qp1(c2507Yc12, wr1) : null;
                if (c1727Qp1 != null) {
                    arrayList2.add(c1727Qp1);
                }
            }
            int size2 = arrayList2.size();
            ArrayList arrayList3 = arrayList2;
            arrayList3 = arrayList2;
            if (size2 != 0 && size2 != 1) {
                arrayList3 = TK.m(SK.K(arrayList2), SK.S(arrayList2));
            }
            if (!arrayList3.isEmpty()) {
                boolean isEmpty = arrayList3.isEmpty();
                WF1 wf15 = AbstractC3312cP2.a;
                if (isEmpty) {
                    wf1 = wf15;
                    wf12 = wf1;
                    interfaceC6905ql22 = interfaceC6905ql2;
                } else {
                    int size3 = arrayList3.size();
                    float f = Float.NEGATIVE_INFINITY;
                    int i4 = 0;
                    float f2 = Float.POSITIVE_INFINITY;
                    float f3 = Float.POSITIVE_INFINITY;
                    float f4 = Float.NEGATIVE_INFINITY;
                    ArrayList arrayList4 = arrayList3;
                    while (i4 < size3) {
                        C1727Qp1 c1727Qp12 = (C1727Qp1) arrayList4.get(i4);
                        C2507Yc1 c2507Yc13 = (C2507Yc1) c1727Qp12.N;
                        WR1 wr12 = (WR1) c1727Qp12.O;
                        int i5 = wr12.a.b;
                        int i6 = wr12.b.b;
                        if (i5 == i6 || (c = c2507Yc13.c()) == null) {
                            i = size3;
                            wf13 = wf15;
                            arrayList = arrayList4;
                            interfaceC6905ql23 = interfaceC6905ql2;
                        } else {
                            i = size3;
                            int min = Math.min(i5, i6);
                            int max = Math.max(i5, i6) - i2;
                            if (min == max) {
                                iArr = new int[i2];
                                iArr[0] = min;
                                arrayList = arrayList4;
                            } else {
                                arrayList = arrayList4;
                                iArr = new int[]{min, max};
                            }
                            int length = iArr.length;
                            interfaceC6905ql23 = interfaceC6905ql2;
                            float f5 = Float.POSITIVE_INFINITY;
                            float f6 = Float.POSITIVE_INFINITY;
                            float f7 = Float.NEGATIVE_INFINITY;
                            float f8 = Float.NEGATIVE_INFINITY;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = length;
                                int i9 = iArr[i7];
                                int[] iArr2 = iArr;
                                C2332Wk2 c2332Wk2 = (C2332Wk2) c2507Yc13.c.a();
                                WF1 wf16 = WF1.e;
                                if (c2332Wk2 == null) {
                                    wf14 = wf15;
                                    c2507Yc1 = c2507Yc13;
                                } else {
                                    c2507Yc1 = c2507Yc13;
                                    int length2 = c2332Wk2.a.a.N.length();
                                    wf14 = wf15;
                                    if (length2 >= 1) {
                                        b = c2332Wk2.b(BU2.l(i9, 0, length2 - 1));
                                        f5 = Math.min(f5, b.a);
                                        f6 = Math.min(f6, b.b);
                                        f7 = Math.max(f7, b.c);
                                        f8 = Math.max(f8, b.d);
                                        i7++;
                                        length = i8;
                                        iArr = iArr2;
                                        c2507Yc13 = c2507Yc1;
                                        wf15 = wf14;
                                    }
                                }
                                b = wf16;
                                f5 = Math.min(f5, b.a);
                                f6 = Math.min(f6, b.b);
                                f7 = Math.max(f7, b.c);
                                f8 = Math.max(f8, b.d);
                                i7++;
                                length = i8;
                                iArr = iArr2;
                                c2507Yc13 = c2507Yc1;
                                wf15 = wf14;
                            }
                            wf13 = wf15;
                            long a = HO2.a(f5, f6);
                            long a2 = HO2.a(f7, f8);
                            long t = gd0.t(c, a);
                            long t2 = gd0.t(c, a2);
                            f2 = Math.min(f2, C7891ui1.e(t));
                            f3 = Math.min(f3, C7891ui1.f(t));
                            f4 = Math.max(f4, C7891ui1.e(t2));
                            f = Math.max(f, C7891ui1.f(t2));
                        }
                        i4++;
                        size3 = i;
                        arrayList4 = arrayList;
                        interfaceC6905ql2 = interfaceC6905ql23;
                        wf15 = wf13;
                        i2 = 1;
                    }
                    interfaceC6905ql22 = interfaceC6905ql2;
                    wf1 = new WF1(f2, f3, f4, f);
                    wf12 = wf15;
                }
                if (!wf1.equals(wf12)) {
                    WF1 h = AbstractC3312cP2.i(gd0).h(wf1);
                    if (h.g() >= 0.0f && h.d() >= 0.0f) {
                        WF1 l = h.l(gd0.W(0L));
                        b2 = WF1.b(l, 0.0f, 0.0f, (AbstractC6328oS1.b * 4) + l.d, 7);
                        if (b2 == null) {
                            return;
                        }
                        ((C6366oc) interfaceC6905ql22).a(b2, h() ? new T9(0, this, C8827yS1.class, "toolbarCopy", "toolbarCopy()V", 0, 9) : null, null, null, f() ? null : new T9(0, this, C8827yS1.class, "selectAll", "selectAll$foundation_release()V", 0, 10));
                        return;
                    }
                }
                b2 = null;
                if (b2 == null) {
                }
            }
        }
        interfaceC6905ql22 = interfaceC6905ql2;
        b2 = null;
        if (b2 == null) {
        }
    }
}
