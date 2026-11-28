package defpackage;

/* renamed from: Mw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1338Mw0 extends AbstractC8848yX2 {
    public final String a;

    public C1338Mw0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1338Mw0) && TX2.b(this.a, ((C1338Mw0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreachable(cause="), this.a, ")");
    }
}
