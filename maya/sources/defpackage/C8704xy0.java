package defpackage;

/* renamed from: xy0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C8704xy0 implements Iterable, PA0 {
    public final int N;
    public final int O;
    public final int P;

    public C8704xy0(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.N = i;
        this.O = RT2.b(i, i2, i3);
        this.P = i3;
    }

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C8954yy0 iterator() {
        return new C8954yy0(this.N, this.O, this.P);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C8704xy0) {
            if (!isEmpty() || !((C8704xy0) obj).isEmpty()) {
                C8704xy0 c8704xy0 = (C8704xy0) obj;
                if (this.N != c8704xy0.N || this.O != c8704xy0.O || this.P != c8704xy0.P) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.N * 31) + this.O) * 31) + this.P;
    }

    public boolean isEmpty() {
        int i = this.P;
        int i2 = this.O;
        int i3 = this.N;
        if (i > 0) {
            if (i3 <= i2) {
                return false;
            }
        } else if (i3 >= i2) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        int i = this.O;
        int i2 = this.N;
        int i3 = this.P;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
