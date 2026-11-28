package defpackage;

/* renamed from: xe1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8625xe1 extends AbstractC9125ze1 {
    public final String a;

    public C8625xe1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8625xe1) && TX2.b(this.a, ((C8625xe1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Invalid(reason="), this.a, ")");
    }
}
