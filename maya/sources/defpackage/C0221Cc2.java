package defpackage;

/* renamed from: Cc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0221Cc2 extends HE1 {
    public final String b;
    public final String c;

    public C0221Cc2(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0221Cc2)) {
            return false;
        }
        C0221Cc2 c0221Cc2 = (C0221Cc2) obj;
        return TX2.b(this.b, c0221Cc2.b) && TX2.b(this.c, c0221Cc2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Silent(why=");
        sb.append(this.b);
        sb.append(", note=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
