package defpackage;

/* renamed from: gd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4369gd0 {
    public final long a;
    public final String b;
    public final String c;
    public final int d;

    public C4369gd0(int i, long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4369gd0)) {
            return false;
        }
        C4369gd0 c4369gd0 = (C4369gd0) obj;
        return this.a == c4369gd0.a && TX2.b(this.b, c4369gd0.b) && TX2.b(this.c, c4369gd0.c) && this.d == c4369gd0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Folder(bucketId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", relPath=");
        sb.append(this.c);
        sb.append(", count=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
