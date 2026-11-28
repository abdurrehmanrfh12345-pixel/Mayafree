package defpackage;

import android.content.Context;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import com.getmaya.android.ui.UnlockActivity;

/* renamed from: un, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7909un extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7909un(C8409wn c8409wn, boolean z) {
        super(0);
        this.O = 0;
        this.Q = c8409wn;
        this.P = z;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C8409wn c8409wn = (C8409wn) this.Q;
                c8409wn.a = this.P;
                InterfaceC0439Ef0 interfaceC0439Ef0 = c8409wn.c;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
                return C0589Fq2.a;
            case 1:
                if (this.P) {
                    ((C1466Oc0) this.Q).b();
                }
                return C0589Fq2.a;
            case 2:
                boolean z = true;
                if (!this.P) {
                    C5435kt0 c5435kt0 = UnlockActivity.O;
                    EnumC2668Zq2 l = C5435kt0.l(((U41) this.Q).a);
                    if (l == null || !l.a()) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            default:
                boolean z2 = this.P;
                Context context = (Context) this.Q;
                if (z2) {
                    C8139vi.a.d(context, "permissions");
                } else {
                    boolean z3 = MayaVoiceInteractionService.N;
                    p13.e(context);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7909un(boolean z, Object obj, int i) {
        super(0);
        this.O = i;
        this.P = z;
        this.Q = obj;
    }
}
