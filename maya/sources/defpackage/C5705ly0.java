package defpackage;

/* renamed from: ly0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5705ly0 extends AbstractC6455oy0 {
    public final boolean a;
    public final boolean b;

    public C5705ly0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5705ly0)) {
            return false;
        }
        C5705ly0 c5705ly0 = (C5705ly0) obj;
        return this.a == c5705ly0.a && this.b == c5705ly0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Pressed(downloading=" + this.a + ", storeSaysOpen=" + this.b + ")";
    }
}
