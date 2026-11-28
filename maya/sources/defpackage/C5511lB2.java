package defpackage;

/* renamed from: lB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5511lB2 extends AbstractC5761mB2 {
    public final String a;

    public C5511lB2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5511lB2) && TX2.b(this.a, ((C5511lB2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unreachable(reason="), this.a, ")");
    }
}
