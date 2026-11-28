package defpackage;

/* renamed from: Pz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1664Pz2 {
    public final EnumC1560Oz2 a;
    public final EnumC1560Oz2 b;
    public final int c;
    public final Boolean d;

    public C1664Pz2(EnumC1560Oz2 enumC1560Oz2, EnumC1560Oz2 enumC1560Oz22, int i, Boolean bool) {
        this.a = enumC1560Oz2;
        this.b = enumC1560Oz22;
        this.c = i;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1664Pz2)) {
            return false;
        }
        C1664Pz2 c1664Pz2 = (C1664Pz2) obj;
        return this.a == c1664Pz2.a && this.b == c1664Pz2.b && this.c == c1664Pz2.c && TX2.b(this.d, c1664Pz2.d);
    }

    public final int hashCode() {
        int d = IB0.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        Boolean bool = this.d;
        return d + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "Seen(home=" + this.a + ", lock=" + this.b + ", engines=" + this.c + ", lockHasOwn=" + this.d + ")";
    }
}
