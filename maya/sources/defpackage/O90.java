package defpackage;

/* loaded from: classes.dex */
public final class O90 {
    public final int a;
    public final String b;
    public final String c;

    public O90(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O90)) {
            return false;
        }
        O90 o90 = (O90) obj;
        return this.a == o90.a && TX2.b(this.b, o90.b) && TX2.b(this.c, o90.c);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return this.c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refusal(fails=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", lastMessage=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
