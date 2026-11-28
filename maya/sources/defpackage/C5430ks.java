package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: ks, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5430ks implements InterfaceC1359Nb1 {
    public final InterfaceC0439Ef0 N;
    public Throwable P;
    public final Object O = new Object();
    public List Q = new ArrayList();
    public List R = new ArrayList();
    public final C0970Ji S = new AtomicInteger(0);

    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.concurrent.atomic.AtomicInteger, Ji] */
    public C5430ks(C5776mF1 c5776mF1) {
        this.N = c5776mF1;
    }

    @Override // defpackage.InterfaceC5580lT
    public final Object D(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        return interfaceC0959Jf0.j(obj, this);
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT I(InterfaceC5580lT interfaceC5580lT) {
        return AbstractC6588pV.c(this, interfaceC5580lT);
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5079jT P(InterfaceC5330kT interfaceC5330kT) {
        return AbstractC7204ry0.b(this, interfaceC5330kT);
    }

    public final void a(long j) {
        Object rk1;
        synchronized (this.O) {
            try {
                List list = this.Q;
                this.Q = this.R;
                this.R = list;
                this.S.set(0);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C5179js c5179js = (C5179js) list.get(i);
                    c5179js.getClass();
                    try {
                        rk1 = c5179js.a.l(Long.valueOf(j));
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    c5179js.b.k(rk1);
                }
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT f0(InterfaceC5330kT interfaceC5330kT) {
        return AbstractC7204ry0.d(this, interfaceC5330kT);
    }

    @Override // defpackage.InterfaceC1359Nb1
    public final Object z(InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
        c1865Ry.w();
        C5179js c5179js = new C5179js(interfaceC0543Ff0, c1865Ry);
        synchronized (this.O) {
            Throwable th = this.P;
            if (th != null) {
                c1865Ry.k(new RK1(th));
            } else {
                boolean isEmpty = this.Q.isEmpty();
                boolean z = !isEmpty;
                this.Q.add(c5179js);
                if (!z) {
                    this.S.set(1);
                }
                c1865Ry.y(new C1(19, this, c5179js));
                if (isEmpty && (interfaceC0439Ef0 = this.N) != null) {
                    try {
                        interfaceC0439Ef0.a();
                    } catch (Throwable th2) {
                        synchronized (this.O) {
                            try {
                                if (this.P == null) {
                                    this.P = th2;
                                    List list = this.Q;
                                    int size = list.size();
                                    for (int i = 0; i < size; i++) {
                                        ((C5179js) list.get(i)).b.k(new RK1(th2));
                                    }
                                    this.Q.clear();
                                    this.S.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        return c1865Ry.u();
    }
}
