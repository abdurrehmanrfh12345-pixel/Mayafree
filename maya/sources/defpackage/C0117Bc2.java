package defpackage;

/* renamed from: Bc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0117Bc2 extends HE1 {
    public final String b;
    public final int c;
    public final boolean d;
    public final String e;
    public final EnumC7647tk f;
    public final EnumC8868yc2 g;
    public final String h;

    public C0117Bc2(String str, int i, boolean z, String str2, EnumC7647tk enumC7647tk, EnumC8868yc2 enumC8868yc2, String str3) {
        this.b = str;
        this.c = i;
        this.d = z;
        this.e = str2;
        this.f = enumC7647tk;
        this.g = enumC8868yc2;
        this.h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0117Bc2)) {
            return false;
        }
        C0117Bc2 c0117Bc2 = (C0117Bc2) obj;
        return TX2.b(this.b, c0117Bc2.b) && this.c == c0117Bc2.c && this.d == c0117Bc2.d && TX2.b(this.e, c0117Bc2.e) && this.f == c0117Bc2.f && this.g == c0117Bc2.g && TX2.b(this.h, c0117Bc2.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC3637di0.i(this.c, this.b.hashCode() * 31, 31), 31, this.d), this.e, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Send(text=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(AbstractC8232w42.p(this.c));
        sb.append(", owner=");
        sb.append(this.d);
        sb.append(", note=");
        sb.append(this.e);
        sb.append(", by=");
        sb.append(this.f);
        sb.append(", image=");
        sb.append(this.g);
        sb.append(", sign=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}
