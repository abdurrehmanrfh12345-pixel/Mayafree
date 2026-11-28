package defpackage;

/* renamed from: Wv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2373Wv extends AbstractC7712u0 {
    public final /* synthetic */ C2477Xv U;

    public C2373Wv(C2477Xv c2477Xv) {
        this.U = c2477Xv;
    }

    @Override // defpackage.AbstractC7712u0
    public final String f() {
        C2165Uv c2165Uv = (C2165Uv) this.U.N.get();
        if (c2165Uv == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + c2165Uv.a + "]";
    }
}
