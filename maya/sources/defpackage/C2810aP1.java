package defpackage;

/* renamed from: aP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2810aP1 implements InterfaceC3061bP1 {
    public final String a;

    public C2810aP1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2810aP1) && TX2.b(this.a, ((C2810aP1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Stale(reason="), this.a, ")");
    }
}
