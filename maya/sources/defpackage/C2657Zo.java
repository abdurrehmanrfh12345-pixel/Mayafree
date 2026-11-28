package defpackage;

/* renamed from: Zo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2657Zo implements P8 {
    public final float b;
    public final float c;

    public C2657Zo(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.P8
    public final long a(long j, long j2, HD0 hd0) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        HD0 hd02 = HD0.N;
        float f3 = this.b;
        if (hd0 != hd02) {
            f3 *= -1;
        }
        float f4 = 1;
        return MX2.a(Math.round((f3 + f4) * f), Math.round((f4 + this.c) * f2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2657Zo)) {
            return false;
        }
        C2657Zo c2657Zo = (C2657Zo) obj;
        return Float.compare(this.b, c2657Zo.b) == 0 && Float.compare(this.c, c2657Zo.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.b);
        sb.append(", verticalBias=");
        return AbstractC4244g8.m(sb, this.c, ')');
    }
}
