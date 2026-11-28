package defpackage;

/* renamed from: Lc0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1155Lc0 implements InterfaceC1582Pf0 {
    public final /* synthetic */ InterfaceC0543Ff0 a = C5501l90.d0;

    @Override // defpackage.InterfaceC1582Pf0
    public final InterfaceC0751Hf0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1155Lc0) || !(obj instanceof InterfaceC1582Pf0)) {
            return false;
        }
        return TX2.b(this.a, ((InterfaceC1582Pf0) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
