package defpackage;

/* renamed from: Ac2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0013Ac2 extends HE1 {
    public final String b;

    public C0013Ac2(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0013Ac2) && TX2.b(this.b, ((C0013Ac2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NoPack(why="), this.b, ")");
    }
}
