package defpackage;

/* loaded from: classes.dex */
public final class V7 extends AbstractC5078jS2 {
    public final int a;
    public final String b;

    public V7(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V7)) {
            return false;
        }
        V7 v7 = (V7) obj;
        return this.a == v7.a && TX2.b(this.b, v7.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unusable(fault=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "INCOMPLETE" : "TOO_OLD" : "MISSING");
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
