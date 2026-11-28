package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: q12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6721q12 {
    public final C6221o12 a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public C6622pd1 f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final C0655Gh0 p;
    public final C0655Gh0 q;
    public final C0655Gh0 r;
    public C6622pd1 s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public RT x;

    public C6721q12(C6221o12 c6221o12) {
        this.a = c6221o12;
        int[] iArr = c6221o12.N;
        this.b = iArr;
        Object[] objArr = c6221o12.P;
        this.c = objArr;
        this.d = c6221o12.U;
        this.e = c6221o12.V;
        this.f = c6221o12.W;
        int i = c6221o12.O;
        this.g = i;
        this.h = (iArr.length / 5) - i;
        int i2 = c6221o12.Q;
        this.k = i2;
        this.l = objArr.length - i2;
        this.m = i;
        this.p = new C0655Gh0(2, false);
        this.q = new C0655Gh0(2, false);
        this.r = new C0655Gh0(2, false);
        this.u = i;
        this.v = -1;
    }

    public static int h(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void u(C6721q12 c6721q12) {
        int i = c6721q12.v;
        int p = c6721q12.p(i);
        int[] iArr = c6721q12.b;
        int i2 = (p * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) != 0) {
            return;
        }
        iArr[i2] = i3 | 134217728;
        if (PZ2.g(p, iArr)) {
            return;
        }
        c6721q12.P(c6721q12.z(i, c6721q12.b));
    }

    public final Object A(Object obj) {
        if (this.n > 0) {
            t(1, this.v);
        }
        Object[] objArr = this.c;
        int i = this.i;
        this.i = i + 1;
        Object obj2 = objArr[g(i)];
        int i2 = this.i;
        if (i2 <= this.j) {
            this.c[g(i2 - 1)] = obj;
            return obj2;
        }
        ZE2.c("Writing to an invalid slot");
        throw null;
    }

    public final void B() {
        boolean z;
        RT rt = this.x;
        if (rt != null) {
            while (!rt.a.isEmpty()) {
                int b = rt.b();
                int p = p(b);
                int i = b + 1;
                int q = q(b) + b;
                while (true) {
                    if (i >= q) {
                        z = false;
                        break;
                    } else {
                        if ((this.b[(p(i) * 5) + 1] & 201326592) != 0) {
                            z = true;
                            break;
                        }
                        i += q(i);
                    }
                }
                if (PZ2.g(p, this.b) != z) {
                    int[] iArr = this.b;
                    int i2 = (p * 5) + 1;
                    if (z) {
                        iArr[i2] = iArr[i2] | 67108864;
                    } else {
                        iArr[i2] = iArr[i2] & (-67108865);
                    }
                    int z2 = z(b, iArr);
                    if (z2 >= 0) {
                        rt.a(z2);
                    }
                }
            }
        }
    }

    public final boolean C() {
        if (this.n != 0) {
            ZE2.c("Cannot remove group while inserting");
            throw null;
        }
        int i = this.t;
        int i2 = this.i;
        int f = f(p(i), this.b);
        int F = F();
        J(this.v);
        RT rt = this.x;
        if (rt != null) {
            while (true) {
                List list = rt.a;
                if (!(!list.isEmpty()) || ((Number) SK.K(list)).intValue() < i) {
                    break;
                }
                rt.b();
            }
        }
        boolean D = D(i, this.t - i);
        E(f, this.i - f, i - 1);
        this.t = i;
        this.i = i2;
        this.o -= F;
        return D;
    }

    public final boolean D(int i, int i2) {
        if (i2 > 0) {
            ArrayList arrayList = this.d;
            w(i);
            if (!arrayList.isEmpty()) {
                HashMap hashMap = this.e;
                int i3 = i + i2;
                int m = PZ2.m(i3, m() - this.h, this.d);
                if (m >= this.d.size()) {
                    m--;
                }
                int i4 = m + 1;
                int i5 = 0;
                while (m >= 0) {
                    C3245c9 c3245c9 = (C3245c9) this.d.get(m);
                    int c = c(c3245c9);
                    if (c < i) {
                        break;
                    }
                    if (c < i3) {
                        c3245c9.a = Integer.MIN_VALUE;
                        if (hashMap != null) {
                        }
                        if (i5 == 0) {
                            i5 = m + 1;
                        }
                        i4 = m;
                    }
                    m--;
                }
                r0 = i4 < i5;
                if (r0) {
                    this.d.subList(i4, i5).clear();
                }
            }
            this.g = i;
            this.h += i2;
            int i6 = this.m;
            if (i6 > i) {
                this.m = Math.max(i, i6 - i2);
            }
            int i7 = this.u;
            if (i7 >= this.g) {
                this.u = i7 - i2;
            }
            int i8 = this.v;
            if (i8 >= 0) {
                if (PZ2.g(p(i8), this.b)) {
                    P(i8);
                }
            }
        }
        return r0;
    }

    public final void E(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.l;
            int i5 = i + i2;
            x(i5, i3);
            this.k = i;
            this.l = i4 + i2;
            Arrays.fill(this.c, i, i5, (Object) null);
            int i6 = this.j;
            if (i6 >= i) {
                this.j = i6 - i2;
            }
        }
    }

    public final int F() {
        int p = p(this.t);
        int i = PZ2.i(p, this.b) + this.t;
        this.t = i;
        this.i = f(p(i), this.b);
        if (PZ2.l(p, this.b)) {
            return 1;
        }
        return PZ2.n(p, this.b);
    }

    public final void G() {
        int i = this.u;
        this.t = i;
        this.i = f(p(i), this.b);
    }

    public final int H(int i, int[] iArr) {
        if (i >= m()) {
            return this.c.length - this.l;
        }
        int p = PZ2.p(i, iArr);
        return p < 0 ? (this.c.length - this.l) + p + 1 : p;
    }

    public final int I(int i, int i2) {
        int H = H(p(i), this.b);
        int i3 = H + i2;
        if (i3 >= H && i3 < f(p(i + 1), this.b)) {
            return i3;
        }
        ZE2.c("Write to an invalid slot index " + i2 + " for group " + i);
        throw null;
    }

    public final AbstractC3895ek0 J(int i) {
        C3245c9 M;
        HashMap hashMap = this.e;
        if (hashMap == null || (M = M(i)) == null) {
            return null;
        }
        return (AbstractC3895ek0) hashMap.get(M);
    }

    public final void K() {
        if (this.n != 0) {
            ZE2.c("Key must be supplied when inserting");
            throw null;
        }
        C0767Hj0 c0767Hj0 = OO.a;
        L(c0767Hj0, c0767Hj0, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(Object obj, Object obj2, boolean z, int i) {
        int i2;
        int i3 = this.v;
        Object[] objArr = this.n > 0;
        this.r.b(this.o);
        C0767Hj0 c0767Hj0 = OO.a;
        if (objArr == true) {
            int i4 = this.t;
            int f = f(p(i4), this.b);
            s(1);
            this.i = f;
            this.j = f;
            int p = p(i4);
            int i5 = obj != c0767Hj0 ? 1 : 0;
            int i6 = (z || obj2 == c0767Hj0) ? 0 : 1;
            int h = h(f, this.k, this.l, this.c.length);
            if (h >= 0 && this.m < i4) {
                h = -(((this.c.length - this.l) - h) + 1);
            }
            int[] iArr = this.b;
            int i7 = this.v;
            int i8 = z ? 1073741824 : 0;
            int i9 = i5 != 0 ? 536870912 : 0;
            int i10 = i6 != 0 ? 268435456 : 0;
            int i11 = p * 5;
            iArr[i11] = i;
            iArr[i11 + 1] = i8 | i9 | i10;
            iArr[i11 + 2] = i7;
            iArr[i11 + 3] = 0;
            iArr[i11 + 4] = h;
            int i12 = (z ? 1 : 0) + i5 + i6;
            if (i12 > 0) {
                t(i12, i4);
                Object[] objArr2 = this.c;
                int i13 = this.i;
                if (z) {
                    objArr2[i13] = obj2;
                    i13++;
                }
                if (i5 != 0) {
                    objArr2[i13] = obj;
                    i13++;
                }
                if (i6 != 0) {
                    objArr2[i13] = obj2;
                    i13++;
                }
                this.i = i13;
            }
            this.o = 0;
            i2 = i4 + 1;
            this.v = i4;
            this.t = i2;
            if (i3 >= 0) {
                J(i3);
            }
        } else {
            this.p.b(i3);
            this.q.b((m() - this.h) - this.u);
            int i14 = this.t;
            int p2 = p(i14);
            if (!TX2.b(obj2, c0767Hj0)) {
                if (z) {
                    Q(this.t, obj2);
                } else {
                    O(obj2);
                }
            }
            this.i = H(p2, this.b);
            this.j = f(p(this.t + 1), this.b);
            this.o = PZ2.n(p2, this.b);
            this.v = i14;
            this.t = i14 + 1;
            i2 = i14 + PZ2.i(p2, this.b);
        }
        this.u = i2;
    }

    public final C3245c9 M(int i) {
        ArrayList arrayList;
        int w;
        if (i < 0 || i >= n() || (w = PZ2.w(i, n(), (arrayList = this.d))) < 0) {
            return null;
        }
        return (C3245c9) arrayList.get(w);
    }

    public final void N(Object obj) {
        if (this.n <= 0 || this.i == this.k) {
            A(obj);
            return;
        }
        C6622pd1 c6622pd1 = this.s;
        if (c6622pd1 == null) {
            c6622pd1 = new C6622pd1();
        }
        this.s = c6622pd1;
        int i = this.v;
        Object f = c6622pd1.f(i);
        if (f == null) {
            f = new C9121zd1();
            c6622pd1.i(i, f);
        }
        ((C9121zd1) f).a(obj);
    }

    public final void O(Object obj) {
        int p = p(this.t);
        if (!PZ2.j(p, this.b)) {
            ZE2.c("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        objArr[g(PZ2.t(iArr[(p * 5) + 1] >> 29) + f(p, iArr))] = obj;
    }

    public final void P(int i) {
        if (i >= 0) {
            RT rt = this.x;
            if (rt == null) {
                rt = new RT();
                this.x = rt;
            }
            rt.a(i);
        }
    }

    public final void Q(int i, Object obj) {
        int p = p(i);
        int[] iArr = this.b;
        if (p < iArr.length && PZ2.l(p, iArr)) {
            this.c[g(f(p, this.b))] = obj;
            return;
        }
        ZE2.c("Updating the node of a group at " + i + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i) {
        boolean z = false;
        if (!(i >= 0)) {
            ZE2.c("Cannot seek backwards");
            throw null;
        }
        if (!(this.n <= 0)) {
            BT2.g("Cannot call seek() while inserting");
            throw null;
        }
        if (i == 0) {
            return;
        }
        int i2 = this.t + i;
        if (i2 >= this.v && i2 <= this.u) {
            z = true;
        }
        if (z) {
            this.t = i2;
            int f = f(p(i2), this.b);
            this.i = f;
            this.j = f;
            return;
        }
        ZE2.c("Cannot seek outside the current group (" + this.v + '-' + this.u + ')');
        throw null;
    }

    public final C3245c9 b(int i) {
        ArrayList arrayList = this.d;
        int w = PZ2.w(i, n(), arrayList);
        if (w >= 0) {
            return (C3245c9) arrayList.get(w);
        }
        if (i > this.g) {
            i = -(n() - i);
        }
        C3245c9 c3245c9 = new C3245c9(i);
        arrayList.add(-(w + 1), c3245c9);
        return c3245c9;
    }

    public final int c(C3245c9 c3245c9) {
        int i = c3245c9.a;
        return i < 0 ? i + n() : i;
    }

    public final void d() {
        int i = this.n;
        this.n = i + 1;
        if (i == 0) {
            this.q.b((m() - this.h) - this.u);
        }
    }

    public final void e(boolean z) {
        this.w = true;
        if (z && this.p.b == 0) {
            w(n());
            x(this.c.length - this.l, this.g);
            int i = this.k;
            Arrays.fill(this.c, i, this.l + i, (Object) null);
            B();
        }
        int[] iArr = this.b;
        int i2 = this.g;
        Object[] objArr = this.c;
        int i3 = this.k;
        ArrayList arrayList = this.d;
        HashMap hashMap = this.e;
        C6622pd1 c6622pd1 = this.f;
        C6221o12 c6221o12 = this.a;
        c6221o12.getClass();
        if (!c6221o12.S) {
            BT2.f("Unexpected writer close()");
            throw null;
        }
        c6221o12.S = false;
        c6221o12.N = iArr;
        c6221o12.O = i2;
        c6221o12.P = objArr;
        c6221o12.Q = i3;
        c6221o12.U = arrayList;
        c6221o12.V = hashMap;
        c6221o12.W = c6622pd1;
    }

    public final int f(int i, int[] iArr) {
        if (i >= m()) {
            return this.c.length - this.l;
        }
        int h = PZ2.h(i, iArr);
        return h < 0 ? (this.c.length - this.l) + h + 1 : h;
    }

    public final int g(int i) {
        return i < this.k ? i : i + this.l;
    }

    public final void i() {
        C9121zd1 c9121zd1;
        boolean z = this.n > 0;
        int i = this.t;
        int i2 = this.u;
        int i3 = this.v;
        int p = p(i3);
        int i4 = this.o;
        int i5 = i - i3;
        boolean l = PZ2.l(p, this.b);
        C0655Gh0 c0655Gh0 = this.r;
        if (z) {
            C6622pd1 c6622pd1 = this.s;
            if (c6622pd1 != null && (c9121zd1 = (C9121zd1) c6622pd1.f(i3)) != null) {
                Object[] objArr = c9121zd1.a;
                int i6 = c9121zd1.b;
                for (int i7 = 0; i7 < i6; i7++) {
                    A(objArr[i7]);
                }
            }
            PZ2.q(p, i5, this.b);
            PZ2.r(p, i4, this.b);
            int a = c0655Gh0.a();
            if (l) {
                i4 = 1;
            }
            this.o = a + i4;
            int z2 = z(i3, this.b);
            this.v = z2;
            int n = z2 < 0 ? n() : p(z2 + 1);
            int f = n >= 0 ? f(n, this.b) : 0;
            this.i = f;
            this.j = f;
            return;
        }
        if (i != i2) {
            ZE2.c("Expected to be at the end of a group");
            throw null;
        }
        int i8 = PZ2.i(p, this.b);
        int n2 = PZ2.n(p, this.b);
        PZ2.q(p, i5, this.b);
        PZ2.r(p, i4, this.b);
        int a2 = this.p.a();
        this.u = (m() - this.h) - this.q.a();
        this.v = a2;
        int z3 = z(i3, this.b);
        int a3 = c0655Gh0.a();
        this.o = a3;
        if (z3 == a2) {
            this.o = a3 + (l ? 0 : i4 - n2);
            return;
        }
        int i9 = i5 - i8;
        int i10 = l ? 0 : i4 - n2;
        if (i9 != 0 || i10 != 0) {
            while (z3 != 0 && z3 != a2 && (i10 != 0 || i9 != 0)) {
                int p2 = p(z3);
                if (i9 != 0) {
                    PZ2.q(p2, PZ2.i(p2, this.b) + i9, this.b);
                }
                if (i10 != 0) {
                    int[] iArr = this.b;
                    PZ2.r(p2, PZ2.n(p2, iArr) + i10, iArr);
                }
                if (PZ2.l(p2, this.b)) {
                    i10 = 0;
                }
                z3 = z(z3, this.b);
            }
        }
        this.o += i10;
    }

    public final void j() {
        int i = this.n;
        if (!(i > 0)) {
            BT2.g("Unbalanced begin/end insert");
            throw null;
        }
        int i2 = i - 1;
        this.n = i2;
        if (i2 == 0) {
            if (this.r.b == this.p.b) {
                this.u = (m() - this.h) - this.q.a();
            } else {
                ZE2.c("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i) {
        boolean z = false;
        if (!(this.n <= 0)) {
            ZE2.c("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i2 = this.v;
        if (i2 != i) {
            if (i >= i2 && i < this.u) {
                z = true;
            }
            if (!z) {
                ZE2.c("Started group at " + i + " must be a subgroup of the group at " + i2);
                throw null;
            }
            int i3 = this.t;
            int i4 = this.i;
            int i5 = this.j;
            this.t = i;
            K();
            this.t = i3;
            this.i = i4;
            this.j = i5;
        }
    }

    public final void l(int i, int i2, int i3) {
        if (i >= this.g) {
            i = -((n() - i) + 2);
        }
        while (i3 < i2) {
            this.b[(p(i3) * 5) + 2] = i;
            int i4 = PZ2.i(p(i3), this.b) + i3;
            l(i3, i4, i3 + 1);
            i3 = i4;
        }
    }

    public final int m() {
        return this.b.length / 5;
    }

    public final int n() {
        return m() - this.h;
    }

    public final int o() {
        return this.c.length - this.l;
    }

    public final int p(int i) {
        return i < this.g ? i : i + this.h;
    }

    public final int q(int i) {
        return PZ2.i(p(i), this.b);
    }

    public final boolean r(int i, int i2) {
        int m;
        int q;
        if (i2 == this.v) {
            m = this.u;
        } else {
            C0655Gh0 c0655Gh0 = this.p;
            int i3 = c0655Gh0.b;
            if (i2 > (i3 > 0 ? c0655Gh0.a[i3 - 1] : 0)) {
                q = q(i2);
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        i4 = -1;
                        break;
                    }
                    if (c0655Gh0.a[i4] == i2) {
                        break;
                    }
                    i4++;
                }
                if (i4 < 0) {
                    q = q(i2);
                } else {
                    m = (m() - this.h) - this.q.a[i4];
                }
            }
            m = q + i2;
        }
        return i > i2 && i < m;
    }

    public final void s(int i) {
        if (i > 0) {
            int i2 = this.t;
            w(i2);
            int i3 = this.g;
            int i4 = this.h;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[max * 5];
                int i6 = max - i5;
                AbstractC6140ni.g(0, 0, i3 * 5, iArr, iArr2);
                AbstractC6140ni.g((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.b = iArr2;
                i4 = i6;
            }
            int i7 = this.u;
            if (i7 >= i3) {
                this.u = i7 + i;
            }
            int i8 = i3 + i;
            this.g = i8;
            this.h = i4 - i;
            int h = h(i5 > 0 ? f(p(i2 + i), this.b) : 0, this.m >= i3 ? this.k : 0, this.l, this.c.length);
            for (int i9 = i3; i9 < i8; i9++) {
                this.b[(i9 * 5) + 4] = h;
            }
            int i10 = this.m;
            if (i10 >= i3) {
                this.m = i10 + i;
            }
        }
    }

    public final void t(int i, int i2) {
        if (i > 0) {
            x(this.i, i2);
            int i3 = this.k;
            int i4 = this.l;
            if (i4 < i) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i5 = length - i4;
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[max];
                for (int i6 = 0; i6 < max; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = max - i5;
                AbstractC6140ni.i(objArr, objArr2, 0, 0, i3);
                AbstractC6140ni.i(objArr, objArr2, i3 + i7, i4 + i3, length);
                this.c = objArr2;
                i4 = i7;
            }
            int i8 = this.j;
            if (i8 >= i3) {
                this.j = i8 + i;
            }
            this.k = i3 + i;
            this.l = i4 - i;
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.t + " end=" + this.u + " size = " + n() + " gap=" + this.g + '-' + (this.g + this.h) + ')';
    }

    public final void v(C6221o12 c6221o12, int i) {
        ZE2.j(this.n > 0);
        if (i == 0 && this.t == 0 && this.a.O == 0) {
            int i2 = PZ2.i(i, c6221o12.N);
            int i3 = c6221o12.O;
            if (i2 == i3) {
                int[] iArr = this.b;
                Object[] objArr = this.c;
                ArrayList arrayList = this.d;
                HashMap hashMap = this.e;
                C6622pd1 c6622pd1 = this.f;
                int[] iArr2 = c6221o12.N;
                Object[] objArr2 = c6221o12.P;
                int i4 = c6221o12.Q;
                HashMap hashMap2 = c6221o12.V;
                C6622pd1 c6622pd12 = c6221o12.W;
                this.b = iArr2;
                this.c = objArr2;
                this.d = c6221o12.U;
                this.g = i3;
                this.h = (iArr2.length / 5) - i3;
                this.k = i4;
                this.l = objArr2.length - i4;
                this.m = i3;
                this.e = hashMap2;
                this.f = c6622pd12;
                c6221o12.N = iArr;
                c6221o12.O = 0;
                c6221o12.P = objArr;
                c6221o12.Q = 0;
                c6221o12.U = arrayList;
                c6221o12.V = hashMap;
                c6221o12.W = c6622pd1;
                return;
            }
        }
        C6721q12 h = c6221o12.h();
        try {
            QZ2.a(h, i, this, true, true, false);
            h.e(true);
        } catch (Throwable th) {
            h.e(false);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        r2 = r8.b;
        r4 = r9 * 5;
        r5 = r0 * 5;
        r6 = r1 * 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        if (r9 >= r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        defpackage.AbstractC6140ni.g(r5 + r4, r4, r6, r2, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        defpackage.AbstractC6140ni.g(r6, r6 + r5, r4 + r5, r2, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(int i) {
        C3245c9 c3245c9;
        int i2;
        C3245c9 c3245c92;
        int i3;
        int i4;
        int i5 = this.h;
        int i6 = this.g;
        if (i6 != i) {
            if (!this.d.isEmpty()) {
                int m = m() - this.h;
                if (i6 < i) {
                    for (int m2 = PZ2.m(i6, m, this.d); m2 < this.d.size() && (i3 = (c3245c92 = (C3245c9) this.d.get(m2)).a) < 0 && (i4 = i3 + m) < i; m2++) {
                        c3245c92.a = i4;
                    }
                } else {
                    for (int m3 = PZ2.m(i, m, this.d); m3 < this.d.size() && (i2 = (c3245c9 = (C3245c9) this.d.get(m3)).a) >= 0; m3++) {
                        c3245c9.a = -(m - i2);
                    }
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int m4 = m();
            ZE2.j(i6 < m4);
            while (i6 < m4) {
                int o = PZ2.o(i6, this.b);
                int n = o > -2 ? o : (n() + o) - (-2);
                if (n >= i) {
                    n = -((n() - n) - (-2));
                }
                if (n != o) {
                    this.b[(i6 * 5) + 2] = n;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.g = i;
    }

    public final void x(int i, int i2) {
        int i3 = this.l;
        int i4 = this.k;
        int i5 = this.m;
        if (i4 != i) {
            Object[] objArr = this.c;
            if (i < i4) {
                AbstractC6140ni.i(objArr, objArr, i + i3, i, i4);
            } else {
                AbstractC6140ni.i(objArr, objArr, i4, i4 + i3, i + i3);
            }
        }
        int min = Math.min(i2 + 1, n());
        if (i5 != min) {
            int length = this.c.length - i3;
            if (min < i5) {
                int p = p(min);
                int p2 = p(i5);
                int i6 = this.g;
                while (p < p2) {
                    int h = PZ2.h(p, this.b);
                    if (h < 0) {
                        ZE2.c("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    this.b[(p * 5) + 4] = -((length - h) + 1);
                    p++;
                    if (p == i6) {
                        p += this.h;
                    }
                }
            } else {
                int p3 = p(i5);
                int p4 = p(min);
                while (p3 < p4) {
                    int h2 = PZ2.h(p3, this.b);
                    if (h2 >= 0) {
                        ZE2.c("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    this.b[(p3 * 5) + 4] = h2 + length + 1;
                    p3++;
                    if (p3 == this.g) {
                        p3 += this.h;
                    }
                }
            }
            this.m = min;
        }
        this.k = i;
    }

    public final Object y(int i) {
        int p = p(i);
        if (PZ2.l(p, this.b)) {
            return this.c[g(f(p, this.b))];
        }
        return null;
    }

    public final int z(int i, int[] iArr) {
        int o = PZ2.o(p(i), iArr);
        return o > -2 ? o : n() + o + 2;
    }
}
