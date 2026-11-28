package defpackage;

/* renamed from: Gq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0692Gq1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C0692Gq1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean c() {
        return this.a >= 0.0f && this.b >= 0.0f && this.c <= 1.0f && this.d <= 1.0f && b() >= 0.2f && a() >= 0.2f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0692Gq1)) {
            return false;
        }
        C0692Gq1 c0692Gq1 = (C0692Gq1) obj;
        return Float.compare(this.a, c0692Gq1.a) == 0 && Float.compare(this.b, c0692Gq1.b) == 0 && Float.compare(this.c, c0692Gq1.c) == 0 && Float.compare(this.d, c0692Gq1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Grid(left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + ")";
    }
}
