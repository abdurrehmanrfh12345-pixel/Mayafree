package defpackage;

/* renamed from: gh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4385gh0 extends AbstractC5387kh0 {
    public final String f;

    public C4385gh0(String str) {
        super(EnumC3257cC.X);
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4385gh0) && TX2.b(this.f, ((C4385gh0) obj).f);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Safety(reason="), this.f, ")");
    }
}
