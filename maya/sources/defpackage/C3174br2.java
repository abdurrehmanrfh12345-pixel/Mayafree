package defpackage;

/* renamed from: br2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3174br2 extends AbstractC3925er2 {
    public final int a;
    public final String b;

    public C3174br2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3174br2)) {
            return false;
        }
        C3174br2 c3174br2 = (C3174br2) obj;
        return this.a == c3174br2.a && TX2.b(this.b, c3174br2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(reason=");
        sb.append(AbstractC2628Zg2.t(this.a));
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
