package defpackage;

/* renamed from: Hq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0795Hq0 {
    public static final C0795Hq0 e = new C0795Hq0(EnumC0587Fq0.RED, EnumC0587Fq0.ORANGE, 100, true);
    public final EnumC0587Fq0 a;
    public final EnumC0587Fq0 b;
    public final int c;
    public final boolean d;

    public C0795Hq0(EnumC0587Fq0 enumC0587Fq0, EnumC0587Fq0 enumC0587Fq02, int i, boolean z) {
        this.a = enumC0587Fq0;
        this.b = enumC0587Fq02;
        this.c = i;
        this.d = z;
    }

    public static C0795Hq0 a(C0795Hq0 c0795Hq0, EnumC0587Fq0 enumC0587Fq0, EnumC0587Fq0 enumC0587Fq02, int i, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            enumC0587Fq0 = c0795Hq0.a;
        }
        if ((i2 & 2) != 0) {
            enumC0587Fq02 = c0795Hq0.b;
        }
        if ((i2 & 4) != 0) {
            i = c0795Hq0.c;
        }
        if ((i2 & 8) != 0) {
            z = c0795Hq0.d;
        }
        c0795Hq0.getClass();
        return new C0795Hq0(enumC0587Fq0, enumC0587Fq02, i, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0795Hq0)) {
            return false;
        }
        C0795Hq0 c0795Hq0 = (C0795Hq0) obj;
        return this.a == c0795Hq0.a && this.b == c0795Hq0.b && this.c == c0795Hq0.c && this.d == c0795Hq0.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + IB0.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "HudRedLook(main=" + this.a + ", core=" + this.b + ", raysPct=" + this.c + ", ring=" + this.d + ")";
    }
}
