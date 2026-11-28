package defpackage;

/* renamed from: nY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6102nY1 {
    public final C6054nM1 a;
    public final C6054nM1 b;
    public final C6054nM1 c;
    public final C6054nM1 d;
    public final C6054nM1 e;

    public C6102nY1(C6054nM1 c6054nM1, C6054nM1 c6054nM12, C6054nM1 c6054nM13, C6054nM1 c6054nM14, C6054nM1 c6054nM15) {
        this.a = c6054nM1;
        this.b = c6054nM12;
        this.c = c6054nM13;
        this.d = c6054nM14;
        this.e = c6054nM15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6102nY1)) {
            return false;
        }
        C6102nY1 c6102nY1 = (C6102nY1) obj;
        return TX2.b(this.a, c6102nY1.a) && TX2.b(this.b, c6102nY1.b) && TX2.b(this.c, c6102nY1.c) && TX2.b(this.d, c6102nY1.d) && TX2.b(this.e, c6102nY1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", extraLarge=" + this.e + ')';
    }
}
