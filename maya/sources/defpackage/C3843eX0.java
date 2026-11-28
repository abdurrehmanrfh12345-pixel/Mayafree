package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: eX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3843eX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ C8811yO1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3843eX0(MayaForegroundService mayaForegroundService, C8811yO1 c8811yO1, String str, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = c8811yO1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3843eX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3843eX0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return MayaForegroundService.N(this.R).h(this.S.a, new C3334cV0(this.T, 3));
    }
}
