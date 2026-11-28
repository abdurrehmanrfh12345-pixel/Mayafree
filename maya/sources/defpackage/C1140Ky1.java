package defpackage;

/* renamed from: Ky1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1140Ky1 extends MS2 {
    public final String b;
    public final String c;

    public C1140Ky1(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140Ky1)) {
            return false;
        }
        C1140Ky1 c1140Ky1 = (C1140Ky1) obj;
        return TX2.b(this.b, c1140Ky1.b) && TX2.b(this.c, c1140Ky1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueueMatched(game=");
        sb.append(this.b);
        sb.append(", room=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
