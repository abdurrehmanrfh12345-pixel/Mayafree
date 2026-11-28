package defpackage;

/* renamed from: oZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6356oZ1 implements InterfaceC7355sZ1 {
    public final String a;

    public C6356oZ1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6356oZ1) && TX2.b(this.a, ((C6356oZ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("CouldNotAsk(words="), this.a, ")");
    }
}
