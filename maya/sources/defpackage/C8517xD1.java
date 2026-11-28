package defpackage;

/* renamed from: xD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8517xD1 {
    public final EnumC8267wD1 a;
    public final long b;
    public final long c;

    public C8517xD1(EnumC8267wD1 enumC8267wD1, long j, long j2) {
        this.a = enumC8267wD1;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8517xD1)) {
            return false;
        }
        C8517xD1 c8517xD1 = (C8517xD1) obj;
        return this.a == c8517xD1.a && this.b == c8517xD1.b && this.c == c8517xD1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(phase=");
        sb.append(this.a);
        sb.append(", askedAt=");
        sb.append(this.b);
        sb.append(", changedAt=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
