package defpackage;

/* renamed from: Sy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1971Sy1 extends MS2 {
    public final String b;
    public final OL1 c;
    public final String d;

    public C1971Sy1(String str, OL1 ol1, String str2) {
        this.b = str;
        this.c = ol1;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1971Sy1)) {
            return false;
        }
        C1971Sy1 c1971Sy1 = (C1971Sy1) obj;
        return TX2.b(this.b, c1971Sy1.b) && TX2.b(this.c, c1971Sy1.c) && TX2.b(this.d, c1971Sy1.d);
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        String str = this.d;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomMoved(room=");
        sb.append(this.b);
        sb.append(", move=");
        sb.append(this.c);
        sb.append(", turn=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
