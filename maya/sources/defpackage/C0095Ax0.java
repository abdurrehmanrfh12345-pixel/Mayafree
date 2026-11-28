package defpackage;

import android.graphics.Insets;

/* renamed from: Ax0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0095Ax0 {
    public static final C0095Ax0 e = new C0095Ax0(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C0095Ax0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static C0095Ax0 a(C0095Ax0 c0095Ax0, C0095Ax0 c0095Ax02) {
        return b(Math.max(c0095Ax0.a, c0095Ax02.a), Math.max(c0095Ax0.b, c0095Ax02.b), Math.max(c0095Ax0.c, c0095Ax02.c), Math.max(c0095Ax0.d, c0095Ax02.d));
    }

    public static C0095Ax0 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new C0095Ax0(i, i2, i3, i4);
    }

    public static C0095Ax0 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return AbstractC9200zx0.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0095Ax0.class != obj.getClass()) {
            return false;
        }
        C0095Ax0 c0095Ax0 = (C0095Ax0) obj;
        return this.d == c0095Ax0.d && this.a == c0095Ax0.a && this.c == c0095Ax0.c && this.b == c0095Ax0.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC5894mj.l(sb, this.d, '}');
    }
}
