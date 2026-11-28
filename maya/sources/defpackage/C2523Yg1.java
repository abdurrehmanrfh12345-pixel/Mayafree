package defpackage;

/* renamed from: Yg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2523Yg1 extends AbstractC2882ah1 {
    public final String a;

    public C2523Yg1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2523Yg1) && TX2.b(this.a, ((C2523Yg1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Fail(reason="), this.a, ")");
    }
}
