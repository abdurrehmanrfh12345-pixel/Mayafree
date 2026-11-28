package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Pd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1575Pd1 implements InterfaceC3888ei1 {
    public int N;
    public boolean O;
    public Object P;
    public Object Q;
    public Object R;
    public final Object S;

    public C1575Pd1(Object obj) {
        this.P = new Object();
        this.N = 0;
        this.O = false;
        this.R = new HashMap();
        this.S = new CopyOnWriteArraySet();
        this.Q = new AtomicReference(obj);
    }

    public boolean a(int i, int i2) {
        C2199Vd1 c2199Vd1 = (C2199Vd1) this.Q;
        int i3 = this.N;
        InterfaceC0008Ab1 interfaceC0008Ab1 = (InterfaceC0008Ab1) c2199Vd1.N[i + i3];
        InterfaceC0008Ab1 interfaceC0008Ab12 = (InterfaceC0008Ab1) ((C2199Vd1) this.R).N[i3 + i2];
        C7633tg1 c7633tg1 = AbstractC7883ug1.a;
        return TX2.b(interfaceC0008Ab1, interfaceC0008Ab12) || AbstractC4072fR2.b(interfaceC0008Ab1, interfaceC0008Ab12);
    }

    @Override // defpackage.InterfaceC3888ei1
    public InterfaceFutureC8790yJ0 b() {
        Object obj = ((AtomicReference) this.Q).get();
        if (!(obj instanceof AbstractC0878Il)) {
            return OJ2.f(obj);
        }
        ((AbstractC0878Il) obj).getClass();
        return new C5196jw0(null, 1);
    }

    @Override // defpackage.InterfaceC3888ei1
    public void c(Executor executor, InterfaceC3638di1 interfaceC3638di1) {
        U92 u92;
        synchronized (this.P) {
            U92 u922 = (U92) ((HashMap) this.R).remove(interfaceC3638di1);
            if (u922 != null) {
                u922.P.set(false);
                ((CopyOnWriteArraySet) this.S).remove(u922);
            }
            u92 = new U92((AtomicReference) this.Q, executor, interfaceC3638di1);
            ((HashMap) this.R).put(interfaceC3638di1, u92);
            ((CopyOnWriteArraySet) this.S).add(u92);
        }
        u92.a(0);
    }

    @Override // defpackage.InterfaceC3888ei1
    public void d(InterfaceC3638di1 interfaceC3638di1) {
        synchronized (this.P) {
            U92 u92 = (U92) ((HashMap) this.R).remove(interfaceC3638di1);
            if (u92 != null) {
                u92.P.set(false);
                ((CopyOnWriteArraySet) this.S).remove(u92);
            }
        }
    }

    public void e(C0982Jl c0982Jl) {
        Iterator it;
        int i;
        synchronized (this.P) {
            try {
                if (Objects.equals(((AtomicReference) this.Q).getAndSet(c0982Jl), c0982Jl)) {
                    return;
                }
                int i2 = this.N + 1;
                this.N = i2;
                if (this.O) {
                    return;
                }
                this.O = true;
                Iterator it2 = ((CopyOnWriteArraySet) this.S).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ((U92) it2.next()).a(i2);
                    } else {
                        synchronized (this.P) {
                            try {
                                if (this.N == i2) {
                                    this.O = false;
                                    return;
                                } else {
                                    it = ((CopyOnWriteArraySet) this.S).iterator();
                                    i = this.N;
                                }
                            } finally {
                            }
                        }
                        it2 = it;
                        i2 = i;
                    }
                }
            } finally {
            }
        }
    }

    public C1575Pd1(XO xo, AbstractC0112Bb1 abstractC0112Bb1, int i, C2199Vd1 c2199Vd1, C2199Vd1 c2199Vd12, boolean z) {
        this.S = xo;
        this.P = abstractC0112Bb1;
        this.N = i;
        this.Q = c2199Vd1;
        this.R = c2199Vd12;
        this.O = z;
    }
}
