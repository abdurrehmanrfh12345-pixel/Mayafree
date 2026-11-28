package defpackage;

/* renamed from: oi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6392oi1 extends AbstractC7391si1 {
    public final String a;

    public C6392oi1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6392oi1) {
            return TX2.b(this.a, ((C6392oi1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(1) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Heading(text="), this.a, ", level=1)");
    }
}
