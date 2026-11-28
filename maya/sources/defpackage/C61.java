package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes.dex */
public final class C61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ E61 R;
    public final /* synthetic */ SurfaceTexture S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61(E61 e61, SurfaceTexture surfaceTexture, CS cs) {
        super(2, cs);
        this.R = e61;
        this.S = surfaceTexture;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C61 c61 = (C61) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c61.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C61(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        int i = E61.J;
        E61 e61 = this.R;
        e61.getClass();
        W5.c("WALLPAPER GL ready");
        e61.c();
        Surface surface = e61.c;
        if (surface != null) {
            surface.release();
        }
        e61.c = new Surface(this.S);
        e61.d = null;
        e61.o = false;
        e61.e();
        return C0589Fq2.a;
    }
}
