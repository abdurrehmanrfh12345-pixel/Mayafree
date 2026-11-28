package defpackage;

/* renamed from: Id, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0846Id extends AbstractC1054Kd {
    public final int a;
    public final String b;

    public C0846Id(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0846Id)) {
            return false;
        }
        C0846Id c0846Id = (C0846Id) obj;
        return this.a == c0846Id.a && TX2.b(this.b, c0846Id.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unreachable(cause=");
        sb.append(AbstractC4244g8.t(this.a));
        sb.append(", kind=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
