package defpackage;

/* renamed from: Rj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1805Rj extends AbstractC2221Vj {
    public final String a;

    public C1805Rj(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1805Rj) && TX2.b(this.a, ((C1805Rj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(detail="), this.a, ")");
    }
}
