package defpackage;

/* renamed from: fY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4097fY {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public C4097fY(int i, boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4097fY)) {
            return false;
        }
        C4097fY c4097fY = (C4097fY) obj;
        return this.a == c4097fY.a && this.b == c4097fY.b && this.c == c4097fY.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC2628Zg2.h(AbstractC3637di0.i(1, AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31, this.c);
    }

    public C4097fY(int i) {
        this(1, true, true, (i & 4) != 0);
    }
}
