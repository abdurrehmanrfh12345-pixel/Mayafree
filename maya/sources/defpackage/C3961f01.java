package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: f01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3961f01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3961f01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            M92 m92 = MayaForegroundService.D5;
            ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
            this.R = 1;
            obj = AbstractC7070rQ2.j(m92, abstractC8122vd2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
