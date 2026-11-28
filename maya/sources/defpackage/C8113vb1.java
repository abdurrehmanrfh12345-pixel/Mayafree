package defpackage;

/* renamed from: vb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8113vb1 {
    public final C7863ub1 a;
    public final C7613tb1 b;

    public C8113vb1(C7863ub1 c7863ub1, C7613tb1 c7613tb1) {
        this.a = c7863ub1;
        this.b = c7613tb1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8113vb1)) {
            return false;
        }
        C8113vb1 c8113vb1 = (C8113vb1) obj;
        return TX2.b(this.a, c8113vb1.a) && TX2.b(this.b, c8113vb1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C7613tb1 c7613tb1 = this.b;
        return hashCode + (c7613tb1 == null ? 0 : c7613tb1.hashCode());
    }

    public final String toString() {
        return "Step(state=" + this.a + ", blamed=" + this.b + ")";
    }
}
