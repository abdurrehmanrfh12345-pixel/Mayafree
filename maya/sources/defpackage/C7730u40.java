package defpackage;

/* renamed from: u40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7730u40 {
    public final float a = 0.5f;
    public final long b = 700;
    public final long c = 250;
    public final double d = 0.6d;
    public final double e = 1.8d;
    public final double f = 1.0d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7730u40)) {
            return false;
        }
        C7730u40 c7730u40 = (C7730u40) obj;
        return Float.compare(this.a, c7730u40.a) == 0 && this.b == c7730u40.b && this.c == c7730u40.c && Double.compare(this.d, c7730u40.d) == 0 && Double.compare(this.e, c7730u40.e) == 0 && Double.compare(this.f, c7730u40.f) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f) + AbstractC2628Zg2.g(this.e, AbstractC2628Zg2.g(this.d, YK1.b(this.c, YK1.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "Config(speechThreshold=" + this.a + ", baseSilenceMs=" + this.b + ", minSpeechMs=" + this.c + ", completeFactor=" + this.d + ", incompleteFactor=" + this.e + ", neutralFactor=" + this.f + ")";
    }
}
