package defpackage;

import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class V20 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ K20 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V20(K20 k20, int i) {
        super(2);
        this.O = i;
        this.P = k20;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    K20 k20 = this.P;
                    String str = k20 != null ? k20.a : null;
                    to.b0(-1396166208);
                    if (str == null) {
                        str = p13.g(R.string.settings_safety_email_host_placeholder, to);
                    }
                    to.r(false);
                    AbstractC2020Tk2.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    K20 k202 = this.P;
                    AbstractC2020Tk2.b(String.valueOf(k202 != null ? k202.b : 465), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
