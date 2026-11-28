package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: sg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7383sg1 extends C2253Vr {
    public final AbstractC0112Bb1 b;
    public final C0759Hh0 c;
    public final C6553pM0 d;
    public AbstractC8883yg1 e;
    public HA1 f;
    public boolean g;
    public boolean h;
    public boolean i;

    /* JADX WARN: Type inference failed for: r3v1, types: [Hh0, java.lang.Object] */
    public C7383sg1(AbstractC0112Bb1 abstractC0112Bb1) {
        super(1);
        this.b = abstractC0112Bb1;
        ?? obj = new Object();
        obj.b = new long[2];
        this.c = obj;
        this.d = new C6553pM0(2);
        this.h = true;
        this.i = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // defpackage.C2253Vr
    public final boolean a(C6553pM0 c6553pM0, GD0 gd0, C4862ib c4862ib, boolean z) {
        C6553pM0 c6553pM02;
        C0759Hh0 c0759Hh0;
        Object obj;
        boolean z2;
        boolean z3;
        boolean z4;
        HA1 ha1;
        boolean z5;
        int i;
        int i2;
        int i3;
        long j;
        List list;
        boolean a = super.a(c6553pM0, gd0, c4862ib, z);
        AbstractC9091zW abstractC9091zW = this.b;
        if (!abstractC9091zW.Z) {
            return true;
        }
        ?? r8 = 0;
        while (abstractC9091zW != 0) {
            if (abstractC9091zW instanceof RA1) {
                this.e = AbstractC4793iJ2.e((RA1) abstractC9091zW, 16);
            } else if ((abstractC9091zW.P & 16) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                AbstractC0112Bb1 abstractC0112Bb1 = abstractC9091zW.b0;
                int i4 = 0;
                abstractC9091zW = abstractC9091zW;
                r8 = r8;
                while (abstractC0112Bb1 != null) {
                    if ((abstractC0112Bb1.P & 16) != 0) {
                        i4++;
                        r8 = r8;
                        if (i4 == 1) {
                            abstractC9091zW = abstractC0112Bb1;
                        } else {
                            if (r8 == 0) {
                                r8 = new C2199Vd1(new AbstractC0112Bb1[16]);
                            }
                            if (abstractC9091zW != 0) {
                                r8.c(abstractC9091zW);
                                abstractC9091zW = 0;
                            }
                            r8.c(abstractC0112Bb1);
                        }
                    }
                    abstractC0112Bb1 = abstractC0112Bb1.S;
                    abstractC9091zW = abstractC9091zW;
                    r8 = r8;
                }
                if (i4 == 1) {
                }
            }
            abstractC9091zW = AbstractC4793iJ2.b(r8);
        }
        int e = c6553pM0.e();
        int i5 = 0;
        while (true) {
            c6553pM02 = this.d;
            c0759Hh0 = this.c;
            if (i5 >= e) {
                break;
            }
            long b = c6553pM0.b(i5);
            OA1 oa1 = (OA1) c6553pM0.f(i5);
            if (c0759Hh0.b(b)) {
                long j2 = oa1.g;
                if (C7891ui1.g(j2)) {
                    long j3 = oa1.c;
                    if (C7891ui1.g(j3)) {
                        List list2 = oa1.k;
                        H30 h30 = H30.N;
                        if (list2 == null) {
                            list2 = h30;
                        }
                        ArrayList arrayList = new ArrayList(list2.size());
                        List list3 = oa1.k;
                        i = e;
                        if (list3 == null) {
                            list3 = h30;
                        }
                        int size = list3.size();
                        z5 = a;
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            C7410sn0 c7410sn0 = (C7410sn0) list3.get(i6);
                            long j4 = b;
                            long j5 = c7410sn0.b;
                            if (C7891ui1.g(j5)) {
                                list = list3;
                                i3 = i5;
                                j = j3;
                                arrayList.add(new C7410sn0(c7410sn0.a, this.e.h1(gd0, j5), c7410sn0.c));
                            } else {
                                i3 = i5;
                                j = j3;
                                list = list3;
                            }
                            i6++;
                            i5 = i3;
                            list3 = list;
                            size = i7;
                            j3 = j;
                            b = j4;
                        }
                        i2 = i5;
                        OA1 oa12 = new OA1(oa1.a, oa1.b, this.e.h1(gd0, j3), oa1.d, oa1.e, oa1.f, this.e.h1(gd0, j2), oa1.h, oa1.i, arrayList, oa1.j, oa1.l);
                        oa12.m = oa1.m;
                        c6553pM02.c(b, oa12);
                        i5 = i2 + 1;
                        e = i;
                        a = z5;
                    }
                }
            }
            z5 = a;
            i = e;
            i2 = i5;
            i5 = i2 + 1;
            e = i;
            a = z5;
        }
        boolean z6 = a;
        if (c6553pM02.e() == 0) {
            c0759Hh0.a = 0;
            this.a.h();
            return true;
        }
        for (int i8 = c0759Hh0.a - 1; -1 < i8; i8--) {
            long j6 = c0759Hh0.b[i8];
            if (c6553pM0.N) {
                int i9 = c6553pM0.Q;
                long[] jArr = c6553pM0.O;
                Object[] objArr = c6553pM0.P;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    Object obj2 = objArr[i11];
                    if (obj2 != AbstractC5297kK2.a) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr[i10] = obj2;
                            objArr[i11] = null;
                        }
                        i10++;
                    }
                }
                c6553pM0.N = false;
                c6553pM0.Q = i10;
            }
            if (AbstractC3539dJ2.b(c6553pM0.O, c6553pM0.Q, j6) < 0) {
                c0759Hh0.d(i8);
            }
        }
        ArrayList arrayList2 = new ArrayList(c6553pM02.e());
        int e2 = c6553pM02.e();
        for (int i12 = 0; i12 < e2; i12++) {
            arrayList2.add(c6553pM02.f(i12));
        }
        HA1 ha12 = new HA1(arrayList2, c4862ib);
        int size2 = arrayList2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i13);
            if (c4862ib.g(((OA1) obj).a)) {
                break;
            }
            i13++;
        }
        OA1 oa13 = (OA1) obj;
        if (oa13 != null) {
            boolean z7 = oa13.d;
            if (z) {
                z2 = false;
                if (!this.h && (z7 || oa13.h)) {
                    boolean f = AbstractC2827aT2.f(oa13, this.e.P);
                    z3 = true;
                    this.h = !f;
                    if (this.h == this.g && (AbstractC3579dT2.c(ha12.d, 3) || AbstractC3579dT2.c(ha12.d, 4) || AbstractC3579dT2.c(ha12.d, 5))) {
                        ha12.d = this.h ? 4 : 5;
                    } else if (!AbstractC3579dT2.c(ha12.d, 4) && this.g && !this.i) {
                        ha12.d = 3;
                    } else if (AbstractC3579dT2.c(ha12.d, 5) && this.h && z7) {
                        ha12.d = 3;
                    }
                }
            } else {
                z2 = false;
                this.h = false;
            }
            z3 = true;
            if (this.h == this.g) {
            }
            if (!AbstractC3579dT2.c(ha12.d, 4)) {
            }
            if (AbstractC3579dT2.c(ha12.d, 5)) {
                ha12.d = 3;
            }
        } else {
            z2 = false;
            z3 = true;
        }
        if (!z6 && AbstractC3579dT2.c(ha12.d, 3) && (ha1 = this.f) != null) {
            ?? r1 = ha1.a;
            int size3 = r1.size();
            ?? r5 = ha12.a;
            if (size3 == r5.size()) {
                int size4 = r5.size();
                for (?? r7 = z2; r7 < size4; r7++) {
                    if (C7891ui1.c(((OA1) r1.get(r7)).c, ((OA1) r5.get(r7)).c)) {
                    }
                }
                z4 = z2;
                this.f = ha12;
                return z4;
            }
        }
        z4 = z3;
        this.f = ha12;
        return z4;
    }

    @Override // defpackage.C2253Vr
    public final void c(C4862ib c4862ib) {
        super.c(c4862ib);
        HA1 ha1 = this.f;
        if (ha1 == null) {
            return;
        }
        this.g = this.h;
        List list = ha1.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            OA1 oa1 = (OA1) list.get(i);
            boolean z = !oa1.d;
            long j = oa1.a;
            boolean z2 = !c4862ib.g(j);
            boolean z3 = !this.h;
            if ((z && z2) || (z && z3)) {
                C0759Hh0 c0759Hh0 = this.c;
                int i2 = c0759Hh0.a;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        break;
                    }
                    if (j == c0759Hh0.b[i3]) {
                        c0759Hh0.d(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        this.h = false;
        this.i = AbstractC3579dT2.c(ha1.d, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Vd1] */
    public final void f() {
        C2199Vd1 c2199Vd1 = this.a;
        int i = c2199Vd1.P;
        if (i > 0) {
            Object[] objArr = c2199Vd1.N;
            int i2 = 0;
            do {
                ((C7383sg1) objArr[i2]).f();
                i2++;
            } while (i2 < i);
        }
        AbstractC9091zW abstractC9091zW = this.b;
        ?? r4 = 0;
        while (abstractC9091zW != 0) {
            if (abstractC9091zW instanceof RA1) {
                ((RA1) abstractC9091zW).m0();
            } else if ((abstractC9091zW.P & 16) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                AbstractC0112Bb1 abstractC0112Bb1 = abstractC9091zW.b0;
                int i3 = 0;
                abstractC9091zW = abstractC9091zW;
                r4 = r4;
                while (abstractC0112Bb1 != null) {
                    if ((abstractC0112Bb1.P & 16) != 0) {
                        i3++;
                        r4 = r4;
                        if (i3 == 1) {
                            abstractC9091zW = abstractC0112Bb1;
                        } else {
                            if (r4 == 0) {
                                r4 = new C2199Vd1(new AbstractC0112Bb1[16]);
                            }
                            if (abstractC9091zW != 0) {
                                r4.c(abstractC9091zW);
                                abstractC9091zW = 0;
                            }
                            r4.c(abstractC0112Bb1);
                        }
                    }
                    abstractC0112Bb1 = abstractC0112Bb1.S;
                    abstractC9091zW = abstractC9091zW;
                    r4 = r4;
                }
                if (i3 == 1) {
                }
            }
            abstractC9091zW = AbstractC4793iJ2.b(r4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x008c A[LOOP:0: B:8:0x008a->B:9:0x008c, LOOP_END] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(C4862ib c4862ib) {
        C2199Vd1 c2199Vd1;
        int i;
        int i2;
        int i3;
        C6553pM0 c6553pM0 = this.d;
        boolean z = true;
        if (!(c6553pM0.e() == 0)) {
            AbstractC0112Bb1 abstractC0112Bb1 = this.b;
            if (abstractC0112Bb1.Z) {
                HA1 ha1 = this.f;
                long j = this.e.P;
                AbstractC9091zW abstractC9091zW = abstractC0112Bb1;
                ?? r9 = 0;
                while (abstractC9091zW != 0) {
                    if (abstractC9091zW instanceof RA1) {
                        ((RA1) abstractC9091zW).K(ha1, IA1.P, j);
                    } else if ((abstractC9091zW.P & 16) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                        AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0;
                        int i4 = 0;
                        abstractC9091zW = abstractC9091zW;
                        r9 = r9;
                        while (abstractC0112Bb12 != null) {
                            if ((abstractC0112Bb12.P & 16) != 0) {
                                i4++;
                                r9 = r9;
                                if (i4 == 1) {
                                    abstractC9091zW = abstractC0112Bb12;
                                } else {
                                    if (r9 == 0) {
                                        r9 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                    }
                                    if (abstractC9091zW != 0) {
                                        r9.c(abstractC9091zW);
                                        abstractC9091zW = 0;
                                    }
                                    r9.c(abstractC0112Bb12);
                                }
                            }
                            abstractC0112Bb12 = abstractC0112Bb12.S;
                            abstractC9091zW = abstractC9091zW;
                            r9 = r9;
                        }
                        if (i4 == 1) {
                        }
                    }
                    abstractC9091zW = AbstractC4793iJ2.b(r9);
                }
                if (abstractC0112Bb1.Z && (i = (c2199Vd1 = this.a).P) > 0) {
                    Object[] objArr = c2199Vd1.N;
                    int i5 = 0;
                    do {
                        ((C7383sg1) objArr[i5]).g(c4862ib);
                        i5++;
                    } while (i5 < i);
                }
                c(c4862ib);
                i2 = c6553pM0.Q;
                Object[] objArr2 = c6553pM0.P;
                for (i3 = 0; i3 < i2; i3++) {
                    objArr2[i3] = null;
                }
                c6553pM0.Q = 0;
                c6553pM0.N = false;
                this.e = null;
                return z;
            }
        }
        z = false;
        c(c4862ib);
        i2 = c6553pM0.Q;
        Object[] objArr22 = c6553pM0.P;
        while (i3 < i2) {
        }
        c6553pM0.Q = 0;
        c6553pM0.N = false;
        this.e = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean h(C4862ib c4862ib, boolean z) {
        C2199Vd1 c2199Vd1;
        int i;
        if (this.d.e() == 0) {
            return false;
        }
        AbstractC9091zW abstractC9091zW = this.b;
        if (!abstractC9091zW.Z) {
            return false;
        }
        HA1 ha1 = this.f;
        long j = this.e.P;
        AbstractC9091zW abstractC9091zW2 = abstractC9091zW;
        ?? r8 = 0;
        while (abstractC9091zW2 != 0) {
            if (abstractC9091zW2 instanceof RA1) {
                ((RA1) abstractC9091zW2).K(ha1, IA1.N, j);
            } else if ((abstractC9091zW2.P & 16) != 0 && (abstractC9091zW2 instanceof AbstractC9091zW)) {
                AbstractC0112Bb1 abstractC0112Bb1 = abstractC9091zW2.b0;
                int i2 = 0;
                abstractC9091zW2 = abstractC9091zW2;
                r8 = r8;
                while (abstractC0112Bb1 != null) {
                    if ((abstractC0112Bb1.P & 16) != 0) {
                        i2++;
                        r8 = r8;
                        if (i2 == 1) {
                            abstractC9091zW2 = abstractC0112Bb1;
                        } else {
                            if (r8 == 0) {
                                r8 = new C2199Vd1(new AbstractC0112Bb1[16]);
                            }
                            if (abstractC9091zW2 != 0) {
                                r8.c(abstractC9091zW2);
                                abstractC9091zW2 = 0;
                            }
                            r8.c(abstractC0112Bb1);
                        }
                    }
                    abstractC0112Bb1 = abstractC0112Bb1.S;
                    abstractC9091zW2 = abstractC9091zW2;
                    r8 = r8;
                }
                if (i2 == 1) {
                }
            }
            abstractC9091zW2 = AbstractC4793iJ2.b(r8);
        }
        if (abstractC9091zW.Z && (i = (c2199Vd1 = this.a).P) > 0) {
            Object[] objArr = c2199Vd1.N;
            int i3 = 0;
            do {
                ((C7383sg1) objArr[i3]).h(c4862ib, z);
                i3++;
            } while (i3 < i);
        }
        if (abstractC9091zW.Z) {
            ?? r14 = 0;
            while (abstractC9091zW != 0) {
                if (abstractC9091zW instanceof RA1) {
                    ((RA1) abstractC9091zW).K(ha1, IA1.O, j);
                } else if ((abstractC9091zW.P & 16) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                    AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0;
                    int i4 = 0;
                    abstractC9091zW = abstractC9091zW;
                    r14 = r14;
                    while (abstractC0112Bb12 != null) {
                        if ((abstractC0112Bb12.P & 16) != 0) {
                            i4++;
                            r14 = r14;
                            if (i4 == 1) {
                                abstractC9091zW = abstractC0112Bb12;
                            } else {
                                if (r14 == 0) {
                                    r14 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                }
                                if (abstractC9091zW != 0) {
                                    r14.c(abstractC9091zW);
                                    abstractC9091zW = 0;
                                }
                                r14.c(abstractC0112Bb12);
                            }
                        }
                        abstractC0112Bb12 = abstractC0112Bb12.S;
                        abstractC9091zW = abstractC9091zW;
                        r14 = r14;
                    }
                    if (i4 == 1) {
                    }
                }
                abstractC9091zW = AbstractC4793iJ2.b(r14);
            }
        }
        return true;
    }

    public final void i(long j, C9121zd1 c9121zd1) {
        C0759Hh0 c0759Hh0 = this.c;
        int i = 0;
        if (c0759Hh0.b(j) && c9121zd1.b(this) < 0) {
            int i2 = c0759Hh0.a;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                if (j == c0759Hh0.b[i3]) {
                    c0759Hh0.d(i3);
                    break;
                }
                i3++;
            }
            this.d.d(j);
        }
        C2199Vd1 c2199Vd1 = this.a;
        int i4 = c2199Vd1.P;
        if (i4 > 0) {
            Object[] objArr = c2199Vd1.N;
            do {
                ((C7383sg1) objArr[i]).i(j, c9121zd1);
                i++;
            } while (i < i4);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.b + ", children=" + this.a + ", pointerIds=" + this.c + ')';
    }
}
