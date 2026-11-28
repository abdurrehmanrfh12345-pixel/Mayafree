package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;

/* loaded from: classes.dex */
public final class A61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ E61 S;
    public final /* synthetic */ C3808eO1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C6906qm V;
    public final /* synthetic */ MayaWallpaperService W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A61(E61 e61, C3808eO1 c3808eO1, boolean z, C6906qm c6906qm, MayaWallpaperService mayaWallpaperService, CS cs) {
        super(2, cs);
        this.S = e61;
        this.T = c3808eO1;
        this.U = z;
        this.V = c6906qm;
        this.W = mayaWallpaperService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((A61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        A61 a61 = new A61(this.S, this.T, this.U, this.V, this.W, cs);
        a61.R = obj;
        return a61;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C3808eO1 c3808eO1 = this.S.k;
        C3808eO1 c3808eO12 = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c3808eO1 != c3808eO12) {
            return c0589Fq2;
        }
        this.S.k = null;
        E61 e61 = this.S;
        e61.d = null;
        e61.o = true;
        if (this.U && !e61.F) {
            this.S.F = true;
            KX2.d(interfaceC7329sT, AbstractC7349sY.b, 0, new C8989z61(this.V, this.W, this.S, null), 2);
        }
        return c0589Fq2;
    }
}
