package defpackage;

/* renamed from: Zi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2633Zi extends AbstractC2888aj {
    public final String a;

    public C2633Zi(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2633Zi) && TX2.b(this.a, ((C2633Zi) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unsupported(label="), this.a, ")");
    }
}
