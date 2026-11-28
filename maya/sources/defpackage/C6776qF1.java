package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: qF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6776qF1 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public List R;
    public List S;
    public List T;
    public C1056Kd1 U;
    public C1056Kd1 V;
    public C1056Kd1 W;
    public Set X;
    public C1056Kd1 Y;
    public int Z;
    public /* synthetic */ InterfaceC1359Nb1 a0;
    public final /* synthetic */ C7025rF1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6776qF1(C7025rF1 c7025rF1, CS cs) {
        super(3, cs);
        this.b0 = c7025rF1;
    }

    public static final void x(C7025rF1 c7025rF1, List list, List list2, List list3, C1056Kd1 c1056Kd1, C1056Kd1 c1056Kd12, C1056Kd1 c1056Kd13, C1056Kd1 c1056Kd14) {
        synchronized (c7025rF1.b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i = 0; i < size; i++) {
                    YO yo = (YO) list3.get(i);
                    yo.c();
                    c7025rF1.D(yo);
                }
                list3.clear();
                Object[] objArr = c1056Kd1.b;
                long[] jArr = c1056Kd1.a;
                int length = jArr.length - 2;
                long j = -9187201950435737472L;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        long[] jArr2 = jArr;
                        if ((((~j2) << 7) & j2 & j) != j) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j2 & 255) < 128) {
                                    YO yo2 = (YO) objArr[(i2 << 3) + i4];
                                    yo2.c();
                                    c7025rF1.D(yo2);
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                        jArr = jArr2;
                        j = -9187201950435737472L;
                    }
                }
                c1056Kd1.b();
                Object[] objArr2 = c1056Kd12.b;
                long[] jArr3 = c1056Kd12.a;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j3 = jArr3[i5];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j3 & 255) < 128) {
                                    ((YO) objArr2[(i5 << 3) + i7]).i();
                                }
                                j3 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                c1056Kd12.b();
                c1056Kd13.b();
                Object[] objArr3 = c1056Kd14.b;
                long[] jArr4 = c1056Kd14.a;
                int length3 = jArr4.length - 2;
                if (length3 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j4 = jArr4[i8];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8 - ((~(i8 - length3)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j4 & 255) < 128) {
                                    YO yo3 = (YO) objArr3[(i8 << 3) + i10];
                                    yo3.c();
                                    c7025rF1.D(yo3);
                                }
                                j4 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            }
                        }
                        if (i8 == length3) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                c1056Kd14.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void y(List list, C7025rF1 c7025rF1) {
        list.clear();
        synchronized (c7025rF1.b) {
            try {
                ArrayList arrayList = c7025rF1.j;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    list.add((AbstractC0324Dc1) arrayList.get(i));
                }
                c7025rF1.j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C6776qF1 c6776qF1 = new C6776qF1(this.b0, (CS) obj3);
        c6776qF1.a0 = (InterfaceC1359Nb1) obj2;
        c6776qF1.u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x014c -> B:6:0x0153). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x01e3 -> B:20:0x01de). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1359Nb1 interfaceC1359Nb1;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C1056Kd1 c1056Kd1;
        C1056Kd1 c1056Kd12;
        C1056Kd1 c1056Kd13;
        ZN1 zn1;
        C1056Kd1 c1056Kd14;
        ZN1 zn12;
        ArrayList arrayList4;
        ArrayList arrayList5;
        C1056Kd1 c1056Kd15;
        C1056Kd1 c1056Kd16;
        ArrayList arrayList6;
        Object obj2;
        C1865Ry c1865Ry;
        ArrayList arrayList7;
        C1056Kd1 c1056Kd17;
        H30 h30;
        C6776qF1 c6776qF1 = this;
        int i = 1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = c6776qF1.Z;
        if (i2 == 0) {
            LX2.c(obj);
            interfaceC1359Nb1 = c6776qF1.a0;
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            int i3 = XN1.a;
            c1056Kd1 = new C1056Kd1();
            c1056Kd12 = new C1056Kd1();
            c1056Kd13 = new C1056Kd1();
            zn1 = new ZN1(c1056Kd13);
            c1056Kd14 = new C1056Kd1();
            synchronized (c6776qF1.b0.b) {
            }
        } else if (i2 == 1) {
            C1056Kd1 c1056Kd18 = c6776qF1.Y;
            Set set = c6776qF1.X;
            C1056Kd1 c1056Kd19 = c6776qF1.W;
            C1056Kd1 c1056Kd110 = c6776qF1.V;
            c1056Kd1 = c6776qF1.U;
            ?? r10 = c6776qF1.T;
            ?? r11 = c6776qF1.S;
            ?? r12 = c6776qF1.R;
            InterfaceC1359Nb1 interfaceC1359Nb12 = c6776qF1.a0;
            LX2.c(obj);
            zn12 = set;
            arrayList5 = r10;
            arrayList4 = r11;
            arrayList6 = r12;
            c1056Kd16 = c1056Kd18;
            c1056Kd13 = c1056Kd19;
            c1056Kd15 = c1056Kd110;
            interfaceC1359Nb1 = interfaceC1359Nb12;
            C1056Kd1 c1056Kd111 = c1056Kd1;
            if (C7025rF1.r(c6776qF1.b0)) {
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1056Kd1 c1056Kd112 = c6776qF1.Y;
            Set set2 = c6776qF1.X;
            C1056Kd1 c1056Kd113 = c6776qF1.W;
            C1056Kd1 c1056Kd114 = c6776qF1.V;
            c1056Kd1 = c6776qF1.U;
            ?? r102 = c6776qF1.T;
            ?? r112 = c6776qF1.S;
            ?? r122 = c6776qF1.R;
            InterfaceC1359Nb1 interfaceC1359Nb13 = c6776qF1.a0;
            LX2.c(obj);
            arrayList6 = r122;
            zn1 = set2;
            EnumC7579tT enumC7579tT2 = enumC7579tT;
            C1056Kd1 c1056Kd115 = c1056Kd114;
            arrayList3 = r102;
            c1056Kd14 = c1056Kd112;
            interfaceC1359Nb1 = interfaceC1359Nb13;
            c1056Kd13 = c1056Kd113;
            arrayList2 = r112;
            C7025rF1 c7025rF1 = c6776qF1.b0;
            synchronized (c7025rF1.b) {
                try {
                    if (!c7025rF1.k.isEmpty()) {
                        ArrayList u = UK.u(c7025rF1.k.values());
                        c7025rF1.k.clear();
                        ?? arrayList8 = new ArrayList(u.size());
                        int size = u.size();
                        int i4 = 0;
                        while (i4 < size) {
                            ArrayList arrayList9 = u;
                            AbstractC0324Dc1 abstractC0324Dc1 = (AbstractC0324Dc1) u.get(i4);
                            arrayList8.add(new C1727Qp1(abstractC0324Dc1, c7025rF1.l.get(abstractC0324Dc1)));
                            i4++;
                            arrayList6 = arrayList6;
                            u = arrayList9;
                            c1056Kd115 = c1056Kd115;
                        }
                        arrayList7 = arrayList6;
                        c1056Kd17 = c1056Kd115;
                        c7025rF1.l.clear();
                        h30 = arrayList8;
                    } else {
                        arrayList7 = arrayList6;
                        c1056Kd17 = c1056Kd115;
                        h30 = H30.N;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size2 = h30.size();
            for (int i5 = 0; i5 < size2; i5++) {
                C1727Qp1 c1727Qp1 = (C1727Qp1) h30.get(i5);
            }
            c6776qF1 = this;
            enumC7579tT = enumC7579tT2;
            arrayList = arrayList7;
            c1056Kd12 = c1056Kd17;
            i = 1;
            synchronized (c6776qF1.b0.b) {
            }
            C7025rF1 c7025rF12 = c6776qF1.b0;
            c6776qF1.a0 = interfaceC1359Nb1;
            c6776qF1.R = arrayList;
            c6776qF1.S = arrayList2;
            c6776qF1.T = arrayList3;
            c6776qF1.U = c1056Kd1;
            c6776qF1.V = c1056Kd12;
            c6776qF1.W = c1056Kd13;
            c6776qF1.X = zn1;
            c6776qF1.Y = c1056Kd14;
            c6776qF1.Z = i;
            if (c7025rF12.w()) {
                obj2 = C0589Fq2.a;
            } else {
                C1865Ry c1865Ry2 = new C1865Ry(i, UX2.b(this));
                c1865Ry2.w();
                synchronized (c7025rF12.b) {
                    if (c7025rF12.w()) {
                        c1865Ry = c1865Ry2;
                    } else {
                        c7025rF12.o = c1865Ry2;
                        c1865Ry = null;
                    }
                }
                if (c1865Ry != null) {
                    c1865Ry.k(C0589Fq2.a);
                }
                obj2 = c1865Ry2.u();
                if (obj2 != EnumC7579tT.N) {
                    obj2 = C0589Fq2.a;
                }
            }
            if (obj2 == enumC7579tT) {
                return enumC7579tT;
            }
            arrayList6 = arrayList;
            arrayList4 = arrayList2;
            arrayList5 = arrayList3;
            zn12 = zn1;
            c1056Kd15 = c1056Kd12;
            c1056Kd16 = c1056Kd14;
            C1056Kd1 c1056Kd1112 = c1056Kd1;
            if (C7025rF1.r(c6776qF1.b0)) {
                C1056Kd1 c1056Kd116 = c1056Kd15;
                c1056Kd14 = c1056Kd16;
                c6776qF1 = this;
                c1056Kd1 = c1056Kd1112;
                arrayList = arrayList6;
                zn1 = zn12;
                i = 1;
                arrayList2 = arrayList4;
                enumC7579tT = enumC7579tT;
                c1056Kd12 = c1056Kd116;
                arrayList3 = arrayList5;
                synchronized (c6776qF1.b0.b) {
                }
            } else {
                EnumC7579tT enumC7579tT3 = enumC7579tT;
                C1056Kd1 c1056Kd117 = c1056Kd13;
                C1056Kd1 c1056Kd118 = c1056Kd15;
                ArrayList arrayList10 = arrayList5;
                ArrayList arrayList11 = arrayList4;
                C3768eE1 c3768eE1 = new C3768eE1(c6776qF1.b0, c1056Kd13, c1056Kd16, arrayList6, arrayList4, c1056Kd1112, arrayList5, c1056Kd118, zn12);
                c6776qF1.a0 = interfaceC1359Nb1;
                c6776qF1.R = arrayList6;
                c6776qF1.S = arrayList11;
                c6776qF1.T = arrayList10;
                c6776qF1.U = c1056Kd1112;
                c6776qF1.V = c1056Kd118;
                c6776qF1.W = c1056Kd117;
                c6776qF1.X = zn12;
                c1056Kd14 = c1056Kd16;
                c6776qF1.Y = c1056Kd14;
                c6776qF1.Z = 2;
                enumC7579tT2 = enumC7579tT3;
                if (interfaceC1359Nb1.z(c3768eE1, c6776qF1) == enumC7579tT2) {
                    return enumC7579tT2;
                }
                c1056Kd1 = c1056Kd1112;
                c1056Kd13 = c1056Kd117;
                zn1 = zn12;
                arrayList2 = arrayList11;
                c1056Kd115 = c1056Kd118;
                arrayList3 = arrayList10;
                C7025rF1 c7025rF13 = c6776qF1.b0;
                synchronized (c7025rF13.b) {
                }
            }
        }
    }
}
