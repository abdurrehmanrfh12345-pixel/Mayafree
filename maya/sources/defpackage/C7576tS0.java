package defpackage;

/* renamed from: tS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7576tS0 extends AbstractC8966z03 {
    public final String b;
    public final String c;

    public C7576tS0(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7576tS0)) {
            return false;
        }
        C7576tS0 c7576tS0 = (C7576tS0) obj;
        return TX2.b(this.b, c7576tS0.b) && TX2.b(this.c, c7576tS0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Matched(game=");
        sb.append(this.b);
        sb.append(", room=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
