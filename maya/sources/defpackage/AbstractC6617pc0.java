package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.List;

/* renamed from: pc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6617pc0 {
    public static final QT a = new QT(C7363sb1.X);

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC2421Xh interfaceC2421Xh, InterfaceC2629Zh interfaceC2629Zh, int i, int i2, C7866uc0 c7866uc0, C5802mM c5802mM, TO to, int i3, int i4) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i5;
        InterfaceC2421Xh interfaceC2421Xh2;
        int i6;
        InterfaceC2629Zh interfaceC2629Zh2;
        int i7;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C7866uc0 c7866uc02;
        boolean z;
        Object Q;
        C7116rc0 c7116rc0;
        boolean g;
        Object Q2;
        boolean z2;
        int C;
        boolean g2;
        Object Q3;
        C7866uc0 c7866uc03;
        InterfaceC2421Xh interfaceC2421Xh3;
        InterfaceC2629Zh interfaceC2629Zh3;
        int i8;
        int i9;
        to.d0(437853230);
        int i10 = i4 & 1;
        if (i10 != 0) {
            i5 = i3 | 6;
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else if ((i3 & 6) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i5 = (to.g(interfaceC0216Cb12) ? 4 : 2) | i3;
        } else {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i5 = i3;
        }
        int i11 = i4 & 2;
        if (i11 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            interfaceC2421Xh2 = interfaceC2421Xh;
            i5 |= to.g(interfaceC2421Xh2) ? 32 : 16;
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= 384;
            } else if ((i3 & 384) == 0) {
                interfaceC2629Zh2 = interfaceC2629Zh;
                i5 |= to.g(interfaceC2629Zh2) ? 256 : 128;
                i7 = i5 | 224256;
                if ((1572864 & i3) == 0) {
                    i7 |= to.i(c5802mM) ? 1048576 : 524288;
                }
                if ((599187 & i7) == 599186 || !to.F()) {
                    interfaceC0216Cb13 = i10 != 0 ? C9113zb1.b : interfaceC0216Cb12;
                    if (i11 != 0) {
                        interfaceC2421Xh2 = AbstractC3385ci.a;
                    }
                    if (i6 != 0) {
                        interfaceC2629Zh2 = AbstractC3385ci.c;
                    }
                    c7866uc02 = C7866uc0.f;
                    int i12 = 458752 & i7;
                    z = i12 == 131072;
                    Q = to.Q();
                    Object obj = OO.a;
                    if (!z || Q == obj) {
                        Q = new C7116rc0(c7866uc02.b, c7866uc02.c);
                        to.l0(Q);
                    }
                    c7116rc0 = (C7116rc0) Q;
                    int i13 = i7 >> 3;
                    g = ((((i13 & 14) ^ 6) <= 4 && to.g(interfaceC2421Xh2)) || (i13 & 6) == 4) | ((((i13 & 112) ^ 48) <= 32 && to.g(interfaceC2629Zh2)) || (i13 & 48) == 32) | (((i13 & 896) ^ 384) <= 256 && to.e(Reader.READ_DONE)) | (((i13 & 7168) ^ 3072) <= 2048 && to.e(Reader.READ_DONE)) | to.g(c7116rc0);
                    Q2 = to.Q();
                    if (!g || Q2 == obj) {
                        Q2 = new C7616tc0(interfaceC2421Xh2, interfaceC2629Zh2, interfaceC2421Xh2.b(), a, interfaceC2629Zh2.b(), Reader.READ_DONE, Reader.READ_DONE, c7116rc0);
                        to.l0(Q2);
                    }
                    C7616tc0 c7616tc0 = (C7616tc0) Q2;
                    z2 = (i12 == 131072) | ((3670016 & i7) == 1048576);
                    Object Q4 = to.Q();
                    Object obj2 = Q4;
                    if (!z2 || Q4 == obj) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new C5802mM(new C2097Ue(c5802mM, 3), true, -139531073));
                        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) c7866uc02.d;
                        InterfaceC0959Jf0 interfaceC0959Jf0 = interfaceC0543Ff0 != null ? (InterfaceC0959Jf0) interfaceC0543Ff0.l(c7116rc0) : null;
                        InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) c7866uc02.e;
                        InterfaceC0959Jf0 interfaceC0959Jf02 = interfaceC0543Ff02 != null ? (InterfaceC0959Jf0) interfaceC0543Ff02.l(c7116rc0) : null;
                        C = AbstractC8195vw.C(2);
                        if (C != 2) {
                            if (C == 3) {
                                if (interfaceC0959Jf0 != null) {
                                    arrayList.add(interfaceC0959Jf0);
                                }
                                if (interfaceC0959Jf02 != null) {
                                    arrayList.add(interfaceC0959Jf02);
                                }
                            }
                        } else if (interfaceC0959Jf0 != null) {
                            arrayList.add(interfaceC0959Jf0);
                        }
                        to.l0(arrayList);
                        obj2 = arrayList;
                    }
                    C5802mM c5802mM2 = new C5802mM(new LD0(0, (List) obj2), true, -1953651383);
                    g2 = to.g(c7616tc0);
                    Q3 = to.Q();
                    if (!g2 || Q3 == obj) {
                        Q3 = new C1571Pc1(c7616tc0);
                        to.l0(Q3);
                    }
                    I61 i61 = (I61) Q3;
                    int i14 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb13);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(interfaceC0439Ef0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, i61);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i14))) {
                        AbstractC4244g8.n(i14, to, i14, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    AbstractC3830eU.m(0, c5802mM2, to, true);
                    c7866uc03 = c7866uc02;
                    interfaceC2421Xh3 = interfaceC2421Xh2;
                    interfaceC2629Zh3 = interfaceC2629Zh2;
                    i8 = Reader.READ_DONE;
                    i9 = Reader.READ_DONE;
                } else {
                    to.V();
                    i9 = i2;
                    c7866uc03 = c7866uc0;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    interfaceC2421Xh3 = interfaceC2421Xh2;
                    interfaceC2629Zh3 = interfaceC2629Zh2;
                    i8 = i;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C5867mc0(interfaceC0216Cb13, interfaceC2421Xh3, interfaceC2629Zh3, i8, i9, c7866uc03, c5802mM, i3, i4);
                    return;
                }
                return;
            }
            interfaceC2629Zh2 = interfaceC2629Zh;
            i7 = i5 | 224256;
            if ((1572864 & i3) == 0) {
            }
            if ((599187 & i7) == 599186) {
            }
            if (i10 != 0) {
            }
            if (i11 != 0) {
            }
            if (i6 != 0) {
            }
            c7866uc02 = C7866uc0.f;
            int i122 = 458752 & i7;
            if (i122 == 131072) {
            }
            Q = to.Q();
            Object obj3 = OO.a;
            if (!z) {
            }
            Q = new C7116rc0(c7866uc02.b, c7866uc02.c);
            to.l0(Q);
            c7116rc0 = (C7116rc0) Q;
            int i132 = i7 >> 3;
            g = ((((i132 & 14) ^ 6) <= 4 && to.g(interfaceC2421Xh2)) || (i132 & 6) == 4) | ((((i132 & 112) ^ 48) <= 32 && to.g(interfaceC2629Zh2)) || (i132 & 48) == 32) | (((i132 & 896) ^ 384) <= 256 && to.e(Reader.READ_DONE)) | (((i132 & 7168) ^ 3072) <= 2048 && to.e(Reader.READ_DONE)) | to.g(c7116rc0);
            Q2 = to.Q();
            if (!g) {
            }
            Q2 = new C7616tc0(interfaceC2421Xh2, interfaceC2629Zh2, interfaceC2421Xh2.b(), a, interfaceC2629Zh2.b(), Reader.READ_DONE, Reader.READ_DONE, c7116rc0);
            to.l0(Q2);
            C7616tc0 c7616tc02 = (C7616tc0) Q2;
            z2 = (i122 == 131072) | ((3670016 & i7) == 1048576);
            Object Q42 = to.Q();
            Object obj22 = Q42;
            if (!z2) {
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new C5802mM(new C2097Ue(c5802mM, 3), true, -139531073));
            InterfaceC0543Ff0 interfaceC0543Ff03 = (InterfaceC0543Ff0) c7866uc02.d;
            if (interfaceC0543Ff03 != null) {
            }
            InterfaceC0543Ff0 interfaceC0543Ff022 = (InterfaceC0543Ff0) c7866uc02.e;
            if (interfaceC0543Ff022 != null) {
            }
            C = AbstractC8195vw.C(2);
            if (C != 2) {
            }
            to.l0(arrayList2);
            obj22 = arrayList2;
            C5802mM c5802mM22 = new C5802mM(new LD0(0, (List) obj22), true, -1953651383);
            g2 = to.g(c7616tc02);
            Q3 = to.Q();
            if (!g2) {
            }
            Q3 = new C1571Pc1(c7616tc02);
            to.l0(Q3);
            I61 i612 = (I61) Q3;
            int i142 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, interfaceC0216Cb13);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        interfaceC2421Xh2 = interfaceC2421Xh;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        interfaceC2629Zh2 = interfaceC2629Zh;
        i7 = i5 | 224256;
        if ((1572864 & i3) == 0) {
        }
        if ((599187 & i7) == 599186) {
        }
        if (i10 != 0) {
        }
        if (i11 != 0) {
        }
        if (i6 != 0) {
        }
        c7866uc02 = C7866uc0.f;
        int i1222 = 458752 & i7;
        if (i1222 == 131072) {
        }
        Q = to.Q();
        Object obj32 = OO.a;
        if (!z) {
        }
        Q = new C7116rc0(c7866uc02.b, c7866uc02.c);
        to.l0(Q);
        c7116rc0 = (C7116rc0) Q;
        int i1322 = i7 >> 3;
        g = ((((i1322 & 14) ^ 6) <= 4 && to.g(interfaceC2421Xh2)) || (i1322 & 6) == 4) | ((((i1322 & 112) ^ 48) <= 32 && to.g(interfaceC2629Zh2)) || (i1322 & 48) == 32) | (((i1322 & 896) ^ 384) <= 256 && to.e(Reader.READ_DONE)) | (((i1322 & 7168) ^ 3072) <= 2048 && to.e(Reader.READ_DONE)) | to.g(c7116rc0);
        Q2 = to.Q();
        if (!g) {
        }
        Q2 = new C7616tc0(interfaceC2421Xh2, interfaceC2629Zh2, interfaceC2421Xh2.b(), a, interfaceC2629Zh2.b(), Reader.READ_DONE, Reader.READ_DONE, c7116rc0);
        to.l0(Q2);
        C7616tc0 c7616tc022 = (C7616tc0) Q2;
        z2 = (i1222 == 131072) | ((3670016 & i7) == 1048576);
        Object Q422 = to.Q();
        Object obj222 = Q422;
        if (!z2) {
        }
        ArrayList arrayList22 = new ArrayList();
        arrayList22.add(new C5802mM(new C2097Ue(c5802mM, 3), true, -139531073));
        InterfaceC0543Ff0 interfaceC0543Ff032 = (InterfaceC0543Ff0) c7866uc02.d;
        if (interfaceC0543Ff032 != null) {
        }
        InterfaceC0543Ff0 interfaceC0543Ff0222 = (InterfaceC0543Ff0) c7866uc02.e;
        if (interfaceC0543Ff0222 != null) {
        }
        C = AbstractC8195vw.C(2);
        if (C != 2) {
        }
        to.l0(arrayList22);
        obj222 = arrayList22;
        C5802mM c5802mM222 = new C5802mM(new LD0(0, (List) obj222), true, -1953651383);
        g2 = to.g(c7616tc022);
        Q3 = to.Q();
        if (!g2) {
        }
        Q3 = new C1571Pc1(c7616tc022);
        to.l0(Q3);
        I61 i6122 = (I61) Q3;
        int i1422 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to, interfaceC0216Cb13);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef022 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    public static final long b(List list, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1063Kf0 interfaceC1063Kf02, int i, int i2, int i3, int i4, int i5, C7116rc0 c7116rc0) {
        int i6;
        C7454sy0 c7454sy0;
        int i7 = 0;
        if (list.isEmpty()) {
            return C7454sy0.a(0, 0);
        }
        int i8 = Reader.READ_DONE;
        C6358oa c6358oa = new C6358oa(i4, c7116rc0, I03.a(0, i, 0, Reader.READ_DONE), i5, i2, i3);
        F61 f61 = (F61) SK.N(0, list);
        int intValue = f61 != null ? ((Number) interfaceC1063Kf02.i(f61, 0, Integer.valueOf(i))).intValue() : 0;
        int intValue2 = f61 != null ? ((Number) interfaceC1063Kf0.i(f61, 0, Integer.valueOf(intValue))).intValue() : 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        if (c6358oa.b(list.size() > 1, 0, C7454sy0.a(i, Reader.READ_DONE), f61 == null ? null : new C7454sy0(C7454sy0.a(intValue2, intValue)), 0, 0, 0, false, false).b) {
            C7454sy0 a2 = c7116rc0.a(0, 0, f61 != null);
            return C7454sy0.a(a2 != null ? (int) (a2.a & 4294967295L) : 0, 0);
        }
        int size = list.size();
        int i12 = i;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i13 >= size) {
                i13 = i14;
                break;
            }
            int i16 = i12 - intValue2;
            int i17 = i13 + 1;
            int max = Math.max(i11, intValue);
            F61 f612 = (F61) SK.N(i17, list);
            int intValue3 = f612 != null ? ((Number) interfaceC1063Kf02.i(f612, Integer.valueOf(i17), Integer.valueOf(i))).intValue() : i7;
            int intValue4 = f612 != null ? ((Number) interfaceC1063Kf0.i(f612, Integer.valueOf(i17), Integer.valueOf(intValue3))).intValue() + i2 : 0;
            boolean z = i13 + 2 < list.size();
            int i18 = i17 - i15;
            long a3 = C7454sy0.a(i16, i8);
            if (f612 == null) {
                i6 = i17;
                c7454sy0 = null;
            } else {
                i6 = i17;
                c7454sy0 = new C7454sy0(C7454sy0.a(intValue4, intValue3));
            }
            i13 = i6;
            C8893yj b = c6358oa.b(z, i18, a3, c7454sy0, i9, i10, max, false, false);
            if (b.a) {
                int i19 = max + i3 + i10;
                C5617lc0 a4 = c6358oa.a(b, f612 != null, i9, i19, i16, i18);
                int i20 = intValue4 - i2;
                i9++;
                if (b.b) {
                    if (a4 != null && !a4.d) {
                        i19 += ((int) (a4.c & 4294967295L)) + i3;
                    }
                    i10 = i19;
                } else {
                    i12 = i;
                    i10 = i19;
                    intValue2 = i20;
                    i15 = i13;
                    i11 = 0;
                }
            } else {
                i11 = max;
                i12 = i16;
                intValue2 = intValue4;
            }
            intValue = intValue3;
            i14 = i13;
            i7 = 0;
            i8 = Reader.READ_DONE;
        }
        return C7454sy0.a(i10 - i3, i13);
    }

    public static final void c(F61 f61, C7616tc0 c7616tc0, long j, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (TX2.f(TX2.e(f61)) != 0.0f) {
            c7616tc0.getClass();
            f61.i0(f61.X(Reader.READ_DONE));
            return;
        }
        TX2.e(f61);
        AbstractC8693xv1 b = f61.b(j);
        interfaceC0543Ff0.l(b);
        c7616tc0.getClass();
        b.m0();
        b.l0();
    }
}
