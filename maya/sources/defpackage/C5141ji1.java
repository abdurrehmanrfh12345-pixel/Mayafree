package defpackage;

/* renamed from: ji1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5141ji1 extends AbstractC5892mi1 {
    public final EnumC6109na0 a;

    public C5141ji1(EnumC6109na0 enumC6109na0) {
        this.a = enumC6109na0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5141ji1) && this.a == ((C5141ji1) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AckFailure(why=" + this.a + ")";
    }
}
