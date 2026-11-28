package defpackage;

/* renamed from: Qy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1763Qy1 extends MS2 {
    public final String b;
    public final String c;

    public C1763Qy1(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1763Qy1)) {
            return false;
        }
        C1763Qy1 c1763Qy1 = (C1763Qy1) obj;
        return TX2.b(this.b, c1763Qy1.b) && TX2.b(this.c, c1763Qy1.c);
    }

    public final int hashCode() {
        String str = this.b;
        return this.c.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomChatRequest(room=");
        sb.append(this.b);
        sb.append(", from=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
