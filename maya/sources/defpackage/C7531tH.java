package defpackage;

/* renamed from: tH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7531tH implements InterfaceC7781uH {
    public final String a;

    public C7531tH(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7531tH) && TX2.b(this.a, ((C7531tH) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Failed(why="), this.a, ")");
    }
}
