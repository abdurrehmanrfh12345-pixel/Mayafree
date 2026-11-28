package defpackage;

/* renamed from: tv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7691tv extends AbstractC8191vv {
    public final String a;

    public C7691tv(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7691tv) && TX2.b(this.a, ((C7691tv) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NoButton(seen="), this.a, ")");
    }
}
