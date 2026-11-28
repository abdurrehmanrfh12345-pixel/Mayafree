package defpackage;

/* renamed from: Zt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2680Zt2 implements InterfaceC3186bu2 {
    public final int a;
    public final String b;

    public C2680Zt2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2680Zt2)) {
            return false;
        }
        C2680Zt2 c2680Zt2 = (C2680Zt2) obj;
        return this.a == c2680Zt2.a && TX2.b(this.b, c2680Zt2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC2628Zg2.v(this.a));
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
