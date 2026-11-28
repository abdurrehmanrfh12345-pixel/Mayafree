package defpackage;

/* renamed from: fq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4172fq2 {
    public final C6655pl2 a;
    public final C6655pl2 b;
    public final C6655pl2 c;
    public final C6655pl2 d;
    public final C6655pl2 e;
    public final C6655pl2 f;
    public final C6655pl2 g;
    public final C6655pl2 h;
    public final C6655pl2 i;
    public final C6655pl2 j;
    public final C6655pl2 k;
    public final C6655pl2 l;
    public final C6655pl2 m;
    public final C6655pl2 n;
    public final C6655pl2 o;

    public C4172fq2(C6655pl2 c6655pl2, C6655pl2 c6655pl22, C6655pl2 c6655pl23, C6655pl2 c6655pl24, C6655pl2 c6655pl25, C6655pl2 c6655pl26, C6655pl2 c6655pl27, C6655pl2 c6655pl28, C6655pl2 c6655pl29, C6655pl2 c6655pl210, C6655pl2 c6655pl211, C6655pl2 c6655pl212, C6655pl2 c6655pl213, C6655pl2 c6655pl214, C6655pl2 c6655pl215) {
        this.a = c6655pl2;
        this.b = c6655pl22;
        this.c = c6655pl23;
        this.d = c6655pl24;
        this.e = c6655pl25;
        this.f = c6655pl26;
        this.g = c6655pl27;
        this.h = c6655pl28;
        this.i = c6655pl29;
        this.j = c6655pl210;
        this.k = c6655pl211;
        this.l = c6655pl212;
        this.m = c6655pl213;
        this.n = c6655pl214;
        this.o = c6655pl215;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4172fq2)) {
            return false;
        }
        C4172fq2 c4172fq2 = (C4172fq2) obj;
        return TX2.b(this.a, c4172fq2.a) && TX2.b(this.b, c4172fq2.b) && TX2.b(this.c, c4172fq2.c) && TX2.b(this.d, c4172fq2.d) && TX2.b(this.e, c4172fq2.e) && TX2.b(this.f, c4172fq2.f) && TX2.b(this.g, c4172fq2.g) && TX2.b(this.h, c4172fq2.h) && TX2.b(this.i, c4172fq2.i) && TX2.b(this.j, c4172fq2.j) && TX2.b(this.k, c4172fq2.k) && TX2.b(this.l, c4172fq2.l) && TX2.b(this.m, c4172fq2.m) && TX2.b(this.n, c4172fq2.n) && TX2.b(this.o, c4172fq2.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Typography(displayLarge=" + this.a + ", displayMedium=" + this.b + ",displaySmall=" + this.c + ", headlineLarge=" + this.d + ", headlineMedium=" + this.e + ", headlineSmall=" + this.f + ", titleLarge=" + this.g + ", titleMedium=" + this.h + ", titleSmall=" + this.i + ", bodyLarge=" + this.j + ", bodyMedium=" + this.k + ", bodySmall=" + this.l + ", labelLarge=" + this.m + ", labelMedium=" + this.n + ", labelSmall=" + this.o + ')';
    }
}
