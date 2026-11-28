package defpackage;

/* renamed from: lt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5687lt2 {
    public final long a;
    public final long b;
    public final int c;
    public final boolean d;

    public C5687lt2(long j, long j2, int i, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5687lt2)) {
            return false;
        }
        C5687lt2 c5687lt2 = (C5687lt2) obj;
        return this.a == c5687lt2.a && this.b == c5687lt2.b && this.c == c5687lt2.c && this.d == c5687lt2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + IB0.d(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VadSegment(startMs=");
        sb.append(this.a);
        sb.append(", endMs=");
        sb.append(this.b);
        sb.append(", voicedMs=");
        sb.append(this.c);
        sb.append(", truncated=");
        return YK1.c(sb, this.d, ")");
    }
}
