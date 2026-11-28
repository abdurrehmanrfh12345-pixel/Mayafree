package defpackage;

import android.view.View;
import com.getmaya.android.R;

/* renamed from: rE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7022rE2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7025rF1 S;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7022rE2(C7025rF1 c7025rF1, View view, CS cs) {
        super(2, cs);
        this.S = c7025rF1;
        this.T = view;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7022rE2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7022rE2(this.S, this.T, cs);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C7025rF1 c7025rF1 = this.S;
        View view = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                this.R = 1;
                Object j = AbstractC7070rQ2.j(c7025rF1.r, new AbstractC8122vd2(2, null), this);
                if (j != enumC7579tT) {
                    j = c0589Fq2;
                }
                if (j == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            if (AbstractC9022zE2.b(view) == c7025rF1) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return c0589Fq2;
        } finally {
            if (AbstractC9022zE2.b(view) == c7025rF1) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
        }
    }
}
