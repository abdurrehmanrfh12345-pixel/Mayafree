package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class N8 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public ArrayList R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C6484p5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N8(C6484p5 c6484p5, CS cs) {
        super(2, cs);
        this.U = c6484p5;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((N8) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        N8 n8 = new N8(this.U, cs);
        n8.T = obj;
        return n8;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:125|(1:126)|127|128|129|130|131|132|133|134|(1:136)(8:137|138|139|140|(1:142)|143|144|(1:146)(5:147|8|9|10|(1:170)(0)))) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:125|126|127|128|129|130|131|132|133|134|(1:136)(8:137|138|139|140|(1:142)|143|144|(1:146)(5:147|8|9|10|(1:170)(0)))) */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02db, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02dc, code lost:
    
        r4 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02de, code lost:
    
        r9 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02e0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02e1, code lost:
    
        r4 = r36;
        r6 = 3;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0321 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x007c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x0322 -> B:8:0x0323). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:? -> B:63:0x01af). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        InterfaceC7329sT interfaceC7329sT2;
        ArrayList arrayList;
        Object rk1;
        InterfaceC7329sT interfaceC7329sT3;
        char c;
        EnumC7579tT enumC7579tT;
        int i;
        Throwable th;
        Object rk12;
        InterfaceC7329sT interfaceC7329sT4;
        char c2;
        Throwable a;
        ArrayList arrayList2;
        Iterator it;
        InterfaceC7329sT interfaceC7329sT5;
        IQ0 iq0;
        Map map;
        EnumC7579tT enumC7579tT2;
        Iterator it2;
        InterfaceC7329sT interfaceC7329sT6;
        Iterator it3;
        EnumC7579tT enumC7579tT3;
        long j;
        Iterator it4;
        InterfaceC7329sT interfaceC7329sT7;
        C7013rC1 c7013rC1;
        double d;
        Object obj2;
        EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
        int i2 = this.S;
        int i3 = 10;
        int i4 = 2;
        int i5 = 1;
        if (i2 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.T;
        } else if (i2 == 1) {
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            LX2.c(obj);
        } else if (i2 == 2) {
            arrayList = this.R;
            interfaceC7329sT2 = (InterfaceC7329sT) this.T;
            try {
                LX2.c(obj);
                obj2 = obj;
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            rk1 = (Map) obj2;
            if (SK1.a(rk1) != null) {
            }
            Map map2 = (Map) rk1;
            arrayList2 = new ArrayList();
            it = arrayList.iterator();
            while (it.hasNext()) {
            }
            EnumC7579tT enumC7579tT5 = enumC7579tT4;
            InterfaceC7329sT interfaceC7329sT8 = interfaceC7329sT2;
            i = 1;
            if (!arrayList2.isEmpty()) {
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC7329sT interfaceC7329sT9 = (InterfaceC7329sT) this.T;
                LX2.c(obj);
                interfaceC7329sT2 = interfaceC7329sT9;
                c2 = 4;
                c = 3;
                enumC7579tT = enumC7579tT4;
                i = 1;
                i5 = i;
                enumC7579tT4 = enumC7579tT;
                i4 = 2;
                do {
                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                        arrayList = ((IQ0) this.U.b).d();
                        if (arrayList.isEmpty()) {
                            W5.c("ALERT monitor idle-stop — nothing armed");
                        } else {
                            ArrayList arrayList3 = new ArrayList(UK.t(arrayList, i3));
                            Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                arrayList3.add(((C7013rC1) it5.next()).b);
                            }
                            List E = SK.E(arrayList3);
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : E) {
                                if (RP0.f((String) obj3)) {
                                    arrayList4.add(obj3);
                                }
                            }
                            if (arrayList4.isEmpty()) {
                                this.T = interfaceC7329sT2;
                                this.S = i5;
                            } else {
                                QP0 qp0 = (QP0) this.U.d;
                                this.T = interfaceC7329sT2;
                                this.R = arrayList;
                                this.S = i4;
                                obj2 = qp0.b(arrayList4, this);
                                if (obj2 == enumC7579tT4) {
                                    return enumC7579tT4;
                                }
                                rk1 = (Map) obj2;
                                if (SK1.a(rk1) != null) {
                                    rk1 = I30.N;
                                }
                                Map map22 = (Map) rk1;
                                arrayList2 = new ArrayList();
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    C7013rC1 c7013rC12 = (C7013rC1) it.next();
                                    U42 u42 = (U42) map22.get(c7013rC12.b);
                                    if (u42 != null) {
                                        double d2 = u42.d;
                                        boolean z = c7013rC12.d;
                                        double d3 = c7013rC12.e;
                                        if (!z ? d2 > d3 : d2 < d3) {
                                            map = map22;
                                            enumC7579tT2 = enumC7579tT4;
                                            it2 = it;
                                            interfaceC7329sT6 = interfaceC7329sT2;
                                        } else {
                                            IQ0 iq02 = (IQ0) this.U.b;
                                            long j2 = c7013rC12.a;
                                            synchronized (iq02) {
                                                try {
                                                    iq02.e();
                                                    M92 m92 = iq02.g;
                                                    Iterable iterable = (Iterable) m92.getValue();
                                                    map = map22;
                                                    ArrayList arrayList5 = new ArrayList(UK.t(iterable, i3));
                                                    Iterator it6 = iterable.iterator();
                                                    while (it6.hasNext()) {
                                                        C7013rC1 c7013rC13 = (C7013rC1) it6.next();
                                                        iq0 = iq02;
                                                        try {
                                                            if (c7013rC13.a == j2) {
                                                                it3 = it6;
                                                                j = j2;
                                                                it4 = it;
                                                                interfaceC7329sT7 = interfaceC7329sT2;
                                                                enumC7579tT3 = enumC7579tT4;
                                                                c7013rC1 = c7013rC12;
                                                                d = d2;
                                                                c7013rC13 = new C7013rC1(c7013rC13.a, c7013rC13.b, c7013rC13.c, c7013rC13.d, c7013rC13.e, c7013rC13.f, c7013rC13.g, Long.valueOf(System.currentTimeMillis()), c7013rC13.i);
                                                            } else {
                                                                it3 = it6;
                                                                enumC7579tT3 = enumC7579tT4;
                                                                j = j2;
                                                                it4 = it;
                                                                interfaceC7329sT7 = interfaceC7329sT2;
                                                                c7013rC1 = c7013rC12;
                                                                d = d2;
                                                            }
                                                            arrayList5.add(c7013rC13);
                                                            iq02 = iq0;
                                                            it6 = it3;
                                                            j2 = j;
                                                            interfaceC7329sT2 = interfaceC7329sT7;
                                                            it = it4;
                                                            enumC7579tT4 = enumC7579tT3;
                                                            c7013rC12 = c7013rC1;
                                                            d2 = d;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            throw th;
                                                        }
                                                    }
                                                    enumC7579tT2 = enumC7579tT4;
                                                    IQ0 iq03 = iq02;
                                                    it2 = it;
                                                    interfaceC7329sT6 = interfaceC7329sT2;
                                                    C7013rC1 c7013rC14 = c7013rC12;
                                                    double d4 = d2;
                                                    ArrayList arrayList6 = new ArrayList();
                                                    Iterator it7 = arrayList5.iterator();
                                                    while (it7.hasNext()) {
                                                        Object next = it7.next();
                                                        if (!((C7013rC1) next).b()) {
                                                            arrayList6.add(next);
                                                        }
                                                    }
                                                    List l0 = SK.l0(SK.k0(arrayList6, new C4528hG0(9)), 20);
                                                    i3 = 10;
                                                    ArrayList arrayList7 = new ArrayList(UK.t(l0, 10));
                                                    Iterator it8 = l0.iterator();
                                                    while (it8.hasNext()) {
                                                        arrayList7.add(Long.valueOf(((C7013rC1) it8.next()).a));
                                                    }
                                                    Set t0 = SK.t0(arrayList7);
                                                    ArrayList arrayList8 = new ArrayList();
                                                    Iterator it9 = arrayList5.iterator();
                                                    while (it9.hasNext()) {
                                                        Object next2 = it9.next();
                                                        C7013rC1 c7013rC15 = (C7013rC1) next2;
                                                        if (c7013rC15.b() || t0.contains(Long.valueOf(c7013rC15.a))) {
                                                            arrayList8.add(next2);
                                                        }
                                                    }
                                                    m92.getClass();
                                                    m92.j(null, arrayList8);
                                                    iq03.i();
                                                    arrayList2.add(new C6363ob0(c7013rC14, d4));
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    iq0 = iq02;
                                                    throw th;
                                                }
                                            }
                                        }
                                        map22 = map;
                                        interfaceC7329sT2 = interfaceC7329sT6;
                                        it = it2;
                                        enumC7579tT4 = enumC7579tT2;
                                    }
                                }
                                EnumC7579tT enumC7579tT52 = enumC7579tT4;
                                InterfaceC7329sT interfaceC7329sT82 = interfaceC7329sT2;
                                i = 1;
                                if (!arrayList2.isEmpty()) {
                                    enumC7579tT = enumC7579tT52;
                                    c = 3;
                                    interfaceC7329sT4 = interfaceC7329sT82;
                                    this.T = interfaceC7329sT4;
                                    this.R = null;
                                    c2 = 4;
                                    this.S = 4;
                                    if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                                    }
                                } else {
                                    File file = W5.a;
                                    W5.c("ALERT fired ".concat(SK.R(arrayList2, ", ", null, null, G1.k0, 30)));
                                    try {
                                    } catch (Throwable th5) {
                                        th = th5;
                                        interfaceC7329sT5 = interfaceC7329sT82;
                                    }
                                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.U.e;
                                    interfaceC7329sT5 = interfaceC7329sT82;
                                    this.T = interfaceC7329sT5;
                                    this.R = null;
                                    c = 3;
                                    this.S = 3;
                                    enumC7579tT = enumC7579tT52;
                                    if (interfaceC0959Jf0.j(arrayList2, this) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    interfaceC7329sT3 = interfaceC7329sT5;
                                    try {
                                    } catch (Throwable th6) {
                                        th = th6;
                                        rk12 = new RK1(th);
                                        a = SK1.a(rk12);
                                        if (a != null) {
                                        }
                                        interfaceC7329sT4 = interfaceC7329sT3;
                                        this.T = interfaceC7329sT4;
                                        this.R = null;
                                        c2 = 4;
                                        this.S = 4;
                                        if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                                        }
                                    }
                                    rk12 = C0589Fq2.a;
                                    a = SK1.a(rk12);
                                    if (a != null) {
                                        File file2 = W5.a;
                                        W5.c("ALERT announce failed: " + a);
                                    }
                                    interfaceC7329sT4 = interfaceC7329sT3;
                                    this.T = interfaceC7329sT4;
                                    this.R = null;
                                    c2 = 4;
                                    this.S = 4;
                                    if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    interfaceC7329sT2 = interfaceC7329sT4;
                                    i5 = i;
                                    enumC7579tT4 = enumC7579tT;
                                    i4 = 2;
                                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                                    }
                                }
                            }
                        }
                    }
                    this.U.f = null;
                    return C0589Fq2.a;
                } while (AbstractC4040fJ2.d(300000L, this) != enumC7579tT4);
                return enumC7579tT4;
            }
            interfaceC7329sT3 = (InterfaceC7329sT) this.T;
            try {
                LX2.c(obj);
                enumC7579tT = enumC7579tT4;
                c = 3;
                i = 1;
            } catch (Throwable th7) {
                th = th7;
                enumC7579tT = enumC7579tT4;
                c = 3;
                i = 1;
                rk12 = new RK1(th);
                a = SK1.a(rk12);
                if (a != null) {
                }
                interfaceC7329sT4 = interfaceC7329sT3;
                this.T = interfaceC7329sT4;
                this.R = null;
                c2 = 4;
                this.S = 4;
                if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                }
            }
            rk12 = C0589Fq2.a;
            a = SK1.a(rk12);
            if (a != null) {
            }
            interfaceC7329sT4 = interfaceC7329sT3;
            this.T = interfaceC7329sT4;
            this.R = null;
            c2 = 4;
            this.S = 4;
            if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
            }
        }
        interfaceC7329sT2 = interfaceC7329sT;
        do {
            if (AbstractC5815mP0.d(interfaceC7329sT2)) {
            }
            this.U.f = null;
            return C0589Fq2.a;
        } while (AbstractC4040fJ2.d(300000L, this) != enumC7579tT4);
        return enumC7579tT4;
    }
}
