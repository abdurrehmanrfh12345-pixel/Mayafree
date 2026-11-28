package defpackage;

/* renamed from: Fj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0561Fj2 extends AbstractC3042bK2 {
    public final int b;
    public final EnumC0769Hj2 c;

    public C0561Fj2(int i, EnumC0769Hj2 enumC0769Hj2) {
        this.b = i;
        this.c = enumC0769Hj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0561Fj2)) {
            return false;
        }
        C0561Fj2 c0561Fj2 = (C0561Fj2) obj;
        return this.b == c0561Fj2.b && this.c == c0561Fj2.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "Exited(code=" + this.b + ", port=" + this.c + ")";
    }
}
