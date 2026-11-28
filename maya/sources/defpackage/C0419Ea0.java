package defpackage;

/* renamed from: Ea0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0419Ea0 extends AbstractC0523Fa0 {
    public final String a;

    public C0419Ea0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0419Ea0) && TX2.b(this.a, ((C0419Ea0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ok(answer="), this.a, ")");
    }
}
