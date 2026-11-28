package defpackage;

/* renamed from: aO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2806aO1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public C2806aO1(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2806aO1)) {
            return false;
        }
        C2806aO1 c2806aO1 = (C2806aO1) obj;
        return TX2.b(this.a, c2806aO1.a) && TX2.b(this.b, c2806aO1.b) && TX2.b(this.c, c2806aO1.c) && TX2.b(this.d, c2806aO1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Scene(time=");
        sb.append(this.a);
        sb.append(", visual=");
        sb.append(this.b);
        sb.append(", onScreen=");
        sb.append(this.c);
        sb.append(", voiceover=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
