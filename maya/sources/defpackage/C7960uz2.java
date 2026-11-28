package defpackage;

/* renamed from: uz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7960uz2 {
    public final float a;
    public final float b;
    public final float c;

    public C7960uz2(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7960uz2)) {
            return false;
        }
        C7960uz2 c7960uz2 = (C7960uz2) obj;
        return Float.compare(this.a, c7960uz2.a) == 0 && Float.compare(this.b, c7960uz2.b) == 0 && Float.compare(this.c, c7960uz2.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "WakeScores(heyMaya=" + this.a + ", wakeUpMaya=" + this.b + ", helloMaya=" + this.c + ")";
    }
}
