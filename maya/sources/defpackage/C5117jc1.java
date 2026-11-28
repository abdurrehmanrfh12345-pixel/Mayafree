package defpackage;

/* renamed from: jc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5117jc1 {
    public final long a = 8000;
    public final long b = 6000;
    public final long c = 75000;
    public final long d = 15000;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5117jc1)) {
            return false;
        }
        C5117jc1 c5117jc1 = (C5117jc1) obj;
        return this.a == c5117jc1.a && this.b == c5117jc1.b && this.c == c5117jc1.c && this.d == c5117jc1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timing(firstAudioMs=");
        sb.append(this.a);
        sb.append(", gapMs=");
        sb.append(this.b);
        sb.append(", turnMs=");
        sb.append(this.c);
        sb.append(", connectMs=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
