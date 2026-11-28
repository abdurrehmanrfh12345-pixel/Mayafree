package defpackage;

/* loaded from: classes.dex */
public final class GM0 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;

    public GM0(float f, float f2, float f3, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GM0)) {
            return false;
        }
        GM0 gm0 = (GM0) obj;
        return this.a == gm0.a && this.b == gm0.b && Float.compare(this.c, gm0.c) == 0 && Float.compare(this.d, gm0.d) == 0 && Float.compare(this.e, gm0.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Dot(seat=" + this.a + ", token=" + this.b + ", r=" + this.c + ", c=" + this.d + ", lift=" + this.e + ")";
    }
}
