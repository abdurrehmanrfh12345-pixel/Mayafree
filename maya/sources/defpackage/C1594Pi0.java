package defpackage;

/* renamed from: Pi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1594Pi0 extends DS2 {
    public final String a;

    public C1594Pi0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1594Pi0) && TX2.b(this.a, ((C1594Pi0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.a, ")");
    }
}
