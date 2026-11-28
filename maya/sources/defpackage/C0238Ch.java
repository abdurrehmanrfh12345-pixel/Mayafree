package defpackage;

/* renamed from: Ch, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0238Ch extends AbstractC0550Fh {
    public final C9127zf a;
    public final EnumC0342Dh b;

    public C0238Ch(C9127zf c9127zf, EnumC0342Dh enumC0342Dh) {
        this.a = c9127zf;
        this.b = enumC0342Dh;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0238Ch)) {
            return false;
        }
        C0238Ch c0238Ch = (C0238Ch) obj;
        return TX2.b(this.a, c0238Ch.a) && this.b == c0238Ch.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Hit(entry=" + this.a + ", how=" + this.b + ")";
    }
}
