package defpackage;

/* renamed from: c92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3248c92 implements InterfaceC4000f92 {
    public final String a;

    public C3248c92(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3248c92) && TX2.b(this.a, ((C3248c92) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Cannot(why="), this.a, ")");
    }
}
