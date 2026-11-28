package defpackage;

import com.getmaya.android.MainActivity;
import java.util.List;

/* renamed from: bP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3060bP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MainActivity R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3060bP0(MainActivity mainActivity, List list, CS cs) {
        super(2, cs);
        this.R = mainActivity;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3060bP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3060bP0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return AbstractC9106zZ2.f(this.R.getApplicationContext(), this.S);
    }
}
