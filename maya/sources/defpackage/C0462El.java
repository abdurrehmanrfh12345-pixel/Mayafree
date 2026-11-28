package defpackage;

/* renamed from: El, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0462El {
    public final long a;
    public final long b;
    public final C1497Ok c;

    public C0462El(long j, long j2, C1497Ok c1497Ok) {
        this.a = j;
        this.b = j2;
        this.c = c1497Ok;
    }

    public static C0462El a(long j, long j2, C1497Ok c1497Ok) {
        AbstractC9082zT2.d("duration must be positive value.", j >= 0);
        AbstractC9082zT2.d("bytes must be positive value.", j2 >= 0);
        return new C0462El(j, j2, c1497Ok);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0462El)) {
            return false;
        }
        C0462El c0462El = (C0462El) obj;
        return this.a == c0462El.a && this.b == c0462El.b && this.c.equals(c0462El.c);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.a + ", numBytesRecorded=" + this.b + ", audioStats=" + this.c + "}";
    }
}
