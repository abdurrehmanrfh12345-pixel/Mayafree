package defpackage;

/* loaded from: classes.dex */
public final class LZ1 implements OZ1 {
    public final String a;
    public final String b;
    public final C7605tZ1 c;
    public final String d;

    public /* synthetic */ LZ1(String str, String str2, C7605tZ1 c7605tZ1) {
        this(str, str2, c7605tZ1, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LZ1)) {
            return false;
        }
        LZ1 lz1 = (LZ1) obj;
        return TX2.b(this.a, lz1.a) && TX2.b(this.b, lz1.b) && TX2.b(this.c, lz1.c) && TX2.b(this.d, lz1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(project=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", notice=");
        sb.append(this.c);
        sb.append(", url=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }

    public LZ1(String str, String str2, C7605tZ1 c7605tZ1, String str3) {
        this.a = str;
        this.b = str2;
        this.c = c7605tZ1;
        this.d = str3;
    }
}
