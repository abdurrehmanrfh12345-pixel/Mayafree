package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.lazy.layout.a;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class DE0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DE0(QE0 qe0, InterfaceC8669xp1 interfaceC8669xp1, boolean z, VA0 va0, C2534Yj0 c2534Yj0, InterfaceC2629Zh interfaceC2629Zh, InterfaceC2421Xh interfaceC2421Xh, AS as, InterfaceC1079Kj0 interfaceC1079Kj0) {
        super(2);
        this.O = 0;
        this.R = qe0;
        this.P = true;
        this.S = interfaceC8669xp1;
        this.Q = z;
        this.T = va0;
        this.U = c2534Yj0;
        this.V = interfaceC2629Zh;
        this.W = interfaceC2421Xh;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c9, code lost:
    
        if (defpackage.TX2.b(r0.Q(), java.lang.Integer.valueOf(r14)) == false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0b96  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0bae  */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, CE0] */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        int i;
        int i2;
        Object obj3;
        int i3;
        IE0 ie0;
        IE0 ie02;
        int i4;
        float b;
        int i5;
        long a;
        int h;
        int i6;
        int i7;
        a aVar;
        int i8;
        int i9;
        boolean z;
        int i10;
        int i11;
        GE0 ge0;
        int i12;
        GE0 ge02;
        int i13;
        long j;
        int i14;
        GE0 ge03;
        int i15;
        ArrayList arrayList;
        a aVar2;
        int i16;
        int i17;
        int i18;
        long j2;
        QE0 qe0;
        int i19;
        int i20;
        int i21;
        int i22;
        QE0 qe02;
        ArrayList arrayList2;
        EE0 ee0;
        int i23;
        int i24;
        int[] iArr;
        C8704xy0 c8704xy0;
        int i25;
        int i26;
        FE0[] fe0Arr;
        FE0 fe0;
        int i27;
        C6060nO c6060nO;
        String f;
        boolean z2;
        Object obj4 = this.S;
        Object obj5 = this.W;
        boolean z3 = this.P;
        Object obj6 = this.V;
        Object obj7 = this.U;
        Object obj8 = this.T;
        Object obj9 = this.R;
        switch (this.O) {
            case 0:
                C4524hF0 c4524hF0 = (C4524hF0) obj;
                long j3 = ((JQ) obj2).a;
                QE0 qe03 = (QE0) obj9;
                qe03.q.getValue();
                EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
                EnumC2135Un1 enumC2135Un12 = EnumC2135Un1.N;
                AbstractC7356sZ2.a(j3, z3 ? enumC2135Un12 : enumC2135Un1);
                InterfaceC8669xp1 interfaceC8669xp1 = (InterfaceC8669xp1) obj4;
                int T = z3 ? c4524hF0.O.T(interfaceC8669xp1.a(c4524hF0.O.getLayoutDirection())) : c4524hF0.O.T(androidx.compose.foundation.layout.a.g(interfaceC8669xp1, c4524hF0.O.getLayoutDirection()));
                int T2 = z3 ? c4524hF0.O.T(interfaceC8669xp1.b(c4524hF0.O.getLayoutDirection())) : c4524hF0.O.T(androidx.compose.foundation.layout.a.f(interfaceC8669xp1, c4524hF0.O.getLayoutDirection()));
                int T3 = c4524hF0.O.T(interfaceC8669xp1.d());
                float c = interfaceC8669xp1.c();
                InterfaceC1153Lb2 interfaceC1153Lb2 = c4524hF0.O;
                int T4 = interfaceC1153Lb2.T(c);
                int i28 = T3 + T4;
                int i29 = T + T2;
                if (z3) {
                    i2 = T2;
                    i = i28;
                } else {
                    i = i29;
                    i2 = T2;
                }
                boolean z4 = this.Q;
                if (z3 && !z4) {
                    obj3 = obj9;
                    i3 = T3;
                } else if (z3 && z4) {
                    obj3 = obj9;
                    i3 = T4;
                } else if (z3 || z4) {
                    obj3 = obj9;
                    i3 = i2;
                } else {
                    obj3 = obj9;
                    i3 = T;
                }
                int i30 = i - i3;
                int i31 = i3;
                int i32 = T3;
                long m = I03.m(j3, -i29, -i28);
                C8520xE0 c8520xE0 = (C8520xE0) ((InterfaceC0439Ef0) obj8).a();
                ME0 me0 = c8520xE0.b.a;
                C2534Yj0 c2534Yj0 = (C2534Yj0) obj7;
                if (c2534Yj0.d != null && JQ.c(c2534Yj0.b, j3) && c2534Yj0.c == interfaceC1153Lb2.a()) {
                    ie0 = c2534Yj0.d;
                } else {
                    c2534Yj0.b = j3;
                    c2534Yj0.c = interfaceC1153Lb2.a();
                    ie0 = (IE0) c2534Yj0.a.j(c4524hF0, new JQ(j3));
                    c2534Yj0.d = ie0;
                }
                int length = ie0.a.length;
                if (length != me0.f) {
                    me0.f = length;
                    ArrayList arrayList3 = (ArrayList) me0.h;
                    arrayList3.clear();
                    i4 = length;
                    ie02 = ie0;
                    arrayList3.add(new JE0(0, 0));
                    me0.b = 0;
                    me0.c = 0;
                    me0.d = 0;
                    me0.e = -1;
                    ((ArrayList) me0.i).clear();
                } else {
                    ie02 = ie0;
                    i4 = length;
                }
                InterfaceC2421Xh interfaceC2421Xh = (InterfaceC2421Xh) obj5;
                InterfaceC2629Zh interfaceC2629Zh = (InterfaceC2629Zh) obj6;
                if (z3) {
                    if (interfaceC2629Zh == null) {
                        throw new IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                    }
                    b = interfaceC2629Zh.b();
                } else {
                    if (interfaceC2421Xh == null) {
                        throw new IllegalArgumentException("null horizontalArrangement when isVertical == false".toString());
                    }
                    b = interfaceC2421Xh.b();
                }
                int T5 = interfaceC1153Lb2.T(b);
                int i33 = c8520xE0.b.h().O;
                int h2 = z3 ? JQ.h(j3) - i28 : JQ.i(j3) - i29;
                if (!z4 || h2 > 0) {
                    i5 = h2;
                    a = MX2.a(T, i32);
                } else {
                    if (!z3) {
                        T += h2;
                    }
                    if (z3) {
                        i32 += h2;
                    }
                    i5 = h2;
                    a = MX2.a(T, i32);
                }
                QE0 qe04 = (QE0) obj3;
                int i34 = i5;
                BE0 be0 = new BE0(c8520xE0, c4524hF0, T5, qe04, this.Q, i31, i30, a);
                ?? obj10 = new Object();
                obj10.d = true;
                IE0 ie03 = ie02;
                obj10.f = ie03;
                obj10.c = true;
                obj10.e = ie03;
                obj10.a = i33;
                obj10.b = T5;
                obj10.g = be0;
                obj10.h = me0;
                C80 c80 = new C80(9, me0, (Object) obj10);
                V42 c2 = AbstractC4965j03.c();
                InterfaceC0543Ff0 f2 = c2 != null ? c2.f() : null;
                V42 d = AbstractC4965j03.d(c2);
                try {
                    HE0 he0 = qe04.b;
                    int h3 = he0.b.h();
                    int b2 = AbstractC7835uU1.b(h3, c8520xE0, he0.e);
                    if (h3 != b2) {
                        he0.b.i(b2);
                        he0.f.c(h3);
                    }
                    if (b2 >= i33 && i33 > 0) {
                        i6 = me0.d(i33 - 1);
                        h = 0;
                        AbstractC4965j03.f(c2, d, f2);
                        List a2 = AbstractC3603dZ2.a(c8520xE0, qe03.o, qe03.l);
                        float f3 = qe03.e;
                        if (i31 >= 0) {
                            throw new IllegalArgumentException("negative beforeContentPadding".toString());
                        }
                        if (i30 < 0) {
                            throw new IllegalArgumentException("negative afterContentPadding".toString());
                        }
                        List list = H30.N;
                        I30 i302 = I30.N;
                        CE0 ce0 = obj10;
                        a aVar3 = qe03.k;
                        if (i33 <= 0) {
                            int k = JQ.k(m);
                            int j4 = JQ.j(m);
                            aVar3.c(k, j4, new ArrayList(), (C3874ef) c8520xE0.c, be0, false, i4, false, 0, 0);
                            aVar3.b();
                            if (!C0411Dy0.a(0L, 0L)) {
                                k = I03.i((int) 0, m);
                                j4 = I03.h((int) 0, m);
                            }
                            J61 o = interfaceC1153Lb2.o(I03.i(k + i29, j3), I03.h(j4 + i28, j3), i302, C0619Fy0.i0);
                            int i35 = -i31;
                            int i36 = i34 + i30;
                            if (z3) {
                                enumC2135Un1 = enumC2135Un12;
                            }
                            ee0 = new EE0(null, 0, false, 0.0f, o, false, i4, c80, list, i35, i36, 0, enumC2135Un1, i30, T5);
                            qe02 = qe03;
                        } else {
                            long j5 = j3;
                            int round = Math.round(f3);
                            int i37 = h - round;
                            if (i6 != 0 || i37 >= 0) {
                                i7 = i6;
                            } else {
                                round += i37;
                                i7 = i6;
                                i37 = 0;
                            }
                            C3886ei c3886ei = new C3886ei();
                            int i38 = -i31;
                            if (T5 < 0) {
                                i8 = T5;
                                aVar = aVar3;
                            } else {
                                aVar = aVar3;
                                i8 = 0;
                            }
                            int i39 = i38 + i8;
                            int i40 = i37 + i39;
                            while (i40 < 0 && i7 > 0) {
                                List list2 = list;
                                int i41 = i7 - 1;
                                int i42 = i38;
                                long j6 = j5;
                                CE0 ce02 = ce0;
                                GE0 b3 = ce02.b(i41);
                                c3886ei.add(0, b3);
                                i40 += b3.h;
                                ce0 = ce02;
                                i7 = i41;
                                list = list2;
                                i38 = i42;
                                j5 = j6;
                            }
                            int i43 = i38;
                            List list3 = list;
                            long j7 = j5;
                            CE0 ce03 = ce0;
                            if (i40 < i39) {
                                round += i40;
                                i40 = i39;
                            }
                            int i44 = i40 - i39;
                            int i45 = i34 + i30;
                            int i46 = i45 < 0 ? 0 : i45;
                            int i47 = -i44;
                            int i48 = i7;
                            int i49 = 0;
                            boolean z5 = false;
                            while (i49 < c3886ei.P) {
                                if (i47 >= i46) {
                                    c3886ei.e(i49);
                                    z5 = true;
                                } else {
                                    i48++;
                                    i47 += ((GE0) c3886ei.get(i49)).h;
                                    i49++;
                                }
                            }
                            boolean z6 = z5;
                            int i50 = i48;
                            int i51 = i44;
                            while (i50 < i33) {
                                if (i47 < i46 || i47 <= 0 || c3886ei.isEmpty()) {
                                    int i52 = i46;
                                    GE0 b4 = ce03.b(i50);
                                    z = z6;
                                    FE0[] fe0Arr2 = b4.b;
                                    i9 = i29;
                                    if (fe0Arr2.length == 0) {
                                        i10 = i34;
                                    } else {
                                        int i53 = b4.h;
                                        i47 += i53;
                                        int i54 = i39;
                                        if (i47 <= i39) {
                                            if (fe0Arr2.length == 0) {
                                                throw new NoSuchElementException("Array is empty.");
                                            }
                                            if (fe0Arr2[fe0Arr2.length - 1].a != i33 - 1) {
                                                i51 -= i53;
                                                i7 = i50 + 1;
                                                i27 = 1;
                                                z6 = true;
                                                i50 += i27;
                                                i46 = i52;
                                                i39 = i54;
                                                i29 = i9;
                                            }
                                        }
                                        c3886ei.h(b4);
                                        z6 = z;
                                        i27 = 1;
                                        i50 += i27;
                                        i46 = i52;
                                        i39 = i54;
                                        i29 = i9;
                                    }
                                } else {
                                    i10 = i34;
                                    i9 = i29;
                                    z = z6;
                                }
                                if (i47 >= i10) {
                                    int i55 = i10 - i47;
                                    i47 += i55;
                                    i11 = i51 - i55;
                                    while (i11 < i31 && i7 > 0) {
                                        int i56 = i7 - 1;
                                        GE0 b5 = ce03.b(i56);
                                        c3886ei.add(0, b5);
                                        i11 += b5.h;
                                        i7 = i56;
                                    }
                                    round += i55;
                                    if (i11 < 0) {
                                        round += i11;
                                        i47 += i11;
                                        i11 = 0;
                                    }
                                } else {
                                    i11 = i51;
                                }
                                int round2 = Math.round(f3);
                                float f4 = ((round2 >= 0 ? (char) 65535 : round2 > 0 ? (char) 1 : (char) 0) == (round >= 0 ? (char) 65535 : round > 0 ? (char) 1 : (char) 0) || Math.abs(Math.round(f3)) < Math.abs(round)) ? f3 : round;
                                if (i11 >= 0) {
                                    throw new IllegalArgumentException("negative initial offset".toString());
                                }
                                int i57 = -i11;
                                GE0 ge04 = (GE0) c3886ei.first();
                                FE0[] fe0Arr3 = ge04.b;
                                FE0 fe02 = fe0Arr3.length == 0 ? null : fe0Arr3[0];
                                int i58 = fe02 != null ? fe02.a : 0;
                                GE0 ge05 = (GE0) c3886ei.m();
                                if (ge05 == null || (fe0Arr = ge05.b) == null || (fe0 = (FE0) AbstractC6140ni.C(fe0Arr)) == null) {
                                    ge0 = ge04;
                                    i12 = 0;
                                } else {
                                    i12 = fe0.a;
                                    ge0 = ge04;
                                }
                                int size = a2.size();
                                int i59 = i11;
                                List list4 = a2;
                                int i60 = 0;
                                List list5 = null;
                                while (true) {
                                    ME0 me02 = (ME0) ce03.h;
                                    if (i60 < size) {
                                        int i61 = size;
                                        List list6 = list4;
                                        float f5 = f4;
                                        int intValue = ((Number) list6.get(i60)).intValue();
                                        if (intValue < 0 || intValue >= i58) {
                                            i26 = i58;
                                        } else {
                                            i26 = i58;
                                            int i62 = me02.f;
                                            int g = me02.g(intValue);
                                            FE0 a3 = be0.a(intValue, 0, g, be0.c, ce03.a(0, g));
                                            if (list5 == null) {
                                                list5 = new ArrayList();
                                            }
                                            List list7 = list5;
                                            list7.add(a3);
                                            list5 = list7;
                                        }
                                        i60++;
                                        list4 = list6;
                                        size = i61;
                                        f4 = f5;
                                        i58 = i26;
                                    } else {
                                        float f6 = f4;
                                        int i63 = i58;
                                        List list8 = list4;
                                        List list9 = list5 == null ? list3 : list5;
                                        int size2 = list8.size();
                                        int i64 = 0;
                                        List list10 = null;
                                        while (i64 < size2) {
                                            List list11 = list8;
                                            int intValue2 = ((Number) list8.get(i64)).intValue();
                                            int i65 = size2;
                                            if (i12 + 1 > intValue2 || intValue2 >= i33) {
                                                i25 = i12;
                                            } else {
                                                int i66 = me02.f;
                                                int g2 = me02.g(intValue2);
                                                i25 = i12;
                                                FE0 a4 = be0.a(intValue2, 0, g2, be0.c, ce03.a(0, g2));
                                                if (list10 == null) {
                                                    list10 = new ArrayList();
                                                }
                                                List list12 = list10;
                                                list12.add(a4);
                                                list10 = list12;
                                            }
                                            i64++;
                                            list8 = list11;
                                            size2 = i65;
                                            i12 = i25;
                                        }
                                        int i67 = i12;
                                        List list13 = list10 == null ? list3 : list10;
                                        if (i31 > 0 || T5 < 0) {
                                            int i68 = c3886ei.P;
                                            GE0 ge06 = ge0;
                                            int i69 = i59;
                                            int i70 = 0;
                                            while (i70 < i68) {
                                                int i71 = ((GE0) c3886ei.get(i70)).h;
                                                if (i69 != 0 && i71 <= i69 && i70 != TK.l(c3886ei)) {
                                                    i69 -= i71;
                                                    i70++;
                                                    ge06 = (GE0) c3886ei.get(i70);
                                                }
                                                ge02 = ge06;
                                                i13 = i69;
                                            }
                                            ge02 = ge06;
                                            i13 = i69;
                                        } else {
                                            ge02 = ge0;
                                            i13 = i59;
                                        }
                                        if (z3) {
                                            i14 = JQ.i(m);
                                            j = m;
                                        } else {
                                            j = m;
                                            i14 = I03.i(i47, j);
                                        }
                                        int h4 = z3 ? I03.h(i47, j) : JQ.h(j);
                                        int i72 = z3 ? h4 : i14;
                                        boolean z7 = i47 < Math.min(i72, i10);
                                        if (z7 && i57 != 0) {
                                            throw new IllegalStateException("non-zero firstLineScrollOffset".toString());
                                        }
                                        int d2 = c3886ei.d();
                                        int i73 = i14;
                                        long j8 = j;
                                        int i74 = 0;
                                        for (int i75 = 0; i75 < d2; i75++) {
                                            i74 += ((GE0) c3886ei.get(i75)).b.length;
                                        }
                                        ArrayList arrayList4 = new ArrayList(i74);
                                        if (!z7) {
                                            ge03 = ge02;
                                            i15 = i33;
                                            arrayList = arrayList4;
                                            aVar2 = aVar;
                                            i16 = T5;
                                            i17 = h4;
                                            i18 = i10;
                                            j2 = j8;
                                            qe0 = qe03;
                                            i19 = i73;
                                            i20 = i67;
                                            int size3 = list9.size() - 1;
                                            if (size3 >= 0) {
                                                int i76 = i57;
                                                while (true) {
                                                    int i77 = size3 - 1;
                                                    FE0 fe03 = (FE0) list9.get(size3);
                                                    i76 -= fe03.n;
                                                    fe03.a(i76, 0, i19, i17);
                                                    arrayList.add(fe03);
                                                    if (i77 >= 0) {
                                                        size3 = i77;
                                                    }
                                                }
                                            }
                                            int d3 = c3886ei.d();
                                            int i78 = i57;
                                            int i79 = 0;
                                            while (i79 < d3) {
                                                GE0 ge07 = (GE0) c3886ei.get(i79);
                                                FE0[] a5 = ge07.a(i78, i19, i17);
                                                int length2 = a5.length;
                                                C3886ei c3886ei2 = c3886ei;
                                                int i80 = 0;
                                                while (i80 < length2) {
                                                    arrayList.add(a5[i80]);
                                                    i80++;
                                                    d3 = d3;
                                                }
                                                i78 += ge07.h;
                                                i79++;
                                                c3886ei = c3886ei2;
                                                d3 = d3;
                                            }
                                            int size4 = list13.size();
                                            for (int i81 = 0; i81 < size4; i81++) {
                                                FE0 fe04 = (FE0) list13.get(i81);
                                                fe04.a(i78, 0, i19, i17);
                                                arrayList.add(fe04);
                                                i78 += fe04.n;
                                            }
                                        } else {
                                            if (!list9.isEmpty() || !list13.isEmpty()) {
                                                throw new IllegalArgumentException("no items".toString());
                                            }
                                            int d4 = c3886ei.d();
                                            int[] iArr2 = new int[d4];
                                            for (int i82 = 0; i82 < d4; i82++) {
                                                iArr2[i82] = ((GE0) c3886ei.get(!z4 ? i82 : (d4 - i82) - 1)).g;
                                            }
                                            int[] iArr3 = new int[d4];
                                            for (int i83 = 0; i83 < d4; i83++) {
                                                iArr3[i83] = 0;
                                            }
                                            if (!z3) {
                                                i23 = d4;
                                                if (interfaceC2421Xh == null) {
                                                    throw new IllegalArgumentException("null horizontalArrangement".toString());
                                                }
                                                ge03 = ge02;
                                                aVar2 = aVar;
                                                i16 = T5;
                                                i24 = i72;
                                                i17 = h4;
                                                iArr = iArr3;
                                                qe0 = qe03;
                                                i19 = i73;
                                                i20 = i67;
                                                i18 = i10;
                                                j2 = j8;
                                                i15 = i33;
                                                arrayList = arrayList4;
                                                interfaceC2421Xh.i(c4524hF0, i24, iArr2, HD0.N, iArr);
                                            } else {
                                                if (interfaceC2629Zh == null) {
                                                    throw new IllegalArgumentException("null verticalArrangement".toString());
                                                }
                                                i23 = d4;
                                                interfaceC2629Zh.d(c4524hF0, i72, iArr2, iArr3);
                                                ge03 = ge02;
                                                i15 = i33;
                                                i24 = i72;
                                                iArr = iArr3;
                                                arrayList = arrayList4;
                                                aVar2 = aVar;
                                                i16 = T5;
                                                i17 = h4;
                                                i18 = i10;
                                                j2 = j8;
                                                qe0 = qe03;
                                                i19 = i73;
                                                i20 = i67;
                                            }
                                            if (z4) {
                                                C8704xy0 c8704xy02 = new C8704xy0(0, i23 - 1, 1);
                                                c8704xy0 = new C8704xy0(c8704xy02.O, 0, -c8704xy02.P);
                                            } else {
                                                c8704xy0 = new C8704xy0(0, i23 - 1, 1);
                                            }
                                            int i84 = c8704xy0.N;
                                            int i85 = c8704xy0.O;
                                            int i86 = c8704xy0.P;
                                            if ((i86 > 0 && i84 <= i85) || (i86 < 0 && i85 <= i84)) {
                                                while (true) {
                                                    int i87 = iArr[i84];
                                                    GE0 ge08 = (GE0) c3886ei.get(!z4 ? i84 : (i23 - i84) - 1);
                                                    if (z4) {
                                                        i87 = (i24 - i87) - ge08.g;
                                                    }
                                                    FE0[] a6 = ge08.a(i87, i19, i17);
                                                    int i88 = 0;
                                                    for (int length3 = a6.length; i88 < length3; length3 = length3) {
                                                        arrayList.add(a6[i88]);
                                                        i88++;
                                                    }
                                                    if (i84 != i85) {
                                                        i84 += i86;
                                                    }
                                                }
                                            }
                                        }
                                        aVar2.c(i19, i17, arrayList, (C3874ef) be0.a.c, be0, false, i4, false, i13, i47);
                                        aVar2.b();
                                        if (C0411Dy0.a(0L, 0L)) {
                                            i21 = i19;
                                            i22 = i17;
                                        } else {
                                            int i89 = z3 ? i17 : i19;
                                            int i90 = I03.i(Math.max(i19, (int) 0), j2);
                                            i22 = I03.h(Math.max(i17, (int) 0), j2);
                                            int i91 = z3 ? i22 : i90;
                                            if (i91 != i89) {
                                                int size5 = arrayList.size();
                                                for (int i92 = 0; i92 < size5; i92++) {
                                                    ((FE0) arrayList.get(i92)).o = i91;
                                                }
                                            }
                                            i21 = i90;
                                        }
                                        int i93 = i20;
                                        boolean z8 = i93 != i15 + (-1) || i47 > i18;
                                        qe02 = qe0;
                                        J61 o2 = interfaceC1153Lb2.o(I03.i(i21 + i9, j7), I03.h(i22 + i28, j7), i302, new C6258oB(arrayList, qe02.p, 2));
                                        if (list9.isEmpty() && list13.isEmpty()) {
                                            arrayList2 = arrayList;
                                        } else {
                                            ArrayList arrayList5 = new ArrayList(arrayList.size());
                                            int size6 = arrayList.size();
                                            int i94 = 0;
                                            while (i94 < size6) {
                                                Object obj11 = arrayList.get(i94);
                                                int i95 = ((FE0) obj11).a;
                                                int i96 = i63;
                                                if (i96 <= i95 && i95 <= i93) {
                                                    arrayList5.add(obj11);
                                                }
                                                i94++;
                                                i63 = i96;
                                            }
                                            arrayList2 = arrayList5;
                                        }
                                        if (z3) {
                                            enumC2135Un1 = enumC2135Un12;
                                        }
                                        ee0 = new EE0(ge03, i13, z8, f6, o2, z, i4, c80, arrayList2, i43, i45, i15, enumC2135Un1, i30, i16);
                                    }
                                }
                            }
                            i9 = i29;
                            z = z6;
                            i10 = i34;
                            if (i47 >= i10) {
                            }
                            int round22 = Math.round(f3);
                            if ((round22 >= 0 ? (char) 65535 : round22 > 0 ? (char) 1 : (char) 0) == (round >= 0 ? (char) 65535 : round > 0 ? (char) 1 : (char) 0)) {
                            }
                            if (i11 >= 0) {
                            }
                        }
                        qe02.f(ee0, false);
                        return ee0;
                    }
                    int d5 = me0.d(b2);
                    h = he0.c.h();
                    i6 = d5;
                    AbstractC4965j03.f(c2, d, f2);
                    List a22 = AbstractC3603dZ2.a(c8520xE0, qe03.o, qe03.l);
                    float f32 = qe03.e;
                    if (i31 >= 0) {
                    }
                } catch (Throwable th) {
                    AbstractC4965j03.f(c2, d, f2);
                    throw th;
                }
                break;
            default:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    String str = (String) obj9;
                    if (z3 && JZ2.h(str)) {
                        to.b0(-1530621422);
                        to.r(false);
                    } else {
                        J92 j92 = (J92) obj5;
                        EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) obj4;
                        if (JZ2.i()) {
                            to.b0(-204452053);
                            C9113zb1 c9113zb1 = C9113zb1.b;
                            float f7 = 20;
                            InterfaceC0216Cb1 p = androidx.compose.foundation.layout.a.p(CP0.a(d.d(c9113zb1, 1.0f), new C7809uO(3, 16)), f7, 12, f7, 8);
                            C8803yM1 b6 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                            int i97 = to.P;
                            InterfaceC3431ct1 n = to.n();
                            InterfaceC0216Cb1 h5 = CP0.h(to, p);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo0 = JO.b;
                            boolean z9 = to.a instanceof InterfaceC1693Qh;
                            if (!z9) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.O) {
                                to.m(c0995Jo0);
                            } else {
                                to.o0();
                            }
                            C6060nO c6060nO2 = JO.f;
                            YQ2.c(to, c6060nO2, b6);
                            C6060nO c6060nO3 = JO.e;
                            YQ2.c(to, c6060nO3, n);
                            C6060nO c6060nO4 = JO.g;
                            if (!to.O) {
                                c6060nO = c6060nO3;
                                break;
                            } else {
                                c6060nO = c6060nO3;
                            }
                            AbstractC4244g8.n(i97, to, i97, c6060nO4);
                            C6060nO c6060nO5 = JO.d;
                            YQ2.c(to, c6060nO5, h5);
                            boolean z10 = this.Q;
                            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) obj8;
                            String str2 = (String) obj9;
                            C5129jf1 c5129jf1 = (C5129jf1) obj7;
                            C5218k10 c5218k10 = (C5218k10) obj6;
                            FG.d(z10 ? M03.Y() : M03.l(), p13.g(z10 ? R.string.shell_common_menu : R.string.shell_common_back, to), 0.0f, new C3171br(interfaceC7329sT, c5218k10, c5129jf1, str2, z10), to, 0);
                            AbstractC8216w03.a(to, d.p(c9113zb1, 14));
                            to.b0(594933520);
                            String g3 = str2.equals("home") ? HR2.h(enumC0392Dt1).e : p13.g(AbstractC4839iV0.l(str2), to);
                            to.r(false);
                            C6655pl2 M = C7562tO2.M(27.0f, C3370ce0.W, -0.3f);
                            long d6 = AbstractC2772aG.d();
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            AbstractC2020Tk2.b(g3, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), d6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, M, to, 0, 3120, 55288);
                            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                            int i98 = to.P;
                            InterfaceC3431ct1 n2 = to.n();
                            InterfaceC0216Cb1 h6 = CP0.h(to, c9113zb1);
                            if (!z9) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.O) {
                                to.m(c0995Jo0);
                            } else {
                                to.o0();
                            }
                            YQ2.c(to, c6060nO2, e);
                            YQ2.c(to, c6060nO, n2);
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i98))) {
                                AbstractC4244g8.n(i98, to, i98, c6060nO4);
                            }
                            YQ2.c(to, c6060nO5, h6);
                            b bVar = b.a;
                            C1854Rv0 S = M03.S();
                            if (((Number) ((InterfaceC1367Nd1) j92).getValue()).intValue() > 0) {
                                to.b0(1299088821);
                                f = p13.h(R.string.shell_app_notifications_unread, new Object[]{String.valueOf(((Number) j92.getValue()).intValue())}, to);
                                to.r(false);
                            } else {
                                f = AT0.f(to, -2036298657, R.string.shell_common_notifications, to, false);
                            }
                            FG.d(S, f, 0.0f, new YT0(interfaceC7329sT, str2, c5129jf1, c5218k10, 20), to, 0);
                            to.b0(-2036293467);
                            if (((Number) j92.getValue()).intValue() > 0) {
                                z2 = false;
                                AbstractC5426kr.a(androidx.compose.foundation.a.b(LZ2.f(d.l(bVar.b(c9113zb1, C7363sb1.Q), 10), AbstractC6304oM1.a), AbstractC2772aG.b(), PO2.a), to, 0);
                            } else {
                                z2 = false;
                            }
                            to.r(z2);
                            to.r(true);
                            to.r(true);
                            to.r(z2);
                        } else {
                            to.b0(-201164937);
                            C5802mM o3 = AbstractC1416Np2.o(1838737839, to, new K8(23, str, enumC0392Dt1));
                            C5802mM o4 = AbstractC1416Np2.o(-649797779, to, new C2665Zq((InterfaceC7329sT) obj8, (C5218k10) obj6, (C5129jf1) obj7, (String) obj9, this.Q));
                            C5802mM o5 = AbstractC1416Np2.o(70836644, to, new C2975b4((InterfaceC7329sT) obj8, (String) obj9, (C5129jf1) obj7, (C5218k10) obj6, (InterfaceC1367Nd1) j92));
                            float f8 = AbstractC3158bn2.a;
                            long j9 = ZK.g;
                            long j10 = ZK.h;
                            C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
                            C2907an2 c2907an2 = c4547hL.P;
                            if (c2907an2 == null) {
                                int i99 = AbstractC3909en2.a;
                                c2907an2 = new C2907an2(AbstractC4798iL.c(c4547hL, 35), AbstractC4798iL.c(c4547hL, AbstractC3909en2.c), AbstractC4798iL.c(c4547hL, AbstractC3909en2.b), AbstractC4798iL.c(c4547hL, AbstractC3909en2.a), AbstractC4798iL.c(c4547hL, AbstractC3909en2.d));
                                c4547hL.P = c2907an2;
                            }
                            if (j9 == 16) {
                                j9 = c2907an2.a;
                            }
                            long j11 = j9;
                            long j12 = j10 != 16 ? j10 : c2907an2.b;
                            long j13 = j10 != 16 ? j10 : c2907an2.c;
                            long j14 = j10 != 16 ? j10 : c2907an2.d;
                            if (j10 == 16) {
                                j10 = c2907an2.e;
                            }
                            AbstractC2513Ye.a(o3, null, o4, o5, 0.0f, null, new C2907an2(j11, j12, j13, j14, j10), to, 3462);
                            to.r(false);
                        }
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DE0(boolean z, String str, boolean z2, EnumC0392Dt1 enumC0392Dt1, InterfaceC7329sT interfaceC7329sT, C5129jf1 c5129jf1, C5218k10 c5218k10, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(2);
        this.O = 1;
        this.P = z;
        this.R = str;
        this.Q = z2;
        this.S = enumC0392Dt1;
        this.T = interfaceC7329sT;
        this.U = c5129jf1;
        this.V = c5218k10;
        this.W = interfaceC1367Nd1;
    }
}
