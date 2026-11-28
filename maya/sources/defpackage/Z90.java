package defpackage;

/* loaded from: classes.dex */
public final class Z90 {
    public final String a;
    public final long b;

    public Z90(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z90)) {
            return false;
        }
        Z90 z90 = (Z90) obj;
        return TX2.b(this.a, z90.a) && this.b == z90.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(title=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
