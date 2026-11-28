package defpackage;

/* renamed from: Hq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0796Hq1 {
    public final float a;
    public final float b;

    public C0796Hq1(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0796Hq1)) {
            return false;
        }
        C0796Hq1 c0796Hq1 = (C0796Hq1) obj;
        return Float.compare(this.a, c0796Hq1.a) == 0 && Float.compare(this.b, c0796Hq1.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Point(x=" + this.a + ", y=" + this.b + ")";
    }
}
