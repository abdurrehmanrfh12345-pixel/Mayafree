package defpackage;

/* renamed from: lx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5702lx1 extends AbstractC5952mx1 {
    public final String a;

    public C5702lx1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5702lx1) && TX2.b(this.a, ((C5702lx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreachable(why="), this.a, ")");
    }
}
