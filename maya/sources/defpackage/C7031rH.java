package defpackage;

/* renamed from: rH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7031rH implements InterfaceC7781uH {
    public final String a;

    public C7031rH(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7031rH) && TX2.b(this.a, ((C7031rH) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Asked(question="), this.a, ")");
    }
}
