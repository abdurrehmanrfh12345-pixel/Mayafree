package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;

/* renamed from: q61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6740q61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaWallpaperService T;
    public final /* synthetic */ E61 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6740q61(MayaWallpaperService mayaWallpaperService, E61 e61, CS cs) {
        super(2, cs);
        this.T = mayaWallpaperService;
        this.U = e61;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6740q61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6740q61 c6740q61 = new C6740q61(this.T, this.U, cs);
        c6740q61.S = obj;
        return c6740q61;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                MayaWallpaperService mayaWallpaperService = this.T;
                E61 e61 = this.U;
                InterfaceC1047Kb0 h = AbstractC7070rQ2.h(new C6490p61(IW1.g.d(mayaWallpaperService.getApplicationContext()).f, e61, 0));
                C5740m61 c5740m61 = new C5740m61(e61, 1);
                this.R = 1;
                if (h.a(c5740m61, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
