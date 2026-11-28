package defpackage;

/* renamed from: Hz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0832Hz1 {
    public final EnumC1040Jz1 a;
    public final C0936Iz1 b;

    public C0832Hz1(EnumC1040Jz1 enumC1040Jz1, C0936Iz1 c0936Iz1) {
        this.a = enumC1040Jz1;
        this.b = c0936Iz1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0832Hz1)) {
            return false;
        }
        C0832Hz1 c0832Hz1 = (C0832Hz1) obj;
        return this.a == c0832Hz1.a && TX2.b(this.b, c0832Hz1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Action(kind=" + this.a + ", button=" + this.b + ")";
    }
}
