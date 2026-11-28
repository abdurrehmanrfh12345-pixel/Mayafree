package defpackage;

/* renamed from: yI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8785yI implements AI {
    public final String a;

    public C8785yI(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8785yI) && TX2.b(this.a, ((C8785yI) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Stray(path="), this.a, ")");
    }
}
