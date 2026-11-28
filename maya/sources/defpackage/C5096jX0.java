package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: jX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5096jX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5096jX0(MayaForegroundService mayaForegroundService, long j, long j2, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = j;
        this.T = j2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5096jX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5096jX0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return MayaForegroundService.N(this.R).h(this.S, new C0938Ja(7, this.T));
    }
}
