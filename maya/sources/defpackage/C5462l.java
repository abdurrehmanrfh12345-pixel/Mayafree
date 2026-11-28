package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* renamed from: l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5462l extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaAccessibilityService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5462l(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        super(2, cs);
        this.S = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5462l) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5462l c5462l = new C5462l(this.S, cs);
        c5462l.R = obj;
        return c5462l;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            this.S.disableSelf();
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return Boolean.valueOf(!(rk1 instanceof RK1));
    }
}
