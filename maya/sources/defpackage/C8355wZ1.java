package defpackage;

/* renamed from: wZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8355wZ1 implements BZ1 {
    public final String a;

    public C8355wZ1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8355wZ1) && TX2.b(this.a, ((C8355wZ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("CouldNotAsk(words="), this.a, ")");
    }
}
