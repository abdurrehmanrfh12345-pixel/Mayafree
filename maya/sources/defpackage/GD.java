package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class GD extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GD) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, GD] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, cs);
        abstractC8122vd2.S = obj;
        return abstractC8122vd2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        int i;
        Object rk1;
        int i2;
        boolean z;
        C1727Qp1 c1727Qp1;
        int i3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.R;
        if (i4 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        do {
            C1905Si c1905Si = C5520lE.C;
            synchronized (c1905Si) {
                i = c1905Si.O;
            }
            if (i > 0) {
                if ((System.nanoTime() - C5520lE.E) / 1000000 > 90000) {
                    c1905Si.b();
                } else {
                    try {
                        InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.A;
                        rk1 = interfaceC0439Ef0 != null ? (Long) interfaceC0439Ef0.a() : null;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    Long l = (Long) rk1;
                    long longValue = l != null ? l.longValue() : 0L;
                    C1905Si c1905Si2 = C5520lE.C;
                    synchronized (c1905Si2) {
                        BD bd = (BD) c1905Si2.Q;
                        i2 = 0;
                        z = (bd != null ? bd.m : null) != null;
                    }
                    if (longValue >= (z ? 1200L : 3500L)) {
                        String f = IZ2.f(((CD) C5520lE.d.getValue()).c);
                        synchronized (c1905Si2) {
                            BD bd2 = (BD) c1905Si2.Q;
                            if (bd2 != null) {
                                int i5 = c1905Si2.O;
                                if (i5 != 0) {
                                    if (i5 == 1) {
                                        c1727Qp1 = new C1727Qp1(IZ2.b(bd2), 1);
                                    } else {
                                        C3886ei c3886ei = (C3886ei) c1905Si2.P;
                                        ArrayList arrayList = new ArrayList(UK.t(c3886ei, 10));
                                        Iterator it = c3886ei.iterator();
                                        while (it.hasNext()) {
                                            C0170Bq c0170Bq = (C0170Bq) it.next();
                                            String str = c0170Bq.a;
                                            if (str == null) {
                                                str = "-";
                                            }
                                            String str2 = c0170Bq.b;
                                            if (str2 == null) {
                                                str2 = "-";
                                            }
                                            arrayList.add(new C1727Qp1(str, str2));
                                        }
                                        c1727Qp1 = new C1727Qp1(IZ2.a(c1905Si2.O, arrayList, bd2, (C8765yD) c1905Si2.R, f), Integer.valueOf(c1905Si2.O));
                                    }
                                }
                            }
                            c1727Qp1 = null;
                        }
                        if (c1727Qp1 != null) {
                            C5520lE c5520lE = C5520lE.a;
                            if (C5520lE.E((String) c1727Qp1.N)) {
                                C1905Si c1905Si3 = C5520lE.C;
                                int intValue = ((Number) c1727Qp1.O).intValue();
                                synchronized (c1905Si3) {
                                    try {
                                        int i6 = c1905Si3.O - intValue;
                                        if (i6 >= 0) {
                                            i2 = i6;
                                        }
                                        c1905Si3.O = i2;
                                        while (true) {
                                            C3886ei c3886ei2 = (C3886ei) c1905Si3.P;
                                            int i7 = c3886ei2.P;
                                            i3 = c1905Si3.O;
                                            if (i7 <= i3) {
                                                break;
                                            }
                                            c3886ei2.o();
                                        }
                                        if (i3 == 0) {
                                            c1905Si3.Q = null;
                                            c1905Si3.R = null;
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    }
                    this.S = interfaceC7329sT;
                    this.R = 1;
                }
            }
            return C0589Fq2.a;
        } while (AbstractC4040fJ2.d(400L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
