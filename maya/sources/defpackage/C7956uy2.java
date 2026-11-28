package defpackage;

import java.util.List;

/* renamed from: uy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7956uy2 {
    public static final C7956uy2 f = new C7956uy2(TK.m(new C7706ty2(1, 852.9d, -10.66d, 0.924d), new C7706ty2(1, 1342.8d, 2.33d, 1.96d), new C7706ty2(1, 2799.8d, -6.12d, 1.625d), new C7706ty2(2, 4676.1d, 9.22d, 0.42d)), 8.0d, 0.95d);
    public final List a;
    public final double b;
    public final double c;
    public final double d = 2.0d;
    public final double e = 80.0d;

    public C7956uy2(List list, double d, double d2) {
        this.a = list;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7956uy2)) {
            return false;
        }
        C7956uy2 c7956uy2 = (C7956uy2) obj;
        return TX2.b(this.a, c7956uy2.a) && Double.compare(this.b, c7956uy2.b) == 0 && Double.compare(this.c, c7956uy2.c) == 0 && Double.compare(this.d, c7956uy2.d) == 0 && Double.compare(this.e, c7956uy2.e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + AbstractC2628Zg2.g(this.d, AbstractC2628Zg2.g(this.c, AbstractC2628Zg2.g(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Shape(bands=" + this.a + ", gainDb=" + this.b + ", ceiling=" + this.c + ", lookMs=" + this.d + ", releaseMs=" + this.e + ")";
    }
}
