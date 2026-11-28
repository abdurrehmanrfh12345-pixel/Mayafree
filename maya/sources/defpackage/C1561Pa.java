package defpackage;

import androidx.compose.ui.layout.a;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: Pa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1561Pa implements I61 {
    public static final C1561Pa b = new C1561Pa(0);
    public static final C1561Pa c = new C1561Pa(1);
    public static final C1561Pa d = new C1561Pa(2);
    public static final C1561Pa e = new C1561Pa(3);
    public static final C1561Pa f = new C1561Pa(4);
    public static final C1561Pa g = new C1561Pa(5);
    public static final C1561Pa h = new C1561Pa(6);
    public static final C1561Pa i = new C1561Pa(7);
    public static final C1561Pa j = new C1561Pa(8);
    public final /* synthetic */ int a;

    public /* synthetic */ C1561Pa(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j2) {
        Object obj;
        int i2;
        AbstractC8693xv1 abstractC8693xv1;
        Object obj2;
        Object obj3;
        int i3;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList.add(((F61) list.get(i4)).b(j2));
                }
                int i5 = 1;
                AbstractC8693xv1 abstractC8693xv12 = null;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int i6 = ((AbstractC8693xv1) obj).N;
                    int l = TK.l(arrayList);
                    if (1 <= l) {
                        int i7 = 1;
                        while (true) {
                            Object obj4 = arrayList.get(i7);
                            int i8 = ((AbstractC8693xv1) obj4).N;
                            if (i6 < i8) {
                                obj = obj4;
                                i6 = i8;
                            }
                            if (i7 != l) {
                                i7++;
                            }
                        }
                    }
                }
                AbstractC8693xv1 abstractC8693xv13 = (AbstractC8693xv1) obj;
                int k = abstractC8693xv13 != null ? abstractC8693xv13.N : JQ.k(j2);
                if (!arrayList.isEmpty()) {
                    ?? r5 = arrayList.get(0);
                    int i9 = ((AbstractC8693xv1) r5).O;
                    int l2 = TK.l(arrayList);
                    boolean z = r5;
                    if (1 <= l2) {
                        while (true) {
                            Object obj5 = arrayList.get(i5);
                            int i10 = ((AbstractC8693xv1) obj5).O;
                            r5 = z;
                            if (i9 < i10) {
                                r5 = obj5;
                                i9 = i10;
                            }
                            if (i5 != l2) {
                                i5++;
                                z = r5;
                            }
                        }
                    }
                    abstractC8693xv12 = r5;
                }
                AbstractC8693xv1 abstractC8693xv14 = abstractC8693xv12;
                return k61.o(k, abstractC8693xv14 != null ? abstractC8693xv14.O : JQ.j(j2), I30.N, new C1457Oa(0, arrayList));
            case 1:
                int size2 = list.size();
                I30 i30 = I30.N;
                int i11 = 0;
                if (size2 == 0) {
                    return k61.o(0, 0, i30, C2085Ub.P);
                }
                if (size2 == 1) {
                    AbstractC8693xv1 b2 = ((F61) list.get(0)).b(j2);
                    return k61.o(b2.N, b2.O, i30, new C2189Vb(b2, 0));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    arrayList2.add(((F61) list.get(i12)).b(j2));
                }
                int l3 = TK.l(arrayList2);
                if (l3 >= 0) {
                    int i13 = 0;
                    i2 = 0;
                    while (true) {
                        AbstractC8693xv1 abstractC8693xv15 = (AbstractC8693xv1) arrayList2.get(i11);
                        i13 = Math.max(i13, abstractC8693xv15.N);
                        i2 = Math.max(i2, abstractC8693xv15.O);
                        if (i11 != l3) {
                            i11++;
                        } else {
                            i11 = i13;
                        }
                    }
                } else {
                    i2 = 0;
                }
                return k61.o(i11, i2, i30, new C1457Oa(1, arrayList2));
            case 2:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i14 = 0; i14 < size4; i14++) {
                    arrayList3.add(((F61) list.get(i14)).b(j2));
                }
                return k61.o(JQ.i(j2), JQ.h(j2), I30.N, new C1457Oa(3, arrayList3));
            case 3:
                return k61.o(JQ.k(j2), JQ.j(j2), I30.N, C2908ao.T);
            case 4:
                int size5 = list.size();
                int i15 = 0;
                while (true) {
                    abstractC8693xv1 = null;
                    if (i15 < size5) {
                        obj2 = list.get(i15);
                        if (!TX2.b(a.a((F61) obj2), "leadingIcon")) {
                            i15++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                F61 f61 = (F61) obj2;
                AbstractC8693xv1 b3 = f61 != null ? f61.b(JQ.b(j2, 0, 0, 0, 0, 10)) : null;
                int f2 = AbstractC5401kk2.f(b3);
                int e2 = AbstractC5401kk2.e(b3);
                int size6 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 < size6) {
                        obj3 = list.get(i16);
                        if (!TX2.b(a.a((F61) obj3), "trailingIcon")) {
                            i16++;
                        }
                    } else {
                        obj3 = null;
                    }
                }
                F61 f612 = (F61) obj3;
                if (f612 != null) {
                    abstractC8693xv1 = f612.b(JQ.b(j2, 0, 0, 0, 0, 10));
                    i3 = e2;
                } else {
                    i3 = e2;
                }
                int f3 = AbstractC5401kk2.f(abstractC8693xv1);
                int e3 = AbstractC5401kk2.e(abstractC8693xv1);
                int size7 = list.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    F61 f613 = (F61) list.get(i17);
                    if (TX2.b(a.a(f613), "label")) {
                        AbstractC8693xv1 b4 = f613.b(I03.n(-(f2 + f3), 0, 2, j2));
                        int i18 = b4.N + f2 + f3;
                        int max = Math.max(i3, Math.max(b4.O, e3));
                        return k61.o(i18, max, I30.N, new MF(b3, i3, max, b4, f2, abstractC8693xv1, e3));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 5:
                return k61.o(JQ.i(j2), JQ.h(j2), I30.N, C4718i10.S);
            case 6:
                return k61.o(JQ.k(j2), JQ.j(j2), I30.N, C7652tl0.q0);
            case 7:
                ArrayList arrayList4 = new ArrayList(list.size());
                int size8 = list.size();
                Integer num = 0;
                for (int i19 = 0; i19 < size8; i19++) {
                    arrayList4.add(((F61) list.get(i19)).b(j2));
                }
                int size9 = arrayList4.size();
                Integer num2 = num;
                for (int i20 = 0; i20 < size9; i20++) {
                    num2 = Integer.valueOf(Math.max(num2.intValue(), ((AbstractC8693xv1) arrayList4.get(i20)).N));
                }
                int intValue = num2.intValue();
                int size10 = arrayList4.size();
                for (int i21 = 0; i21 < size10; i21++) {
                    num = Integer.valueOf(Math.max(num.intValue(), ((AbstractC8693xv1) arrayList4.get(i21)).O));
                }
                return k61.o(intValue, num.intValue(), I30.N, new MR0(27, arrayList4));
            default:
                return k61.o(JQ.g(j2) ? JQ.i(j2) : 0, JQ.f(j2) ? JQ.h(j2) : 0, I30.N, RU1.m0);
        }
    }
}
