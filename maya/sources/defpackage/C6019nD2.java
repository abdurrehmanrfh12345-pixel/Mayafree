package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;

/* renamed from: nD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6019nD2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C6422oq T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6019nD2(Context context, C6422oq c6422oq, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = c6422oq;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6019nD2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6019nD2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.S;
        if (i == 0) {
            LX2.c(obj);
            C0066Aq v = C0066Aq.g.v(context);
            String str = this.T.a;
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.b, new C8921yq(v, str, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        Toast.makeText(context, AbstractC8320wQ2.h(context, ((Boolean) obj).booleanValue() ? R.string.shell_study_saved : R.string.shell_study_save_failed, new Object[0]), 0).show();
        return C0589Fq2.a;
    }
}
