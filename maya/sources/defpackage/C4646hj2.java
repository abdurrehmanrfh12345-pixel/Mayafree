package defpackage;

/* renamed from: hj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4646hj2 {
    public final int a;
    public final String b;

    public C4646hj2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4646hj2)) {
            return false;
        }
        C4646hj2 c4646hj2 = (C4646hj2) obj;
        return this.a == c4646hj2.a && TX2.b(this.b, c4646hj2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Check(verdict=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? "null" : "CONFIRM" : "SAFE");
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
