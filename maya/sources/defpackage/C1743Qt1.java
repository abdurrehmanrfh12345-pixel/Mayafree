package defpackage;

/* renamed from: Qt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1743Qt1 extends AbstractC1847Rt1 {
    public final String a;

    public C1743Qt1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1743Qt1) && TX2.b(this.a, ((C1743Qt1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Threw(detail="), this.a, ")");
    }
}
