package defpackage;

/* renamed from: oq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6423oq0 implements InterfaceC8172vq0 {
    public final int a;

    public C6423oq0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6423oq0) && this.a == ((C6423oq0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Locked(seconds="), this.a, ")");
    }
}
