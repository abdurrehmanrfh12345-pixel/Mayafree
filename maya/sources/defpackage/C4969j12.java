package defpackage;

/* renamed from: j12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4969j12 implements InterfaceC5721m12 {
    public final int a;

    public C4969j12(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC5721m12
    public final String a() {
        return NZ2.b(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4969j12) && this.a == ((C4969j12) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Number(value="), this.a, ")");
    }
}
