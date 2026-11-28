package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class MR1 implements InterfaceC1138Ky, NR1, InterfaceC2388Wy2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater S = AtomicReferenceFieldUpdater.newUpdater(MR1.class, Object.class, "state$volatile");
    public final InterfaceC5580lT N;
    public Object P;
    private volatile /* synthetic */ Object state$volatile = AbstractC2811aP2.a;
    public ArrayList O = new ArrayList(2);
    public int Q = -1;
    public Object R = AbstractC2811aP2.d;

    public MR1(InterfaceC5580lT interfaceC5580lT) {
        this.N = interfaceC5580lT;
    }

    @Override // defpackage.InterfaceC2388Wy2
    public final void a(GR1 gr1, int i) {
        this.P = gr1;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC1138Ky
    public final void b(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == AbstractC2811aP2.b) {
                return;
            }
            R50 r50 = AbstractC2811aP2.c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, r50)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ArrayList arrayList = this.O;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((KR1) it.next()).a();
            }
            this.R = AbstractC2811aP2.d;
            this.O = null;
            return;
        }
    }

    public final Object c(CS cs) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
        KR1 kr1 = (KR1) atomicReferenceFieldUpdater.get(this);
        Object obj = this.R;
        ArrayList arrayList = this.O;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                KR1 kr12 = (KR1) it.next();
                if (kr12 != kr1) {
                    kr12.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, AbstractC2811aP2.b);
            this.R = AbstractC2811aP2.d;
            this.O = null;
        }
        Object obj2 = kr1.a;
        InterfaceC1063Kf0 interfaceC1063Kf0 = kr1.c;
        Object obj3 = kr1.d;
        Object i = interfaceC1063Kf0.i(obj2, obj3, obj);
        R50 r50 = AbstractC2811aP2.e;
        Object obj4 = kr1.e;
        return obj3 == r50 ? ((InterfaceC0543Ff0) obj4).l(cs) : ((InterfaceC0959Jf0) obj4).j(i, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00c8 A[PHI: r11
      0x00c8: PHI (r11v6 java.lang.Object) = (r11v5 java.lang.Object), (r11v1 java.lang.Object) binds: [B:17:0x00c5, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        LR1 lr1;
        int i;
        Object obj;
        MR1 mr1;
        if (cs instanceof LR1) {
            lr1 = (LR1) cs;
            int i2 = lr1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lr1.T = i2 - Integer.MIN_VALUE;
                Object obj2 = lr1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lr1.T;
                if (i != 0) {
                    LX2.c(obj2);
                    lr1.Q = this;
                    lr1.T = 1;
                    C1865Ry c1865Ry = new C1865Ry(1, UX2.b(lr1));
                    c1865Ry.w();
                    loop0: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
                        Object obj3 = atomicReferenceFieldUpdater.get(this);
                        R50 r50 = AbstractC2811aP2.a;
                        obj = C0589Fq2.a;
                        if (obj3 == r50) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, c1865Ry)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj3) {
                                    break;
                                }
                            }
                            AbstractC7602tY2.b(c1865Ry, this);
                            break loop0;
                        }
                        if (!(obj3 instanceof List)) {
                            if (!(obj3 instanceof KR1)) {
                                throw new IllegalStateException(("unexpected state: " + obj3).toString());
                            }
                            KR1 kr1 = (KR1) obj3;
                            Object obj4 = this.R;
                            InterfaceC1063Kf0 interfaceC1063Kf0 = kr1.f;
                            c1865Ry.v(obj, interfaceC1063Kf0 != null ? (InterfaceC0543Ff0) interfaceC1063Kf0.i(this, kr1.d, obj4) : null);
                        }
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, r50)) {
                                Iterator it = ((Iterable) obj3).iterator();
                                while (it.hasNext()) {
                                    KR1 e = e(it.next());
                                    e.g = null;
                                    e.h = -1;
                                    g(e, true);
                                }
                            } else if (atomicReferenceFieldUpdater.get(this) != obj3) {
                                break;
                            }
                        }
                    }
                    Object u = c1865Ry.u();
                    if (u == enumC7579tT) {
                        obj = u;
                    }
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mr1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj2);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mr1 = lr1.Q;
                    LX2.c(obj2);
                }
                lr1.Q = null;
                lr1.T = 2;
                obj2 = mr1.c(lr1);
                return obj2 != enumC7579tT ? enumC7579tT : obj2;
            }
        }
        lr1 = new LR1(this, cs);
        Object obj22 = lr1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lr1.T;
        if (i != 0) {
        }
        lr1.Q = null;
        lr1.T = 2;
        obj22 = mr1.c(lr1);
        if (obj22 != enumC7579tT2) {
        }
    }

    public final KR1 e(Object obj) {
        ArrayList arrayList = this.O;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((KR1) next).a == obj) {
                obj2 = next;
                break;
            }
        }
        KR1 kr1 = (KR1) obj2;
        if (kr1 != null) {
            return kr1;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(C1476Oe2 c1476Oe2, InterfaceC0959Jf0 interfaceC0959Jf0) {
        AbstractC8122vd2 abstractC8122vd2 = (AbstractC8122vd2) interfaceC0959Jf0;
        g(new KR1(this, c1476Oe2.O, (InterfaceC1063Kf0) c1476Oe2.P, (InterfaceC1063Kf0) c1476Oe2.Q, null, abstractC8122vd2, (InterfaceC1063Kf0) c1476Oe2.R), false);
    }

    public final void g(KR1 kr1, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
        if (atomicReferenceFieldUpdater.get(this) instanceof KR1) {
            return;
        }
        Object obj = kr1.a;
        if (!z) {
            ArrayList arrayList = this.O;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((KR1) it.next()).a == obj) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
                    }
                }
            }
        }
        kr1.b.i(obj, this, kr1.d);
        if (this.R != AbstractC2811aP2.d) {
            atomicReferenceFieldUpdater.set(this, kr1);
            return;
        }
        if (!z) {
            this.O.add(kr1);
        }
        kr1.g = this.P;
        kr1.h = this.Q;
        this.P = null;
        this.Q = -1;
    }

    public final int h(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            boolean z = false;
            if (obj3 instanceof InterfaceC1761Qy) {
                KR1 e = e(obj);
                if (e != null) {
                    InterfaceC1063Kf0 interfaceC1063Kf0 = e.f;
                    InterfaceC0543Ff0 interfaceC0543Ff0 = interfaceC1063Kf0 != null ? (InterfaceC0543Ff0) interfaceC1063Kf0.i(this, e.d, obj2) : null;
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, e)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    InterfaceC1761Qy interfaceC1761Qy = (InterfaceC1761Qy) obj3;
                    this.R = obj2;
                    R50 t = interfaceC1761Qy.t(C0589Fq2.a, interfaceC0543Ff0);
                    if (t == null) {
                        this.R = AbstractC2811aP2.d;
                        return 2;
                    }
                    interfaceC1761Qy.K(t);
                    return 0;
                }
                continue;
            } else {
                if (TX2.b(obj3, AbstractC2811aP2.b) ? true : obj3 instanceof KR1) {
                    return 3;
                }
                if (TX2.b(obj3, AbstractC2811aP2.c)) {
                    return 2;
                }
                if (TX2.b(obj3, AbstractC2811aP2.a)) {
                    List singletonList = Collections.singletonList(obj);
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, singletonList)) {
                            z = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    if (z) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    ArrayList e0 = SK.e0(obj, (Collection) obj3);
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, e0)) {
                            z = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    if (z) {
                        return 1;
                    }
                }
            }
        }
    }
}
