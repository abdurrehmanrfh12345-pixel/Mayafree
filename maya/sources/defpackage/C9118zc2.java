package defpackage;

/* renamed from: zc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9118zc2 extends HE1 {
    public final EnumC5369kc2 b;
    public final String c;
    public final String d;
    public final EnumC7647tk e;

    public C9118zc2(EnumC5369kc2 enumC5369kc2, String str, String str2, EnumC7647tk enumC7647tk) {
        this.b = enumC5369kc2;
        this.c = str;
        this.d = str2;
        this.e = enumC7647tk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9118zc2)) {
            return false;
        }
        C9118zc2 c9118zc2 = (C9118zc2) obj;
        return this.b == c9118zc2.b && TX2.b(this.c, c9118zc2.c) && TX2.b(this.d, c9118zc2.d) && this.e == c9118zc2.e;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.b.hashCode() * 31, this.c, 31), this.d, 31);
        EnumC7647tk enumC7647tk = this.e;
        return i + (enumC7647tk == null ? 0 : enumC7647tk.hashCode());
    }

    public final String toString() {
        return "Hold(why=" + this.b + ", line=" + this.c + ", sign=" + this.d + ", asked=" + this.e + ")";
    }
}
