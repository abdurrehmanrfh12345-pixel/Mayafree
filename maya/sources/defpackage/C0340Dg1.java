package defpackage;

/* renamed from: Dg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0340Dg1 {
    public final int a;
    public final String b;

    public C0340Dg1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0340Dg1)) {
            return false;
        }
        C0340Dg1 c0340Dg1 = (C0340Dg1) obj;
        return this.a == c0340Dg1.a && TX2.b(this.b, c0340Dg1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reading(verdict=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NOISE" : "SPEECH" : "UNKNOWN");
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
