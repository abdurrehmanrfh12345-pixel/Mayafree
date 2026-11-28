package defpackage;

/* loaded from: classes.dex */
public final class WR1 {
    public final VR1 a;
    public final VR1 b;
    public final boolean c;

    public WR1(VR1 vr1, VR1 vr12, boolean z) {
        this.a = vr1;
        this.b = vr12;
        this.c = z;
    }

    public static WR1 a(WR1 wr1, VR1 vr1, VR1 vr12, boolean z, int i) {
        if ((i & 1) != 0) {
            vr1 = wr1.a;
        }
        if ((i & 2) != 0) {
            vr12 = wr1.b;
        }
        if ((i & 4) != 0) {
            z = wr1.c;
        }
        wr1.getClass();
        return new WR1(vr1, vr12, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WR1)) {
            return false;
        }
        WR1 wr1 = (WR1) obj;
        return TX2.b(this.a, wr1.a) && TX2.b(this.b, wr1.b) && this.c == wr1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.a + ", end=" + this.b + ", handlesCrossed=" + this.c + ')';
    }
}
