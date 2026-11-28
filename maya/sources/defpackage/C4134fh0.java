package defpackage;

/* renamed from: fh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4134fh0 extends AbstractC5387kh0 {
    public final int f;

    public C4134fh0(int i) {
        super(EnumC3257cC.S);
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4134fh0) && this.f == ((C4134fh0) obj).f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Overload(status="), this.f, ")");
    }
}
