package defpackage;

import java.util.Arrays;

/* renamed from: op2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6421op2 {
    public static final C6421op2 e = new C6421op2(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final C2366Wt0 c;
    public Object[] d;

    public C6421op2(int i, int i2, Object[] objArr, C2366Wt0 c2366Wt0) {
        this.a = i;
        this.b = i2;
        this.c = c2366Wt0;
        this.d = objArr;
    }

    public static C6421op2 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, C2366Wt0 c2366Wt0) {
        if (i3 > 30) {
            return new C6421op2(0, 0, new Object[]{obj, obj2, obj3, obj4}, c2366Wt0);
        }
        int g = AbstractC3066bQ2.g(i, i3);
        int g2 = AbstractC3066bQ2.g(i2, i3);
        if (g != g2) {
            return new C6421op2((1 << g) | (1 << g2), 0, g < g2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c2366Wt0);
        }
        return new C6421op2(0, 1 << g, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, c2366Wt0)}, c2366Wt0);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, C2366Wt0 c2366Wt0) {
        Object obj3 = this.d[i];
        C6421op2 j = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, c2366Wt0);
        int t = t(i2);
        int i5 = t + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC6140ni.l(objArr, objArr2, 0, i, 6);
        AbstractC6140ni.i(objArr, objArr2, i, i + 2, i5);
        objArr2[t - 1] = j;
        AbstractC6140ni.i(objArr, objArr2, t, i5, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int bitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = bitCount * 2; i < length; i++) {
            bitCount += s(i).b();
        }
        return bitCount;
    }

    public final boolean c(Object obj) {
        C8704xy0 u = BU2.u(BU2.v(0, this.d.length), 2);
        int i = u.N;
        int i2 = u.O;
        int i3 = u.P;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!TX2.b(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(Object obj, int i, int i2) {
        int g = 1 << AbstractC3066bQ2.g(i, i2);
        if (h(g)) {
            return TX2.b(obj, this.d[f(g)]);
        }
        if (!i(g)) {
            return false;
        }
        C6421op2 s = s(t(g));
        return i2 == 30 ? s.c(obj) : s.d(obj, i, i2 + 5);
    }

    public final boolean e(C6421op2 c6421op2) {
        if (this == c6421op2) {
            return true;
        }
        if (this.b != c6421op2.b || this.a != c6421op2.a) {
            return false;
        }
        int length = this.d.length;
        for (int i = 0; i < length; i++) {
            if (this.d[i] != c6421op2.d[i]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i) {
        return Integer.bitCount((i - 1) & this.a) * 2;
    }

    public final Object g(Object obj, int i, int i2) {
        int g = 1 << AbstractC3066bQ2.g(i, i2);
        if (h(g)) {
            int f = f(g);
            if (TX2.b(obj, this.d[f])) {
                return x(f);
            }
            return null;
        }
        if (!i(g)) {
            return null;
        }
        C6421op2 s = s(t(g));
        if (i2 != 30) {
            return s.g(obj, i, i2 + 5);
        }
        C8704xy0 u = BU2.u(BU2.v(0, s.d.length), 2);
        int i3 = u.N;
        int i4 = u.O;
        int i5 = u.P;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!TX2.b(obj, s.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return s.x(i3);
    }

    public final boolean h(int i) {
        return (i & this.a) != 0;
    }

    public final boolean i(int i) {
        return (i & this.b) != 0;
    }

    public final C6421op2 k(int i, C4183ft1 c4183ft1) {
        c4183ft1.getClass();
        c4183ft1.b(c4183ft1.S - 1);
        c4183ft1.Q = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != c4183ft1.O) {
            return new C6421op2(0, 0, AbstractC3066bQ2.b(objArr, i), c4183ft1.O);
        }
        this.d = AbstractC3066bQ2.b(objArr, i);
        return this;
    }

    public final C6421op2 l(int i, Object obj, Object obj2, int i2, C4183ft1 c4183ft1) {
        C6421op2 l;
        int g = 1 << AbstractC3066bQ2.g(i, i2);
        boolean h = h(g);
        C2366Wt0 c2366Wt0 = this.c;
        if (h) {
            int f = f(g);
            if (!TX2.b(obj, this.d[f])) {
                c4183ft1.getClass();
                c4183ft1.b(c4183ft1.S + 1);
                C2366Wt0 c2366Wt02 = c4183ft1.O;
                if (c2366Wt0 != c2366Wt02) {
                    return new C6421op2(this.a ^ g, this.b | g, a(f, g, i, obj, obj2, i2, c2366Wt02), c2366Wt02);
                }
                this.d = a(f, g, i, obj, obj2, i2, c2366Wt02);
                this.a ^= g;
                this.b |= g;
                return this;
            }
            c4183ft1.Q = x(f);
            if (x(f) == obj2) {
                return this;
            }
            if (c2366Wt0 == c4183ft1.O) {
                this.d[f + 1] = obj2;
                return this;
            }
            c4183ft1.R++;
            Object[] objArr = this.d;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            copyOf[f + 1] = obj2;
            return new C6421op2(this.a, this.b, copyOf, c4183ft1.O);
        }
        if (!i(g)) {
            c4183ft1.getClass();
            c4183ft1.b(c4183ft1.S + 1);
            C2366Wt0 c2366Wt03 = c4183ft1.O;
            int f2 = f(g);
            if (c2366Wt0 != c2366Wt03) {
                return new C6421op2(this.a | g, this.b, AbstractC3066bQ2.a(this.d, f2, obj, obj2), c2366Wt03);
            }
            this.d = AbstractC3066bQ2.a(this.d, f2, obj, obj2);
            this.a |= g;
            return this;
        }
        int t = t(g);
        C6421op2 s = s(t);
        if (i2 == 30) {
            C8704xy0 u = BU2.u(BU2.v(0, s.d.length), 2);
            int i3 = u.N;
            int i4 = u.O;
            int i5 = u.P;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (!TX2.b(obj, s.d[i3])) {
                    if (i3 != i4) {
                        i3 += i5;
                    }
                }
                c4183ft1.Q = s.x(i3);
                if (s.c == c4183ft1.O) {
                    s.d[i3 + 1] = obj2;
                    l = s;
                } else {
                    c4183ft1.R++;
                    Object[] objArr2 = s.d;
                    Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    copyOf2[i3 + 1] = obj2;
                    l = new C6421op2(0, 0, copyOf2, c4183ft1.O);
                }
            }
            c4183ft1.getClass();
            c4183ft1.b(c4183ft1.S + 1);
            l = new C6421op2(0, 0, AbstractC3066bQ2.a(s.d, 0, obj, obj2), c4183ft1.O);
            break;
        }
        l = s.l(i, obj, obj2, i2 + 5, c4183ft1);
        return s == l ? this : r(t, l, c4183ft1.O);
    }

    public final C6421op2 m(C6421op2 c6421op2, int i, OW ow, C4183ft1 c4183ft1) {
        Object[] objArr;
        int i2;
        C6421op2 j;
        if (this == c6421op2) {
            ow.a += b();
            return this;
        }
        int i3 = 0;
        if (i > 30) {
            C2366Wt0 c2366Wt0 = c4183ft1.O;
            int i4 = c6421op2.b;
            Object[] objArr2 = this.d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + c6421op2.d.length);
            int length = this.d.length;
            C8704xy0 u = BU2.u(BU2.v(0, c6421op2.d.length), 2);
            int i5 = u.N;
            int i6 = u.O;
            int i7 = u.P;
            if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
                while (true) {
                    if (c(c6421op2.d[i5])) {
                        ow.a++;
                    } else {
                        Object[] objArr3 = c6421op2.d;
                        copyOf[length] = objArr3[i5];
                        copyOf[length + 1] = objArr3[i5 + 1];
                        length += 2;
                    }
                    if (i5 == i6) {
                        break;
                    }
                    i5 += i7;
                }
            }
            return length == this.d.length ? this : length == c6421op2.d.length ? c6421op2 : length == copyOf.length ? new C6421op2(0, 0, copyOf, c2366Wt0) : new C6421op2(0, 0, Arrays.copyOf(copyOf, length), c2366Wt0);
        }
        int i8 = this.b | c6421op2.b;
        int i9 = this.a;
        int i10 = c6421op2.a;
        int i11 = (i9 ^ i10) & (~i8);
        int i12 = i9 & i10;
        int i13 = i11;
        while (i12 != 0) {
            int lowestOneBit = Integer.lowestOneBit(i12);
            if (TX2.b(this.d[f(lowestOneBit)], c6421op2.d[c6421op2.f(lowestOneBit)])) {
                i13 |= lowestOneBit;
            } else {
                i8 |= lowestOneBit;
            }
            i12 ^= lowestOneBit;
        }
        if (!((i8 & i13) == 0)) {
            BT2.g("Check failed.");
            throw null;
        }
        C6421op2 c6421op22 = (TX2.b(this.c, c4183ft1.O) && this.a == i13 && this.b == i8) ? this : new C6421op2(i13, i8, new Object[Integer.bitCount(i8) + (Integer.bitCount(i13) * 2)], null);
        int i14 = i8;
        int i15 = 0;
        while (i14 != 0) {
            int lowestOneBit2 = Integer.lowestOneBit(i14);
            Object[] objArr4 = c6421op22.d;
            int length2 = (objArr4.length - 1) - i15;
            if (i(lowestOneBit2)) {
                j = s(t(lowestOneBit2));
                if (c6421op2.i(lowestOneBit2)) {
                    j = j.m(c6421op2.s(c6421op2.t(lowestOneBit2)), i + 5, ow, c4183ft1);
                } else if (c6421op2.h(lowestOneBit2)) {
                    int f = c6421op2.f(lowestOneBit2);
                    Object obj = c6421op2.d[f];
                    Object x = c6421op2.x(f);
                    int i16 = c4183ft1.S;
                    objArr = objArr4;
                    j = j.l(obj != null ? obj.hashCode() : i3, obj, x, i + 5, c4183ft1);
                    if (c4183ft1.S == i16) {
                        ow.a++;
                    }
                    i2 = lowestOneBit2;
                }
                objArr = objArr4;
                i2 = lowestOneBit2;
            } else {
                objArr = objArr4;
                i2 = lowestOneBit2;
                if (c6421op2.i(i2)) {
                    j = c6421op2.s(c6421op2.t(i2));
                    if (h(i2)) {
                        int f2 = f(i2);
                        Object obj2 = this.d[f2];
                        int i17 = i + 5;
                        if (j.d(obj2, obj2 != null ? obj2.hashCode() : 0, i17)) {
                            ow.a++;
                        } else {
                            j = j.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(f2), i17, c4183ft1);
                        }
                    }
                } else {
                    int f3 = f(i2);
                    Object obj3 = this.d[f3];
                    Object x2 = x(f3);
                    int f4 = c6421op2.f(i2);
                    Object obj4 = c6421op2.d[f4];
                    j = j(obj3 != null ? obj3.hashCode() : 0, obj3, x2, obj4 != null ? obj4.hashCode() : 0, obj4, c6421op2.x(f4), i + 5, c4183ft1.O);
                }
            }
            objArr[length2] = j;
            i15++;
            i14 ^= i2;
            i3 = 0;
        }
        int i18 = 0;
        while (i13 != 0) {
            int lowestOneBit3 = Integer.lowestOneBit(i13);
            int i19 = i18 * 2;
            if (c6421op2.h(lowestOneBit3)) {
                int f5 = c6421op2.f(lowestOneBit3);
                Object[] objArr5 = c6421op22.d;
                objArr5[i19] = c6421op2.d[f5];
                objArr5[i19 + 1] = c6421op2.x(f5);
                if (h(lowestOneBit3)) {
                    ow.a++;
                }
            } else {
                int f6 = f(lowestOneBit3);
                Object[] objArr6 = c6421op22.d;
                objArr6[i19] = this.d[f6];
                objArr6[i19 + 1] = x(f6);
            }
            i18++;
            i13 ^= lowestOneBit3;
        }
        return e(c6421op22) ? this : c6421op2.e(c6421op22) ? c6421op2 : c6421op22;
    }

    public final C6421op2 n(int i, Object obj, int i2, C4183ft1 c4183ft1) {
        C6421op2 n;
        int g = 1 << AbstractC3066bQ2.g(i, i2);
        if (h(g)) {
            int f = f(g);
            return TX2.b(obj, this.d[f]) ? p(f, g, c4183ft1) : this;
        }
        if (!i(g)) {
            return this;
        }
        int t = t(g);
        C6421op2 s = s(t);
        if (i2 == 30) {
            C8704xy0 u = BU2.u(BU2.v(0, s.d.length), 2);
            int i3 = u.N;
            int i4 = u.O;
            int i5 = u.P;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (!TX2.b(obj, s.d[i3])) {
                    if (i3 != i4) {
                        i3 += i5;
                    }
                }
                n = s.k(i3, c4183ft1);
            }
            n = s;
            break;
        }
        n = s.n(i, obj, i2 + 5, c4183ft1);
        return q(s, n, t, g, c4183ft1.O);
    }

    public final C6421op2 o(int i, Object obj, Object obj2, int i2, C4183ft1 c4183ft1) {
        C6421op2 o;
        int g = 1 << AbstractC3066bQ2.g(i, i2);
        if (h(g)) {
            int f = f(g);
            return (TX2.b(obj, this.d[f]) && TX2.b(obj2, x(f))) ? p(f, g, c4183ft1) : this;
        }
        if (!i(g)) {
            return this;
        }
        int t = t(g);
        C6421op2 s = s(t);
        if (i2 == 30) {
            C8704xy0 u = BU2.u(BU2.v(0, s.d.length), 2);
            int i3 = u.N;
            int i4 = u.O;
            int i5 = u.P;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!TX2.b(obj, s.d[i3]) || !TX2.b(obj2, s.x(i3))) {
                        if (i3 == i4) {
                            break;
                        }
                        i3 += i5;
                    } else {
                        o = s.k(i3, c4183ft1);
                        break;
                    }
                }
            }
            o = s;
        } else {
            o = s.o(i, obj, obj2, i2 + 5, c4183ft1);
        }
        return q(s, o, t, g, c4183ft1.O);
    }

    public final C6421op2 p(int i, int i2, C4183ft1 c4183ft1) {
        c4183ft1.getClass();
        c4183ft1.b(c4183ft1.S - 1);
        c4183ft1.Q = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != c4183ft1.O) {
            return new C6421op2(i2 ^ this.a, this.b, AbstractC3066bQ2.b(objArr, i), c4183ft1.O);
        }
        this.d = AbstractC3066bQ2.b(objArr, i);
        this.a ^= i2;
        return this;
    }

    public final C6421op2 q(C6421op2 c6421op2, C6421op2 c6421op22, int i, int i2, C2366Wt0 c2366Wt0) {
        C2366Wt0 c2366Wt02 = this.c;
        if (c6421op22 == null) {
            Object[] objArr = this.d;
            if (objArr.length == 1) {
                return null;
            }
            if (c2366Wt02 != c2366Wt0) {
                return new C6421op2(this.a, i2 ^ this.b, AbstractC3066bQ2.c(objArr, i), c2366Wt0);
            }
            this.d = AbstractC3066bQ2.c(objArr, i);
            this.b ^= i2;
        } else if (c2366Wt02 == c2366Wt0 || c6421op2 != c6421op22) {
            return r(i, c6421op22, c2366Wt0);
        }
        return this;
    }

    public final C6421op2 r(int i, C6421op2 c6421op2, C2366Wt0 c2366Wt0) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && c6421op2.d.length == 2 && c6421op2.b == 0) {
            c6421op2.a = this.b;
            return c6421op2;
        }
        if (this.c == c2366Wt0) {
            objArr[i] = c6421op2;
            return this;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        copyOf[i] = c6421op2;
        return new C6421op2(this.a, this.b, copyOf, c2366Wt0);
    }

    public final C6421op2 s(int i) {
        return (C6421op2) this.d[i];
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount((i - 1) & this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c3 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C8155vm u(Object obj, int i, int i2, Object obj2) {
        C8155vm u;
        int g = 1 << AbstractC3066bQ2.g(i, i2);
        if (h(g)) {
            int f = f(g);
            if (!TX2.b(obj, this.d[f])) {
                return new C8155vm(new C6421op2(this.a ^ g, this.b | g, a(f, g, i, obj, obj2, i2, null), null), 1);
            }
            if (x(f) == obj2) {
                return null;
            }
            Object[] objArr = this.d;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            copyOf[f + 1] = obj2;
            return new C8155vm(new C6421op2(this.a, this.b, copyOf, null), 0);
        }
        if (!i(g)) {
            return new C8155vm(new C6421op2(this.a | g, this.b, AbstractC3066bQ2.a(this.d, f(g), obj, obj2), null), 1);
        }
        int t = t(g);
        C6421op2 s = s(t);
        if (i2 == 30) {
            C8704xy0 u2 = BU2.u(BU2.v(0, s.d.length), 2);
            int i3 = u2.N;
            int i4 = u2.O;
            int i5 = u2.P;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (!TX2.b(obj, s.d[i3])) {
                    if (i3 != i4) {
                        i3 += i5;
                    }
                }
                if (obj2 == s.x(i3)) {
                    u = null;
                } else {
                    Object[] objArr2 = s.d;
                    Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    copyOf2[i3 + 1] = obj2;
                    u = new C8155vm(new C6421op2(0, 0, copyOf2, null), 0);
                }
                if (u == null) {
                    return null;
                }
            }
            u = new C8155vm(new C6421op2(0, 0, AbstractC3066bQ2.a(s.d, 0, obj, obj2), null), 1);
            if (u == null) {
            }
        } else {
            u = s.u(obj, i, i2 + 5, obj2);
            if (u == null) {
                return null;
            }
        }
        u.b = w(t, g, (C6421op2) u.b);
        return u;
    }

    public final C6421op2 v(Object obj, int i, int i2) {
        C6421op2 v;
        int g = 1 << AbstractC3066bQ2.g(i, i2);
        if (h(g)) {
            int f = f(g);
            if (!TX2.b(obj, this.d[f])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length == 2) {
                return null;
            }
            return new C6421op2(this.a ^ g, this.b, AbstractC3066bQ2.b(objArr, f), null);
        }
        if (!i(g)) {
            return this;
        }
        int t = t(g);
        C6421op2 s = s(t);
        if (i2 == 30) {
            C8704xy0 u = BU2.u(BU2.v(0, s.d.length), 2);
            int i3 = u.N;
            int i4 = u.O;
            int i5 = u.P;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (!TX2.b(obj, s.d[i3])) {
                    if (i3 != i4) {
                        i3 += i5;
                    }
                }
                Object[] objArr2 = s.d;
                v = objArr2.length == 2 ? null : new C6421op2(0, 0, AbstractC3066bQ2.b(objArr2, i3), null);
            }
            v = s;
            break;
        }
        v = s.v(obj, i, i2 + 5);
        if (v != null) {
            return s != v ? w(t, g, v) : this;
        }
        Object[] objArr3 = this.d;
        if (objArr3.length == 1) {
            return null;
        }
        return new C6421op2(this.a, g ^ this.b, AbstractC3066bQ2.c(objArr3, t), null);
    }

    public final C6421op2 w(int i, int i2, C6421op2 c6421op2) {
        Object[] objArr = c6421op2.d;
        if (objArr.length != 2 || c6421op2.b != 0) {
            Object[] objArr2 = this.d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            copyOf[i] = c6421op2;
            return new C6421op2(this.a, this.b, copyOf, null);
        }
        if (this.d.length == 1) {
            c6421op2.a = this.b;
            return c6421op2;
        }
        int f = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        AbstractC6140ni.i(copyOf2, copyOf2, i + 2, i + 1, objArr3.length);
        AbstractC6140ni.i(copyOf2, copyOf2, f + 2, f, i);
        copyOf2[f] = obj;
        copyOf2[f + 1] = obj2;
        return new C6421op2(this.a ^ i2, i2 ^ this.b, copyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
