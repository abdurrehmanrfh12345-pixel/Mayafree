package defpackage;

/* renamed from: mf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5879mf0 {
    public final String a;
    public final String b;
    public final boolean c;

    public C5879mf0(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5879mf0)) {
            return false;
        }
        C5879mf0 c5879mf0 = (C5879mf0) obj;
        return TX2.b(this.a, c5879mf0.a) && TX2.b(this.b, c5879mf0.b) && this.c == c5879mf0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FriendRequest(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", outgoing=");
        return YK1.c(sb, this.c, ")");
    }
}
