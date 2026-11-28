package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: b52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2982b52 implements Set, UA0 {
    public final C7486t52 N;
    public final /* synthetic */ int O;

    public C2982b52(C7486t52 c7486t52, int i) {
        this.O = i;
        this.N = c7486t52;
    }

    private final boolean d(Collection collection) {
        InterfaceC6186nt1 interfaceC6186nt1;
        int i;
        boolean z;
        V42 k;
        Collection<Map.Entry> collection2 = collection;
        int e = CP0.e(UK.t(collection2, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        for (Map.Entry entry : collection2) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        C7486t52 c7486t52 = this.N;
        boolean z2 = false;
        do {
            synchronized (AbstractC6067nP2.a) {
                C7236s52 c7236s52 = (C7236s52) AbstractC2731a52.i(c7486t52.N);
                interfaceC6186nt1 = c7236s52.c;
                i = c7236s52.d;
            }
            InterfaceC5936mt1 g = interfaceC6186nt1.g();
            Iterator it = c7486t52.O.iterator();
            while (true) {
                z = true;
                if (!((R92) it).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((R92) it).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !TX2.b(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    g.remove(entry2.getKey());
                    z2 = true;
                }
            }
            InterfaceC6186nt1 build = g.build();
            if (TX2.b(build, interfaceC6186nt1)) {
                break;
            }
            C7236s52 c7236s522 = c7486t52.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C7236s52 c7236s523 = (C7236s52) AbstractC2731a52.w(c7236s522, c7486t52, k);
                synchronized (AbstractC6067nP2.a) {
                    int i2 = c7236s523.d;
                    if (i2 == i) {
                        c7236s523.c = build;
                        c7236s523.d = i2 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, c7486t52);
        } while (!z);
        return z2;
    }

    private final boolean e(Collection collection) {
        InterfaceC6186nt1 interfaceC6186nt1;
        int i;
        boolean z;
        V42 k;
        Set t0 = SK.t0(collection);
        C7486t52 c7486t52 = this.N;
        boolean z2 = false;
        do {
            synchronized (AbstractC6067nP2.a) {
                C7236s52 c7236s52 = (C7236s52) AbstractC2731a52.i(c7486t52.N);
                interfaceC6186nt1 = c7236s52.c;
                i = c7236s52.d;
            }
            InterfaceC5936mt1 g = interfaceC6186nt1.g();
            Iterator it = c7486t52.O.iterator();
            while (true) {
                z = true;
                if (!((R92) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((R92) it).next();
                if (!t0.contains(entry.getKey())) {
                    g.remove(entry.getKey());
                    z2 = true;
                }
            }
            InterfaceC6186nt1 build = g.build();
            if (TX2.b(build, interfaceC6186nt1)) {
                break;
            }
            C7236s52 c7236s522 = c7486t52.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C7236s52 c7236s523 = (C7236s52) AbstractC2731a52.w(c7236s522, c7486t52, k);
                synchronized (AbstractC6067nP2.a) {
                    int i2 = c7236s523.d;
                    if (i2 == i) {
                        c7236s523.c = build;
                        c7236s523.d = i2 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, c7486t52);
        } while (!z);
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.O) {
            case 0:
                AbstractC6067nP2.d();
                throw null;
            case 1:
                AbstractC6067nP2.d();
                throw null;
            default:
                AbstractC6067nP2.d();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.O) {
            case 0:
                AbstractC6067nP2.d();
                throw null;
            case 1:
                AbstractC6067nP2.d();
                throw null;
            default:
                AbstractC6067nP2.d();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.N.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.O) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof PA0) && !(obj instanceof SA0))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return TX2.b(this.N.get(entry.getKey()), entry.getValue());
            case 1:
                return this.N.containsKey(obj);
            default:
                return this.N.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.O) {
            case 0:
                Collection collection2 = collection;
                if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                    return true;
                }
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (!contains((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if ((collection3 instanceof Collection) && collection3.isEmpty()) {
                    return true;
                }
                Iterator it2 = collection3.iterator();
                while (it2.hasNext()) {
                    if (!this.N.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if ((collection4 instanceof Collection) && collection4.isEmpty()) {
                    return true;
                }
                Iterator it3 = collection4.iterator();
                while (it3.hasNext()) {
                    if (!this.N.containsValue(it3.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.N.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                C7486t52 c7486t52 = this.N;
                return new R92(c7486t52, ((InterfaceC6447ow0) ((AbstractC4210g0) c7486t52.a().c).entrySet()).iterator(), 0);
            case 1:
                C7486t52 c7486t522 = this.N;
                return new R92(c7486t522, ((InterfaceC6447ow0) ((AbstractC4210g0) c7486t522.a().c).entrySet()).iterator(), 1);
            default:
                C7486t52 c7486t523 = this.N;
                return new R92(c7486t523, ((InterfaceC6447ow0) ((AbstractC4210g0) c7486t523.a().c).entrySet()).iterator(), 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object obj2;
        switch (this.O) {
            case 0:
                if ((obj instanceof Map.Entry) && (!(obj instanceof PA0) || (obj instanceof SA0))) {
                    return this.N.remove(((Map.Entry) obj).getKey()) != null;
                }
                return false;
            case 1:
                return this.N.remove(obj) != null;
            default:
                C7486t52 c7486t52 = this.N;
                Iterator it = c7486t52.O.iterator();
                while (true) {
                    if (((R92) it).hasNext()) {
                        obj2 = ((R92) it).next();
                        if (TX2.b(((Map.Entry) obj2).getValue(), obj)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Map.Entry entry = (Map.Entry) obj2;
                if (entry == null) {
                    return false;
                }
                c7486t52.remove(entry.getKey());
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        InterfaceC6186nt1 interfaceC6186nt1;
        int i;
        boolean z;
        V42 k;
        switch (this.O) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.N.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                    break;
                }
                break;
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.N.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                    break;
                }
                break;
            default:
                Set t0 = SK.t0(collection);
                C7486t52 c7486t52 = this.N;
                boolean z4 = false;
                do {
                    synchronized (AbstractC6067nP2.a) {
                        C7236s52 c7236s52 = (C7236s52) AbstractC2731a52.i(c7486t52.N);
                        interfaceC6186nt1 = c7236s52.c;
                        i = c7236s52.d;
                    }
                    InterfaceC5936mt1 g = interfaceC6186nt1.g();
                    Iterator it3 = c7486t52.O.iterator();
                    while (true) {
                        z = true;
                        if (!((R92) it3).hasNext()) {
                            InterfaceC6186nt1 build = g.build();
                            if (!TX2.b(build, interfaceC6186nt1)) {
                                C7236s52 c7236s522 = c7486t52.N;
                                synchronized (AbstractC2731a52.b) {
                                    k = AbstractC2731a52.k();
                                    C7236s52 c7236s523 = (C7236s52) AbstractC2731a52.w(c7236s522, c7486t52, k);
                                    synchronized (AbstractC6067nP2.a) {
                                        int i2 = c7236s523.d;
                                        if (i2 == i) {
                                            c7236s523.c = build;
                                            c7236s523.d = i2 + 1;
                                        } else {
                                            z = false;
                                        }
                                    }
                                }
                                AbstractC2731a52.n(k, c7486t52);
                            }
                            return z4;
                        }
                        Map.Entry entry = (Map.Entry) ((R92) it3).next();
                        if (t0.contains(entry.getValue())) {
                            g.remove(entry.getKey());
                            z4 = true;
                        }
                    }
                } while (!z);
                return z4;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        InterfaceC6186nt1 interfaceC6186nt1;
        int i;
        boolean z;
        V42 k;
        switch (this.O) {
            case 0:
                return d(collection);
            case 1:
                return e(collection);
            default:
                Set t0 = SK.t0(collection);
                C7486t52 c7486t52 = this.N;
                boolean z2 = false;
                do {
                    synchronized (AbstractC6067nP2.a) {
                        C7236s52 c7236s52 = (C7236s52) AbstractC2731a52.i(c7486t52.N);
                        interfaceC6186nt1 = c7236s52.c;
                        i = c7236s52.d;
                    }
                    InterfaceC5936mt1 g = interfaceC6186nt1.g();
                    Iterator it = c7486t52.O.iterator();
                    while (true) {
                        z = true;
                        if (!((R92) it).hasNext()) {
                            InterfaceC6186nt1 build = g.build();
                            if (!TX2.b(build, interfaceC6186nt1)) {
                                C7236s52 c7236s522 = c7486t52.N;
                                synchronized (AbstractC2731a52.b) {
                                    k = AbstractC2731a52.k();
                                    C7236s52 c7236s523 = (C7236s52) AbstractC2731a52.w(c7236s522, c7486t52, k);
                                    synchronized (AbstractC6067nP2.a) {
                                        int i2 = c7236s523.d;
                                        if (i2 == i) {
                                            c7236s523.c = build;
                                            c7236s523.d = i2 + 1;
                                        } else {
                                            z = false;
                                        }
                                    }
                                }
                                AbstractC2731a52.n(k, c7486t52);
                            }
                            return z2;
                        }
                        Map.Entry entry = (Map.Entry) ((R92) it).next();
                        if (!t0.contains(entry.getValue())) {
                            g.remove(entry.getKey());
                            z2 = true;
                        }
                    }
                } while (!z);
                return z2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.N.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return HE1.d(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return HE1.e(this, objArr);
    }
}
