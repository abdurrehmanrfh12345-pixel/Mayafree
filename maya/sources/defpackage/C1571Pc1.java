package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: Pc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1571Pc1 implements I61 {
    public final C7616tc0 a;

    public C1571Pc1(C7616tc0 c7616tc0) {
        this.a = c7616tc0;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [Kf0, jD0] */
    /* JADX WARN: Type inference failed for: r3v5, types: [Kf0, jD0] */
    @Override // defpackage.I61
    public final int a(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        ArrayList e = AbstractC9107za.e(interfaceC5459kz0);
        C7616tc0 c7616tc0 = this.a;
        c7616tc0.getClass();
        List list2 = (List) SK.N(1, e);
        F61 f61 = list2 != null ? (F61) SK.M(list2) : null;
        List list3 = (List) SK.N(2, e);
        c7616tc0.h.b(f61, list3 != null ? (F61) SK.M(list3) : null, I03.b(i, 0, 13));
        List list4 = (List) SK.M(e);
        if (list4 == null) {
            list4 = H30.N;
        }
        return (int) (AbstractC6617pc0.b(list4, c7616tc0.k, c7616tc0.j, i, interfaceC5459kz0.T(c7616tc0.c), interfaceC5459kz0.T(c7616tc0.e), c7616tc0.f, c7616tc0.g, c7616tc0.h) >> 32);
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [Kf0, jD0] */
    @Override // defpackage.I61
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        ArrayList e = AbstractC9107za.e(interfaceC5459kz0);
        C7616tc0 c7616tc0 = this.a;
        c7616tc0.getClass();
        List list2 = (List) SK.N(1, e);
        F61 f61 = list2 != null ? (F61) SK.M(list2) : null;
        List list3 = (List) SK.N(2, e);
        c7616tc0.h.b(f61, list3 != null ? (F61) SK.M(list3) : null, I03.b(0, i, 7));
        List list4 = (List) SK.M(e);
        if (list4 == null) {
            list4 = H30.N;
        }
        int T = interfaceC5459kz0.T(c7616tc0.c);
        ?? r1 = c7616tc0.i;
        int size = list4.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < size) {
            int intValue = ((Number) r1.i((F61) list4.get(i2), Integer.valueOf(i2), Integer.valueOf(i))).intValue() + T;
            int i6 = i2 + 1;
            if (i6 - i4 == c7616tc0.f || i6 == list4.size()) {
                i3 = Math.max(i3, (i5 + intValue) - T);
                i4 = i2;
                i5 = 0;
            } else {
                i5 += intValue;
            }
            i2 = i6;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1571Pc1) && TX2.b(this.a, ((C1571Pc1) obj).a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        F61 f61;
        int i;
        C2199Vd1 c2199Vd1;
        I30 i30;
        C7454sy0 c7454sy0;
        AbstractC8693xv1 abstractC8693xv1;
        C7616tc0 c7616tc0;
        F61 f612;
        Iterator it;
        AbstractC8693xv1 abstractC8693xv12;
        C7454sy0 c7454sy02;
        Integer num;
        C7454sy0 c7454sy03;
        Iterator it2;
        int i2;
        C6372od1 c6372od1;
        int i3;
        C5617lc0 c5617lc0;
        long a;
        AbstractC8693xv1 abstractC8693xv13;
        long a2;
        AbstractC8693xv1 abstractC8693xv14;
        ArrayList e = AbstractC9107za.e(k61);
        C7616tc0 c7616tc02 = this.a;
        int i4 = c7616tc02.g;
        I30 i302 = I30.N;
        if (i4 != 0 && c7616tc02.f != 0 && !e.isEmpty()) {
            int h = JQ.h(j);
            C7116rc0 c7116rc0 = c7616tc02.h;
            if (h != 0 || c7116rc0.a == 1) {
                List list2 = (List) SK.K(e);
                if (list2.isEmpty()) {
                    return k61.o(0, 0, i302, C5501l90.c0);
                }
                List list3 = (List) SK.N(1, e);
                F61 f613 = list3 != null ? (F61) SK.M(list3) : null;
                List list4 = (List) SK.N(2, e);
                F61 f614 = list4 != null ? (F61) SK.M(list4) : null;
                list2.size();
                c7116rc0.getClass();
                long n = AbstractC7070rQ2.n(AbstractC7070rQ2.f(10, AbstractC7070rQ2.e(1, j)));
                if (f613 != null) {
                    AbstractC6617pc0.c(f613, c7616tc02, n, new C6867qc0(c7116rc0, c7616tc02, 0));
                    c7116rc0.d = f613;
                }
                if (f614 != null) {
                    AbstractC6617pc0.c(f614, c7616tc02, n, new C6867qc0(c7116rc0, c7616tc02, 1));
                    c7116rc0.f = f614;
                }
                Iterator it3 = list2.iterator();
                long e2 = AbstractC7070rQ2.e(1, j);
                C2199Vd1 c2199Vd12 = new C2199Vd1(new J61[16]);
                int i5 = JQ.i(e2);
                int k = JQ.k(e2);
                int h2 = JQ.h(e2);
                C6622pd1 c6622pd1 = AbstractC8204vy0.a;
                C6622pd1 c6622pd12 = new C6622pd1();
                ArrayList arrayList = new ArrayList();
                int ceil = (int) Math.ceil(k61.B(c7616tc02.c));
                int ceil2 = (int) Math.ceil(k61.B(c7616tc02.e));
                long a3 = I03.a(0, i5, 0, h2);
                long n2 = AbstractC7070rQ2.n(AbstractC7070rQ2.f(14, a3));
                if (it3.hasNext()) {
                    QT qt = AbstractC6617pc0.a;
                    try {
                        f61 = (F61) it3.next();
                    } catch (IndexOutOfBoundsException unused) {
                        f61 = null;
                    }
                    i = k;
                } else {
                    i = k;
                    f61 = null;
                }
                if (f61 != null) {
                    if (TX2.f(TX2.e(f61)) == 0.0f) {
                        TX2.e(f61);
                        abstractC8693xv14 = f61.b(n2);
                        c2199Vd1 = c2199Vd12;
                        i30 = i302;
                        a2 = C7454sy0.a(abstractC8693xv14.m0(), abstractC8693xv14.l0());
                    } else {
                        c2199Vd1 = c2199Vd12;
                        QT qt2 = AbstractC6617pc0.a;
                        int X = f61.X(Reader.READ_DONE);
                        i30 = i302;
                        a2 = C7454sy0.a(X, f61.i0(X));
                        abstractC8693xv14 = null;
                    }
                    c7454sy0 = new C7454sy0(a2);
                    abstractC8693xv1 = abstractC8693xv14;
                } else {
                    c2199Vd1 = c2199Vd12;
                    i30 = i302;
                    c7454sy0 = null;
                    abstractC8693xv1 = null;
                }
                long j2 = a3;
                Integer valueOf = c7454sy0 != null ? Integer.valueOf((int) (c7454sy0.a >> 32)) : null;
                Integer valueOf2 = c7454sy0 != null ? Integer.valueOf((int) (c7454sy0.a & 4294967295L)) : null;
                C6372od1 c6372od12 = new C6372od1();
                C6372od1 c6372od13 = new C6372od1();
                F61 f615 = f61;
                Integer num2 = valueOf;
                int i6 = c7616tc02.f;
                AbstractC8693xv1 abstractC8693xv15 = abstractC8693xv1;
                C7116rc0 c7116rc02 = c7616tc02.h;
                Integer num3 = valueOf2;
                C6358oa c6358oa = new C6358oa(i6, c7116rc02, e2, c7616tc02.g, ceil, ceil2);
                C8893yj b = c6358oa.b(it3.hasNext(), 0, C7454sy0.a(i5, h2), c7454sy0, 0, 0, 0, false, false);
                C5617lc0 a4 = b.b ? c6358oa.a(b, c7454sy0 != null, -1, 0, i5, 0) : null;
                int i7 = i5;
                C8893yj c8893yj = b;
                C7616tc0 c7616tc03 = c7616tc02;
                F61 f616 = f615;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = i;
                C5617lc0 c5617lc02 = a4;
                C6372od1 c6372od14 = c6372od12;
                AbstractC8693xv1 abstractC8693xv16 = abstractC8693xv15;
                int i13 = 0;
                int i14 = 0;
                while (!c8893yj.b && f616 != null) {
                    int intValue = num2.intValue();
                    C6372od1 c6372od15 = c6372od13;
                    int intValue2 = num3.intValue();
                    int i15 = i5;
                    int i16 = i8 + intValue;
                    i13 = Math.max(i13, intValue2);
                    int i17 = i7 - intValue;
                    int i18 = i14 + 1;
                    c7116rc02.getClass();
                    arrayList.add(f616);
                    c6622pd12.i(i14, abstractC8693xv16);
                    int i19 = i18 - i9;
                    if (it3.hasNext()) {
                        QT qt3 = AbstractC6617pc0.a;
                        try {
                            f612 = (F61) it3.next();
                        } catch (IndexOutOfBoundsException unused2) {
                            f612 = null;
                        }
                        f616 = f612;
                    } else {
                        f616 = null;
                    }
                    if (f616 != null) {
                        if (TX2.f(TX2.e(f616)) == 0.0f) {
                            TX2.e(f616);
                            AbstractC8693xv1 b2 = f616.b(n2);
                            it = it3;
                            abstractC8693xv13 = b2;
                            a = C7454sy0.a(b2.m0(), b2.l0());
                        } else {
                            QT qt4 = AbstractC6617pc0.a;
                            int X2 = f616.X(Reader.READ_DONE);
                            it = it3;
                            a = C7454sy0.a(X2, f616.i0(X2));
                            abstractC8693xv13 = null;
                        }
                        c7454sy02 = new C7454sy0(a);
                        abstractC8693xv12 = abstractC8693xv13;
                    } else {
                        it = it3;
                        abstractC8693xv12 = null;
                        c7454sy02 = null;
                    }
                    AbstractC8693xv1 abstractC8693xv17 = abstractC8693xv12;
                    Integer valueOf3 = c7454sy02 != null ? Integer.valueOf(((int) (c7454sy02.a >> 32)) + ceil) : null;
                    long j3 = n2;
                    Integer valueOf4 = c7454sy02 != null ? Integer.valueOf((int) (c7454sy02.a & 4294967295L)) : null;
                    boolean hasNext = it.hasNext();
                    long a5 = C7454sy0.a(i17, h2);
                    if (c7454sy02 == null) {
                        num = valueOf4;
                        c7454sy03 = null;
                    } else {
                        num = valueOf4;
                        c7454sy03 = new C7454sy0(C7454sy0.a(valueOf3.intValue(), valueOf4.intValue()));
                    }
                    C8893yj b3 = c6358oa.b(hasNext, i19, a5, c7454sy03, i11, i10, i13, false, false);
                    if (b3.a) {
                        i3 = i15;
                        int min = Math.min(Math.max(i12, i16), i3);
                        int i20 = i10 + i13;
                        C5617lc0 a6 = c6358oa.a(b3, c7454sy02 != null, i11, i20, i17, i19);
                        c6372od15.a(i13);
                        int i21 = (h2 - i20) - ceil2;
                        C6372od1 c6372od16 = c6372od14;
                        c6372od16.a(i18);
                        i11++;
                        i9 = i18;
                        num2 = valueOf3 != null ? Integer.valueOf(valueOf3.intValue() - ceil) : null;
                        c5617lc0 = a6;
                        i10 = i20 + ceil2;
                        it2 = it;
                        c6372od1 = c6372od16;
                        i2 = 0;
                        i12 = min;
                        c6372od13 = c6372od15;
                        h2 = i21;
                        i17 = i3;
                        i13 = 0;
                    } else {
                        it2 = it;
                        i2 = i16;
                        c6372od13 = c6372od15;
                        c6372od1 = c6372od14;
                        i3 = i15;
                        num2 = valueOf3;
                        c5617lc0 = c5617lc02;
                    }
                    c5617lc02 = c5617lc0;
                    c6372od14 = c6372od1;
                    i8 = i2;
                    abstractC8693xv16 = abstractC8693xv17;
                    num3 = num;
                    i14 = i18;
                    i5 = i3;
                    n2 = j3;
                    int i22 = i17;
                    c8893yj = b3;
                    it3 = it2;
                    i7 = i22;
                }
                C6372od1 c6372od17 = c6372od14;
                if (c5617lc02 != null) {
                    C5617lc0 c5617lc03 = c5617lc02;
                    arrayList.add(c5617lc03.a);
                    c6622pd12.i(arrayList.size() - 1, c5617lc03.b);
                    int i23 = c6372od17.b - 1;
                    boolean z = c5617lc03.d;
                    long j4 = c5617lc03.c;
                    if (z) {
                        c6372od13.e(i23, Math.max(c6372od13.c(i23), (int) (j4 & 4294967295L)));
                        int i24 = c6372od17.b;
                        if (i24 == 0) {
                            throw new NoSuchElementException("IntList is empty.");
                        }
                        c6372od17.e(i23, c6372od17.a[i24 - 1] + 1);
                    } else {
                        c6372od13.a((int) (j4 & 4294967295L));
                        int i25 = c6372od17.b;
                        if (i25 == 0) {
                            throw new NoSuchElementException("IntList is empty.");
                        }
                        c6372od17.a(c6372od17.a[i25 - 1] + 1);
                    }
                }
                int size = arrayList.size();
                AbstractC8693xv1[] abstractC8693xv1Arr = new AbstractC8693xv1[size];
                for (int i26 = 0; i26 < size; i26++) {
                    abstractC8693xv1Arr[i26] = c6622pd12.f(i26);
                }
                int i27 = c6372od17.b;
                int[] iArr = new int[i27];
                for (int i28 = 0; i28 < i27; i28++) {
                    iArr[i28] = 0;
                }
                int i29 = 0;
                int i31 = c6372od17.b;
                int[] iArr2 = new int[i31];
                int i32 = 0;
                while (i32 < i31) {
                    iArr2[i32] = i29;
                    i32++;
                    i29 = 0;
                }
                int[] iArr3 = c6372od17.a;
                int i33 = c6372od17.b;
                int i34 = i12;
                int i35 = 0;
                int i36 = 0;
                int i37 = 0;
                AbstractC8693xv1[] abstractC8693xv1Arr2 = abstractC8693xv1Arr;
                while (i35 < i33) {
                    int i38 = iArr3[i35];
                    int c = c6372od13.c(i35);
                    C7616tc0 c7616tc04 = c7616tc03;
                    int i39 = i34;
                    C6372od1 c6372od18 = c6372od13;
                    int i40 = i34;
                    int i41 = ceil;
                    int i42 = i35;
                    int i43 = ceil;
                    ArrayList arrayList2 = arrayList;
                    ArrayList arrayList3 = arrayList;
                    AbstractC8693xv1[] abstractC8693xv1Arr3 = abstractC8693xv1Arr2;
                    AbstractC8693xv1[] abstractC8693xv1Arr4 = abstractC8693xv1Arr2;
                    C2199Vd1 c2199Vd13 = c2199Vd1;
                    I30 i303 = i30;
                    C7616tc0 c7616tc05 = c7616tc03;
                    int[] iArr4 = iArr3;
                    int[] iArr5 = iArr;
                    int[] iArr6 = iArr;
                    int[] iArr7 = iArr2;
                    J61 c2 = UX2.c(c7616tc04, i39, JQ.j(j2), JQ.i(j2), c, i41, k61, arrayList2, abstractC8693xv1Arr3, i36, i38, iArr5, i42);
                    int b4 = c2.b();
                    int a7 = c2.a();
                    iArr7[i42] = a7;
                    i37 += a7;
                    i34 = Math.max(i40, b4);
                    c2199Vd13.c(c2);
                    i35 = i42 + 1;
                    iArr2 = iArr7;
                    iArr3 = iArr4;
                    i36 = i38;
                    ceil = i43;
                    arrayList = arrayList3;
                    i33 = i33;
                    j2 = j2;
                    iArr = iArr6;
                    c6372od13 = c6372od18;
                    i30 = i303;
                    c7616tc03 = c7616tc05;
                    c2199Vd1 = c2199Vd13;
                    abstractC8693xv1Arr2 = abstractC8693xv1Arr4;
                }
                int i44 = i34;
                C7616tc0 c7616tc06 = c7616tc03;
                C2199Vd1 c2199Vd14 = c2199Vd1;
                I30 i304 = i30;
                int[] iArr8 = iArr;
                int[] iArr9 = iArr2;
                if (c2199Vd14.l()) {
                    c7616tc0 = c7616tc06;
                    i44 = 0;
                    i37 = 0;
                } else {
                    c7616tc0 = c7616tc06;
                }
                InterfaceC2629Zh interfaceC2629Zh = c7616tc0.b;
                if (interfaceC2629Zh == null) {
                    throw new IllegalArgumentException("null verticalArrangement".toString());
                }
                int l = BU2.l(((c2199Vd14.P - 1) * k61.T(interfaceC2629Zh.b())) + i37, JQ.j(e2), JQ.h(e2));
                interfaceC2629Zh.d(k61, l, iArr9, iArr8);
                return k61.o(BU2.l(i44, JQ.k(e2), JQ.i(e2)), l, i304, new C6367oc0(0, c2199Vd14));
            }
        }
        return k61.o(0, 0, i302, C5501l90.b0);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [Kf0, jD0] */
    /* JADX WARN: Type inference failed for: r3v5, types: [Kf0, jD0] */
    @Override // defpackage.I61
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        ArrayList e = AbstractC9107za.e(interfaceC5459kz0);
        C7616tc0 c7616tc0 = this.a;
        c7616tc0.getClass();
        List list2 = (List) SK.N(1, e);
        F61 f61 = list2 != null ? (F61) SK.M(list2) : null;
        List list3 = (List) SK.N(2, e);
        c7616tc0.h.b(f61, list3 != null ? (F61) SK.M(list3) : null, I03.b(i, 0, 13));
        List list4 = (List) SK.M(e);
        if (list4 == null) {
            list4 = H30.N;
        }
        return (int) (AbstractC6617pc0.b(list4, c7616tc0.k, c7616tc0.j, i, interfaceC5459kz0.T(c7616tc0.c), interfaceC5459kz0.T(c7616tc0.e), c7616tc0.f, c7616tc0.g, c7616tc0.h) >> 32);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [Kf0, jD0] */
    /* JADX WARN: Type inference failed for: r9v4, types: [Kf0, jD0] */
    @Override // defpackage.I61
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        int i2;
        ArrayList e = AbstractC9107za.e(interfaceC5459kz0);
        C7616tc0 c7616tc0 = this.a;
        c7616tc0.getClass();
        List list2 = (List) SK.N(1, e);
        F61 f61 = list2 != null ? (F61) SK.M(list2) : null;
        List list3 = (List) SK.N(2, e);
        c7616tc0.h.b(f61, list3 != null ? (F61) SK.M(list3) : null, I03.b(0, i, 7));
        List list4 = (List) SK.M(e);
        if (list4 == null) {
            list4 = H30.N;
        }
        int T = interfaceC5459kz0.T(c7616tc0.c);
        int T2 = interfaceC5459kz0.T(c7616tc0.e);
        ?? r7 = c7616tc0.k;
        ?? r9 = c7616tc0.j;
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = 0;
        }
        int size2 = list4.size();
        int[] iArr2 = new int[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            iArr2[i4] = 0;
        }
        int size3 = list4.size();
        for (int i5 = 0; i5 < size3; i5++) {
            F61 f612 = (F61) list4.get(i5);
            int intValue = ((Number) r7.i(f612, Integer.valueOf(i5), Integer.valueOf(i))).intValue();
            iArr[i5] = intValue;
            iArr2[i5] = ((Number) r9.i(f612, Integer.valueOf(i5), Integer.valueOf(intValue))).intValue();
        }
        int i6 = c7616tc0.g;
        int i7 = c7616tc0.f;
        int i8 = Reader.READ_DONE;
        if (i6 != Integer.MAX_VALUE && i7 != Integer.MAX_VALUE) {
            i8 = i7 * i6;
        }
        int size4 = list4.size();
        C7116rc0 c7116rc0 = c7616tc0.h;
        int min = Math.min(i8 - (((i8 >= size4 || !((i2 = c7116rc0.a) == 3 || i2 == 4)) && (i8 < list4.size() || i6 < c7116rc0.b || c7116rc0.a != 4)) ? 0 : 1), list4.size());
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += iArr[i10];
        }
        int size5 = ((list4.size() - 1) * T) + i9;
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr2[0];
        C8954yy0 it = new C8704xy0(1, size2 - 1, 1).iterator();
        while (it.P) {
            int i12 = iArr2[it.a()];
            if (i11 < i12) {
                i11 = i12;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i13 = iArr[0];
        C8954yy0 it2 = new C8704xy0(1, size - 1, 1).iterator();
        while (it2.P) {
            int i14 = iArr[it2.a()];
            if (i13 < i14) {
                i13 = i14;
            }
        }
        int i15 = size5;
        while (i13 <= size5 && i11 != i) {
            i15 = (i13 + size5) / 2;
            int[] iArr3 = iArr2;
            int[] iArr4 = iArr;
            long b = AbstractC6617pc0.b(list4, new C6117nc0(iArr, 0), new C6117nc0(iArr2, 1), i15, T, T2, i7, i6, c7116rc0);
            i11 = (int) (b >> 32);
            int i16 = (int) (b & 4294967295L);
            if (i11 > i || i16 < min) {
                i13 = i15 + 1;
                if (i13 > size5) {
                    return i13;
                }
            } else {
                if (i11 >= i) {
                    return i15;
                }
                size5 = i15 - 1;
            }
            iArr2 = iArr3;
            iArr = iArr4;
        }
        return i15;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ')';
    }
}
