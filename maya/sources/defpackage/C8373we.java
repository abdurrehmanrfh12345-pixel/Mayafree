package defpackage;

/* renamed from: we, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8373we implements InterfaceC8873ye {
    public final int a;

    public C8373we(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8373we) && this.a == ((C8373we) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Ok(models="), this.a, ")");
    }
}
