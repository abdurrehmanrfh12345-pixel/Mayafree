package defpackage;

/* renamed from: dh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3633dh0 extends AbstractC5387kh0 {
    public final String f;

    public C3633dh0(String str) {
        super(EnumC3257cC.Y);
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3633dh0) && TX2.b(this.f, ((C3633dh0) obj).f);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Network(cause="), this.f, ")");
    }
}
