package defpackage;

/* renamed from: ii0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4890ii0 extends AbstractC5391ki0 {
    public final String a;

    public C4890ii0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4890ii0) && TX2.b(this.a, ((C4890ii0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Offline(detail="), this.a, ")");
    }
}
