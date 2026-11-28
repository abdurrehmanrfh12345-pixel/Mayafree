package defpackage;

/* renamed from: cS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3323cS1 implements InterfaceC9141zi1, InterfaceC1582Pf0 {
    public final /* synthetic */ InterfaceC0439Ef0 a;

    public C3323cS1(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.a = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC9141zi1
    public final /* synthetic */ long a() {
        return ((C7891ui1) this.a.a()).a;
    }

    @Override // defpackage.InterfaceC1582Pf0
    public final InterfaceC0751Hf0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC9141zi1) || !(obj instanceof InterfaceC1582Pf0)) {
            return false;
        }
        return TX2.b(this.a, ((InterfaceC1582Pf0) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
