package defpackage;

import com.getmaya.android.R;

/* renamed from: ox2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6453ox2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C6675pq2 O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ C6986r52 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6453ox2(C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19) {
        super(1);
        this.O = c6675pq2;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = c6986r52;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.X = interfaceC1367Nd18;
        this.Y = interfaceC1367Nd19;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str = (String) obj;
        Boolean bool = Boolean.FALSE;
        this.P.setValue(bool);
        this.Q.setValue(null);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
        interfaceC1367Nd1.setValue(str);
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.S;
        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
            C2172Uw2 c2172Uw2 = C2172Uw2.a;
            if (C2172Uw2.t()) {
                C2172Uw2.U(true);
                interfaceC1367Nd1.setValue(this.O.a(new Object[]{str}, R.string.settings_voice_guardian_now_on));
            }
        }
        interfaceC1367Nd12.setValue(bool);
        AS2.f(this.T, this.U, this.V, this.W, this.X, this.Y);
        return C0589Fq2.a;
    }
}
