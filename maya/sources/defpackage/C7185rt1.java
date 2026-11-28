package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: rt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7185rt1 extends AbstractC4712i0 implements Collection, QA0 {
    public AbstractC5463l0 N;
    public Object[] O;
    public Object[] P;
    public int Q;
    public C2366Wt0 R = new C2366Wt0(5);
    public Object[] S;
    public Object[] T;
    public int U;

    public C7185rt1(AbstractC5463l0 abstractC5463l0, Object[] objArr, Object[] objArr2, int i) {
        this.N = abstractC5463l0;
        this.O = objArr;
        this.P = objArr2;
        this.Q = i;
        this.S = objArr;
        this.T = objArr2;
        this.U = abstractC5463l0.size();
    }

    public static void h(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final int A(InterfaceC0543Ff0 interfaceC0543Ff0, Object[] objArr, int i, C3463d1 c3463d1) {
        Object[] objArr2 = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) interfaceC0543Ff0.l(obj)).booleanValue()) {
                if (!z) {
                    objArr2 = o(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArr2[i2] = obj;
                i2++;
            }
        }
        c3463d1.a = objArr2;
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r0 != r10) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002e, code lost:
    
        if (r0 != r10) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        r14 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B(InterfaceC0543Ff0 interfaceC0543Ff0) {
        int i;
        int H = H();
        Object[] objArr = null;
        C3463d1 c3463d1 = new C3463d1(null);
        boolean z = false;
        if (this.S != null) {
            AbstractC3959f0 n = n(0);
            int i2 = 32;
            int i3 = 32;
            while (i3 == 32 && n.hasNext()) {
                i3 = A(interfaceC0543Ff0, (Object[]) n.next(), 32, c3463d1);
            }
            if (i3 == 32) {
                int A = A(interfaceC0543Ff0, this.T, H, c3463d1);
                if (A == H) {
                    A = H;
                } else {
                    Object[] objArr2 = (Object[]) c3463d1.a;
                    Arrays.fill(objArr2, A, H, (Object) null);
                    this.T = objArr2;
                    this.U -= H - A;
                }
                if (A == 0) {
                    u(this.S, this.U, this.Q);
                }
            } else {
                int i4 = (n.N - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i5 = i3;
                while (n.hasNext()) {
                    i5 = z(interfaceC0543Ff0, (Object[]) n.next(), 32, i5, c3463d1, arrayList2, arrayList);
                    i4 = i4;
                    i2 = i2;
                }
                int i6 = i4;
                int z2 = z(interfaceC0543Ff0, this.T, H, i5, c3463d1, arrayList2, arrayList);
                Object[] objArr3 = (Object[]) c3463d1.a;
                Arrays.fill(objArr3, z2, i2, (Object) null);
                Object[] v = arrayList.isEmpty() ? this.S : v(this.S, i6, this.Q, arrayList.iterator());
                int size = i6 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    BT2.f("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.Q = 0;
                } else {
                    int i7 = size - 1;
                    while (true) {
                        i = this.Q;
                        if ((i7 >> i) != 0) {
                            break;
                        }
                        this.Q = i - 5;
                        v = v[0];
                    }
                    objArr = s(v, i7, i);
                }
                this.S = objArr;
                this.T = objArr3;
                this.U = size + z2;
                z = true;
            }
            if (z) {
                ((AbstractList) this).modCount++;
            }
            return z;
        }
        int A2 = A(interfaceC0543Ff0, this.T, H, c3463d1);
        if (A2 == H) {
            A2 = H;
        } else {
            Object[] objArr4 = (Object[]) c3463d1.a;
            Arrays.fill(objArr4, A2, H, (Object) null);
            this.T = objArr4;
            this.U -= H - A2;
        }
    }

    public final Object[] C(Object[] objArr, int i, int i2, C3463d1 c3463d1) {
        int i3 = AbstractC5325kR2.i(i2, i);
        if (i == 0) {
            Object obj = objArr[i3];
            Object[] o = o(objArr);
            int i4 = i3 + 1;
            System.arraycopy(objArr, i4, o, i3, 32 - i4);
            o[31] = c3463d1.a;
            c3463d1.a = obj;
            return o;
        }
        int i5 = objArr[31] == null ? AbstractC5325kR2.i(E() - 1, i) : 31;
        Object[] o2 = o(objArr);
        int i6 = i - 5;
        int i7 = i3 + 1;
        if (i7 <= i5) {
            while (true) {
                o2[i5] = C((Object[]) o2[i5], i6, 0, c3463d1);
                if (i5 == i7) {
                    break;
                }
                i5--;
            }
        }
        o2[i3] = C((Object[]) o2[i3], i6, i2, c3463d1);
        return o2;
    }

    public final Object D(Object[] objArr, int i, int i2, int i3) {
        int d = d() - i;
        if (d == 1) {
            Object obj = this.T[0];
            u(objArr, i, i2);
            return obj;
        }
        Object[] objArr2 = this.T;
        Object obj2 = objArr2[i3];
        Object[] o = o(objArr2);
        int i4 = i3 + 1;
        System.arraycopy(objArr2, i4, o, i3, d - i4);
        o[d - 1] = null;
        this.S = objArr;
        this.T = o;
        this.U = (i + d) - 1;
        this.Q = i2;
        return obj2;
    }

    public final int E() {
        int i = this.U;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] F(Object[] objArr, int i, int i2, Object obj, C3463d1 c3463d1) {
        int i3 = AbstractC5325kR2.i(i2, i);
        Object[] o = o(objArr);
        if (i != 0) {
            o[i3] = F((Object[]) o[i3], i - 5, i2, obj, c3463d1);
            return o;
        }
        if (o != objArr) {
            ((AbstractList) this).modCount++;
        }
        c3463d1.a = o[i3];
        o[i3] = obj;
        return o;
    }

    public final void G(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] q;
        if (i3 < 1) {
            BT2.f("requires at least one nullBuffer");
            throw null;
        }
        Object[] o = o(objArr);
        objArr2[0] = o;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            AbstractC6140ni.i(o, objArr3, size + 1, i4, i2);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                q = o;
            } else {
                q = q();
                i3--;
                objArr2[i3] = q;
            }
            int i7 = i2 - i6;
            AbstractC6140ni.i(o, objArr3, 0, i7, i2);
            AbstractC6140ni.i(o, q, size + 1, i4, i7);
            objArr3 = q;
        }
        Iterator it = collection.iterator();
        h(o, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] q2 = q();
            h(q2, 0, it);
            objArr2[i8] = q2;
        }
        h(objArr3, 0, it);
    }

    public final int H() {
        int i = this.U;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        DZ2.b(i, d());
        if (i == d()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int E = E();
        if (i >= E) {
            l(i - E, obj, this.S);
        } else {
            C3463d1 c3463d1 = new C3463d1(null);
            l(0, c3463d1.a, k(this.S, this.Q, i, obj, c3463d1));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Object[] q;
        DZ2.b(i, this.U);
        if (i == this.U) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.U - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.T;
            Object[] o = o(objArr);
            System.arraycopy(objArr, i3, o, size2 + 1, H() - i3);
            h(o, i3, collection.iterator());
            this.T = o;
            this.U = collection.size() + this.U;
            return true;
        }
        Object[][] objArr2 = new Object[size];
        int H = H();
        int size3 = collection.size() + this.U;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= E()) {
            q = q();
            G(collection, i, this.T, H, objArr2, size, q);
        } else if (size3 > H) {
            int i4 = size3 - H;
            q = p(this.T, i4);
            j(collection, i, i4, objArr2, size, q);
        } else {
            Object[] objArr3 = this.T;
            q = q();
            int i5 = H - size3;
            System.arraycopy(objArr3, i5, q, 0, H - i5);
            int i6 = 32 - i5;
            Object[] p = p(this.T, i6);
            int i7 = size - 1;
            objArr2[i7] = p;
            j(collection, i, i6, objArr2, i7, p);
        }
        this.S = w(this.S, i2, objArr2);
        this.T = q;
        this.U = collection.size() + this.U;
        return true;
    }

    @Override // defpackage.AbstractC4712i0
    public final int d() {
        return this.U;
    }

    @Override // defpackage.AbstractC4712i0
    public final Object e(int i) {
        DZ2.a(i, d());
        ((AbstractList) this).modCount++;
        int E = E();
        if (i >= E) {
            return D(this.S, E, this.Q, i - E);
        }
        C3463d1 c3463d1 = new C3463d1(this.T[0]);
        D(C(this.S, this.Q, i, c3463d1), E, this.Q, 0);
        return c3463d1.a;
    }

    public final AbstractC5463l0 f() {
        AbstractC5463l0 c7220s12;
        Object[] objArr = this.S;
        if (objArr == this.O && this.T == this.P) {
            c7220s12 = this.N;
        } else {
            this.R = new C2366Wt0(5);
            this.O = objArr;
            Object[] objArr2 = this.T;
            this.P = objArr2;
            c7220s12 = objArr == null ? objArr2.length == 0 ? C7220s12.O : new C7220s12(Arrays.copyOf(this.T, d())) : new C6936qt1(objArr, objArr2, d(), this.Q);
        }
        this.N = c7220s12;
        return c7220s12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        DZ2.a(i, d());
        if (E() <= i) {
            objArr = this.T;
        } else {
            objArr = this.S;
            for (int i2 = this.Q; i2 > 0; i2 -= 5) {
                objArr = (Object[]) objArr[AbstractC5325kR2.i(i, i2)];
            }
        }
        return objArr[i & 31];
    }

    public final int i() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.S == null) {
            throw new IllegalStateException("root is null".toString());
        }
        int i4 = i >> 5;
        AbstractC3959f0 n = n(E() >> 5);
        int i5 = i3;
        Object[] objArr3 = objArr2;
        while (n.N - 1 != i4) {
            Object[] objArr4 = (Object[]) n.previous();
            AbstractC6140ni.i(objArr4, objArr3, 0, 32 - i2, 32);
            objArr3 = p(objArr4, i2);
            i5--;
            objArr[i5] = objArr3;
        }
        Object[] objArr5 = (Object[]) n.previous();
        int E = i3 - (((E() >> 5) - 1) - i4);
        if (E < i3) {
            objArr2 = objArr[E];
        }
        G(collection, i, objArr5, 32, objArr, E, objArr2);
    }

    public final Object[] k(Object[] objArr, int i, int i2, Object obj, C3463d1 c3463d1) {
        Object obj2;
        int i3 = AbstractC5325kR2.i(i2, i);
        if (i == 0) {
            c3463d1.a = objArr[31];
            Object[] o = o(objArr);
            System.arraycopy(objArr, i3, o, i3 + 1, 31 - i3);
            o[i3] = obj;
            return o;
        }
        Object[] o2 = o(objArr);
        int i4 = i - 5;
        o2[i3] = k((Object[]) o2[i3], i4, i2, obj, c3463d1);
        while (true) {
            i3++;
            if (i3 >= 32 || (obj2 = o2[i3]) == null) {
                break;
            }
            o2[i3] = k((Object[]) obj2, i4, 0, c3463d1.a, c3463d1);
        }
        return o2;
    }

    public final void l(int i, Object obj, Object[] objArr) {
        int H = H();
        Object[] o = o(this.T);
        if (H < 32) {
            AbstractC6140ni.i(this.T, o, i + 1, i, H);
            o[i] = obj;
            this.S = objArr;
            this.T = o;
            this.U++;
            return;
        }
        Object[] objArr2 = this.T;
        Object obj2 = objArr2[31];
        AbstractC6140ni.i(objArr2, o, i + 1, i, 31);
        o[i] = obj;
        x(objArr, o, r(obj2));
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        DZ2.b(i, d());
        return new C7685tt1(this, i);
    }

    public final boolean m(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.R;
    }

    public final AbstractC3959f0 n(int i) {
        Object[] objArr = this.S;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root".toString());
        }
        int E = E() >> 5;
        DZ2.b(i, E);
        int i2 = this.Q;
        return i2 == 0 ? new C2257Vs(objArr, i) : new C6171np2(objArr, i, E, i2 / 5);
    }

    public final Object[] o(Object[] objArr) {
        if (objArr == null) {
            return q();
        }
        if (m(objArr)) {
            return objArr;
        }
        Object[] q = q();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC6140ni.l(objArr, q, 0, length, 6);
        return q;
    }

    public final Object[] p(Object[] objArr, int i) {
        if (m(objArr)) {
            System.arraycopy(objArr, 0, objArr, i, 32 - i);
            return objArr;
        }
        Object[] q = q();
        System.arraycopy(objArr, 0, q, i, 32 - i);
        return q;
    }

    public final Object[] q() {
        Object[] objArr = new Object[33];
        objArr[32] = this.R;
        return objArr;
    }

    public final Object[] r(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.R;
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return B(new C5212k0(1, collection));
    }

    public final Object[] s(Object[] objArr, int i, int i2) {
        if (!(i2 >= 0)) {
            BT2.f("shift should be positive");
            throw null;
        }
        if (i2 == 0) {
            return objArr;
        }
        int i3 = AbstractC5325kR2.i(i, i2);
        Object s = s((Object[]) objArr[i3], i, i2 - 5);
        if (i3 < 31) {
            int i4 = i3 + 1;
            if (objArr[i4] != null) {
                if (m(objArr)) {
                    Arrays.fill(objArr, i4, 32, (Object) null);
                }
                Object[] q = q();
                System.arraycopy(objArr, 0, q, 0, i4);
                objArr = q;
            }
        }
        if (s == objArr[i3]) {
            return objArr;
        }
        Object[] o = o(objArr);
        o[i3] = s;
        return o;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        DZ2.a(i, d());
        if (E() > i) {
            C3463d1 c3463d1 = new C3463d1(null);
            this.S = F(this.S, this.Q, i, obj, c3463d1);
            return c3463d1.a;
        }
        Object[] o = o(this.T);
        if (o != this.T) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = o[i2];
        o[i2] = obj;
        this.T = o;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i, int i2, C3463d1 c3463d1) {
        Object[] t;
        int i3 = AbstractC5325kR2.i(i2 - 1, i);
        if (i == 5) {
            c3463d1.a = objArr[i3];
            t = null;
        } else {
            t = t((Object[]) objArr[i3], i - 5, i2, c3463d1);
        }
        if (t == null && i3 == 0) {
            return null;
        }
        Object[] o = o(objArr);
        o[i3] = t;
        return o;
    }

    public final void u(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.S = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.T = objArr;
            this.U = i;
            this.Q = i2;
            return;
        }
        C3463d1 c3463d1 = new C3463d1(null);
        Object[] t = t(objArr, i2, i, c3463d1);
        this.T = (Object[]) c3463d1.a;
        this.U = i;
        if (t[1] == null) {
            this.S = (Object[]) t[0];
            this.Q = i2 - 5;
        } else {
            this.S = t;
            this.Q = i2;
        }
    }

    public final Object[] v(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            BT2.f("invalid buffersIterator");
            throw null;
        }
        if (!(i2 >= 0)) {
            BT2.f("negative shift");
            throw null;
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] o = o(objArr);
        int i3 = AbstractC5325kR2.i(i, i2);
        int i4 = i2 - 5;
        o[i3] = v((Object[]) o[i3], i, i4, it);
        while (true) {
            i3++;
            if (i3 >= 32 || !it.hasNext()) {
                break;
            }
            o[i3] = v((Object[]) o[i3], 0, i4, it);
        }
        return o;
    }

    public final Object[] w(Object[] objArr, int i, Object[][] objArr2) {
        C2957b0 c2957b0 = new C2957b0(objArr2, 1);
        int i2 = i >> 5;
        int i3 = this.Q;
        Object[] v = i2 < (1 << i3) ? v(objArr, i, i3, c2957b0) : o(objArr);
        while (c2957b0.hasNext()) {
            this.Q += 5;
            v = r(v);
            int i4 = this.Q;
            v(v, 1 << i4, i4, c2957b0);
        }
        return v;
    }

    public final void x(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.U;
        int i2 = i >> 5;
        int i3 = this.Q;
        if (i2 > (1 << i3)) {
            this.S = y(r(objArr), objArr2, this.Q + 5);
            this.T = objArr3;
            this.Q += 5;
            this.U++;
            return;
        }
        if (objArr == null) {
            this.S = objArr2;
            this.T = objArr3;
            this.U = i + 1;
        } else {
            this.S = y(objArr, objArr2, i3);
            this.T = objArr3;
            this.U++;
        }
    }

    public final Object[] y(Object[] objArr, Object[] objArr2, int i) {
        int i2 = AbstractC5325kR2.i(d() - 1, i);
        Object[] o = o(objArr);
        if (i == 5) {
            o[i2] = objArr2;
        } else {
            o[i2] = y((Object[]) o[i2], objArr2, i - 5);
        }
        return o;
    }

    public final int z(InterfaceC0543Ff0 interfaceC0543Ff0, Object[] objArr, int i, int i2, C3463d1 c3463d1, ArrayList arrayList, ArrayList arrayList2) {
        if (m(objArr)) {
            arrayList.add(objArr);
        }
        Object[] objArr2 = (Object[]) c3463d1.a;
        Object[] objArr3 = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (!((Boolean) interfaceC0543Ff0.l(obj)).booleanValue()) {
                if (i2 == 32) {
                    objArr3 = arrayList.isEmpty() ^ true ? (Object[]) arrayList.remove(arrayList.size() - 1) : q();
                    i2 = 0;
                }
                objArr3[i2] = obj;
                i2++;
            }
        }
        c3463d1.a = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int H = H();
        if (H < 32) {
            Object[] o = o(this.T);
            o[H] = obj;
            this.T = o;
            this.U = d() + 1;
        } else {
            x(this.S, this.T, r(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int H = H();
        Iterator it = collection.iterator();
        if (32 - H >= collection.size()) {
            Object[] o = o(this.T);
            h(o, H, it);
            this.T = o;
            this.U = collection.size() + this.U;
        } else {
            int size = ((collection.size() + H) - 1) / 32;
            Object[][] objArr = new Object[size];
            Object[] o2 = o(this.T);
            h(o2, H, it);
            objArr[0] = o2;
            for (int i = 1; i < size; i++) {
                Object[] q = q();
                h(q, 0, it);
                objArr[i] = q;
            }
            this.S = w(this.S, E(), objArr);
            Object[] q2 = q();
            h(q2, 0, it);
            this.T = q2;
            this.U = collection.size() + this.U;
        }
        return true;
    }
}
