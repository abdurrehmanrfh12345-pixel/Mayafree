package defpackage;

/* renamed from: xi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8642xi2 {
    public final int a;
    public final String b;
    public final boolean c;

    public C8642xi2(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8642xi2)) {
            return false;
        }
        C8642xi2 c8642xi2 = (C8642xi2) obj;
        return this.a == c8642xi2.a && TX2.b(this.b, c8642xi2.b) && this.c == c8642xi2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Port(number=");
        sb.append(this.a);
        sb.append(", host=");
        sb.append(this.b);
        sb.append(", assumed=");
        return YK1.c(sb, this.c, ")");
    }
}
