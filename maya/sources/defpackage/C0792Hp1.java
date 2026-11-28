package defpackage;

/* renamed from: Hp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0792Hp1 extends IQ2 {
    public final String b;

    public C0792Hp1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0792Hp1) && TX2.b(this.b, ((C0792Hp1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Malformed(why="), this.b, ")");
    }
}
