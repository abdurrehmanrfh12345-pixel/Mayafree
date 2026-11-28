package defpackage;

/* renamed from: mS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5826mS {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public C5826mS(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C5826mS)) {
            return false;
        }
        C5826mS c5826mS = (C5826mS) obj;
        return ZK.c(this.a, c5826mS.a) && ZK.c(this.b, c5826mS.b) && ZK.c(this.c, c5826mS.c) && ZK.c(this.d, c5826mS.d) && ZK.c(this.e, c5826mS.e);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.e) + YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        AbstractC1815Rl1.j(this.a, ", textColor=", sb);
        AbstractC1815Rl1.j(this.b, ", iconColor=", sb);
        AbstractC1815Rl1.j(this.c, ", disabledTextColor=", sb);
        AbstractC1815Rl1.j(this.d, ", disabledIconColor=", sb);
        sb.append((Object) ZK.i(this.e));
        sb.append(')');
        return sb.toString();
    }
}
