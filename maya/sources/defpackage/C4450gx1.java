package defpackage;

/* renamed from: gx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4450gx1 extends AbstractC4701hx1 {
    public final String a;

    public C4450gx1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4450gx1) && TX2.b(this.a, ((C4450gx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Refused(why="), this.a, ")");
    }
}
