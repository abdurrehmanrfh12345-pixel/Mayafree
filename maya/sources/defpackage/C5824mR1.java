package defpackage;

/* renamed from: mR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5824mR1 {
    public final int a;
    public final String b;

    public /* synthetic */ C5824mR1(int i) {
        this(i, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5824mR1)) {
            return false;
        }
        C5824mR1 c5824mR1 = (C5824mR1) obj;
        return this.a == c5824mR1.a && TX2.b(this.b, c5824mR1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeatRef(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "FRIEND" : "HER" : "HIM");
        sb.append(", name=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }

    public C5824mR1(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
