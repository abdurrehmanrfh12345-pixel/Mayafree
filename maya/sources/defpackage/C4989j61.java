package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;

/* renamed from: j61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4989j61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaWallpaperService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4989j61(MayaWallpaperService mayaWallpaperService, CS cs) {
        super(2, cs);
        this.T = mayaWallpaperService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4989j61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4989j61 c4989j61 = new C4989j61(this.T, cs);
        c4989j61.S = obj;
        return c4989j61;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4536hI0 r;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            r = C4536hI0.w.r(this.T.getApplicationContext());
            this.S = r;
            this.R = 1;
            if (r.H(this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            r = (C4536hI0) this.S;
            LX2.c(obj);
        }
        if (r.g.getValue() == EnumC4787iI0.N) {
            this.S = null;
            this.R = 2;
            if (r.l(2500L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
