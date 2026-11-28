package defpackage;

/* loaded from: classes.dex */
public final class Y2 {
    public final int a;
    public final int b;
    public final int c;

    public Y2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y2)) {
            return false;
        }
        Y2 y2 = (Y2) obj;
        return this.a == y2.a && this.b == y2.b && this.c == y2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Layout(ctxTurns=");
        sb.append(this.a);
        sb.append(", ctxPieces=");
        sb.append(this.b);
        sb.append(", curPieces=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
