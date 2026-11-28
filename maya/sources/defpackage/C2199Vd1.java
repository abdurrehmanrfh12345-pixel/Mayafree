package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: Vd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2199Vd1 implements RandomAccess {
    public Object[] N;
    public C1887Sd1 O;
    public int P = 0;

    public C2199Vd1(Object[] objArr) {
        this.N = objArr;
    }

    public final void a(int i, Object obj) {
        j(this.P + 1);
        Object[] objArr = this.N;
        int i2 = this.P;
        if (i != i2) {
            AbstractC6140ni.i(objArr, objArr, i + 1, i, i2);
        }
        objArr[i] = obj;
        this.P++;
    }

    public final void c(Object obj) {
        j(this.P + 1);
        Object[] objArr = this.N;
        int i = this.P;
        objArr[i] = obj;
        this.P = i + 1;
    }

    public final void d(int i, C2199Vd1 c2199Vd1) {
        if (c2199Vd1.l()) {
            return;
        }
        j(this.P + c2199Vd1.P);
        Object[] objArr = this.N;
        int i2 = this.P;
        if (i != i2) {
            AbstractC6140ni.i(objArr, objArr, c2199Vd1.P + i, i, i2);
        }
        AbstractC6140ni.i(c2199Vd1.N, objArr, i, 0, c2199Vd1.P);
        this.P += c2199Vd1.P;
    }

    public final void e(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        j(list.size() + this.P);
        Object[] objArr = this.N;
        if (i != this.P) {
            AbstractC6140ni.i(objArr, objArr, list.size() + i, i, this.P);
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = list.get(i2);
        }
        this.P = list.size() + this.P;
    }

    public final boolean f(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        j(collection.size() + this.P);
        Object[] objArr = this.N;
        if (i != this.P) {
            AbstractC6140ni.i(objArr, objArr, collection.size() + i, i, this.P);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                TK.s();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i3;
        }
        this.P = collection.size() + this.P;
        return true;
    }

    public final List g() {
        C1887Sd1 c1887Sd1 = this.O;
        if (c1887Sd1 != null) {
            return c1887Sd1;
        }
        C1887Sd1 c1887Sd12 = new C1887Sd1(this);
        this.O = c1887Sd12;
        return c1887Sd12;
    }

    public final void h() {
        Object[] objArr = this.N;
        int i = this.P;
        while (true) {
            i--;
            if (-1 >= i) {
                this.P = 0;
                return;
            }
            objArr[i] = null;
        }
    }

    public final boolean i(Object obj) {
        int i = this.P - 1;
        if (i >= 0) {
            for (int i2 = 0; !TX2.b(this.N[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final void j(int i) {
        Object[] objArr = this.N;
        if (objArr.length < i) {
            this.N = Arrays.copyOf(objArr, Math.max(i, objArr.length * 2));
        }
    }

    public final int k(Object obj) {
        int i = this.P;
        if (i <= 0) {
            return -1;
        }
        Object[] objArr = this.N;
        int i2 = 0;
        while (!TX2.b(obj, objArr[i2])) {
            i2++;
            if (i2 >= i) {
                return -1;
            }
        }
        return i2;
    }

    public final boolean l() {
        return this.P == 0;
    }

    public final boolean m() {
        return this.P != 0;
    }

    public final boolean n(Object obj) {
        int k = k(obj);
        if (k < 0) {
            return false;
        }
        o(k);
        return true;
    }

    public final Object o(int i) {
        Object[] objArr = this.N;
        Object obj = objArr[i];
        int i2 = this.P;
        if (i != i2 - 1) {
            AbstractC6140ni.i(objArr, objArr, i, i + 1, i2);
        }
        int i3 = this.P - 1;
        this.P = i3;
        objArr[i3] = null;
        return obj;
    }

    public final void p(int i, int i2) {
        if (i2 > i) {
            int i3 = this.P;
            if (i2 < i3) {
                Object[] objArr = this.N;
                AbstractC6140ni.i(objArr, objArr, i, i2, i3);
            }
            int i4 = this.P;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.N[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.P = i5;
        }
    }
}
