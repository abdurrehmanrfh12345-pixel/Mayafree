package defpackage;

/* renamed from: ah0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2881ah0 extends AbstractC5387kh0 {
    public final int f;

    public C2881ah0(int i) {
        super(EnumC3257cC.U);
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2881ah0) && this.f == ((C2881ah0) obj).f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("KeyRefused(status="), this.f, ")");
    }
}
