package defpackage;

/* renamed from: Bf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0126Bf extends AbstractC0854If {
    public final String a;

    public C0126Bf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0126Bf) && TX2.b(this.a, ((C0126Bf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NoAccessibility(app="), this.a, ")");
    }
}
