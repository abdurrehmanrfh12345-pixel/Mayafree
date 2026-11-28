package defpackage;

/* loaded from: classes2.dex */
public final class C30 implements InterfaceC7446sw0 {
    public final boolean N;

    public C30(boolean z) {
        this.N = z;
    }

    @Override // defpackage.InterfaceC7446sw0
    public final boolean c() {
        return this.N;
    }

    @Override // defpackage.InterfaceC7446sw0
    public final C0028Ag1 e() {
        return null;
    }

    public final String toString() {
        return AT0.j(new StringBuilder("Empty{"), this.N ? "Active" : "New", '}');
    }
}
