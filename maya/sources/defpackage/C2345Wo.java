package defpackage;

/* renamed from: Wo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2345Wo implements P8 {
    public final float b;

    public C2345Wo(float f) {
        this.b = f;
    }

    @Override // defpackage.P8
    public final long a(long j, long j2, HD0 hd0) {
        long a = OX2.a(((int) (j2 >> 32)) - ((int) (j >> 32)), ((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L)));
        float f = 1;
        return MX2.a(Math.round((this.b + f) * (((int) (a >> 32)) / 2.0f)), Math.round((f - 1.0f) * (((int) (a & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2345Wo) {
            return Float.compare(this.b, ((C2345Wo) obj).b) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.b + ", verticalBias=-1.0)";
    }
}
