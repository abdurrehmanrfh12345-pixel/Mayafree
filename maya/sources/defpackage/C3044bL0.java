package defpackage;

/* renamed from: bL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3044bL0 implements InterfaceC4799iL0 {
    public final String a;

    public C3044bL0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3044bL0) && TX2.b(this.a, ((C3044bL0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotFound(path="), this.a, ")");
    }
}
