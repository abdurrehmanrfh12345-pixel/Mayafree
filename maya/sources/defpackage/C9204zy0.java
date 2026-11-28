package defpackage;

/* renamed from: zy0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9204zy0 extends C8704xy0 {
    public static final C9204zy0 Q = new C8704xy0(1, 0, 1);

    public final boolean e(int i) {
        return this.N <= i && i <= this.O;
    }

    @Override // defpackage.C8704xy0
    public final boolean equals(Object obj) {
        if (obj instanceof C9204zy0) {
            if (!isEmpty() || !((C9204zy0) obj).isEmpty()) {
                C9204zy0 c9204zy0 = (C9204zy0) obj;
                if (this.N == c9204zy0.N) {
                    if (this.O == c9204zy0.O) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.C8704xy0
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.N * 31) + this.O;
    }

    @Override // defpackage.C8704xy0
    public final boolean isEmpty() {
        return this.N > this.O;
    }

    @Override // defpackage.C8704xy0
    public final String toString() {
        return this.N + ".." + this.O;
    }
}
