package defpackage;

/* renamed from: Yk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2539Yk1 implements InterfaceC2898al1 {
    public final int a;
    public final long b;
    public final String c;

    public C2539Yk1(long j, int i, String str) {
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2539Yk1)) {
            return false;
        }
        C2539Yk1 c2539Yk1 = (C2539Yk1) obj;
        return this.a == c2539Yk1.a && this.b == c2539Yk1.b && TX2.b(this.c, c2539Yk1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + YK1.b(this.b, AbstractC8195vw.C(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Broken(kind=");
        sb.append(AT0.q(this.a));
        sb.append(", haveBytes=");
        sb.append(this.b);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
