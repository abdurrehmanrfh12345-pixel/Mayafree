package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class B11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B11(CS cs, MayaForegroundService mayaForegroundService, boolean z) {
        super(2, cs);
        this.S = z;
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((B11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new B11(cs, this.T, this.S);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:6:0x000e, B:7:0x0055, B:13:0x001c, B:14:0x0036, B:16:0x003e, B:18:0x0023, B:20:0x0027, B:23:0x0046), top: B:2:0x0008 }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                if (this.S) {
                    MayaForegroundService mayaForegroundService = this.T;
                    this.R = 1;
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    obj = mayaForegroundService.x1("go_to_sleep", this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    MayaForegroundService mayaForegroundService2 = this.T;
                    this.R = 2;
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    if (mayaForegroundService2.y1(15000L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    MayaForegroundService mayaForegroundService3 = this.T;
                    C3160bo0 c3160bo03 = MayaForegroundService.p5;
                    mayaForegroundService3.U1();
                }
            } else if (i == 1) {
                LX2.c(obj);
                if (((Boolean) obj).booleanValue()) {
                    MayaForegroundService mayaForegroundService4 = this.T;
                    C3160bo0 c3160bo04 = MayaForegroundService.p5;
                    mayaForegroundService4.U1();
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                MayaForegroundService mayaForegroundService32 = this.T;
                C3160bo0 c3160bo032 = MayaForegroundService.p5;
                mayaForegroundService32.U1();
            }
            this.T.O3 = 0L;
            return C0589Fq2.a;
        } catch (Throwable th) {
            this.T.O3 = 0L;
            throw th;
        }
    }
}
