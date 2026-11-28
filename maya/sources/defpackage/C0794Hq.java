package defpackage;

/* renamed from: Hq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0794Hq {
    public final float a;
    public final AbstractC1321Ms b;

    public C0794Hq(float f, L62 l62) {
        this.a = f;
        this.b = l62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0794Hq)) {
            return false;
        }
        C0794Hq c0794Hq = (C0794Hq) obj;
        return LZ.a(this.a, c0794Hq.a) && TX2.b(this.b, c0794Hq.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) LZ.b(this.a)) + ", brush=" + this.b + ')';
    }
}
