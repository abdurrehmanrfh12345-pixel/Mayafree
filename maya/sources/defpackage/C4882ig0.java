package defpackage;

/* renamed from: ig0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4882ig0 implements InterfaceC5633lg0 {
    public final EnumC4381gg0 a;

    public C4882ig0(EnumC4381gg0 enumC4381gg0) {
        this.a = enumC4381gg0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4882ig0) && this.a == ((C4882ig0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(reason=" + this.a + ")";
    }
}
