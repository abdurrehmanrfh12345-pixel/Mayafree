package defpackage;

/* renamed from: lO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5562lO1 extends AbstractC6103nY2 {
    public final C8811yO1 a;
    public final long b;
    public final int c;

    public C5562lO1(int i, long j, C8811yO1 c8811yO1) {
        this.a = c8811yO1;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5562lO1)) {
            return false;
        }
        C5562lO1 c5562lO1 = (C5562lO1) obj;
        return TX2.b(this.a, c5562lO1.a) && this.b == c5562lO1.b && this.c == c5562lO1.c;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.c) + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Arm(task=" + this.a + ", at=" + this.b + ", notice=" + YK1.n(this.c) + ")";
    }
}
