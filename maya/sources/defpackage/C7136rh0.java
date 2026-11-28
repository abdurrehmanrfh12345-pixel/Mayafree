package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: rh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7136rh0 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ C7636th0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ String V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7136rh0(C7636th0 c7636th0, String str, boolean z, String str2, long j, CS cs, int i) {
        super(1, cs);
        this.R = i;
        this.S = c7636th0;
        this.T = str;
        this.U = z;
        this.V = str2;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.R) {
            case 0:
                String str = this.V;
                long j = this.W;
                return new C7136rh0(this.S, this.T, this.U, str, j, (CS) obj, 0).u(C0589Fq2.a);
            default:
                String str2 = this.V;
                long j2 = this.W;
                return new C7136rh0(this.S, this.T, this.U, str2, j2, (CS) obj, 1).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                LX2.c(obj);
                List list = C7636th0.d;
                return C7636th0.a(this.S, this.T, this.U, C7636th0.d, this.V, this.W, false);
            default:
                LX2.c(obj);
                List list2 = C7636th0.d;
                ArrayList e0 = SK.e0(SK.K(list2), SK.F(list2, 1));
                return C7636th0.a(this.S, this.T, this.U, e0, this.V, this.W, true);
        }
    }
}
