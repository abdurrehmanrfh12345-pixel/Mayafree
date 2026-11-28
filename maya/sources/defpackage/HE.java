package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class HE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HE) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, vd2, HE] */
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
        boolean z;
        String a;
        C3800eM1 c3800eM1;
        int i2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.R;
        if (i3 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        do {
            C4051fM1 c4051fM1 = KE.n;
            synchronized (c4051fM1) {
                i = c4051fM1.c + (c4051fM1.f != null ? 1 : 0);
            }
            if (i > 0) {
                if ((System.nanoTime() - KE.p) / 1000000 > 90000) {
                    c4051fM1.b();
                } else {
                    try {
                        C5520lE c5520lE = C5520lE.a;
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
                    C4051fM1 c4051fM12 = KE.n;
                    synchronized (c4051fM12) {
                        z = c4051fM12.e;
                    }
                    if (longValue >= (z ? 1200L : 3500L)) {
                        PE pe = (PE) KE.j.getValue();
                        int[] iArr = pe != null ? pe.g : null;
                        String f = iArr != null ? IZ2.f(iArr) : "";
                        synchronized (c4051fM12) {
                            int i4 = c4051fM12.c;
                            if (i4 == 0) {
                                String str = c4051fM12.f;
                                c3800eM1 = str != null ? new C3800eM1(str, 0, true) : null;
                            } else {
                                if (i4 == 1) {
                                    C1727Qp1 c1727Qp1 = (C1727Qp1) c4051fM12.b.last();
                                    a = "[SYSTEM EVENT - dost ke saath chess] " + ((String) c1727Qp1.N) + " chala: " + ((String) c1727Qp1.O) + ". " + c4051fM12.d + " Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Chaho to ek chhoti line bolo, apne andaaz me; Boss ne na poochha ho to chaal mat sujhao. Koi tool mat chalao. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.";
                                } else {
                                    C3886ei c3886ei = c4051fM12.b;
                                    ArrayList arrayList = new ArrayList(UK.t(c3886ei, 10));
                                    Iterator it = c3886ei.iterator();
                                    while (it.hasNext()) {
                                        C1727Qp1 c1727Qp12 = (C1727Qp1) it.next();
                                        arrayList.add(((String) c1727Qp12.N) + " chala: " + ((String) c1727Qp12.O));
                                    }
                                    a = FZ2.a(c4051fM12.d, f, arrayList);
                                }
                                c3800eM1 = new C3800eM1(a, c4051fM12.c, c4051fM12.f != null && c4051fM12.e);
                            }
                        }
                        if (c3800eM1 != null) {
                            C5520lE c5520lE2 = C5520lE.a;
                            if (C5520lE.E(c3800eM1.a)) {
                                C4051fM1 c4051fM13 = KE.n;
                                synchronized (c4051fM13) {
                                    try {
                                        int i5 = c4051fM13.c - c3800eM1.b;
                                        if (i5 < 0) {
                                            i5 = 0;
                                        }
                                        c4051fM13.c = i5;
                                        while (true) {
                                            C3886ei c3886ei2 = c4051fM13.b;
                                            int i6 = c3886ei2.P;
                                            i2 = c4051fM13.c;
                                            if (i6 <= i2) {
                                                break;
                                            }
                                            c3886ei2.o();
                                        }
                                        if (c3800eM1.c) {
                                            c4051fM13.f = null;
                                        }
                                        if (i2 == 0 && c4051fM13.f == null) {
                                            c4051fM13.e = false;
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
