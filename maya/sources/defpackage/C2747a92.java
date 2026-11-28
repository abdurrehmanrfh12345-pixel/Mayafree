package defpackage;

/* renamed from: a92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2747a92 {
    public final double a;
    public final long b;

    public C2747a92(double d, long j) {
        this.a = d;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2747a92)) {
            return false;
        }
        C2747a92 c2747a92 = (C2747a92) obj;
        return Double.compare(this.a, c2747a92.a) == 0 && this.b == c2747a92.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pace(workPerSpeech=");
        sb.append(this.a);
        sb.append(", loadMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
