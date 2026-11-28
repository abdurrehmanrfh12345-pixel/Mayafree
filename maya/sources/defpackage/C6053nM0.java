package defpackage;

/* renamed from: nM0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6053nM0 extends AbstractC5553lM0 {
    static {
        new AbstractC5553lM0(1L, 0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r4.N > r4.O) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj instanceof C6053nM0) {
            long j = this.N;
            long j2 = this.O;
            if (j > j2) {
                C6053nM0 c6053nM0 = (C6053nM0) obj;
            }
            C6053nM0 c6053nM02 = (C6053nM0) obj;
            if (j == c6053nM02.N && j2 == c6053nM02.O) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.N;
        long j2 = this.O;
        if (j > j2) {
            return -1;
        }
        return (int) ((31 * (j ^ (j >>> 32))) + ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        return this.N + ".." + this.O;
    }
}
