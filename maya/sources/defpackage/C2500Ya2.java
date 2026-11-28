package defpackage;

/* renamed from: Ya2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2500Ya2 extends AbstractC3213c10 {
    public final float a;
    public final float b;
    public final int c;
    public final int d;
    public final C0630Gb e;

    public C2500Ya2(float f, float f2, int i, int i2, C0630Gb c0630Gb, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        c0630Gb = (i3 & 16) != 0 ? null : c0630Gb;
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
        this.e = c0630Gb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2500Ya2)) {
            return false;
        }
        C2500Ya2 c2500Ya2 = (C2500Ya2) obj;
        return this.a == c2500Ya2.a && this.b == c2500Ya2.b && AbstractC1417Nq.g(this.c, c2500Ya2.c) && AbstractC7583tU.b(this.d, c2500Ya2.d) && TX2.b(this.e, c2500Ya2.e);
    }

    public final int hashCode() {
        int d = IB0.d(this.d, IB0.d(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        C0630Gb c0630Gb = this.e;
        return d + (c0630Gb != null ? c0630Gb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.a);
        sb.append(", miter=");
        sb.append(this.b);
        sb.append(", cap=");
        int i = this.c;
        String str = "Unknown";
        sb.append((Object) (AbstractC1417Nq.g(i, 0) ? "Butt" : AbstractC1417Nq.g(i, 1) ? "Round" : AbstractC1417Nq.g(i, 2) ? "Square" : "Unknown"));
        sb.append(", join=");
        int i2 = this.d;
        if (AbstractC7583tU.b(i2, 0)) {
            str = "Miter";
        } else if (AbstractC7583tU.b(i2, 1)) {
            str = "Round";
        } else if (AbstractC7583tU.b(i2, 2)) {
            str = "Bevel";
        }
        sb.append((Object) str);
        sb.append(", pathEffect=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }
}
