package defpackage;

/* renamed from: ky0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5455ky0 extends AbstractC6455oy0 {
    public final String a;

    public C5455ky0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5455ky0) && TX2.b(this.a, ((C5455ky0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Paid(price="), this.a, ")");
    }
}
