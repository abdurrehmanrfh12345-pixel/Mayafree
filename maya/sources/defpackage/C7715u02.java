package defpackage;

/* renamed from: u02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7715u02 {
    public final String a;
    public final String b;

    public C7715u02(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7715u02)) {
            return false;
        }
        C7715u02 c7715u02 = (C7715u02) obj;
        return TX2.b(this.a, c7715u02.a) && TX2.b(this.b, c7715u02.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offer(name=");
        sb.append(this.a);
        sb.append(", updated=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
