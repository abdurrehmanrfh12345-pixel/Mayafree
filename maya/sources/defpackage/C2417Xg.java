package defpackage;

/* renamed from: Xg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2417Xg {
    public final int a;
    public final EnumC7246s80 b;

    public C2417Xg(int i, EnumC7246s80 enumC7246s80) {
        this.a = i;
        this.b = enumC7246s80;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2417Xg)) {
            return false;
        }
        C2417Xg c2417Xg = (C2417Xg) obj;
        return this.a == c2417Xg.a && this.b == c2417Xg.b;
    }

    public final int hashCode() {
        int C = AbstractC8195vw.C(this.a) * 31;
        EnumC7246s80 enumC7246s80 = this.b;
        return C + (enumC7246s80 == null ? 0 : enumC7246s80.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rule(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NEVER" : "AREA" : "LOCKED");
        sb.append(", area=");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}
