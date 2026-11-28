package defpackage;

/* renamed from: hb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4614hb2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ C4614hb2(String str, String str2, String str3) {
        this(str, str2, str3, "openai");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4614hb2)) {
            return false;
        }
        C4614hb2 c4614hb2 = (C4614hb2) obj;
        return TX2.b(this.a, c4614hb2.a) && TX2.b(this.b, c4614hb2.b) && TX2.b(this.c, c4614hb2.c) && TX2.b(this.d, c4614hb2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Preset(label=");
        sb.append(this.a);
        sb.append(", baseUrl=");
        sb.append(this.b);
        sb.append(", model=");
        sb.append(this.c);
        sb.append(", kind=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }

    public C4614hb2(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}
