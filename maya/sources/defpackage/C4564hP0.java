package defpackage;

import com.getmaya.android.MainActivity;

/* renamed from: hP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4564hP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MainActivity R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4564hP0(MainActivity mainActivity, CS cs) {
        super(2, cs);
        this.R = mainActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4564hP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4564hP0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AS as = AbstractC3759eC0.a;
        return AbstractC3759eC0.d(this.R.getApplicationContext());
    }
}
