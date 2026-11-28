package defpackage;

/* renamed from: Pk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1601Pk {
    public final int a;
    public final long b;

    public C1601Pk(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1601Pk)) {
            return false;
        }
        C1601Pk c1601Pk = (C1601Pk) obj;
        return this.a == c1601Pk.a && this.b == c1601Pk.b;
    }

    public final int hashCode() {
        int i = (this.a ^ 1000003) * 1000003;
        long j = this.b;
        return i ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PacketInfo{sizeInBytes=");
        sb.append(this.a);
        sb.append(", timestampNs=");
        return AbstractC5894mj.h(this.b, "}", sb);
    }
}
