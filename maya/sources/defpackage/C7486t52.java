package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: t52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7486t52 implements S92, Map, TA0 {
    public C7236s52 N;
    public final C2982b52 O;
    public final C2982b52 P;
    public final C2982b52 Q;

    public C7486t52() {
        C3681dt1 c3681dt1 = C3681dt1.P;
        C7236s52 c7236s52 = new C7236s52(c3681dt1);
        if (AbstractC2731a52.a.g() != null) {
            C7236s52 c7236s522 = new C7236s52(c3681dt1);
            c7236s522.a = 1;
            c7236s52.b = c7236s522;
        }
        this.N = c7236s52;
        this.O = new C2982b52(this, 0);
        this.P = new C2982b52(this, 1);
        this.Q = new C2982b52(this, 2);
    }

    public final C7236s52 a() {
        return (C7236s52) AbstractC2731a52.t(this.N, this);
    }

    @Override // java.util.Map
    public final void clear() {
        V42 k;
        C7236s52 c7236s52 = (C7236s52) AbstractC2731a52.i(this.N);
        C3681dt1 c3681dt1 = C3681dt1.P;
        if (c3681dt1 != c7236s52.c) {
            C7236s52 c7236s522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C7236s52 c7236s523 = (C7236s52) AbstractC2731a52.w(c7236s522, this, k);
                synchronized (AbstractC6067nP2.a) {
                    c7236s523.c = c3681dt1;
                    c7236s523.d++;
                }
            }
            AbstractC2731a52.n(k, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return a().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return a().c.containsValue(obj);
    }

    @Override // defpackage.S92
    public final V92 d() {
        return this.N;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.O;
    }

    @Override // defpackage.S92
    public final void f(V92 v92) {
        this.N = (C7236s52) v92;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return a().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((AbstractC4210g0) a().c).isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.P;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        InterfaceC6186nt1 interfaceC6186nt1;
        int i;
        Object put;
        V42 k;
        boolean z;
        do {
            Object obj3 = AbstractC6067nP2.a;
            synchronized (obj3) {
                C7236s52 c7236s52 = (C7236s52) AbstractC2731a52.i(this.N);
                interfaceC6186nt1 = c7236s52.c;
                i = c7236s52.d;
            }
            C4183ft1 c4183ft1 = (C4183ft1) interfaceC6186nt1.g();
            put = c4183ft1.put(obj, obj2);
            InterfaceC6186nt1 build = c4183ft1.build();
            if (TX2.b(build, interfaceC6186nt1)) {
                break;
            }
            C7236s52 c7236s522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C7236s52 c7236s523 = (C7236s52) AbstractC2731a52.w(c7236s522, this, k);
                synchronized (obj3) {
                    int i2 = c7236s523.d;
                    if (i2 == i) {
                        c7236s523.c = build;
                        c7236s523.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return put;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        InterfaceC6186nt1 interfaceC6186nt1;
        int i;
        V42 k;
        boolean z;
        do {
            Object obj = AbstractC6067nP2.a;
            synchronized (obj) {
                C7236s52 c7236s52 = (C7236s52) AbstractC2731a52.i(this.N);
                interfaceC6186nt1 = c7236s52.c;
                i = c7236s52.d;
            }
            C4183ft1 c4183ft1 = (C4183ft1) interfaceC6186nt1.g();
            c4183ft1.putAll(map);
            InterfaceC6186nt1 build = c4183ft1.build();
            if (TX2.b(build, interfaceC6186nt1)) {
                return;
            }
            C7236s52 c7236s522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C7236s52 c7236s523 = (C7236s52) AbstractC2731a52.w(c7236s522, this, k);
                synchronized (obj) {
                    int i2 = c7236s523.d;
                    if (i2 == i) {
                        c7236s523.c = build;
                        c7236s523.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        InterfaceC6186nt1 interfaceC6186nt1;
        int i;
        Object remove;
        V42 k;
        boolean z;
        do {
            Object obj2 = AbstractC6067nP2.a;
            synchronized (obj2) {
                C7236s52 c7236s52 = (C7236s52) AbstractC2731a52.i(this.N);
                interfaceC6186nt1 = c7236s52.c;
                i = c7236s52.d;
            }
            InterfaceC5936mt1 g = interfaceC6186nt1.g();
            remove = g.remove(obj);
            InterfaceC6186nt1 build = g.build();
            if (TX2.b(build, interfaceC6186nt1)) {
                break;
            }
            C7236s52 c7236s522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C7236s52 c7236s523 = (C7236s52) AbstractC2731a52.w(c7236s522, this, k);
                synchronized (obj2) {
                    int i2 = c7236s523.d;
                    if (i2 == i) {
                        c7236s523.c = build;
                        c7236s523.d = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return remove;
    }

    @Override // java.util.Map
    public final int size() {
        AbstractC4210g0 abstractC4210g0 = (AbstractC4210g0) a().c;
        abstractC4210g0.getClass();
        return ((C3681dt1) abstractC4210g0).O;
    }

    public final String toString() {
        return "SnapshotStateMap(value=" + ((C7236s52) AbstractC2731a52.i(this.N)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.Q;
    }
}
