package defpackage;

/* loaded from: classes.dex */
public final class KD2 implements InterfaceC4501h91 {
    public final C2553Yo a;
    public final int b;

    public KD2(C2553Yo c2553Yo, int i) {
        this.a = c2553Yo;
        this.b = i;
    }

    @Override // defpackage.InterfaceC4501h91
    public final int a(C0099Ay0 c0099Ay0, long j, int i) {
        int i2 = (int) (j & 4294967295L);
        int i3 = this.b;
        if (i < i2 - (i3 * 2)) {
            return BU2.l(this.a.a(i, i2), i3, (i2 - i3) - i);
        }
        return Math.round((1 + 0.0f) * ((i2 - i) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KD2)) {
            return false;
        }
        KD2 kd2 = (KD2) obj;
        return TX2.b(this.a, kd2.a) && this.b == kd2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(alignment=");
        sb.append(this.a);
        sb.append(", margin=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
