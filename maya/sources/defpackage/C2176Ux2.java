package defpackage;

/* renamed from: Ux2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2176Ux2 {
    public final String a;
    public final int b;

    public C2176Ux2(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2176Ux2)) {
            return false;
        }
        C2176Ux2 c2176Ux2 = (C2176Ux2) obj;
        return TX2.b(this.a, c2176Ux2.a) && this.b == c2176Ux2.b;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(key=");
        sb.append(this.a);
        sb.append(", match=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "OTHER" : "SAME_NAME" : "SAME");
        sb.append(")");
        return sb.toString();
    }
}
