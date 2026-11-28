package defpackage;

/* renamed from: bB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3005bB1 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public C3005bB1(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3005bB1)) {
            return false;
        }
        C3005bB1 c3005bB1 = (C3005bB1) obj;
        return this.a == c3005bB1.a && this.b == c3005bB1.b && this.c == c3005bB1.c && this.d == c3005bB1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, true);
    }

    public C3005bB1(boolean z, int i) {
        this((i & 1) != 0 ? false : z, true, true, 1, true, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3005bB1(boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5) {
        this(z5 ? r8 : r8 | 512, i == 1, z2, z3, z4, false);
        C4061fP c4061fP = AbstractC2293Wb.a;
        int i2 = !z ? 262152 : 262144;
        i2 = i == 2 ? i2 | 8192 : i2;
    }
}
