package defpackage;

/* loaded from: classes.dex */
public final class NO0 {
    public final int a;
    public final String b;

    public /* synthetic */ NO0(int i) {
        this(i, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NO0)) {
            return false;
        }
        NO0 no0 = (NO0) obj;
        return this.a == no0.a && TX2.b(this.b, no0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Who(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "FRIEND" : "HER" : "BOSS");
        sb.append(", name=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }

    public NO0(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
