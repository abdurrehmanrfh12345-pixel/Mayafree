package defpackage;

/* renamed from: qr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6926qr extends AbstractC7675tr {
    public final H7 a;
    public final String b;

    public C6926qr(H7 h7, String str) {
        this.a = h7;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6926qr)) {
            return false;
        }
        C6926qr c6926qr = (C6926qr) obj;
        return TX2.b(this.a, c6926qr.a) && TX2.b(this.b, c6926qr.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GiveUp(failed=" + this.a + ", line=" + this.b + ")";
    }
}
