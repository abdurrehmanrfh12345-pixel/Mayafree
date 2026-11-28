package defpackage;

/* renamed from: mn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5911mn0 {
    public final float a = -0.2f;
    public final float b = 0.55f;
    public final float c = 0.4f;
    public final float d = 0.35f;
    public final float e = 0.3f;
    public final float f = 3.0f;
    public final float g = 0.6f;
    public final float h = 0.8f;
    public final float i = 0.8f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5911mn0)) {
            return false;
        }
        C5911mn0 c5911mn0 = (C5911mn0) obj;
        return Float.compare(this.a, c5911mn0.a) == 0 && Float.compare(this.b, c5911mn0.b) == 0 && Float.compare(this.c, c5911mn0.c) == 0 && Float.compare(this.d, c5911mn0.d) == 0 && Float.compare(this.e, c5911mn0.e) == 0 && Float.compare(this.f, c5911mn0.f) == 0 && Float.compare(this.g, c5911mn0.g) == 0 && Float.compare(this.h, c5911mn0.h) == 0 && Float.compare(this.i, c5911mn0.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + AbstractC3830eU.g(this.h, AbstractC3830eU.g(this.g, AbstractC3830eU.g(this.f, AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "Weights(bias=" + this.a + ", rms=" + this.b + ", rate=" + this.c + ", f0Range=" + this.d + ", tilt=" + this.e + ", name=" + this.f + ", question=" + this.g + ", owner=" + this.h + ", length=" + this.i + ")";
    }
}
