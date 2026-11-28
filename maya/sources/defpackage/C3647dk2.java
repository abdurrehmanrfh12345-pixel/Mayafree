package defpackage;

/* renamed from: dk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3647dk2 implements InterfaceC4296gL, InterfaceC1582Pf0 {
    public final /* synthetic */ InterfaceC0439Ef0 a;

    public C3647dk2(C8770yE0 c8770yE0) {
        this.a = c8770yE0;
    }

    @Override // defpackage.InterfaceC4296gL
    public final /* synthetic */ long a() {
        return ((ZK) this.a.a()).a;
    }

    @Override // defpackage.InterfaceC1582Pf0
    public final InterfaceC0751Hf0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC4296gL) || !(obj instanceof InterfaceC1582Pf0)) {
            return false;
        }
        return TX2.b(this.a, ((InterfaceC1582Pf0) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
