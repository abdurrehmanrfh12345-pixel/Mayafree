package defpackage;

/* renamed from: pw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6698pw1 extends AbstractC8828yS2 {
    public final int a;

    public C6698pw1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6698pw1) && this.a == ((C6698pw1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Wait(afterS="), this.a, ")");
    }
}
