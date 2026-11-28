package defpackage;

/* loaded from: classes.dex */
public final class DK0 {
    public final int a;
    public final RL1 b;
    public final boolean c;
    public final boolean d;

    public DK0(int i, RL1 rl1, boolean z, boolean z2) {
        this.a = i;
        this.b = rl1;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DK0)) {
            return false;
        }
        DK0 dk0 = (DK0) obj;
        return this.a == dk0.a && TX2.b(this.b, dk0.b) && this.c == dk0.c && this.d == dk0.d;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        RL1 rl1 = this.b;
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.h((hashCode + (rl1 == null ? 0 : rl1.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        return "Seat(index=" + this.a + ", player=" + this.b + ", host=" + this.c + ", me=" + this.d + ")";
    }
}
