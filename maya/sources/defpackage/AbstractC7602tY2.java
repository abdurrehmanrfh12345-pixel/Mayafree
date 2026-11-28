package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: tY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7602tY2 {
    public static final C1865Ry a(CS cs) {
        C1865Ry c1865Ry;
        C1865Ry c1865Ry2;
        if (!(cs instanceof C6350oY)) {
            return new C1865Ry(1, cs);
        }
        C6350oY c6350oY = (C6350oY) cs;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6350oY.U;
            Object obj = atomicReferenceFieldUpdater.get(c6350oY);
            R50 r50 = AbstractC5042jJ2.b;
            c1865Ry = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c6350oY, r50);
                c1865Ry2 = null;
                break;
            }
            if (obj instanceof C1865Ry) {
                while (!atomicReferenceFieldUpdater.compareAndSet(c6350oY, obj, r50)) {
                    if (atomicReferenceFieldUpdater.get(c6350oY) != obj) {
                        break;
                    }
                }
                c1865Ry2 = (C1865Ry) obj;
                break loop0;
            }
            if (obj != r50 && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c1865Ry2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1865Ry.T;
            Object obj2 = atomicReferenceFieldUpdater2.get(c1865Ry2);
            if (!(obj2 instanceof PL) || ((PL) obj2).d == null) {
                C1865Ry.S.set(c1865Ry2, 536870911);
                atomicReferenceFieldUpdater2.set(c1865Ry2, C8971z2.N);
                c1865Ry = c1865Ry2;
            } else {
                c1865Ry2.q();
            }
            if (c1865Ry != null) {
                return c1865Ry;
            }
        }
        return new C1865Ry(2, cs);
    }

    public static final void b(InterfaceC1761Qy interfaceC1761Qy, InterfaceC1138Ky interfaceC1138Ky) {
        if (!(interfaceC1761Qy instanceof C1865Ry)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C1865Ry) interfaceC1761Qy).z(interfaceC1138Ky);
    }

    public static final void c(C7581tT1 c7581tT1, int i, RP1 rp1) {
        C2199Vd1 c2199Vd1 = new C2199Vd1(new C7581tT1[16]);
        List g = c7581tT1.g(false, false, false);
        while (true) {
            c2199Vd1.e(c2199Vd1.P, g);
            while (c2199Vd1.m()) {
                C7581tT1 c7581tT12 = (C7581tT1) c2199Vd1.o(c2199Vd1.P - 1);
                AbstractC8883yg1 c = c7581tT12.c();
                if (!(c != null ? c.g1() : false)) {
                    AT1 at1 = C8581xT1.m;
                    C6332oT1 c6332oT1 = c7581tT12.d;
                    if (c6332oT1.N.containsKey(at1)) {
                        continue;
                    } else {
                        AT1 at12 = C8581xT1.i;
                        LinkedHashMap linkedHashMap = c6332oT1.N;
                        if (linkedHashMap.containsKey(at12)) {
                            continue;
                        } else {
                            AbstractC8883yg1 c2 = c7581tT12.c();
                            if (c2 == null) {
                                EX2.f("Expected semantics node to have a coordinator.");
                                throw null;
                            }
                            C0099Ay0 f = NX2.f(IY2.c(c2));
                            if (f.a < f.c && f.b < f.d) {
                                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) AbstractC2851aZ2.b(c6332oT1, AbstractC6082nT1.e);
                                Object obj = linkedHashMap.get(C8581xT1.p);
                                PP1 pp1 = (PP1) (obj != null ? obj : null);
                                if (interfaceC0959Jf0 == null || pp1 == null || ((Number) pp1.b.a()).floatValue() <= 0.0f) {
                                    g = c7581tT12.g(false, false, false);
                                } else {
                                    int i2 = i + 1;
                                    rp1.l(new TP1(c7581tT12, i2, f, c2));
                                    c(c7581tT12, i2, rp1);
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
    }
}
