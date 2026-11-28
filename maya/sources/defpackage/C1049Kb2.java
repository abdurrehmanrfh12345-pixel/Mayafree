package defpackage;

/* renamed from: Kb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1049Kb2 {
    public final InterfaceC1360Nb2 a;
    public C5271kE0 b;
    public final C0945Jb2 c = new C0945Jb2(this, 2);
    public final C0945Jb2 d = new C0945Jb2(this, 0);
    public final C0945Jb2 e = new C0945Jb2(this, 1);

    public C1049Kb2(InterfaceC1360Nb2 interfaceC1360Nb2) {
        this.a = interfaceC1360Nb2;
    }

    public final C5271kE0 a() {
        C5271kE0 c5271kE0 = this.b;
        if (c5271kE0 != null) {
            return c5271kE0;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }
}
