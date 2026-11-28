package defpackage;

/* renamed from: Vi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2218Vi0 extends JS2 {
    public final String b;

    public C2218Vi0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2218Vi0) && TX2.b(this.b, ((C2218Vi0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.b, ")");
    }
}
