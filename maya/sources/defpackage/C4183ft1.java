package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: ft1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4183ft1 extends AbstractMap implements InterfaceC5936mt1, Map, TA0 {
    public C3681dt1 N;
    public C2366Wt0 O = new C2366Wt0(5);
    public C6421op2 P;
    public Object Q;
    public int R;
    public int S;

    public C4183ft1(C3681dt1 c3681dt1) {
        this.N = c3681dt1;
        this.P = c3681dt1.N;
        c3681dt1.getClass();
        this.S = c3681dt1.O;
    }

    @Override // defpackage.InterfaceC5936mt1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3681dt1 build() {
        C6421op2 c6421op2 = this.P;
        C3681dt1 c3681dt1 = this.N;
        if (c6421op2 != c3681dt1.N) {
            this.O = new C2366Wt0(5);
            c3681dt1 = new C3681dt1(this.P, this.S);
        }
        this.N = c3681dt1;
        return c3681dt1;
    }

    public final void b(int i) {
        this.S = i;
        this.R++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.P = C6421op2.e;
        b(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.P.d(obj, obj != null ? obj.hashCode() : 0, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C4685ht1(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.P.g(obj, obj != null ? obj.hashCode() : 0, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new C4685ht1(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.Q = null;
        this.P = this.P.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [OW, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        C3681dt1 c3681dt1 = null;
        C3681dt1 c3681dt12 = map instanceof C3681dt1 ? (C3681dt1) map : null;
        if (c3681dt12 == null) {
            C4183ft1 c4183ft1 = map instanceof C4183ft1 ? (C4183ft1) map : null;
            if (c4183ft1 != null) {
                c3681dt1 = c4183ft1.build();
            }
        } else {
            c3681dt1 = c3681dt12;
        }
        if (c3681dt1 == null) {
            super.putAll(map);
            return;
        }
        ?? obj = new Object();
        obj.a = 0;
        int i = this.S;
        this.P = this.P.m(c3681dt1.N, 0, obj, this);
        int i2 = (c3681dt1.O + i) - obj.a;
        if (i != i2) {
            b(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.S;
        C6421op2 o = this.P.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (o == null) {
            o = C6421op2.e;
        }
        this.P = o;
        return i != this.S;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.S;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new C7814uP0(this, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.Q = null;
        C6421op2 n = this.P.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (n == null) {
            n = C6421op2.e;
        }
        this.P = n;
        return this.Q;
    }
}
