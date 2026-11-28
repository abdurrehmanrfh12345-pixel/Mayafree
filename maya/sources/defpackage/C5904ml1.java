package defpackage;

/* renamed from: ml1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5904ml1 implements InterfaceC7403sl1 {
    public final int a;
    public final long b;
    public final long c;
    public final String d;

    public C5904ml1(int i, long j, long j2, String str) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5904ml1)) {
            return false;
        }
        C5904ml1 c5904ml1 = (C5904ml1) obj;
        return this.a == c5904ml1.a && this.b == c5904ml1.b && this.c == c5904ml1.c && TX2.b(this.d, c5904ml1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + YK1.b(this.c, YK1.b(this.b, AbstractC8195vw.C(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Broken(kind=");
        sb.append(AT0.q(this.a));
        sb.append(", haveBytes=");
        sb.append(this.b);
        sb.append(", totalBytes=");
        sb.append(this.c);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
