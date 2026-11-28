package defpackage;

/* renamed from: e92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3749e92 implements InterfaceC4000f92 {
    public final String a;

    public C3749e92(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3749e92) && TX2.b(this.a, ((C3749e92) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ready(text="), this.a, ")");
    }
}
