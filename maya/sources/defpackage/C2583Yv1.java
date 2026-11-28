package defpackage;

/* renamed from: Yv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2583Yv1 extends AbstractC6829qS2 {
    public final String a;

    public C2583Yv1(String str) {
        this.a = str;
    }

    @Override // defpackage.AbstractC6829qS2
    public final String d() {
        return "suspended";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2583Yv1) && TX2.b(this.a, ((C2583Yv1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Suspended(reason="), this.a, ")");
    }
}
