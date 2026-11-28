package defpackage;

/* renamed from: hY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4601hY1 {
    public static final C4601hY1 d = new C4601hY1();
    public final long a;
    public final long b;
    public final float c;

    public C4601hY1(float f, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4601hY1)) {
            return false;
        }
        C4601hY1 c4601hY1 = (C4601hY1) obj;
        return ZK.c(this.a, c4601hY1.a) && C7891ui1.c(this.b, c4601hY1.b) && this.c == c4601hY1.c;
    }

    public final int hashCode() {
        int i = ZK.i;
        return Float.hashCode(this.c) + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        AbstractC1815Rl1.j(this.a, ", offset=", sb);
        sb.append((Object) C7891ui1.k(this.b));
        sb.append(", blurRadius=");
        return AbstractC4244g8.m(sb, this.c, ')');
    }

    public /* synthetic */ C4601hY1() {
        this(0.0f, AbstractC5216k03.d(4278190080L), 0L);
    }
}
