package defpackage;

import java.util.Arrays;

/* renamed from: x72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8494x72 implements Cloneable {
    public /* synthetic */ boolean N;
    public /* synthetic */ int[] O;
    public /* synthetic */ Object[] P;
    public /* synthetic */ int Q;

    public C8494x72() {
        this(0);
    }

    public final void a(int i, Object obj) {
        int i2 = this.Q;
        if (i2 != 0 && i <= this.O[i2 - 1]) {
            f(i, obj);
            return;
        }
        if (this.N && i2 >= this.O.length) {
            AbstractC6817qP2.a(this);
        }
        int i3 = this.Q;
        if (i3 >= this.O.length) {
            int i4 = (i3 + 1) * 4;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            this.O = Arrays.copyOf(this.O, i7);
            this.P = Arrays.copyOf(this.P, i7);
        }
        this.O[i3] = i;
        this.P[i3] = obj;
        this.Q = i3 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C8494x72 clone() {
        C8494x72 c8494x72 = (C8494x72) super.clone();
        c8494x72.O = (int[]) this.O.clone();
        c8494x72.P = (Object[]) this.P.clone();
        return c8494x72;
    }

    public final boolean c(int i) {
        if (this.N) {
            AbstractC6817qP2.a(this);
        }
        return AbstractC3539dJ2.a(this.Q, i, this.O) >= 0;
    }

    public final Object d(int i) {
        Object obj;
        int a = AbstractC3539dJ2.a(this.Q, i, this.O);
        if (a < 0 || (obj = this.P[a]) == AbstractC6817qP2.a) {
            return null;
        }
        return obj;
    }

    public final int e(int i) {
        if (this.N) {
            AbstractC6817qP2.a(this);
        }
        return this.O[i];
    }

    public final void f(int i, Object obj) {
        int a = AbstractC3539dJ2.a(this.Q, i, this.O);
        if (a >= 0) {
            this.P[a] = obj;
            return;
        }
        int i2 = ~a;
        int i3 = this.Q;
        if (i2 < i3) {
            Object[] objArr = this.P;
            if (objArr[i2] == AbstractC6817qP2.a) {
                this.O[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.N && i3 >= this.O.length) {
            AbstractC6817qP2.a(this);
            i2 = ~AbstractC3539dJ2.a(this.Q, i, this.O);
        }
        int i4 = this.Q;
        if (i4 >= this.O.length) {
            int i5 = (i4 + 1) * 4;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 4;
            this.O = Arrays.copyOf(this.O, i8);
            this.P = Arrays.copyOf(this.P, i8);
        }
        int i9 = this.Q;
        if (i9 - i2 != 0) {
            int[] iArr = this.O;
            int i10 = i2 + 1;
            AbstractC6140ni.g(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.P;
            AbstractC6140ni.i(objArr2, objArr2, i10, i2, this.Q);
        }
        this.O[i2] = i;
        this.P[i2] = obj;
        this.Q++;
    }

    public final int g() {
        if (this.N) {
            AbstractC6817qP2.a(this);
        }
        return this.Q;
    }

    public final Object h(int i) {
        if (this.N) {
            AbstractC6817qP2.a(this);
        }
        return this.P[i];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.Q * 28);
        sb.append('{');
        int i = this.Q;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(e(i2));
            sb.append('=');
            Object h = h(i2);
            if (h != this) {
                sb.append(h);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C8494x72(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.O = new int[i5];
        this.P = new Object[i5];
    }
}
