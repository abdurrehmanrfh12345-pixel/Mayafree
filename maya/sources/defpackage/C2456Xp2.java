package defpackage;

/* renamed from: Xp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2456Xp2 {
    public final AbstractC0223Cd0 a;
    public final C3370ce0 b;
    public final int c;
    public final int d;
    public final Object e;

    public C2456Xp2(AbstractC0223Cd0 abstractC0223Cd0, C3370ce0 c3370ce0, int i, int i2, Object obj) {
        this.a = abstractC0223Cd0;
        this.b = c3370ce0;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2456Xp2)) {
            return false;
        }
        C2456Xp2 c2456Xp2 = (C2456Xp2) obj;
        return TX2.b(this.a, c2456Xp2.a) && TX2.b(this.b, c2456Xp2.b) && C2510Yd0.a(this.c, c2456Xp2.c) && C2614Zd0.a(this.d, c2456Xp2.d) && TX2.b(this.e, c2456Xp2.e);
    }

    public final int hashCode() {
        AbstractC0223Cd0 abstractC0223Cd0 = this.a;
        int d = IB0.d(this.d, IB0.d(this.c, (((abstractC0223Cd0 == null ? 0 : abstractC0223Cd0.hashCode()) * 31) + this.b.N) * 31, 31), 31);
        Object obj = this.e;
        return d + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "TypefaceRequest(fontFamily=" + this.a + ", fontWeight=" + this.b + ", fontStyle=" + ((Object) C2510Yd0.b(this.c)) + ", fontSynthesis=" + ((Object) C2614Zd0.b(this.d)) + ", resourceLoaderCacheKey=" + this.e + ')';
    }
}
