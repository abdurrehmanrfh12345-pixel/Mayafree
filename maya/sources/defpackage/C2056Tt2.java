package defpackage;

/* renamed from: Tt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2056Tt2 implements InterfaceC2368Wt2 {
    public final String a;

    public C2056Tt2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2056Tt2) && TX2.b(this.a, ((C2056Tt2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.a, ")");
    }
}
