package defpackage;

/* renamed from: kB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5259kB0 extends AbstractC5759mB0 {
    public final EnumC4759iB0 a;

    public C5259kB0(EnumC4759iB0 enumC4759iB0) {
        this.a = enumC4759iB0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5259kB0) && this.a == ((C5259kB0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Guide(reason=" + this.a + ")";
    }
}
