package defpackage;

import java.util.List;

/* renamed from: fC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4009fC {
    public final List a;
    public final EnumC3758eC b;

    public C4009fC(List list, EnumC3758eC enumC3758eC) {
        this.a = list;
        this.b = enumC3758eC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4009fC)) {
            return false;
        }
        C4009fC c4009fC = (C4009fC) obj;
        return TX2.b(this.a, c4009fC.a) && this.b == c4009fC.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Phrase(digits=" + this.a + ", colour=" + this.b + ")";
    }
}
