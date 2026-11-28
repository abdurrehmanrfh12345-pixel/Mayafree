package defpackage;

/* renamed from: aL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2793aL0 implements InterfaceC4799iL0 {
    public final String a;

    public C2793aL0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2793aL0) && TX2.b(this.a, ((C2793aL0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NotApk(path="), this.a, ")");
    }
}
