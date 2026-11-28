package defpackage;

/* renamed from: Ry1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1867Ry1 extends MS2 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public C1867Ry1(String str, String str2, String str3, String str4) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1867Ry1)) {
            return false;
        }
        C1867Ry1 c1867Ry1 = (C1867Ry1) obj;
        return TX2.b(this.b, c1867Ry1.b) && TX2.b(this.c, c1867Ry1.c) && TX2.b(this.d, c1867Ry1.d) && TX2.b(this.e, c1867Ry1.e);
    }

    public final int hashCode() {
        String str = this.b;
        int i = AbstractC2628Zg2.i((str == null ? 0 : str.hashCode()) * 31, this.c, 31);
        String str2 = this.d;
        int hashCode = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return hashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomLeft(room=");
        sb.append(this.b);
        sb.append(", seat=");
        sb.append(this.c);
        sb.append(", turn=");
        sb.append(this.d);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
