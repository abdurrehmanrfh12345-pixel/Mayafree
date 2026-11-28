package defpackage;

/* renamed from: Df, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0334Df extends AbstractC0854If {
    public final String a;

    public C0334Df(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0334Df) && TX2.b(this.a, ((C0334Df) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NoInput(app="), this.a, ")");
    }
}
