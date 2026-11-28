package defpackage;

/* renamed from: El0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0463El0 {
    public final float a;
    public final float b;

    public C0463El0(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0463El0)) {
            return false;
        }
        C0463El0 c0463El0 = (C0463El0) obj;
        return Float.compare(this.a, c0463El0.a) == 0 && Float.compare(this.b, c0463El0.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Slam(scale=" + this.a + ", alpha=" + this.b + ")";
    }
}
