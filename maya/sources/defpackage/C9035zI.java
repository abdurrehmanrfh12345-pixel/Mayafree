package defpackage;

/* renamed from: zI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9035zI implements AI {
    public final String a;
    public final String b;
    public final int c;

    public C9035zI(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9035zI)) {
            return false;
        }
        C9035zI c9035zI = (C9035zI) obj;
        return TX2.b(this.a, c9035zI.a) && TX2.b(this.b, c9035zI.b) && this.c == c9035zI.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Write(path=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", parts=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
