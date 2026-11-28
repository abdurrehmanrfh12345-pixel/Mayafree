package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Kq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1108Kq1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public List R;
    public int S;
    public final /* synthetic */ MayaAccessibilityService T;
    public final /* synthetic */ List U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1108Kq1(MayaAccessibilityService mayaAccessibilityService, ArrayList arrayList, long j, CS cs) {
        super(2, cs);
        this.T = mayaAccessibilityService;
        this.U = arrayList;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1108Kq1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1108Kq1(this.T, (ArrayList) this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            MayaAccessibilityService mayaAccessibilityService = this.T;
            List list = this.U;
            this.R = list;
            this.S = 1;
            C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
            c1865Ry.w();
            if (!mayaAccessibilityService.l(list, this.V, new AC0(c1865Ry, 1)) && c1865Ry.c()) {
                c1865Ry.k(Boolean.FALSE);
            }
            obj = c1865Ry.u();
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
