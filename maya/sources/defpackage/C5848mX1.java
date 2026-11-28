package defpackage;

import android.content.SharedPreferences;

/* renamed from: mX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5848mX1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ IW1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5848mX1(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1) {
        super(0);
        this.O = i;
        this.P = iw1;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                String str = (String) this.Q.getValue();
                IW1 iw1 = this.P;
                iw1.m().edit().putString("maps_api_key", AbstractC1564Pa2.s0(str).toString()).apply();
                iw1.C();
                this.R.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 1:
                this.P.m().edit().putString("pollinations_token", AbstractC1564Pa2.s0((String) this.Q.getValue()).toString()).apply();
                this.R.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            default:
                String str2 = (String) this.Q.getValue();
                IW1 iw12 = this.P;
                SharedPreferences.Editor edit = iw12.m().edit();
                IW1.g.getClass();
                edit.putString("youtube_api_key", UU1.h(str2)).apply();
                iw12.C();
                this.R.setValue(Boolean.TRUE);
                return C0589Fq2.a;
        }
    }
}
