package defpackage;

import java.io.File;

/* renamed from: hX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4596hX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ File S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4596hX0(File file, CS cs) {
        super(2, cs);
        this.S = file;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4596hX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4596hX0 c4596hX0 = new C4596hX0(this.S, cs);
        c4596hX0.R = obj;
        return c4596hX0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = Boolean.valueOf(this.S.delete());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
