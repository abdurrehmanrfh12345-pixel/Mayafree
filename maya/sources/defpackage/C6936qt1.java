package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* renamed from: qt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6936qt1 extends AbstractC5463l0 {
    public final Object[] N;
    public final Object[] O;
    public final int P;
    public final int Q;

    public C6936qt1(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.N = objArr;
        this.O = objArr2;
        this.P = i;
        this.Q = i2;
        if (d() > 32) {
            int length = objArr2.length;
            return;
        }
        BT2.f("Trie-based persistent vector should have at least 33 elements, got " + d());
        throw null;
    }

    public static Object[] n(Object[] objArr, int i, int i2, Object obj, C3463d1 c3463d1) {
        int i3 = AbstractC5325kR2.i(i2, i);
        if (i == 0) {
            Object[] copyOf = i3 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            AbstractC6140ni.i(objArr, copyOf, i3 + 1, i3, 31);
            c3463d1.a = objArr[31];
            copyOf[i3] = obj;
            return copyOf;
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        int i4 = i - 5;
        copyOf2[i3] = n((Object[]) objArr[i3], i4, i2, obj, c3463d1);
        while (true) {
            i3++;
            if (i3 >= 32 || copyOf2[i3] == null) {
                break;
            }
            copyOf2[i3] = n((Object[]) objArr[i3], i4, 0, c3463d1.a, c3463d1);
        }
        return copyOf2;
    }

    public static Object[] p(Object[] objArr, int i, int i2, C3463d1 c3463d1) {
        Object[] p;
        int i3 = AbstractC5325kR2.i(i2, i);
        if (i == 5) {
            c3463d1.a = objArr[i3];
            p = null;
        } else {
            p = p((Object[]) objArr[i3], i - 5, i2, c3463d1);
        }
        if (p == null && i3 == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        copyOf[i3] = p;
        return copyOf;
    }

    public static Object[] v(Object[] objArr, int i, int i2, Object obj) {
        int i3 = AbstractC5325kR2.i(i2, i);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            copyOf[i3] = obj;
        } else {
            copyOf[i3] = v((Object[]) copyOf[i3], i - 5, i2, obj);
        }
        return copyOf;
    }

    @Override // defpackage.J
    public final int d() {
        return this.P;
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 e(int i, Object obj) {
        int i2 = this.P;
        DZ2.b(i, i2);
        if (i == i2) {
            return f(obj);
        }
        int u = u();
        Object[] objArr = this.N;
        if (i >= u) {
            return o(i - u, obj, objArr);
        }
        C3463d1 c3463d1 = new C3463d1(null);
        return o(0, c3463d1.a, n(objArr, this.Q, i, obj, c3463d1));
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 f(Object obj) {
        int u = u();
        int i = this.P;
        int i2 = i - u;
        Object[] objArr = this.N;
        Object[] objArr2 = this.O;
        if (i2 < 32) {
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            copyOf[i2] = obj;
            return new C6936qt1(objArr, copyOf, i + 1, this.Q);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return q(objArr, objArr2, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        DZ2.a(i, d());
        if (u() <= i) {
            objArr = this.O;
        } else {
            objArr = this.N;
            for (int i2 = this.Q; i2 > 0; i2 -= 5) {
                objArr = (Object[]) objArr[AbstractC5325kR2.i(i, i2)];
            }
        }
        return objArr[i & 31];
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 j(C5212k0 c5212k0) {
        C7185rt1 i = i();
        i.B(c5212k0);
        return i.f();
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 k(int i) {
        DZ2.a(i, this.P);
        int u = u();
        Object[] objArr = this.N;
        int i2 = this.Q;
        return i >= u ? t(objArr, u, i2, i - u) : t(s(objArr, i2, i, new C3463d1(this.O[0])), u, i2, 0);
    }

    @Override // defpackage.AbstractC5463l0
    public final AbstractC5463l0 l(int i, Object obj) {
        int i2 = this.P;
        DZ2.a(i, i2);
        int u = u();
        Object[] objArr = this.N;
        Object[] objArr2 = this.O;
        int i3 = this.Q;
        if (u > i) {
            return new C6936qt1(v(objArr, i3, i, obj), objArr2, i2, i3);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        copyOf[i & 31] = obj;
        return new C6936qt1(objArr, copyOf, i2, i3);
    }

    @Override // defpackage.AbstractC3708e0, java.util.List
    public final ListIterator listIterator(int i) {
        DZ2.b(i, d());
        return new C7435st1(this.N, this.O, i, d(), (this.Q / 5) + 1);
    }

    @Override // defpackage.AbstractC5463l0
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final C7185rt1 i() {
        return new C7185rt1(this, this.N, this.O, this.Q);
    }

    public final C6936qt1 o(int i, Object obj, Object[] objArr) {
        int u = u();
        int i2 = this.P;
        int i3 = i2 - u;
        Object[] objArr2 = this.O;
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            AbstractC6140ni.i(objArr2, copyOf, i + 1, i, i3);
            copyOf[i] = obj;
            return new C6936qt1(objArr, copyOf, i2 + 1, this.Q);
        }
        Object obj2 = objArr2[31];
        AbstractC6140ni.i(objArr2, copyOf, i + 1, i, i3 - 1);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return q(objArr, copyOf, objArr3);
    }

    public final C6936qt1 q(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.P;
        int i2 = i >> 5;
        int i3 = this.Q;
        if (i2 <= (1 << i3)) {
            return new C6936qt1(r(objArr, objArr2, i3), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new C6936qt1(r(objArr4, objArr2, i4), objArr3, i + 1, i4);
    }

    public final Object[] r(Object[] objArr, Object[] objArr2, int i) {
        int i2 = AbstractC5325kR2.i(d() - 1, i);
        Object[] copyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            copyOf[i2] = objArr2;
        } else {
            copyOf[i2] = r((Object[]) copyOf[i2], objArr2, i - 5);
        }
        return copyOf;
    }

    public final Object[] s(Object[] objArr, int i, int i2, C3463d1 c3463d1) {
        int i3 = AbstractC5325kR2.i(i2, i);
        if (i == 0) {
            Object[] copyOf = i3 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            AbstractC6140ni.i(objArr, copyOf, i3, i3 + 1, 32);
            copyOf[31] = c3463d1.a;
            c3463d1.a = objArr[i3];
            return copyOf;
        }
        int i4 = objArr[31] == null ? AbstractC5325kR2.i(u() - 1, i) : 31;
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        int i5 = i - 5;
        int i6 = i3 + 1;
        if (i6 <= i4) {
            while (true) {
                copyOf2[i4] = s((Object[]) copyOf2[i4], i5, 0, c3463d1);
                if (i4 == i6) {
                    break;
                }
                i4--;
            }
        }
        copyOf2[i3] = s((Object[]) copyOf2[i3], i5, i2, c3463d1);
        return copyOf2;
    }

    public final AbstractC5463l0 t(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.P - i;
        if (i4 != 1) {
            Object[] objArr2 = this.O;
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                AbstractC6140ni.i(objArr2, copyOf, i3, i3 + 1, i4);
            }
            copyOf[i5] = null;
            return new C6936qt1(objArr, copyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new C7220s12(objArr);
        }
        C3463d1 c3463d1 = new C3463d1(null);
        Object[] p = p(objArr, i2, i - 1, c3463d1);
        Object[] objArr3 = (Object[]) c3463d1.a;
        return p[1] == null ? new C6936qt1((Object[]) p[0], objArr3, i, i2 - 5) : new C6936qt1(p, objArr3, i, i2);
    }

    public final int u() {
        return (this.P - 1) & (-32);
    }
}
