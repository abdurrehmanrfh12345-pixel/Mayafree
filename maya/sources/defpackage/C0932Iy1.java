package defpackage;

/* renamed from: Iy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0932Iy1 extends MS2 {
    public final String b;
    public final String c;
    public final String d;

    public C0932Iy1(String str, String str2, String str3) {
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0932Iy1)) {
            return false;
        }
        C0932Iy1 c0932Iy1 = (C0932Iy1) obj;
        return TX2.b(this.b, c0932Iy1.b) && TX2.b(this.c, c0932Iy1.c) && TX2.b(this.d, c0932Iy1.d);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(this.b.hashCode() * 31, this.c, 31);
        String str = this.d;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InviteStatusChanged(invite=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", room=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
