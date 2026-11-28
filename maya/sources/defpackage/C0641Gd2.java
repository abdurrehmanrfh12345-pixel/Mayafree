package defpackage;

/* renamed from: Gd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0641Gd2 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public C0641Gd2(float f, float f2, float f3, float f4, long j) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0641Gd2)) {
            return false;
        }
        C0641Gd2 c0641Gd2 = (C0641Gd2) obj;
        return Float.compare(this.a, c0641Gd2.a) == 0 && Float.compare(this.b, c0641Gd2.b) == 0 && Float.compare(this.c, c0641Gd2.c) == 0 && Float.compare(this.d, c0641Gd2.d) == 0 && this.e == c0641Gd2.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stroke(startX=");
        sb.append(this.a);
        sb.append(", startY=");
        sb.append(this.b);
        sb.append(", endX=");
        sb.append(this.c);
        sb.append(", endY=");
        sb.append(this.d);
        sb.append(", durationMs=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}
