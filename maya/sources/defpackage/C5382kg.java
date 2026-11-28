package defpackage;

/* renamed from: kg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5382kg extends AbstractC5632lg {
    public final String a;

    public C5382kg(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5382kg) && TX2.b(this.a, ((C5382kg) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unverified(via="), this.a, ")");
    }
}
