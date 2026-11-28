package defpackage;

/* renamed from: dc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3614dc1 extends AbstractC3864ec1 {
    public final String a;

    public C3614dc1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3614dc1) && TX2.b(this.a, ((C3614dc1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Said(text="), this.a, ")");
    }
}
