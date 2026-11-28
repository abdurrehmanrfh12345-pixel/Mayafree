package defpackage;

/* renamed from: Xa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2393Xa {
    public final float a;
    public final float b;

    public C2393Xa(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2393Xa)) {
            return false;
        }
        C2393Xa c2393Xa = (C2393Xa) obj;
        return Float.compare(this.a, c2393Xa.a) == 0 && Float.compare(this.b, c2393Xa.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.a);
        sb.append(", velocityCoefficient=");
        return AbstractC4244g8.m(sb, this.b, ')');
    }
}
