package defpackage;

/* loaded from: classes.dex */
public final class DZ extends JZ {
    public final float a;
    public final long b;
    public final long c;

    public DZ(float f, long j, long j2) {
        this.a = f;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DZ)) {
            return false;
        }
        DZ dz = (DZ) obj;
        return Float.compare(this.a, dz.a) == 0 && this.b == dz.b && this.c == dz.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(progress=");
        sb.append(this.a);
        sb.append(", bytes=");
        sb.append(this.b);
        sb.append(", total=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
