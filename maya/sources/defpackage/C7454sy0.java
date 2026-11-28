package defpackage;

/* renamed from: sy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7454sy0 {
    public final long a;

    public static long a(int i, int i2) {
        return (i2 & 4294967295L) | (i << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7454sy0) {
            return this.a == ((C7454sy0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j = this.a;
        sb.append((int) (j >> 32));
        sb.append(", ");
        return AbstractC5894mj.l(sb, (int) (j & 4294967295L), ')');
    }
}
