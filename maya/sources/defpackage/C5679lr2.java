package defpackage;

/* renamed from: lr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5679lr2 extends AbstractC5929mr2 {
    public final int a;
    public final String b;

    public C5679lr2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5679lr2)) {
            return false;
        }
        C5679lr2 c5679lr2 = (C5679lr2) obj;
        return this.a == c5679lr2.a && TX2.b(this.b, c5679lr2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unreachable(cause=");
        sb.append(AbstractC2628Zg2.u(this.a));
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
