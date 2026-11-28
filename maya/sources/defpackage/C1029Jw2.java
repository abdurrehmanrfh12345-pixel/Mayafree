package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: Jw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1029Jw2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1029Jw2(boolean z, boolean z2, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(0);
        this.O = i;
        this.P = z;
        this.Q = z2;
        this.R = interfaceC1367Nd1;
        this.S = context;
        this.T = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        Context context = this.S;
        boolean z = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
        boolean z2 = this.P;
        switch (this.O) {
            case 0:
                if (!z2) {
                    interfaceC1367Nd12.setValue(Boolean.TRUE);
                } else if (!z) {
                    AbstractC1444Nw2.n(interfaceC1367Nd1, context, true);
                }
                return c0589Fq2;
            default:
                if (!z2) {
                    ArrayList arrayList = AbstractC1444Nw2.a;
                    interfaceC1367Nd12.setValue(Boolean.TRUE);
                } else if (!z) {
                    AbstractC1444Nw2.n(interfaceC1367Nd1, context, true);
                }
                return c0589Fq2;
        }
    }
}
