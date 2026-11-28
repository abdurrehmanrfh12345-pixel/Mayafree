package defpackage;

/* renamed from: gc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4366gc1 extends AbstractC4617hc1 {
    public final String a;

    public C4366gc1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4366gc1) && TX2.b(this.a, ((C4366gc1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.a, ")");
    }
}
