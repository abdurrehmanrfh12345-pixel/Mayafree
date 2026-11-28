package defpackage;

/* renamed from: fL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4046fL0 implements InterfaceC4799iL0 {
    public final String a;

    public C4046fL0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4046fL0) && TX2.b(this.a, ((C4046fL0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Outside(path="), this.a, ")");
    }
}
