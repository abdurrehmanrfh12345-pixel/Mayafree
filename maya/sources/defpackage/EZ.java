package defpackage;

/* loaded from: classes.dex */
public final class EZ extends JZ {
    public final int a;
    public final String b;

    public EZ(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EZ)) {
            return false;
        }
        EZ ez = (EZ) obj;
        return this.a == ez.a && TX2.b(this.b, ez.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC3830eU.r(this.a));
        sb.append(", message=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
