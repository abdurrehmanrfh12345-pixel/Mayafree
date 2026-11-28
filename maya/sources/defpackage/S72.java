package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class S72 {
    public final long a;
    public final float[] b;
    public int c = 1;

    public S72(long j, float[] fArr) {
        this.a = j;
        this.b = fArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S72)) {
            return false;
        }
        S72 s72 = (S72) obj;
        return this.a == s72.a && TX2.b(this.b, s72.b) && this.c == s72.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((Arrays.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Cluster(id=" + this.a + ", centroid=" + Arrays.toString(this.b) + ", count=" + this.c + ")";
    }
}
