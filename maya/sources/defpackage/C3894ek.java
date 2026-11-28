package defpackage;

/* renamed from: ek, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3894ek {
    public final int a;
    public final String b;

    public C3894ek(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3894ek)) {
            return false;
        }
        C3894ek c3894ek = (C3894ek) obj;
        return this.a == c3894ek.a && TX2.b(this.b, c3894ek.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(from=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "ASSISTANT" : "OWNER" : "THEM");
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
