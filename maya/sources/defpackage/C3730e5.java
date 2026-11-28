package defpackage;

/* renamed from: e5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3730e5 extends AbstractC4232g5 {
    public final C7571tR a;
    public final String b;

    public C3730e5(C7571tR c7571tR) {
        this.a = c7571tR;
        this.b = "i" + c7571tR.a;
    }

    @Override // defpackage.AbstractC4232g5
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3730e5) && TX2.b(this.a, ((C3730e5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Entry(item=" + this.a + ")";
    }
}
