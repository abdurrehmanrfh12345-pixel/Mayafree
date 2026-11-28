package defpackage;

/* renamed from: bn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3157bn1 {
    public final int a;
    public final int b;

    public C3157bn1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3157bn1)) {
            return false;
        }
        C3157bn1 c3157bn1 = (C3157bn1) obj;
        return this.a == c3157bn1.a && this.b == c3157bn1.b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Choice(move=");
        sb.append(this.a);
        sb.append(", why=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "BEST" : "CHOSEN" : "RANDOM" : "MATE_IN_ONE" : "ONLY_MOVE");
        sb.append(")");
        return sb.toString();
    }
}
