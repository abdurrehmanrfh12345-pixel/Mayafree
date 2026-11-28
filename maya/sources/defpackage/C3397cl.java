package defpackage;

/* renamed from: cl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3397cl {
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C3397cl(int i, int i2, String str, int i3, int i4, int i5) {
        this.a = i;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3397cl)) {
            return false;
        }
        C3397cl c3397cl = (C3397cl) obj;
        return this.a == c3397cl.a && this.b.equals(c3397cl.b) && this.c == c3397cl.c && this.d == c3397cl.d && this.e == c3397cl.e && this.f == c3397cl.f;
    }

    public final int hashCode() {
        return ((((((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ this.f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioProfileProxy{codec=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", bitrate=");
        sb.append(this.c);
        sb.append(", sampleRate=");
        sb.append(this.d);
        sb.append(", channels=");
        sb.append(this.e);
        sb.append(", profile=");
        return AbstractC5894mj.m(sb, this.f, "}");
    }
}
