package defpackage;

/* renamed from: bl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3149bl1 {
    public final InterfaceC2898al1 a;
    public final EnumC5169jp1 b;

    public C3149bl1(InterfaceC2898al1 interfaceC2898al1, EnumC5169jp1 enumC5169jp1) {
        this.a = interfaceC2898al1;
        this.b = enumC5169jp1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3149bl1)) {
            return false;
        }
        C3149bl1 c3149bl1 = (C3149bl1) obj;
        return TX2.b(this.a, c3149bl1.a) && this.b == c3149bl1.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Earlier(disk=" + this.a + ", key=" + this.b + ")";
    }
}
