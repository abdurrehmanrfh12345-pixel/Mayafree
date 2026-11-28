package defpackage;

import java.util.List;

/* renamed from: y4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8729y4 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8729y4(String str, int i, boolean z) {
        super(1);
        this.O = i;
        this.P = str;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z = this.Q;
        String str = this.P;
        switch (this.O) {
            case 0:
                C6906qm c6906qm = (C6906qm) obj;
                return Boolean.valueOf(!TX2.b(c6906qm.b, str) && (z || !c6906qm.g));
            case 1:
                int intValue = ((Number) obj).intValue();
                List list = C2954az1.a;
                return C2954az1.p("room.answer_draw", intValue, new C1727Qp1("room", str), new C1727Qp1("accept", Boolean.valueOf(z)));
            case 2:
                int intValue2 = ((Number) obj).intValue();
                List list2 = C2954az1.a;
                return C2954az1.p("friend.answer", intValue2, new C1727Qp1("from", str), new C1727Qp1("accept", Boolean.valueOf(z)));
            case 3:
                int intValue3 = ((Number) obj).intValue();
                List list3 = C2954az1.a;
                return C2954az1.p("invite.answer", intValue3, new C1727Qp1("invite", str), new C1727Qp1("accept", Boolean.valueOf(z)));
            default:
                int intValue4 = ((Number) obj).intValue();
                List list4 = C2954az1.a;
                return C2954az1.p("room.chat_answer", intValue4, new C1727Qp1("room", str), new C1727Qp1("accept", Boolean.valueOf(z)));
        }
    }
}
