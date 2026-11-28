package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.util.Map;

/* renamed from: Eo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0474Eo extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0474Eo(C9119zd c9119zd, InterfaceC0216Cb1 interfaceC0216Cb1, C6655pl2 c6655pl2, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, Map map, InterfaceC4296gL interfaceC4296gL, int i4) {
        super(2);
        this.U = c9119zd;
        this.V = interfaceC0216Cb1;
        this.W = c6655pl2;
        this.X = interfaceC0543Ff0;
        this.P = i;
        this.S = z;
        this.Q = i2;
        this.R = i3;
        this.Y = map;
        this.Z = interfaceC4296gL;
        this.T = i4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                int i = this.Q;
                int i2 = this.R;
                ZU2.a((C9119zd) this.U, (InterfaceC0216Cb1) this.V, (C6655pl2) this.W, (InterfaceC0543Ff0) this.X, this.P, this.S, i, i2, (Map) this.Y, (InterfaceC4296gL) this.Z, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                AA2 aa2 = (AA2) ((InterfaceC0439Ef0) this.Y);
                AA2 aa22 = (AA2) ((InterfaceC0439Ef0) this.Z);
                WatchmanActivity.m((WatchmanActivity) this.U, this.P, this.Q, (String) this.V, this.R, (Integer) this.W, (String) this.X, this.S, aa2, aa22, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0474Eo(WatchmanActivity watchmanActivity, int i, int i2, String str, int i3, Integer num, String str2, boolean z, AA2 aa2, AA2 aa22, int i4) {
        super(2);
        this.U = watchmanActivity;
        this.P = i;
        this.Q = i2;
        this.V = str;
        this.R = i3;
        this.W = num;
        this.X = str2;
        this.S = z;
        this.Y = aa2;
        this.Z = aa22;
        this.T = i4;
    }
}
