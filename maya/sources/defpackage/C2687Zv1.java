package defpackage;

/* renamed from: Zv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2687Zv1 extends AbstractC6829qS2 {
    public final int a;
    public final String b;

    public C2687Zv1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.AbstractC6829qS2
    public final String d() {
        return "unreachable";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2687Zv1)) {
            return false;
        }
        C2687Zv1 c2687Zv1 = (C2687Zv1) obj;
        return this.a == c2687Zv1.a && TX2.b(this.b, c2687Zv1.b);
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
