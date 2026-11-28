package defpackage;

/* renamed from: Fk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0564Fk1 implements InterfaceC0772Hk1 {
    public final int a;
    public final String b;

    public C0564Fk1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0564Fk1)) {
            return false;
        }
        C0564Fk1 c0564Fk1 = (C0564Fk1) obj;
        return this.a == c0564Fk1.a && TX2.b(this.b, c0564Fk1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("No(why=");
        sb.append(AT0.p(this.a));
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
