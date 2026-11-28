package defpackage;

/* loaded from: classes.dex */
public final class T42 implements S10 {
    public final int a;

    public T42(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof T42) && ((T42) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }

    @Override // defpackage.InterfaceC6370od
    public final InterfaceC0705Gt2 a(C0897Ip2 c0897Ip2) {
        return new C6664po(this.a);
    }
}
