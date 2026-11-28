package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ED extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public Long S;
    public int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ED(Long l, CS cs) {
        super(2, cs);
        this.W = l;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ED) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ED ed = new ED(this.W, cs);
        ed.V = obj;
        return ed;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x037f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0283 A[LOOP:1: B:22:0x0281->B:23:0x0283, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x034a A[LOOP:5: B:61:0x0344->B:63:0x034a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0369 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0380 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bc A[Catch: all -> 0x008d, TRY_LEAVE, TryCatch #4 {all -> 0x008d, blocks: (B:75:0x006a, B:76:0x0072, B:78:0x0078, B:83:0x0091, B:85:0x0095, B:87:0x0099, B:88:0x009e, B:89:0x00a2, B:91:0x00a8, B:96:0x00b8, B:98:0x01bc, B:118:0x00c9, B:120:0x00cd, B:121:0x00de, B:123:0x00e4, B:125:0x00f0, B:126:0x00f5, B:127:0x00f9, B:129:0x00ff, B:134:0x010f, B:136:0x0115, B:137:0x0119, B:144:0x0126, B:146:0x012a, B:147:0x013b, B:149:0x0141, B:151:0x014d, B:152:0x0152, B:153:0x0156, B:155:0x015c, B:160:0x016c, B:162:0x0170, B:163:0x0174, B:169:0x017f, B:171:0x018b, B:173:0x018f, B:174:0x0194, B:175:0x0198, B:177:0x019e, B:182:0x01ae), top: B:73:0x0068 }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Long l;
        Object obj2;
        C6633pg0 c6633pg0;
        C1727Qp1 c1727Qp1;
        C6633pg0 c6633pg02;
        C1727Qp1 c1727Qp12;
        C6633pg0 c6633pg03;
        C6633pg0 c6633pg04;
        int intValue;
        Object obj3;
        C6633pg0 c6633pg05;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        XB xb;
        C8461x c8461x;
        int size;
        ArrayList arrayList;
        String str;
        C4007fB1 g;
        Iterator it;
        int i;
        int i2;
        boolean z;
        int i3;
        Iterator it2;
        int i4;
        int i5;
        Iterator it3;
        Z8 z8;
        Iterator it4;
        C8015vD c8015vD;
        int i6;
        C5256kA1 c5256kA1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i7 = this.U;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        try {
            if (i7 == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.V;
                C4625he1 c4625he1 = C5520lE.c;
                this.V = interfaceC7329sT2;
                this.R = c4625he1;
                Long l2 = this.W;
                this.S = l2;
                this.U = 1;
                if (c4625he1.d(this, null) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC7329sT = interfaceC7329sT2;
                l = l2;
                obj2 = c4625he1;
            } else {
                if (i7 != 1) {
                    if (i7 == 2) {
                        LX2.c(obj);
                    }
                    if (i7 != 3) {
                        if (i7 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return c0589Fq2;
                    }
                    intValue = this.T;
                    c6633pg04 = (C6633pg0) this.R;
                    interfaceC7329sT = (InterfaceC7329sT) this.V;
                    LX2.c(obj);
                    interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC7329sT.i().P(C1779Rc1.S);
                    xb = new XB(new C3606da1(16), 4, 40000L);
                    c8461x = new C8461x(interfaceC1974Sz0, 9);
                    ArrayList arrayList2 = c6633pg04.c;
                    size = arrayList2.size();
                    arrayList = new ArrayList(size);
                    str = c6633pg04.a;
                    g = AbstractC7582tT2.g(str);
                    it = arrayList2.iterator();
                    i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i2 = 2;
                            z = true;
                            break;
                        }
                        i6 = i + 1;
                        c5256kA1 = (C5256kA1) it.next();
                        if (((Boolean) c8461x.a()).booleanValue()) {
                            i2 = 2;
                            z = false;
                            break;
                        }
                        arrayList.add(xb.a(g, c5256kA1.a, i, c8461x));
                        g.h(c5256kA1.a);
                        C5520lE.a.B(new C8515xD(i6, size));
                        it = it;
                        i = i6;
                    }
                    int[][] iArr = new int[i2];
                    for (i3 = 0; i3 < i2; i3++) {
                        iArr[i3] = new int[EnumC0636Gc1.U.d()];
                    }
                    int[] iArr2 = new int[i2];
                    int[] iArr3 = new int[i2];
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C0844Ic1 c0844Ic1 = (C0844Ic1) it2.next();
                        int[] iArr4 = iArr[c0844Ic1.b];
                        int ordinal = c0844Ic1.d.ordinal();
                        iArr4[ordinal] = iArr4[ordinal] + 1;
                        int i8 = c0844Ic1.b;
                        int i9 = iArr2[i8];
                        int i10 = c0844Ic1.e;
                        if (i10 > 1000) {
                            i10 = 1000;
                        }
                        iArr2[i8] = i9 + i10;
                        iArr3[i8] = iArr3[i8] + 1;
                    }
                    int[] iArr5 = new int[2];
                    i5 = 0;
                    for (i4 = 2; i5 < i4; i4 = 2) {
                        int i11 = iArr3[i5];
                        iArr5[i5] = i11 == 0 ? 0 : iArr2[i5] / i11;
                        i5++;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (((C0844Ic1) next).d.compareTo(EnumC0636Gc1.Q) >= 0) {
                            arrayList3.add(next);
                        }
                    }
                    z8 = new Z8(arrayList, SK.l0(SK.k0(arrayList3, new C7107ra(new C4528hG0(21), 19)), 3), iArr5, iArr, z);
                    if (interfaceC1974Sz0 != null && interfaceC1974Sz0.c()) {
                        C5520lE c5520lE = C5520lE.a;
                        ArrayList arrayList4 = c6633pg04.c;
                        ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
                        it4 = arrayList4.iterator();
                        while (it4.hasNext()) {
                            arrayList5.add(((C5256kA1) it4.next()).c);
                        }
                        c8015vD = new C8015vD(z8, intValue, str, arrayList5);
                        this.V = null;
                        this.R = null;
                        this.U = 4;
                        if (C5520lE.a(c8015vD, this) != enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    return c0589Fq2;
                }
                l = this.S;
                Object obj4 = (InterfaceC3872ee1) this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                LX2.c(obj);
                obj2 = obj4;
            }
            if (l != null) {
                Iterator it5 = C5520lE.i.c.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj3 = null;
                        break;
                    }
                    obj3 = it5.next();
                    if (((C5863mb0) obj3).a == l.longValue()) {
                        break;
                    }
                }
                C5863mb0 c5863mb0 = (C5863mb0) obj3;
                if (c5863mb0 != null) {
                    String str2 = c5863mb0.d;
                    List list = c5863mb0.c;
                    try {
                        c6633pg05 = new C6633pg0(str2);
                        Iterator it6 = list.iterator();
                        while (it6.hasNext() && c6633pg05.c((String) it6.next()) != null) {
                        }
                    } catch (Exception unused) {
                        c6633pg05 = null;
                    }
                    if (c6633pg05 != null) {
                        c1727Qp1 = new C1727Qp1(c6633pg05, new Integer(c5863mb0.h));
                        if (c1727Qp1 == null) {
                            c1727Qp1 = new C1727Qp1(null, new Integer(0));
                        }
                        ((C4625he1) obj2).f(null);
                        c6633pg04 = (C6633pg0) c1727Qp1.N;
                        intValue = ((Number) c1727Qp1.O).intValue();
                        if (c6633pg04 != null) {
                            ArrayList arrayList6 = c6633pg04.c;
                            if (!arrayList6.isEmpty()) {
                                C5520lE c5520lE2 = C5520lE.a;
                                C8515xD c8515xD = new C8515xD(0, arrayList6.size());
                                this.V = interfaceC7329sT;
                                this.R = c6633pg04;
                                this.S = null;
                                this.T = intValue;
                                this.U = 3;
                                if (C5520lE.a(c8515xD, this) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC7329sT.i().P(C1779Rc1.S);
                                xb = new XB(new C3606da1(16), 4, 40000L);
                                c8461x = new C8461x(interfaceC1974Sz0, 9);
                                ArrayList arrayList22 = c6633pg04.c;
                                size = arrayList22.size();
                                arrayList = new ArrayList(size);
                                str = c6633pg04.a;
                                g = AbstractC7582tT2.g(str);
                                it = arrayList22.iterator();
                                i = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                    }
                                    arrayList.add(xb.a(g, c5256kA1.a, i, c8461x));
                                    g.h(c5256kA1.a);
                                    C5520lE.a.B(new C8515xD(i6, size));
                                    it = it;
                                    i = i6;
                                }
                                int[][] iArr6 = new int[i2];
                                while (i3 < i2) {
                                }
                                int[] iArr22 = new int[i2];
                                int[] iArr32 = new int[i2];
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                }
                                int[] iArr52 = new int[2];
                                i5 = 0;
                                while (i5 < i4) {
                                }
                                ArrayList arrayList32 = new ArrayList();
                                it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                }
                                z8 = new Z8(arrayList, SK.l0(SK.k0(arrayList32, new C7107ra(new C4528hG0(21), 19)), 3), iArr52, iArr6, z);
                                if (interfaceC1974Sz0 != null) {
                                    C5520lE c5520lE3 = C5520lE.a;
                                    ArrayList arrayList42 = c6633pg04.c;
                                    ArrayList arrayList52 = new ArrayList(UK.t(arrayList42, 10));
                                    it4 = arrayList42.iterator();
                                    while (it4.hasNext()) {
                                    }
                                    c8015vD = new C8015vD(z8, intValue, str, arrayList52);
                                    this.V = null;
                                    this.R = null;
                                    this.U = 4;
                                    if (C5520lE.a(c8015vD, this) != enumC7579tT) {
                                    }
                                }
                            }
                        }
                        C5520lE c5520lE4 = C5520lE.a;
                        C8265wD c8265wD = C8265wD.a;
                        this.V = null;
                        this.R = null;
                        this.S = null;
                        this.U = 2;
                        return C5520lE.a(c8265wD, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
                    }
                }
                c1727Qp1 = null;
                if (c1727Qp1 == null) {
                }
                ((C4625he1) obj2).f(null);
                c6633pg04 = (C6633pg0) c1727Qp1.N;
                intValue = ((Number) c1727Qp1.O).intValue();
                if (c6633pg04 != null) {
                }
                C5520lE c5520lE42 = C5520lE.a;
                C8265wD c8265wD2 = C8265wD.a;
                this.V = null;
                this.R = null;
                this.S = null;
                this.U = 2;
                if (C5520lE.a(c8265wD2, this) == enumC7579tT) {
                }
            } else {
                C6633pg0 c6633pg06 = C5520lE.j;
                if (c6633pg06 != null) {
                    String str3 = c6633pg06.a;
                    ArrayList arrayList7 = c6633pg06.c;
                    ArrayList arrayList8 = new ArrayList(UK.t(arrayList7, 10));
                    Iterator it7 = arrayList7.iterator();
                    while (it7.hasNext()) {
                        arrayList8.add(((C5256kA1) it7.next()).c);
                    }
                    try {
                        c6633pg03 = new C6633pg0(str3);
                        Iterator it8 = arrayList8.iterator();
                        while (it8.hasNext() && c6633pg03.c((String) it8.next()) != null) {
                        }
                    } catch (Exception unused2) {
                        c6633pg03 = null;
                    }
                    if (c6633pg03 != null) {
                        C4808iN1 c4808iN1 = C5520lE.i.b;
                        c1727Qp12 = new C1727Qp1(c6633pg03, new Integer(c4808iN1 != null ? c4808iN1.c : 0));
                        c1727Qp1 = c1727Qp12;
                    }
                    c1727Qp1 = null;
                } else {
                    C6633pg0 c6633pg07 = C5520lE.k;
                    if (c6633pg07 != null) {
                        String str4 = c6633pg07.a;
                        ArrayList arrayList9 = c6633pg07.c;
                        ArrayList arrayList10 = new ArrayList(UK.t(arrayList9, 10));
                        Iterator it9 = arrayList9.iterator();
                        while (it9.hasNext()) {
                            arrayList10.add(((C5256kA1) it9.next()).c);
                        }
                        try {
                            c6633pg02 = new C6633pg0(str4);
                            Iterator it10 = arrayList10.iterator();
                            while (it10.hasNext() && c6633pg02.c((String) it10.next()) != null) {
                            }
                        } catch (Exception unused3) {
                            c6633pg02 = null;
                        }
                        if (c6633pg02 != null) {
                            C9015zD c9015zD = C5520lE.n;
                            c1727Qp12 = new C1727Qp1(c6633pg02, new Integer(c9015zD != null ? c9015zD.c : 0));
                            c1727Qp1 = c1727Qp12;
                        }
                    } else {
                        C5863mb0 c5863mb02 = (C5863mb0) SK.T(C5520lE.i.c);
                        if (c5863mb02 != null) {
                            String str5 = c5863mb02.d;
                            List list2 = c5863mb02.c;
                            try {
                                c6633pg0 = new C6633pg0(str5);
                                Iterator it11 = list2.iterator();
                                while (it11.hasNext() && c6633pg0.c((String) it11.next()) != null) {
                                }
                            } catch (Exception unused4) {
                                c6633pg0 = null;
                            }
                            if (c6633pg0 != null) {
                                c1727Qp1 = new C1727Qp1(c6633pg0, new Integer(c5863mb02.h));
                            }
                        }
                    }
                    c1727Qp1 = null;
                }
                if (c1727Qp1 == null) {
                }
                ((C4625he1) obj2).f(null);
                c6633pg04 = (C6633pg0) c1727Qp1.N;
                intValue = ((Number) c1727Qp1.O).intValue();
                if (c6633pg04 != null) {
                }
                C5520lE c5520lE422 = C5520lE.a;
                C8265wD c8265wD22 = C8265wD.a;
                this.V = null;
                this.R = null;
                this.S = null;
                this.U = 2;
                if (C5520lE.a(c8265wD22, this) == enumC7579tT) {
                }
            }
            return c0589Fq2;
        } catch (Throwable th) {
            ((C4625he1) obj2).f(null);
            throw th;
        }
    }
}
