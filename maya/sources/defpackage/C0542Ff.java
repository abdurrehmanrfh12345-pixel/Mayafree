package defpackage;

/* renamed from: Ff, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0542Ff extends AbstractC0854If {
    public final String a;

    public C0542Ff(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0542Ff) && TX2.b(this.a, ((C0542Ff) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotOpened(app="), this.a, ")");
    }
}
