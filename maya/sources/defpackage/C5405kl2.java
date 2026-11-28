package defpackage;

/* renamed from: kl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5405kl2 {
    public final long a;
    public final long b;

    public C5405kl2(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5405kl2)) {
            return false;
        }
        C5405kl2 c5405kl2 = (C5405kl2) obj;
        return ZK.c(this.a, c5405kl2.a) && ZK.c(this.b, c5405kl2.b);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        AbstractC1815Rl1.j(this.a, ", selectionBackgroundColor=", sb);
        sb.append((Object) ZK.i(this.b));
        sb.append(')');
        return sb.toString();
    }
}
