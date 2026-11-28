package defpackage;

/* loaded from: classes.dex */
public final class VR1 {
    public final EnumC6546pK1 a;
    public final int b;
    public final long c;

    public VR1(EnumC6546pK1 enumC6546pK1, int i, long j) {
        this.a = enumC6546pK1;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VR1)) {
            return false;
        }
        VR1 vr1 = (VR1) obj;
        return this.a == vr1.a && this.b == vr1.b && this.c == vr1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.a + ", offset=" + this.b + ", selectableId=" + this.c + ')';
    }
}
