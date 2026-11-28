package defpackage;

import androidx.compose.animation.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: k3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5226k3 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5226k3(int i, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, C2303Wd1 c2303Wd1, InterfaceC0959Jf0 interfaceC0959Jf04) {
        super(2);
        this.O = 9;
        this.Q = i;
        this.R = interfaceC0959Jf0;
        this.S = c5802mM;
        this.T = interfaceC0959Jf02;
        this.P = interfaceC0959Jf03;
        this.U = c2303Wd1;
        this.V = interfaceC0959Jf04;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Integer num;
        Object obj3;
        Object obj4;
        Object obj5;
        ArrayList arrayList;
        ArrayList arrayList2;
        C9159zn c9159zn;
        Object obj6;
        Integer num2;
        int T;
        int a;
        Object obj7;
        Object obj8;
        int T2;
        int T3;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    to.b0(1801434193);
                    boolean g = to.g((String) this.R) | to.g((String) this.S) | to.g((String) this.T);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.P;
                    boolean g2 = g | to.g(interfaceC0543Ff0);
                    Object Q = to.Q();
                    if (g2 || Q == OO.a) {
                        Q = new C4975j3(this.Q, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V, (CR1) interfaceC0543Ff0, (String) this.R, (String) this.S, (String) this.T);
                        to.l0(Q);
                    }
                    to.r(false);
                    RX2.c((InterfaceC0439Ef0) Q, null, false, null, null, null, null, null, null, AbstractC6552pM.f, to, 805306368, 510);
                }
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                AbstractC4331gT2.a((C1620Po2) this.R, (InterfaceC0216Cb1) this.S, (InterfaceC0543Ff0) this.P, (P8) this.T, (InterfaceC0543Ff0) this.U, (C5802mM) ((InterfaceC1167Lf0) this.V), (TO) obj, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                a.d((C1620Po2) this.R, (InterfaceC0543Ff0) this.P, (InterfaceC0216Cb1) this.S, (W40) this.T, (C6489p60) this.U, (C5802mM) ((InterfaceC1063Kf0) this.V), (TO) obj, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 3:
                ((Number) obj2).intValue();
                GZ2.q((C7797uL) this.T, (CD) this.P, (String) this.R, (String) this.S, (InterfaceC0439Ef0) this.U, (InterfaceC0439Ef0) this.V, (TO) obj, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 4:
                ((Number) obj2).intValue();
                ((C5802mM) this.R).h((String) this.S, (String) this.T, (Integer) this.P, (Boolean) this.U, (Boolean) this.V, (TO) obj, LU2.h(this.Q) | 1);
                return C0589Fq2.a;
            case 5:
                ((Number) obj2).intValue();
                AbstractC7574tR2.f((C0623Fz0) this.R, (C1461Ob) ((InterfaceC0439Ef0) this.S), (C8378wf0) ((InterfaceC0439Ef0) this.T), (C8378wf0) ((InterfaceC0439Ef0) this.P), (C8628xf0) ((InterfaceC0439Ef0) this.U), (GU0) ((InterfaceC0439Ef0) this.V), (TO) obj, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 6:
                ((Number) obj2).intValue();
                C6035nH2.e((String) this.R, (String) this.S, (String) this.T, (InterfaceC0439Ef0) this.P, (InterfaceC0439Ef0) this.U, (InterfaceC0216Cb1) this.V, (TO) obj, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 7:
                ((Number) obj2).intValue();
                AbstractC5825mR2.e((C6432os1) this.R, (C1631Pr1) this.S, (C7431ss1) ((InterfaceC0439Ef0) this.T), (C7431ss1) ((InterfaceC0439Ef0) this.P), (C7431ss1) ((InterfaceC0439Ef0) this.U), (C7431ss1) ((InterfaceC0439Ef0) this.V), (TO) obj, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 8:
                ((Number) obj2).intValue();
                AbstractC8324wR2.e((C6906qm) this.R, (Set) this.S, (InterfaceC1367Nd1) ((J92) this.T), (InterfaceC0216Cb1) this.P, (InterfaceC0439Ef0) this.U, (GR0) ((InterfaceC0439Ef0) this.V), (TO) obj, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 9:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    CN1.b(this.Q, (InterfaceC0959Jf0) this.R, (C5802mM) ((InterfaceC1063Kf0) this.S), (InterfaceC0959Jf0) this.T, (InterfaceC0959Jf0) this.P, (C2303Wd1) this.U, (InterfaceC0959Jf0) this.V, to2, 0);
                }
                return C0589Fq2.a;
            case 10:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to3.F()) {
                    to3.V();
                } else {
                    OD2 od2 = (OD2) this.R;
                    InterfaceC1153Lb2 interfaceC1153Lb2 = (InterfaceC1153Lb2) this.S;
                    C0511Ex0 c0511Ex0 = new C0511Ex0(od2, interfaceC1153Lb2);
                    ((InterfaceC1063Kf0) this.V).i(new C9169zp1(androidx.compose.foundation.layout.a.g(c0511Ex0, interfaceC1153Lb2.getLayoutDirection()), ((List) this.T).isEmpty() ? c0511Ex0.d() : interfaceC1153Lb2.y0(this.Q), androidx.compose.foundation.layout.a.f(c0511Ex0, interfaceC1153Lb2.getLayoutDirection()), (((List) this.P).isEmpty() || (num = (Integer) this.U) == null) ? c0511Ex0.c() : interfaceC1153Lb2.y0(num.intValue())), to3, 0);
                }
                return C0589Fq2.a;
            case 11:
                InterfaceC1153Lb2 interfaceC1153Lb22 = (InterfaceC1153Lb2) obj;
                long j = ((JQ) obj2).a;
                int i = JQ.i(j);
                int h = JQ.h(j);
                long b = JQ.b(j, 0, 0, 0, 0, 10);
                List c0 = interfaceC1153Lb22.c0(DN1.N, (InterfaceC0959Jf0) this.R);
                ArrayList arrayList3 = new ArrayList(c0.size());
                int size = c0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList3.add(((F61) c0.get(i2)).b(b));
                }
                if (arrayList3.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList3.get(0);
                    int i3 = ((AbstractC8693xv1) obj3).O;
                    int l = TK.l(arrayList3);
                    if (1 <= l) {
                        int i4 = 1;
                        while (true) {
                            Object obj9 = arrayList3.get(i4);
                            int i5 = ((AbstractC8693xv1) obj9).O;
                            if (i3 < i5) {
                                obj3 = obj9;
                                i3 = i5;
                            }
                            if (i4 != l) {
                                i4++;
                            }
                        }
                    }
                }
                AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) obj3;
                int i6 = abstractC8693xv1 != null ? abstractC8693xv1.O : 0;
                List c02 = interfaceC1153Lb22.c0(DN1.P, (InterfaceC0959Jf0) this.S);
                ArrayList arrayList4 = new ArrayList(c02.size());
                int size2 = c02.size();
                int i7 = 0;
                while (true) {
                    OD2 od22 = (OD2) this.P;
                    if (i7 >= size2) {
                        if (arrayList4.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList4.get(0);
                            int i8 = ((AbstractC8693xv1) obj4).O;
                            int l2 = TK.l(arrayList4);
                            if (1 <= l2) {
                                Object obj10 = obj4;
                                int i9 = i8;
                                int i10 = 1;
                                while (true) {
                                    Object obj11 = arrayList4.get(i10);
                                    int i11 = ((AbstractC8693xv1) obj11).O;
                                    if (i9 < i11) {
                                        obj10 = obj11;
                                        i9 = i11;
                                    }
                                    if (i10 != l2) {
                                        i10++;
                                    } else {
                                        obj4 = obj10;
                                    }
                                }
                            }
                        }
                        AbstractC8693xv1 abstractC8693xv12 = (AbstractC8693xv1) obj4;
                        int i12 = abstractC8693xv12 != null ? abstractC8693xv12.O : 0;
                        if (arrayList4.isEmpty()) {
                            arrayList = arrayList4;
                            obj5 = null;
                        } else {
                            obj5 = arrayList4.get(0);
                            int i13 = ((AbstractC8693xv1) obj5).N;
                            int l3 = TK.l(arrayList4);
                            if (1 <= l3) {
                                Object obj12 = obj5;
                                int i14 = i13;
                                int i15 = 1;
                                while (true) {
                                    Object obj13 = arrayList4.get(i15);
                                    arrayList = arrayList4;
                                    int i16 = ((AbstractC8693xv1) obj13).N;
                                    if (i14 < i16) {
                                        i14 = i16;
                                        obj12 = obj13;
                                    }
                                    if (i15 != l3) {
                                        i15++;
                                        arrayList4 = arrayList;
                                    } else {
                                        obj5 = obj12;
                                    }
                                }
                            } else {
                                arrayList = arrayList4;
                            }
                        }
                        AbstractC8693xv1 abstractC8693xv13 = (AbstractC8693xv1) obj5;
                        int i17 = abstractC8693xv13 != null ? abstractC8693xv13.N : 0;
                        List c03 = interfaceC1153Lb22.c0(DN1.Q, (InterfaceC0959Jf0) this.T);
                        ArrayList arrayList5 = new ArrayList(c03.size());
                        int size3 = c03.size();
                        int i18 = 0;
                        while (i18 < size3) {
                            List list = c03;
                            int i19 = size3;
                            AbstractC8693xv1 b2 = ((F61) c03.get(i18)).b(I03.m(b, (-od22.d(interfaceC1153Lb22, interfaceC1153Lb22.getLayoutDirection())) - od22.c(interfaceC1153Lb22, interfaceC1153Lb22.getLayoutDirection()), -od22.a(interfaceC1153Lb22)));
                            if (b2.O == 0 || b2.N == 0) {
                                b2 = null;
                            }
                            if (b2 != null) {
                                arrayList5.add(b2);
                            }
                            i18++;
                            c03 = list;
                            size3 = i19;
                        }
                        boolean z = !arrayList5.isEmpty();
                        int i20 = this.Q;
                        if (z) {
                            if (arrayList5.isEmpty()) {
                                obj7 = null;
                            } else {
                                obj7 = arrayList5.get(0);
                                int i21 = ((AbstractC8693xv1) obj7).N;
                                int l4 = TK.l(arrayList5);
                                if (1 <= l4) {
                                    int i22 = i21;
                                    int i23 = 1;
                                    while (true) {
                                        Object obj14 = arrayList5.get(i23);
                                        Object obj15 = obj7;
                                        int i24 = ((AbstractC8693xv1) obj14).N;
                                        if (i22 < i24) {
                                            i22 = i24;
                                            obj7 = obj14;
                                        } else {
                                            obj7 = obj15;
                                        }
                                        if (i23 != l4) {
                                            i23++;
                                        }
                                    }
                                }
                            }
                            int i25 = ((AbstractC8693xv1) obj7).N;
                            if (arrayList5.isEmpty()) {
                                arrayList2 = arrayList5;
                                obj8 = null;
                            } else {
                                obj8 = arrayList5.get(0);
                                int i26 = ((AbstractC8693xv1) obj8).O;
                                int l5 = TK.l(arrayList5);
                                if (1 <= l5) {
                                    int i27 = 1;
                                    Object obj16 = obj8;
                                    int i28 = i26;
                                    while (true) {
                                        Object obj17 = arrayList5.get(i27);
                                        arrayList2 = arrayList5;
                                        int i29 = ((AbstractC8693xv1) obj17).O;
                                        if (i28 < i29) {
                                            i28 = i29;
                                            obj16 = obj17;
                                        }
                                        if (i27 != l5) {
                                            i27++;
                                            arrayList5 = arrayList2;
                                        } else {
                                            obj8 = obj16;
                                        }
                                    }
                                } else {
                                    arrayList2 = arrayList5;
                                }
                            }
                            int i30 = ((AbstractC8693xv1) obj8).O;
                            boolean z2 = i20 == 0;
                            HD0 hd0 = HD0.N;
                            if (!z2) {
                                if (i20 != 2 && i20 != 3) {
                                    T2 = (i - i25) / 2;
                                } else if (interfaceC1153Lb22.getLayoutDirection() == hd0) {
                                    T3 = interfaceC1153Lb22.T(CN1.a);
                                    T2 = (i - T3) - i25;
                                } else {
                                    T2 = interfaceC1153Lb22.T(CN1.a);
                                }
                                c9159zn = new C9159zn(T2, i30);
                            } else if (interfaceC1153Lb22.getLayoutDirection() == hd0) {
                                T2 = interfaceC1153Lb22.T(CN1.a);
                                c9159zn = new C9159zn(T2, i30);
                            } else {
                                T3 = interfaceC1153Lb22.T(CN1.a);
                                T2 = (i - T3) - i25;
                                c9159zn = new C9159zn(T2, i30);
                            }
                        } else {
                            arrayList2 = arrayList5;
                            c9159zn = null;
                        }
                        List c04 = interfaceC1153Lb22.c0(DN1.R, new C5802mM(new A8((InterfaceC0959Jf0) this.U, 12), true, -2146438447));
                        ArrayList arrayList6 = new ArrayList(c04.size());
                        int size4 = c04.size();
                        for (int i31 = 0; i31 < size4; i31++) {
                            arrayList6.add(((F61) c04.get(i31)).b(b));
                        }
                        if (arrayList6.isEmpty()) {
                            obj6 = null;
                        } else {
                            obj6 = arrayList6.get(0);
                            int i32 = ((AbstractC8693xv1) obj6).O;
                            int l6 = TK.l(arrayList6);
                            int i33 = 1;
                            if (1 <= l6) {
                                while (true) {
                                    Object obj18 = arrayList6.get(i33);
                                    Object obj19 = obj6;
                                    int i34 = ((AbstractC8693xv1) obj18).O;
                                    if (i32 < i34) {
                                        i32 = i34;
                                        obj6 = obj18;
                                    } else {
                                        obj6 = obj19;
                                    }
                                    if (i33 != l6) {
                                        i33++;
                                    }
                                }
                            }
                        }
                        AbstractC8693xv1 abstractC8693xv14 = (AbstractC8693xv1) obj6;
                        Integer valueOf = abstractC8693xv14 != null ? Integer.valueOf(abstractC8693xv14.O) : null;
                        if (c9159zn != null) {
                            int i35 = c9159zn.b;
                            if (valueOf == null || i20 == 3) {
                                T = interfaceC1153Lb22.T(CN1.a) + i35;
                                a = od22.a(interfaceC1153Lb22);
                            } else {
                                T = valueOf.intValue() + i35;
                                a = interfaceC1153Lb22.T(CN1.a);
                            }
                            num2 = Integer.valueOf(a + T);
                        } else {
                            num2 = null;
                        }
                        int intValue = i12 != 0 ? i12 + (num2 != null ? num2.intValue() : valueOf != null ? valueOf.intValue() : od22.a(interfaceC1153Lb22)) : 0;
                        C9159zn c9159zn2 = c9159zn;
                        List c05 = interfaceC1153Lb22.c0(DN1.O, new C5802mM(new C5226k3((OD2) this.P, interfaceC1153Lb22, arrayList3, i6, arrayList6, valueOf, (C5802mM) ((InterfaceC1063Kf0) this.V), 10), true, -1213360416));
                        ArrayList arrayList7 = new ArrayList(c05.size());
                        int size5 = c05.size();
                        for (int i36 = 0; i36 < size5; i36++) {
                            arrayList7.add(((F61) c05.get(i36)).b(b));
                        }
                        return interfaceC1153Lb22.o(i, h, I30.N, new BN1(arrayList7, arrayList3, arrayList, arrayList6, c9159zn2, i, i17, (OD2) this.P, interfaceC1153Lb22, h, intValue, valueOf, arrayList2, num2));
                    }
                    arrayList4.add(((F61) c02.get(i7)).b(I03.m(b, (-od22.d(interfaceC1153Lb22, interfaceC1153Lb22.getLayoutDirection())) - od22.c(interfaceC1153Lb22, interfaceC1153Lb22.getLayoutDirection()), -od22.a(interfaceC1153Lb22))));
                    i7++;
                }
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC5466l02.d((C8105vZ1) this.R, (YZ1) ((InterfaceC0439Ef0) this.S), (YZ1) ((InterfaceC0439Ef0) this.T), (VZ1) ((InterfaceC0439Ef0) this.P), (InterfaceC0439Ef0) this.U, (InterfaceC0439Ef0) this.V, (TO) obj, LU2.h(this.Q | 1));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5226k3(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CR1 cr1, String str, String str2, String str3) {
        super(2);
        this.O = 0;
        this.R = str;
        this.S = str2;
        this.T = str3;
        this.P = cr1;
        this.Q = i;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5226k3(C7797uL c7797uL, CD cd, String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, int i) {
        super(2);
        this.O = 3;
        this.T = c7797uL;
        this.P = cd;
        this.R = str;
        this.S = str2;
        this.U = interfaceC0439Ef0;
        this.V = interfaceC0439Ef02;
        this.Q = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5226k3(C1620Po2 c1620Po2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, W40 w40, C6489p60 c6489p60, C5802mM c5802mM, int i) {
        super(2);
        this.O = 2;
        this.R = c1620Po2;
        this.P = interfaceC0543Ff0;
        this.S = interfaceC0216Cb1;
        this.T = w40;
        this.U = c6489p60;
        this.V = c5802mM;
        this.Q = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5226k3(C1620Po2 c1620Po2, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, P8 p8, InterfaceC0543Ff0 interfaceC0543Ff02, C5802mM c5802mM, int i) {
        super(2);
        this.O = 1;
        this.R = c1620Po2;
        this.S = interfaceC0216Cb1;
        this.P = interfaceC0543Ff0;
        this.T = p8;
        this.U = interfaceC0543Ff02;
        this.V = c5802mM;
        this.Q = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5226k3(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, C5802mM c5802mM, int i2) {
        super(2);
        this.O = i2;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.Q = i;
        this.P = obj4;
        this.U = obj5;
        this.V = c5802mM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5226k3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, int i2) {
        super(2);
        this.O = i2;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.P = obj4;
        this.U = obj5;
        this.V = obj6;
        this.Q = i;
    }
}
