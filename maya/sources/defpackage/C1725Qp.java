package defpackage;

import android.graphics.ColorFilter;

/* renamed from: Qp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1725Qp extends AbstractC3043bL {
    public final long b;
    public final int c;

    public C1725Qp(long j, int i, ColorFilter colorFilter) {
        super(colorFilter);
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1725Qp)) {
            return false;
        }
        C1725Qp c1725Qp = (C1725Qp) obj;
        return ZK.c(this.b, c1725Qp.b) && AbstractC7348sX2.a(this.c, c1725Qp.c);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        AbstractC1815Rl1.j(this.b, ", blendMode=", sb);
        int i = this.c;
        sb.append((Object) (AbstractC7348sX2.a(i, 0) ? "Clear" : AbstractC7348sX2.a(i, 1) ? "Src" : AbstractC7348sX2.a(i, 2) ? "Dst" : AbstractC7348sX2.a(i, 3) ? "SrcOver" : AbstractC7348sX2.a(i, 4) ? "DstOver" : AbstractC7348sX2.a(i, 5) ? "SrcIn" : AbstractC7348sX2.a(i, 6) ? "DstIn" : AbstractC7348sX2.a(i, 7) ? "SrcOut" : AbstractC7348sX2.a(i, 8) ? "DstOut" : AbstractC7348sX2.a(i, 9) ? "SrcAtop" : AbstractC7348sX2.a(i, 10) ? "DstAtop" : AbstractC7348sX2.a(i, 11) ? "Xor" : AbstractC7348sX2.a(i, 12) ? "Plus" : AbstractC7348sX2.a(i, 13) ? "Modulate" : AbstractC7348sX2.a(i, 14) ? "Screen" : AbstractC7348sX2.a(i, 15) ? "Overlay" : AbstractC7348sX2.a(i, 16) ? "Darken" : AbstractC7348sX2.a(i, 17) ? "Lighten" : AbstractC7348sX2.a(i, 18) ? "ColorDodge" : AbstractC7348sX2.a(i, 19) ? "ColorBurn" : AbstractC7348sX2.a(i, 20) ? "HardLight" : AbstractC7348sX2.a(i, 21) ? "Softlight" : AbstractC7348sX2.a(i, 22) ? "Difference" : AbstractC7348sX2.a(i, 23) ? "Exclusion" : AbstractC7348sX2.a(i, 24) ? "Multiply" : AbstractC7348sX2.a(i, 25) ? "Hue" : AbstractC7348sX2.a(i, 26) ? "Saturation" : AbstractC7348sX2.a(i, 27) ? "Color" : AbstractC7348sX2.a(i, 28) ? "Luminosity" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
