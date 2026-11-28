package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: at, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2928at implements InterfaceC2388Wy2 {
    public Object N = AbstractC4683ht.p;
    public C1865Ry O;
    public final /* synthetic */ C4181ft P;

    public C2928at(C4181ft c4181ft) {
        this.P = c4181ft;
    }

    @Override // defpackage.InterfaceC2388Wy2
    public final void a(GR1 gr1, int i) {
        C1865Ry c1865Ry = this.O;
        if (c1865Ry != null) {
            c1865Ry.a(gr1, i);
        }
    }

    public final Object b(CS cs) {
        AC ac;
        Boolean bool;
        AC ac2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4181ft.V;
        C4181ft c4181ft = this.P;
        AC ac3 = (AC) atomicReferenceFieldUpdater.get(c4181ft);
        while (!c4181ft.z()) {
            long andIncrement = C4181ft.R.getAndIncrement(c4181ft);
            long j = AbstractC4683ht.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (ac3.P != j2) {
                AC p = c4181ft.p(j2, ac3);
                if (p == null) {
                    continue;
                } else {
                    ac = p;
                }
            } else {
                ac = ac3;
            }
            Object J = c4181ft.J(ac, i, andIncrement, null);
            R50 r50 = AbstractC4683ht.m;
            if (J == r50) {
                throw new IllegalStateException("unreachable".toString());
            }
            R50 r502 = AbstractC4683ht.o;
            if (J != r502) {
                if (J != AbstractC4683ht.n) {
                    ac.a();
                    this.N = J;
                    return Boolean.TRUE;
                }
                C4181ft c4181ft2 = this.P;
                C1865Ry a = AbstractC7602tY2.a(UX2.b(cs));
                try {
                    this.O = a;
                    AC ac4 = ac;
                    Object J2 = c4181ft2.J(ac, i, andIncrement, this);
                    if (J2 == r50) {
                        a(ac4, i);
                    } else {
                        C8036vI0 c8036vI0 = null;
                        InterfaceC5580lT interfaceC5580lT = a.R;
                        InterfaceC0543Ff0 interfaceC0543Ff0 = c4181ft2.O;
                        if (J2 == r502) {
                            if (andIncrement < c4181ft2.w()) {
                                ac4.a();
                            }
                            AC ac5 = (AC) C4181ft.V.get(c4181ft2);
                            while (true) {
                                if (c4181ft2.z()) {
                                    C1865Ry c1865Ry = this.O;
                                    this.O = null;
                                    this.N = AbstractC4683ht.l;
                                    Throwable s = c4181ft.s();
                                    if (s == null) {
                                        c1865Ry.k(Boolean.FALSE);
                                    } else {
                                        c1865Ry.k(new RK1(s));
                                    }
                                } else {
                                    long andIncrement2 = C4181ft.R.getAndIncrement(c4181ft2);
                                    long j3 = AbstractC4683ht.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (ac5.P != j4) {
                                        AC p2 = c4181ft2.p(j4, ac5);
                                        if (p2 != null) {
                                            ac2 = p2;
                                        }
                                    } else {
                                        ac2 = ac5;
                                    }
                                    InterfaceC0543Ff0 interfaceC0543Ff02 = interfaceC0543Ff0;
                                    Object J3 = c4181ft2.J(ac2, i2, andIncrement2, this);
                                    if (J3 == AbstractC4683ht.m) {
                                        a(ac2, i2);
                                        break;
                                    }
                                    if (J3 == AbstractC4683ht.o) {
                                        if (andIncrement2 < c4181ft2.w()) {
                                            ac2.a();
                                        }
                                        interfaceC0543Ff0 = interfaceC0543Ff02;
                                        ac5 = ac2;
                                    } else {
                                        if (J3 == AbstractC4683ht.n) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        ac2.a();
                                        this.N = J3;
                                        this.O = null;
                                        bool = Boolean.TRUE;
                                        if (interfaceC0543Ff02 != null) {
                                            c8036vI0 = new C8036vI0(interfaceC0543Ff02, J3, interfaceC5580lT, 13);
                                        }
                                    }
                                }
                            }
                        } else {
                            ac4.a();
                            this.N = J2;
                            this.O = null;
                            bool = Boolean.TRUE;
                            if (interfaceC0543Ff0 != null) {
                                c8036vI0 = new C8036vI0(interfaceC0543Ff0, J2, interfaceC5580lT, 13);
                            }
                        }
                        a.v(bool, c8036vI0);
                    }
                    return a.u();
                } catch (Throwable th) {
                    a.E();
                    throw th;
                }
            }
            if (andIncrement < c4181ft.w()) {
                ac.a();
            }
            ac3 = ac;
        }
        this.N = AbstractC4683ht.l;
        Throwable s2 = c4181ft.s();
        if (s2 == null) {
            return Boolean.FALSE;
        }
        int i3 = AbstractC8998z82.a;
        throw s2;
    }

    public final Object c() {
        Object obj = this.N;
        R50 r50 = AbstractC4683ht.p;
        if (obj == r50) {
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
        this.N = r50;
        if (obj != AbstractC4683ht.l) {
            return obj;
        }
        Throwable u = this.P.u();
        int i = AbstractC8998z82.a;
        throw u;
    }
}
